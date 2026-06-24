package com.musicplayer.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.musicplayer.entity.Music;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MusicMapper extends BaseMapper<Music> {

    @Select("SELECT m.*, a.name AS artist_name FROM music m LEFT JOIN artists a ON m.artist_id = a.id ORDER BY a.name, m.name")
    List<Music> selectAllWithArtist();
}
