package com.couchbase.lite.internal.utils;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class PlatformUtilsDelegate implements PlatformUtils.Delegate {
    @Override // com.couchbase.lite.internal.utils.PlatformUtils.Delegate
    public InputStream getAsset(String str) {
        if (str == null) {
            return null;
        }
        try {
            return CouchbaseLiteInternal.getContext().getAssets().open(str);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.couchbase.lite.internal.utils.PlatformUtils.Delegate
    public PlatformUtils.Base64Encoder getEncoder() {
        return new PlatformUtils.Base64Encoder() { // from class: com.couchbase.lite.internal.utils.PlatformUtilsDelegate.1
            private final Base64.Encoder encoder = Base64.getEncoder();

            @Override // com.couchbase.lite.internal.utils.PlatformUtils.Base64Encoder
            public String encodeToString(byte[] bArr) {
                if (bArr == null) {
                    return null;
                }
                return this.encoder.encodeToString(bArr);
            }
        };
    }

    @Override // com.couchbase.lite.internal.utils.PlatformUtils.Delegate
    public PlatformUtils.Base64Decoder getDecoder() {
        return new PlatformUtils.Base64Decoder() { // from class: com.couchbase.lite.internal.utils.PlatformUtilsDelegate.2
            private final Base64.Decoder decoder = Base64.getDecoder();

            @Override // com.couchbase.lite.internal.utils.PlatformUtils.Base64Decoder
            public byte[] decodeString(String str) {
                if (str == null) {
                    return null;
                }
                try {
                    return this.decoder.decode(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            }
        };
    }
}
