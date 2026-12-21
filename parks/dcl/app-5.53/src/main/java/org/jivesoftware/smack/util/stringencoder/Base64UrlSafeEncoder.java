package org.jivesoftware.smack.util.stringencoder;

import org.jivesoftware.smack.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Base64UrlSafeEncoder {
    private static StringEncoder<String> base64UrlSafeEncoder;

    public static void setEncoder(StringEncoder<String> stringEncoder) {
        Objects.requireNonNull(stringEncoder, "encoder must no be null");
        base64UrlSafeEncoder = stringEncoder;
    }

    public static StringEncoder<String> getStringEncoder() {
        return base64UrlSafeEncoder;
    }

    public static final String encode(String str) {
        return base64UrlSafeEncoder.encode(str);
    }

    public static final String decode(String str) {
        return base64UrlSafeEncoder.decode(str);
    }
}
