package com.musify.services.implementation;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.musify.dto.AlbumListResponse;
import com.musify.dto.AlbumRequest;
import com.musify.model.Album;
import com.musify.repository.AlbumRepository;
import com.musify.services.AlbumService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AlbumServiceImplementation implements AlbumService {

    private final AlbumRepository albumRepository;
    private final Cloudinary cloudinary;

    @Override
    public Album addAlbum(AlbumRequest request) throws IOException {
        Map<String, Object> imageUploadResult = cloudinary.uploader().upload(request.getImageFile().getBytes(), ObjectUtils.asMap("resource_type", "image"));
        Album newAlbum = new Album();
        newAlbum.setAlbumId(UUID.randomUUID().toString());
        newAlbum.setAlbumName(request.getAlbumName());
        newAlbum.setAlbumDescription(request.getAlbumDescription());
        newAlbum.setBgColour(request.getBgColour());
        newAlbum.setImageUrl(imageUploadResult.get("secure_url").toString());
        Album savedAlbum = albumRepository.save(newAlbum);
        return savedAlbum;
    }

    @Override
    public Album updateAlbum(String albumId, AlbumRequest request) throws IOException {
        Album existingAlbum = getAlbumById(albumId);
        existingAlbum.setAlbumName(request.getAlbumName());
        existingAlbum.setAlbumDescription(request.getAlbumDescription());
        existingAlbum.setBgColour(request.getBgColour());

        if (request.getImageFile() != null && !request.getImageFile().isEmpty()) {
            Map<String, Object> imageUploadResult = cloudinary.uploader()
                    .upload(request.getImageFile().getBytes(), ObjectUtils.asMap("resource_type", "image"));
            existingAlbum.setImageUrl(imageUploadResult.get("secure_url").toString());
        }
        return albumRepository.save(existingAlbum);
    }

    @Override
    public AlbumListResponse getAllAlbum() {
        List<Album> listAlbum = albumRepository.findAll();
        return new AlbumListResponse(true, listAlbum);
    }

    @Override
    public Album getAlbumById(String albumId) {
        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Album from this id not exists !!"));
        return album;
    }

    @Override
    public Boolean removeAlbum(String albumId) {
        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Album from this id not exists !!"));
        albumRepository.delete(album);
        return true;
    }

}
