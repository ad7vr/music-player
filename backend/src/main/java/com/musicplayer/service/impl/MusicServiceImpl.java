package com.musicplayer.service.impl;

import com.musicplayer.entity.Artist;
import com.musicplayer.entity.Music;
import com.musicplayer.mapper.ArtistMapper;
import com.musicplayer.mapper.MusicMapper;
import com.musicplayer.service.MusicService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MusicServiceImpl implements MusicService {

    private final MusicMapper musicMapper;
    private final ArtistMapper artistMapper;

    public MusicServiceImpl(MusicMapper musicMapper, ArtistMapper artistMapper) {
        this.musicMapper = musicMapper;
        this.artistMapper = artistMapper;
    }

    @Override
    public List<Music> listAll() {
        return musicMapper.selectAllWithArtist();
    }

    @Override
    public List<Artist> listArtists() {
        return artistMapper.selectList(null);
    }

    @Override
    public Music getById(Integer id) {
        return musicMapper.selectById(id);
    }
}
