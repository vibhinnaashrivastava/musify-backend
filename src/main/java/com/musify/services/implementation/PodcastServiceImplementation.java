package com.musify.services.implementation;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.musify.dto.PodcastListResponse;
import com.musify.dto.PodcastRequest;
import com.musify.model.Podcast;
import com.musify.repository.PodcastRepository;
import com.musify.services.PodcastService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PodcastServiceImplementation implements PodcastService {

    private final PodcastRepository podcastRepository;
    private final Cloudinary cloudinary;

    @Override
    public Podcast addPodcast(PodcastRequest request) throws IOException {
        Podcast podcast = Podcast.builder()
                .podcastId(UUID.randomUUID().toString())
                .podcastName(request.getPodcastName())
                .podcastDescription(request.getPodcastDescription())
                .creator(request.getCreator())
                .category(request.getCategory())
                .episodes(request.getEpisodes())
                .imageUrl(uploadImageIfPresent(request))
                .audioUrl(uploadAudioIfPresent(request))
                .build();
        return podcastRepository.save(podcast);
    }

    @Override
    public PodcastListResponse getAllPodcast() {
        List<Podcast> podcasts = podcastRepository.findAll();
        return new PodcastListResponse(true, podcasts);
    }

    @Override
    public Podcast getPodcastById(String podcastId) {
        return podcastRepository.findById(podcastId)
                .orElseThrow(() -> new RuntimeException("Podcast from this id not exists !!"));
    }

    @Override
    public Podcast updatePodcast(String podcastId, PodcastRequest request) throws IOException {
        Podcast existingPodcast = getPodcastById(podcastId);
        String newImageUrl = uploadImageIfPresent(request);
        String newAudioUrl = uploadAudioIfPresent(request);

        existingPodcast.setPodcastName(request.getPodcastName());
        existingPodcast.setPodcastDescription(request.getPodcastDescription());
        existingPodcast.setCreator(request.getCreator());
        existingPodcast.setCategory(request.getCategory());
        existingPodcast.setEpisodes(request.getEpisodes());
        if (newImageUrl != null) {
            existingPodcast.setImageUrl(newImageUrl);
        }
        if (newAudioUrl != null) {
            existingPodcast.setAudioUrl(newAudioUrl);
        }
        return podcastRepository.save(existingPodcast);
    }

    @Override
    public Boolean removePodcast(String podcastId) {
        Podcast podcast = getPodcastById(podcastId);
        podcastRepository.delete(podcast);
        return true;
    }

    private String uploadImageIfPresent(PodcastRequest request) throws IOException {
        if (request.getImageFile() == null || request.getImageFile().isEmpty()) {
            return null;
        }
        Map<String, Object> result = cloudinary.uploader()
                .upload(request.getImageFile().getBytes(), ObjectUtils.asMap("resource_type", "image"));
        return result.get("secure_url").toString();
    }

    private String uploadAudioIfPresent(PodcastRequest request) throws IOException {
        if (request.getAudioFile() == null || request.getAudioFile().isEmpty()) {
            return null;
        }
        Map<String, Object> result = cloudinary.uploader()
                .upload(request.getAudioFile().getBytes(), ObjectUtils.asMap("resource_type", "video"));
        return result.get("secure_url").toString();
    }
}
