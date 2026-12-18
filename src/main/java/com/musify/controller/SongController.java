package com.musify.controller;

import com.musify.dto.SongListResponse;
import com.musify.dto.SongRequest;
import com.musify.model.Song;
import com.musify.services.SongService;
import com.musify.util.AppConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@RestController
@RequestMapping(AppConstant.API_SONG)
@RequiredArgsConstructor
public class SongController {

    private final SongService songService;

    @PostMapping(AppConstant.CREATE_SONG)
    public ResponseEntity<?> createSong(@RequestPart String request,
                                        @RequestPart MultipartFile imageFile,
                                        @RequestPart MultipartFile audioFile) throws IOException {
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            SongRequest songRequest = objectMapper.readValue(request, SongRequest.class);
            songRequest.setImageFile(imageFile);
            songRequest.setAudioFile(audioFile);
            songService.addSong(songRequest);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(songRequest);
        }
        catch (Exception exception){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Can't add song, Try Again !!" + exception.getMessage());
        }
    }

    @PutMapping(AppConstant.UPDATE_SONG)
    public ResponseEntity<?> updateSong(@PathVariable String songId,
                                        @RequestPart String request,
                                        @RequestPart(value = "imageFile", required = false) MultipartFile imageFile,
                                        @RequestPart(value = "audioFile", required = false) MultipartFile audioFile){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            SongRequest songRequest = objectMapper.readValue(request, SongRequest.class);
            songRequest.setImageFile(imageFile);
            songRequest.setAudioFile(audioFile);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(songService.updateSong(songId, songRequest));
        } catch (Exception exception){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Can't update song, Try Again !!" + exception.getMessage());
        }
    }

    @GetMapping(AppConstant.GET_ALL_SONG)
    public ResponseEntity<?> getAllSong(){
        try{
            SongListResponse listSongs = songService.getAllSong();
            return ResponseEntity.ok(listSongs);
        }
        catch(Exception exception){
            return ResponseEntity.internalServerError()
                    .body("Something went wrong !!");
        }
    }

    @GetMapping(AppConstant.GET_SONG_BY_ID)
    public ResponseEntity<?> getSongById(@PathVariable String songId){
        try{
            Song existingSong = songService.getSongById(songId);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(existingSong);
        }
        catch(Exception exception){
            return ResponseEntity.internalServerError()
                    .body("Song from this id doesn't exist !!");
        }
    }

    @DeleteMapping(AppConstant.REMOVE_SONG)
    public ResponseEntity<?> removeSong(@PathVariable String songId){
        try{
            Boolean isRemoved = songService.removeSong(songId);
            if(isRemoved){
                return ResponseEntity.status(HttpStatus.OK)
                        .body("Deleted Successfully !!");
            }
            else{
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Something went wrong !!");
            }
        }
        catch (Exception exception){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Song from this id doesn't exists !!");
        }
    }
}
