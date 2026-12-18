package com.musify.dto;

import com.musify.model.Podcast;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PodcastListResponse {

    private Boolean success;
    private List<Podcast> podcasts;
}
