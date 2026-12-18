package com.musify.dto;

import com.musify.model.Song;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SongListResponse {

    private Boolean success;
    private List<Song> songs;
}
