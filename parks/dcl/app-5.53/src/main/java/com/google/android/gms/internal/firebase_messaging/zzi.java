package com.google.android.gms.internal.firebase_messaging;

import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzi extends OutputStream {
    zzi() {
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        zzg.zza(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        zzg.zza(bArr);
    }

    public final String toString() {
        return "ByteStreams.nullOutputStream()";
    }
}
