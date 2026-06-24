package com.musicplayer.service;

import com.musicplayer.entity.Artist;
import com.musicplayer.entity.Music;

import java.util.List;

public interface MusicService {
    List<Music> listAll();
    List<Artist> listArtists();
    Music getById(Integer id);
}
