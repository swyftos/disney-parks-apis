package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDContext;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class e implements s0 {
    private final n1 a;
    private final boolean b;

    public e(n1 n1Var, boolean z) {
        this.a = n1Var;
        this.b = z;
    }

    private LDContext b(LDContext lDContext) {
        return LDContext.c(lDContext).d(this.a.h(lDContext.o())).b();
    }

    @Override // com.launchdarkly.sdk.android.s0
    public LDContext a(LDContext lDContext) {
        if (!this.b) {
            return lDContext;
        }
        if (lDContext.v()) {
            for (int i = 0; i < lDContext.m(); i++) {
                if (lDContext.k(i).u()) {
                    com.launchdarkly.sdk.e eVarX = LDContext.x();
                    for (int i2 = 0; i2 < lDContext.m(); i2++) {
                        LDContext lDContextK = lDContext.k(i2);
                        if (lDContextK.u()) {
                            lDContextK = b(lDContextK);
                        }
                        eVarX.a(lDContextK);
                    }
                    return eVarX.b();
                }
            }
        } else if (lDContext.u()) {
            return b(lDContext);
        }
        return lDContext;
    }
}
