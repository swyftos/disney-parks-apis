package com.assaabloy.mobilekeys.api.ble.b.a.d.a;

import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.RssiConfiguration;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c {
    public static final c f = new c(-1, -40, -65, -50, -75, false, false, false, Collections.EMPTY_SET);
    final boolean a;
    final boolean b;
    final boolean e;
    RssiConfiguration g;
    Set<OpeningType> h;
    final int i;
    final boolean d = false;
    final String c = null;

    private c(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, Set<OpeningType> set) {
        this.i = i;
        this.e = z;
        this.a = z2;
        this.b = z3;
        this.h = set;
        this.g = new RssiConfiguration(i2, i3, i4, i5);
    }

    static c b(ByteBuffer byteBuffer) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(OpeningType.class);
        byte b = byteBuffer.get();
        boolean z = (b & 64) != 0;
        boolean z2 = (b & (-128)) == 0;
        boolean z3 = (b & 32) != 0;
        for (OpeningType openingType : OpeningType.values()) {
            if ((openingType.supportedBitMask() & b) != 0) {
                enumSetNoneOf.add(openingType);
            }
        }
        return new c(1, byteBuffer.get(), byteBuffer.hasRemaining() ? byteBuffer.get() : (byte) 0, byteBuffer.hasRemaining() ? byteBuffer.get() : (byte) 0, byteBuffer.hasRemaining() ? byteBuffer.get() : (byte) -75, z2, z, z3, enumSetNoneOf);
    }
}
