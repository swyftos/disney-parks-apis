package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F {
    private final SparseIntArray a = new SparseIntArray();
    private com.google.android.gms.common.e b;

    public F(com.google.android.gms.common.e eVar) {
        C0819m.l(eVar);
        this.b = eVar;
    }

    public final int a(Context context, int i) {
        return this.a.get(i, -1);
    }

    @ResultIgnorabilityUnspecified
    public final int b(Context context, com.google.android.gms.common.api.a.f fVar) {
        C0819m.l(context);
        C0819m.l(fVar);
        int iH = 0;
        if (!fVar.g()) {
            return 0;
        }
        int iN = fVar.n();
        int iA = a(context, iN);
        if (iA != -1) {
            return iA;
        }
        int i = 0;
        while (true) {
            if (i >= this.a.size()) {
                iH = -1;
                break;
            }
            int iKeyAt = this.a.keyAt(i);
            if (iKeyAt > iN && this.a.get(iKeyAt) == 0) {
                break;
            }
            i++;
        }
        if (iH == -1) {
            iH = this.b.h(context, iN);
        }
        this.a.put(iN, iH);
        return iH;
    }

    public final void c() {
        this.a.clear();
    }
}
