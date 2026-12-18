package com.musify.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "album")
public class Album {

    @Id
    @Column(name = "album_id", nullable = false, unique = true)
    private String albumId;
    @Column(name = "album_name", nullable = false)
    private String albumName;
    @Column(name = "album_description")
    private String albumDescription;
    @Column(name = "bg_colour")
    private String bgColour;
    @Column(name = "image_url")
    private String imageUrl;
}
