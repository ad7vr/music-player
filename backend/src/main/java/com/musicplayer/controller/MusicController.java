package com.musicplayer.controller;

import com.musicplayer.entity.Artist;
import com.musicplayer.entity.Music;
import com.musicplayer.service.MusicService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MusicController {

    private final MusicService musicService;

    public MusicController(MusicService musicService) {
        this.musicService = musicService;
    }

    @GetMapping("/music")
    public List<Music> listAll() {
        return musicService.listAll();
    }

    @GetMapping("/music/{id}")
    public Music getById(@PathVariable Integer id) {
        return musicService.getById(id);
    }

    @GetMapping("/artists")
    public List<Artist> listArtists() {
        return musicService.listArtists();
    }
}
