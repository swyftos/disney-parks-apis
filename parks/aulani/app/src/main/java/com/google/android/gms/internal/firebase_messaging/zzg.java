package com.google.android.gms.internal.firebase_messaging;

import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzg extends OutputStream {
    zzg() {
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        zze.zza(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        zze.zza(bArr);
    }

    public final String toString() {
        return "ByteStreams.nullOutputStream()";
    }
}
