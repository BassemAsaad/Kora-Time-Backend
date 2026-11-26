package com.app.koratime.stadium.dto;

import com.app.koratime.stadium.model.StadiumImage;
import lombok.Builder;

import java.util.UUID;

@Builder
public record ImageResponse(
        UUID imageId,
        String imageUrl
) {

    public static ImageResponse fromStadiumImage(StadiumImage stadiumImage) {
        return ImageResponse.builder()
                .imageId(stadiumImage.getId())
                .imageUrl(stadiumImage.getImageUrl())
                .build();
    }
}
