package com.assaabloy.mobilekeys.api.internal.readback;

import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.internal.d.o;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e implements com.assaabloy.mobilekeys.api.internal.d.b {
    private final MobileKeysCallback b;
    private final com.assaabloy.mobilekeys.api.internal.l.e.a c;

    public e(com.assaabloy.mobilekeys.api.internal.l.e.a aVar, MobileKeysCallback mobileKeysCallback) {
        this.c = aVar;
        this.b = mobileKeysCallback;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.b
    public final com.assaabloy.mobilekeys.api.internal.d.e d() {
        new c(this.c).a();
        return new o(this.b);
    }
}
