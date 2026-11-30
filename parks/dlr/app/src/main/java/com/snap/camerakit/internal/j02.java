package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j02 implements pq2 {
    public final /* synthetic */ uu2 a;
    public final /* synthetic */ com.snap.camerakit.c.a.a b;
    public final /* synthetic */ com.snap.camerakit.c.a.b c;
    public final /* synthetic */ la2 d;

    public j02(uu2 uu2Var, com.snap.camerakit.c.a.a aVar, com.snap.camerakit.c.a.b bVar, la2 la2Var) {
        this.a = uu2Var;
        this.b = aVar;
        this.c = bVar;
        this.d = la2Var;
    }

    public static final void b(uu2 uu2Var, com.snap.camerakit.c.a.a aVar, com.snap.camerakit.c.a.b bVar, boolean z, fv3 fv3Var, gu guVar) {
        int i;
        vc0.j(uu2Var, "this$0");
        vc0.j(aVar, "$prompt");
        vc0.j(bVar, "$requestUpdate");
        vc0.j(fv3Var, "$callback");
        vc0.j(guVar, "emitter");
        jq1 jq1Var = uu2Var.e;
        String strA = aVar.a();
        String strB = aVar.b();
        vc0.j(strA, "promptId");
        vc0.j(strB, "promptMessage");
        int i2 = gg1.a[bVar.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new vh3();
                }
                i = 2;
            }
            d04.b((m9) guVar, ki1.b(k32.a(jq1Var.b, strA, strB, i, z, new g61(fv3Var))));
        }
        i3 = 0;
        i = i3;
        d04.b((m9) guVar, ki1.b(k32.a(jq1Var.b, strA, strB, i, z, new g61(fv3Var))));
    }

    @Override // com.snap.camerakit.internal.pq2
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return a(((Boolean) obj).booleanValue());
    }

    public final kz4 a(final boolean z) {
        final uu2 uu2Var = this.a;
        final com.snap.camerakit.c.a.a aVar = this.b;
        final com.snap.camerakit.c.a.b bVar = this.c;
        final la2 la2Var = this.d;
        return ep4.a(new h34() { // from class: com.snap.camerakit.internal.i02
            @Override // com.snap.camerakit.internal.h34
            public final void a(gu guVar) {
                j02.b(uu2Var, aVar, bVar, z, la2Var, guVar);
            }
        });
    }
}
