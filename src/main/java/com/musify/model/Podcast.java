package com.musify.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "podcast")
public class Podcast {

    @Id
    @Column(name = "podcast_id")
    private String podcastId;

    @Column(name = "podcast_name", nullable = false)
    private String podcastName;

    @Column(name = "podcast_description")
    private String podcastDescription;

    @Column(name = "creator")
    private String creator;

    @Column(name = "category")
    private String category;

    @Column(name = "episodes")
    private String episodes;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "audio_url")
    private String audioUrl;
}
