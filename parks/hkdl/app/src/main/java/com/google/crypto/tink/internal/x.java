package com.google.crypto.tink.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class x {
    public static final dc0.a a = dc0.a.a(new byte[0]);

    public static final dc0.a a(int i) {
        return dc0.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    public static final dc0.a b(int i) {
        return dc0.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
