<template>
  <div id="app">
    <el-container>
      <el-header class="header">
        <h1>🎵 音乐播放器</h1>
      </el-header>
      <el-main>
        <MusicList />
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import MusicList from './components/MusicList.vue'
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
body {
  font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Microsoft YaHei', sans-serif;
  background: #f5f7fa;
}
.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  display: flex;
  align-items: center;
  padding: 0 24px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.15);
}
.header h1 {
  font-size: 22px;
  font-weight: 600;
}
</style>
