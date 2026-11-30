package com.snap.camerakit.internal;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fr2 extends ByteArrayOutputStream {
    public final /* synthetic */ d13 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr2(d13 d13Var, int i) {
        super(i);
        this.a = d13Var;
    }

    @Override // java.io.ByteArrayOutputStream
    public final String toString() {
        int i = ((ByteArrayOutputStream) this).count;
        if (i > 0) {
            int i2 = i - 1;
            if (((ByteArrayOutputStream) this).buf[i2] == 13) {
                i = i2;
            }
        }
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, i, this.a.b.name());
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
