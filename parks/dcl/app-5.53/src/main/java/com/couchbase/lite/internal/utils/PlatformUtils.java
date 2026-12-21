package com.couchbase.lite.internal.utils;

import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class PlatformUtils {
    private static final Delegate DELEGATE = new PlatformUtilsDelegate();

    @FunctionalInterface
    public interface Base64Decoder {
        byte[] decodeString(String str);
    }

    @FunctionalInterface
    public interface Base64Encoder {
        String encodeToString(byte[] bArr);
    }

    interface Delegate {
        InputStream getAsset(String str);

        Base64Decoder getDecoder();

        Base64Encoder getEncoder();
    }

    private PlatformUtils() {
    }

    public static InputStream getAsset(String str) {
        return DELEGATE.getAsset(str);
    }

    public static Base64Encoder getEncoder() {
        return DELEGATE.getEncoder();
    }

    public static Base64Decoder getDecoder() {
        return DELEGATE.getDecoder();
    }
}
