import type { Cafe } from "@/types/cafe"
import { api } from "./api"

// 목록 전체 가져오기
// GET - /api/cafes
export const fetchCafes = async (address: string) => {
    const response = await api.get<Cafe[]>('/cafes', {
        params: { address: address },
    })
    return response.data
}