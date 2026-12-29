type PostcodeData = {
    address: string
}

type PostcodeOptions = {
    oncomplete: (data: PostcodeData) => void
}

// index.html의 Kakao 우편번호 서비스가 런타임에 전역으로 넣어 주는 값
declare const kakao: {
    Postcode: new (options: PostcodeOptions) => { open: () => void }
}