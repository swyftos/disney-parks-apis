package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.venuenext.vnlocationservice.Analytics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rw4 extends ec2 implements hx {
    public final /* synthetic */ com.snap.camerakit.a.a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw4(com.snap.camerakit.a.a aVar) {
        super(1);
        this.b = aVar;
    }

    public static final void d(com.snap.camerakit.a.a aVar, hm1 hm1Var, com.snap.camerakit.a.a.a aVar2) {
        vc0.j(aVar, "$input");
        byte[] buffer = aVar2.getBuffer();
        int iA = aVar2.a();
        int iE = aVar.e();
        int iD = aVar.d();
        int iF = aVar.f();
        vc0.j(buffer, Analytics.DataStore.COLUMN);
        zx4 zx4Var = (zx4) m62.a.acquire();
        if (zx4Var == null) {
            zx4Var = new zx4();
        }
        zx4Var.a = buffer;
        zx4Var.b = iA;
        zx4Var.c = iD;
        zx4Var.d = iE;
        zx4Var.e = iF;
        try {
            vc0.d(hm1Var);
            hm1Var.a().a(zx4Var);
        } finally {
            m62.a.a(zx4Var);
            aVar2.c();
        }
    }

    public static final void f(final com.snap.camerakit.a.a aVar, final hm1 hm1Var, gu guVar) {
        vc0.j(aVar, "$input");
        vc0.j(guVar, "emitter");
        d04.b((m9) guVar, ki1.b(aVar.a(new Consumer() { // from class: com.snap.camerakit.internal.qw4
            public final void accept(Object obj) {
                rw4.d(aVar, hm1Var, (com.snap.camerakit.a.a.a) obj);
            }
        })));
    }

    @Override // com.snap.camerakit.internal.hx
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final ep4 a(final hm1 hm1Var) {
        final com.snap.camerakit.a.a aVar = this.b;
        return ep4.a(new h34() { // from class: com.snap.camerakit.internal.pw4
            @Override // com.snap.camerakit.internal.h34
            public final void a(gu guVar) {
                rw4.f(aVar, hm1Var, guVar);
            }
        });
    }
}
