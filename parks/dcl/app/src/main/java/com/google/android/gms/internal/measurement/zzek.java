package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzek implements zzem {
    private zzek() {
    }

    @Override // com.google.android.gms.internal.measurement.zzem
    public final byte[] zza(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    /* synthetic */ zzek(zzef zzefVar) {
        this();
    }
}
