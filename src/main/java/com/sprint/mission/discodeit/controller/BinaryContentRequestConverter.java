package com.sprint.mission.discodeit.controller;

import com.sprint.mission.discodeit.dto.request.BinaryContentCreateRequest;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

public final class BinaryContentRequestConverter {

    private BinaryContentRequestConverter() {
    }

    public static Optional<BinaryContentCreateRequest> toRequest(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return Optional.empty();
        }

        try {
            BinaryContentCreateRequest request = new BinaryContentCreateRequest(file.getOriginalFilename(), file.getContentType(), file.getBytes());

            return Optional.of(request);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
