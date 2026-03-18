package com.yuqiangdede.tts.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

public class WavUtilsTest {

    @Test
    void shouldEncodeWavHeaderAndPayload() {
        byte[] wav = WavUtils.toWav(new float[]{0.0f, 0.5f, -0.5f}, 16000);

        Assertions.assertTrue(wav.length >= 50);
        Assertions.assertEquals("RIFF", new String(wav, 0, 4, StandardCharsets.US_ASCII));
        Assertions.assertEquals("WAVE", new String(wav, 8, 4, StandardCharsets.US_ASCII));
        Assertions.assertEquals("fmt ", new String(wav, 12, 4, StandardCharsets.US_ASCII));
        Assertions.assertEquals("data", new String(wav, 36, 4, StandardCharsets.US_ASCII));
    }
}
