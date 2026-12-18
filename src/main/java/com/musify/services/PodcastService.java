package com.musify.services;

import com.musify.dto.PodcastListResponse;
import com.musify.dto.PodcastRequest;
import com.musify.model.Podcast;

import java.io.IOException;

public interface PodcastService {

    Podcast addPodcast(PodcastRequest request) throws IOException;
    PodcastListResponse getAllPodcast();
    Podcast getPodcastById(String podcastId);
    Podcast updatePodcast(String podcastId, PodcastRequest request) throws IOException;
    Boolean removePodcast(String podcastId);
}
