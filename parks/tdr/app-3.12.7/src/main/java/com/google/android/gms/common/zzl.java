package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class zzl extends zzj {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final WeakReference f26849h = new WeakReference(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WeakReference f26850g;

    zzl(byte[] bArr) {
        super(bArr);
        this.f26850g = f26849h;
    }

    @Override // com.google.android.gms.common.zzj
    final byte[] r4() {
        byte[] bArrS4;
        synchronized (this) {
            try {
                bArrS4 = (byte[]) this.f26850g.get();
                if (bArrS4 == null) {
                    bArrS4 = s4();
                    this.f26850g = new WeakReference(bArrS4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrS4;
    }

    protected abstract byte[] s4();
}
