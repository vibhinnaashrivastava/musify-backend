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
public class SongRequest {

    private String songName;
    private String songAlbum;
    private String songDescription;
    private MultipartFile imageFile;
    private MultipartFile audioFile;
    private String duration;
}
