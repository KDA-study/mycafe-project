// vite.config.ts
import path from 'node:path'
import tailwindcss from '@tailwindcss/vite'
import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

export default defineConfig({
  plugins: [react(), tailwindcss()],
  resolve: {
    alias: {
      '@': path.resolve(import.meta.dirname, './src'),
    },
  },
  // /api로 시작하는 요청을 백엔드(http://localhost:8080)로 넘겨줌 (프록시), 개발 전용
  server: {
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})
