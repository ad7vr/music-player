<template>
  <div class="music-list">
    <!-- 搜索栏 -->
    <div class="toolbar">
      <el-input
        v-model="searchText"
        placeholder="搜索歌曲或歌手..."
        prefix-icon="Search"
        clearable
        style="width: 320px"
      />
      <el-tag type="info" size="large">共 {{ filteredList.length }} 首</el-tag>
    </div>

    <!-- 歌曲表格 -->
    <el-table
      :data="filteredList"
      stripe
      style="width: 100%"
      @row-click="playMusic"
      :row-style="{ cursor: 'pointer' }"
      v-loading="loading"
    >
      <el-table-column type="index" label="#" width="60" />
      <el-table-column prop="name" label="歌曲" min-width="240">
        <template #default="{ row }">
          <div class="song-cell">
            <span class="song-name">{{ row.name }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="artistName" label="歌手" width="220" />
      <el-table-column label="操作" width="120">
        <template #default="{ row }">
          <el-button type="primary" size="small" circle @click.stop="playMusic(row)">
            <el-icon><VideoPlay /></el-icon>
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 底部播放器 -->
    <div v-if="currentSong" class="player-bar">
      <div class="player-info">
        <div class="player-cover">🎵</div>
        <div class="player-text">
          <div class="player-title">{{ currentSong.name }}</div>
          <div class="player-artist">{{ currentSong.artistName || '未知歌手' }}</div>
        </div>
      </div>
      <div class="player-controls">
        <audio
          ref="audioRef"
          :src="audioSrc"
          controls
          autoplay
          class="audio-player"
        ></audio>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { VideoPlay } from '@element-plus/icons-vue'
import { getMusicList } from '../api/music.js'

const musicList = ref([])
const searchText = ref('')
const currentSong = ref(null)
const audioRef = ref(null)
const loading = ref(false)

const audioSrc = computed(() => {
  if (!currentSong.value) return ''
  // 直接使用文件路径，encode 处理特殊字符
  return '/api/stream?path=' + encodeURIComponent(currentSong.value.filePath)
})

const filteredList = computed(() => {
  if (!searchText.value) return musicList.value
  const keyword = searchText.value.toLowerCase()
  return musicList.value.filter(
    m => m.name.toLowerCase().includes(keyword) ||
         (m.artistName && m.artistName.toLowerCase().includes(keyword))
  )
})

function playMusic(row) {
  currentSong.value = row
}

async function fetchMusic() {
  loading.value = true
  try {
    const res = await getMusicList()
    musicList.value = res.data
  } catch (e) {
    console.error('Failed to load music:', e)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchMusic()
})
</script>

<style scoped>
.music-list {
  max-width: 900px;
  margin: 0 auto;
}

.toolbar {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 20px;
}

.song-cell {
  display: flex;
  align-items: center;
}

.song-name {
  font-weight: 500;
  color: #303133;
}

.player-bar {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  background: #fff;
  box-shadow: 0 -2px 12px rgba(0,0,0,0.1);
  padding: 12px 24px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  z-index: 100;
}

.player-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.player-cover {
  font-size: 36px;
}

.player-title {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.player-artist {
  font-size: 13px;
  color: #909399;
  margin-top: 2px;
}

.audio-player {
  width: 400px;
  height: 40px;
}
</style>
