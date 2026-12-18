package com.musify.services;

import com.musify.dto.AlbumListResponse;
import com.musify.dto.AlbumRequest;
import com.musify.model.Album;

import java.io.IOException;
import java.util.List;

public interface AlbumService {

    Album addAlbum(AlbumRequest request) throws IOException;
    Album updateAlbum(String albumId, AlbumRequest request) throws IOException;
    AlbumListResponse getAllAlbum();
    Album getAlbumById(String albumId);
    Boolean removeAlbum(String albumId);
}
