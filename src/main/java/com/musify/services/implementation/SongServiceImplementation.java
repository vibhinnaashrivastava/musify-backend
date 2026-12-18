package com.musify.services.implementation;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.musify.dto.AlbumRequest;
import com.musify.dto.SongListResponse;
import com.musify.dto.SongRequest;
import com.musify.model.Song;
import com.musify.repository.AlbumRepository;
import com.musify.repository.SongRepository;
import com.musify.services.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SongServiceImplementation implements SongService {

    private final SongRepository songRepository;
    private final Cloudinary cloudinary;

    @Override
    public Song addSong(SongRequest songRequest) throws IOException {
        Map<String, Object> imageUploadResult = cloudinary.uploader().upload(songRequest.getImageFile()
                .getBytes(), ObjectUtils.asMap("resource_type", "image"));
        Map<String, Object> audioUploadResult = cloudinary.uploader().upload(songRequest.getAudioFile()
                .getBytes(), ObjectUtils.asMap("resource_type", "video"));
        Double durationSeconds = (Double) audioUploadResult.get("duration");
        String duration = formatDuration(durationSeconds);

        Song newSong = Song.builder()
                .songId(UUID.randomUUID().toString())
                .songName(songRequest.getSongName())
                .songAlbum(songRequest.getSongAlbum())
                .description(songRequest.getSongDescription())
                .image(imageUploadResult.get("secure_url").toString())
                .audio(audioUploadResult.get("secure_url").toString())
                .duration(duration)
                .build();
        Song song = songRepository.save(newSong);
        return song;
    }

    @Override
    public Song updateSong(String songId, SongRequest songRequest) throws IOException {
        Song existingSong = getSongById(songId);

        existingSong.setSongName(songRequest.getSongName());
        existingSong.setSongAlbum(songRequest.getSongAlbum());
        existingSong.setDescription(songRequest.getSongDescription());

        if (songRequest.getDuration() != null && !songRequest.getDuration().isBlank()) {
            existingSong.setDuration(songRequest.getDuration());
        }

        if (songRequest.getImageFile() != null && !songRequest.getImageFile().isEmpty()) {
            Map<String, Object> imageUploadResult = cloudinary.uploader()
                    .upload(songRequest.getImageFile().getBytes(), ObjectUtils.asMap("resource_type", "image"));
            existingSong.setImage(imageUploadResult.get("secure_url").toString());
        }

        if (songRequest.getAudioFile() != null && !songRequest.getAudioFile().isEmpty()) {
            Map<String, Object> audioUploadResult = cloudinary.uploader()
                    .upload(songRequest.getAudioFile().getBytes(), ObjectUtils.asMap("resource_type", "video"));
            existingSong.setAudio(audioUploadResult.get("secure_url").toString());
            existingSong.setDuration(formatDuration((Double) audioUploadResult.get("duration")));
        }

        return songRepository.save(existingSong);
    }

    public SongListResponse getAllSong(){
        List<Song> allSongs = songRepository.findAll();
        return new SongListResponse(true, allSongs);
    }

    public Song getSongById(String songId){
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new RuntimeException("Song from given id doesn't exist !!"));
        return song;
    }

    public Boolean removeSong(String songId){
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new RuntimeException("Song from this given id not exist !!"));
        songRepository.delete(song);
        return true;
    }

    private String formatDuration(Double durationSeconds){
        if(durationSeconds == null){
            return "0:00";
        }
        int minutes = (int) (durationSeconds/60);
        int seconds = (int) (durationSeconds%60);
        return String.format("%d:%02d", minutes, seconds);
    }
}
