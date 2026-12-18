package com.musify.controller;

import com.musify.dto.AlbumListResponse;
import com.musify.dto.AlbumRequest;
import com.musify.model.Album;
import com.musify.services.AlbumService;
import com.musify.util.AppConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppConstant.API_ALBUM)
public class AlbumController {

    private final AlbumService albumService;

    @PostMapping(AppConstant.CREATE_ALBUM)
    private ResponseEntity<?> createAlbum(@RequestPart String request, @RequestPart MultipartFile imageFile){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            AlbumRequest albumRequest = objectMapper.readValue(request, AlbumRequest.class);
            albumRequest.setImageFile(imageFile);
            albumService.addAlbum(albumRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(albumRequest);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error creating album :- " + e.getMessage());
        }
    }

    @PutMapping(AppConstant.UPDATE_ALBUM)
    private ResponseEntity<?> updateAlbum(@PathVariable String albumId,
                                          @RequestPart String request,
                                          @RequestPart(value = "imageFile", required = false) MultipartFile imageFile){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            AlbumRequest albumRequest = objectMapper.readValue(request, AlbumRequest.class);
            albumRequest.setImageFile(imageFile);
            return ResponseEntity.status(HttpStatus.OK).body(albumService.updateAlbum(albumId, albumRequest));
        } catch (Exception exception){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Can't update album, Try Again !! " + exception.getMessage());
        }
    }

    @GetMapping(AppConstant.ALL_ALBUMS)
    private ResponseEntity<?> getAllAlbum(){
        try{
            AlbumListResponse listResponse = albumService.getAllAlbum();
            return ResponseEntity.status(HttpStatus.OK).body(listResponse);
        }
        catch (Exception exception){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Please try again !!");
        }
    }

    @GetMapping(AppConstant.ALBUM_BY_ID)
    private ResponseEntity<?> getAlbumById(@PathVariable String albumId){
        try{
            Album exsitingAlbum = albumService.getAlbumById(albumId);
            return ResponseEntity.status(HttpStatus.OK).body(exsitingAlbum);
        }
        catch(Exception exception){
            return ResponseEntity.internalServerError().body("Album from this id not exists !!");
        }
    }

    @DeleteMapping(AppConstant.REMOVE_ALBUM)
    private ResponseEntity<?> removeAlbum(@PathVariable String albumId){
        try{
            Boolean isRemove = albumService.removeAlbum(albumId);
            if(isRemove) {
                return ResponseEntity.status(HttpStatus.OK).body("Delete successfully :- " + isRemove);
            }
            else{
                return ResponseEntity.badRequest().build();
            }
        }
        catch(Exception exception){
            return ResponseEntity.internalServerError().body("Album from this id is not exist !!" + exception.getMessage());
        }
    }
}
