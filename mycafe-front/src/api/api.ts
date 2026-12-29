import axios from 'axios'

export const api = axios.create({
    baseURL: '/api',
    timeout: 5000, // 5초 안에 응답이 안 오면 요청을 끊고 타임아웃 에러(ECONNABORTED)
})