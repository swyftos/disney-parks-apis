package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzk extends zzj {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f26848g;

    zzk(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f26848g = bArr;
    }

    @Override // com.google.android.gms.common.zzj
    final byte[] r4() {
        return this.f26848g;
    }
}
