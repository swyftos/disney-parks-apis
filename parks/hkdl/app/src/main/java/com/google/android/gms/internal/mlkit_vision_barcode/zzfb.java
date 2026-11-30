package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.OutputStream;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzfb extends OutputStream {
    private long zza = 0;

    zzfb() {
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.zza++;
    }

    final long zza() {
        return this.zza;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.zza += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int length;
        int i3;
        if (i >= 0 && i <= (length = bArr.length) && i2 >= 0 && (i3 = i + i2) <= length && i3 >= 0) {
            this.zza += (long) i2;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
