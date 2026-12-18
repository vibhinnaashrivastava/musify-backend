package com.musify.services;

import com.musify.dto.SongListResponse;
import com.musify.dto.SongRequest;
import com.musify.model.Song;

import java.io.IOException;

public interface SongService {

    Song addSong(SongRequest songRequest) throws IOException;
    Song updateSong(String songId, SongRequest songRequest) throws IOException;
    SongListResponse getAllSong();
    Song getSongById(String songId);
    Boolean removeSong(String songId);
}
