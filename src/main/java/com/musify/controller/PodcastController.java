package com.musify.controller;

import com.musify.dto.PodcastListResponse;
import com.musify.dto.PodcastRequest;
import com.musify.services.PodcastService;
import com.musify.util.AppConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping(AppConstant.API_PODCAST)
@RequiredArgsConstructor
public class PodcastController {

    private final PodcastService podcastService;

    @PostMapping(AppConstant.CREATE_PODCAST)
    public ResponseEntity<?> createPodcast(@RequestPart String request,
                                           @RequestPart(value = "imageFile", required = false) MultipartFile imageFile,
                                           @RequestPart(value = "audioFile", required = false) MultipartFile audioFile){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            PodcastRequest podcastRequest = objectMapper.readValue(request, PodcastRequest.class);
            podcastRequest.setImageFile(imageFile);
            podcastRequest.setAudioFile(audioFile);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(podcastService.addPodcast(podcastRequest));
        } catch (Exception exception){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Can't add podcast, Try Again !!" + exception.getMessage());
        }
    }

    @GetMapping(AppConstant.ALL_PODCASTS)
    public ResponseEntity<?> getAllPodcast(){
        try{
            PodcastListResponse response = podcastService.getAllPodcast();
            return ResponseEntity.ok(response);
        } catch (Exception exception){
            return ResponseEntity.internalServerError().body("Something went wrong !!");
        }
    }

    @GetMapping(AppConstant.PODCAST_BY_ID)
    public ResponseEntity<?> getPodcastById(@PathVariable String podcastId){
        try{
            return ResponseEntity.ok(podcastService.getPodcastById(podcastId));
        } catch (Exception exception){
            return ResponseEntity.internalServerError()
                    .body("Podcast from this id doesn't exist !!");
        }
    }

    @PutMapping(AppConstant.UPDATE_PODCAST)
    public ResponseEntity<?> updatePodcast(@PathVariable String podcastId,
                                           @RequestPart String request,
                                           @RequestPart(value = "imageFile", required = false) MultipartFile imageFile,
                                           @RequestPart(value = "audioFile", required = false) MultipartFile audioFile){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            PodcastRequest podcastRequest = objectMapper.readValue(request, PodcastRequest.class);
            podcastRequest.setImageFile(imageFile);
            podcastRequest.setAudioFile(audioFile);
            return ResponseEntity.ok(podcastService.updatePodcast(podcastId, podcastRequest));
        } catch (Exception exception){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Can't update podcast, Try Again !!" + exception.getMessage());
        }
    }

    @DeleteMapping(AppConstant.REMOVE_PODCAST)
    public ResponseEntity<?> removePodcast(@PathVariable String podcastId){
        try{
            Boolean isRemoved = podcastService.removePodcast(podcastId);
            if(isRemoved){
                return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully !!");
            }
            return ResponseEntity.internalServerError().body("Something went wrong !!");
        } catch (Exception exception){
            return ResponseEntity.internalServerError()
                    .body("Podcast from this id doesn't exists !!");
        }
    }
}
