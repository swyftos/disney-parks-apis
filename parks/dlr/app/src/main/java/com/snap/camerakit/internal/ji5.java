package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ji5 implements d03 {
    public final /* synthetic */ qr4 a;

    public ji5(qr4 qr4Var) {
        this.a = qr4Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        ek0.b.c.a.c(this.a.b(), yc0.a, (Consumer) null, 2, (Object) null);
        final qr4 qr4Var = this.a;
        return gc0.i(new jz4() { // from class: com.snap.camerakit.internal.ii5
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                ji5.b(qr4Var);
            }
        });
    }

    public static final void b(qr4 qr4Var) {
        vc0.j(qr4Var, "$lensAdjustmentsComponent");
        ek0.b.c.a.g(qr4Var.b(), yc0.a, (Consumer) null, 2, (Object) null);
    }
}
