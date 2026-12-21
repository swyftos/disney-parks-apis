package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f26601a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.gms.common.e f26602b;

    public F(com.google.android.gms.common.e eVar) {
        C2608m.l(eVar);
        this.f26602b = eVar;
    }

    public final int a(Context context, int i10) {
        return this.f26601a.get(i10, -1);
    }

    @ResultIgnorabilityUnspecified
    public final int b(Context context, com.google.android.gms.common.api.a.f fVar) {
        C2608m.l(context);
        C2608m.l(fVar);
        int iH = 0;
        if (!fVar.g()) {
            return 0;
        }
        int iN = fVar.n();
        int iA = a(context, iN);
        if (iA != -1) {
            return iA;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f26601a.size()) {
                iH = -1;
                break;
            }
            int iKeyAt = this.f26601a.keyAt(i10);
            if (iKeyAt > iN && this.f26601a.get(iKeyAt) == 0) {
                break;
            }
            i10++;
        }
        if (iH == -1) {
            iH = this.f26602b.h(context, iN);
        }
        this.f26601a.put(iN, iH);
        return iH;
    }

    public final void c() {
        this.f26601a.clear();
    }
}
