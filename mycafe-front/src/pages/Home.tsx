import CafeCard from "@/components/CafeCard"
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
// import { sampleCafes } from "@/data/sampleData"
import type { Cafe } from "@/types/cafe"
import { Search } from "lucide-react"
import { useState } from "react"
import { fetchCafes } from "@/api/cafe-api"

function Home(){
    const [address, setAddress] = useState('')
    const [cafes, setCafes] = useState<Cafe[]>([])

    const handleSearch = async () => {
      const result = await fetchCafes(address)
      setCafes(result)
    }

    function handleAddressClick(){
        const postcode = new kakao.Postcode({
            oncomplete: (data) => {
                setAddress(data.address)
            }
        })
        postcode.open()
    }

    return (
        <div className="mx-auto max-w-3xl space-y-6 p-6">
        <h1 className="text-2xl font-bold">Cafe Recommendation</h1>
        <p>주소를 입력하시면 가까운 카페를 최대 5곳 추천드립니다.</p>
  
        <div className="flex gap-2">
          <Input
            value={address}
            onClick={handleAddressClick}
            placeholder="클릭해서 주소를 검색하세요."
            readOnly />
          <Button onClick={handleSearch} disabled={address === ''}>
            <Search />
            검색
          </Button>
        </div>
  
        <div className="space-y-4">
          {cafes.map((cafe) => (
            <CafeCard key={cafe.directionURL + cafe.placeName}
            cafe={cafe} />
          ))}
        </div>
  
        <div className="grid grid-cols-2 gap-4">
          <img src="/images/map.png" alt="map" />
          <img src="/images/road.png" alt="road" />
        </div>
      </div>        
    )
}
export default Home