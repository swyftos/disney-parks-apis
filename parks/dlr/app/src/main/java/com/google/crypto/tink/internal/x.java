package com.google.crypto.tink.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class x {
    public static final cb0.a a = cb0.a.a(new byte[0]);

    public static final cb0.a a(int i) {
        return cb0.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    public static final cb0.a b(int i) {
        return cb0.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
