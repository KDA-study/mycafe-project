import { Camera, MapPin, Navigation, Phone } from 'lucide-react'
import { Button } from '@/components/ui/button'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import type { Cafe } from '@/types/cafe'

type CafeCardProps = {
  cafe: Cafe
}

function CafeCard({ cafe }: CafeCardProps) {
  return (
    <Card>
      <CardHeader>
        <CardTitle className="flex justify-between">
          <span>{cafe.placeName}</span>
          <span className="text-blue-600">{cafe.distance}</span>
        </CardTitle>
      </CardHeader>

      <CardContent className="space-y-2">
        <p className="flex items-center gap-2">
          <MapPin size={16} />
          {cafe.addressName}
        </p>
        <p className="flex items-center gap-2">
          <Phone size={16} />
          {cafe.phone || '전화번호 없음'}
        </p>

        <div className="flex gap-2 pt-2">
          <Button onClick={() => window.open(cafe.directionURL)}>
            <Navigation />
            길안내
          </Button>
          <Button
            variant="outline"
            onClick={() => window.open(cafe.roadViewURL)}
          >
            <Camera />
            로드뷰
          </Button>
        </div>
      </CardContent>
    </Card>
  )
}

export default CafeCard
