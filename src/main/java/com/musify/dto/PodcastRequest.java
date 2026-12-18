package com.musify.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PodcastRequest {

    private String podcastName;
    private String podcastDescription;
    private String creator;
    private String category;
    private String episodes;
    private MultipartFile imageFile;
    private MultipartFile audioFile;
}
