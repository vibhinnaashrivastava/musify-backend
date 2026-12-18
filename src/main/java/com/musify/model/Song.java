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
@Table(name = "song")
public class Song {

    @Id
    @Column(name = "songId")
    private String songId;
    @Column(name = "songName")
    private String songName;
    @Column(name = "album")
    private String songAlbum;
    @Column(name = "description")
    private String description;
    @Column(name = "image")
    private String image;
    @Column(name = "file")
    private String audio;
    @Column(name = "duration")
    private String duration;
}
