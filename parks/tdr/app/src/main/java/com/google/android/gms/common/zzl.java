package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class zzl extends zzj {
    private static final WeakReference h = new WeakReference(null);
    private WeakReference g;

    zzl(byte[] bArr) {
        super(bArr);
        this.g = h;
    }

    @Override // com.google.android.gms.common.zzj
    final byte[] r4() {
        byte[] bArrS4;
        synchronized (this) {
            try {
                bArrS4 = (byte[]) this.g.get();
                if (bArrS4 == null) {
                    bArrS4 = s4();
                    this.g = new WeakReference(bArrS4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrS4;
    }

    protected abstract byte[] s4();
}
