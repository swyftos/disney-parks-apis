package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class la2 extends ec2 implements fv3 {
    public final /* synthetic */ uu2 b;
    public final /* synthetic */ com.snap.camerakit.c.a.a c;
    public final /* synthetic */ Consumer d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la2(uu2 uu2Var, com.snap.camerakit.c.a.a aVar, Consumer consumer) {
        super(2);
        this.b = uu2Var;
        this.c = aVar;
        this.d = consumer;
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        nu0 nu0Var;
        com.snap.camerakit.c.a.c cVar = (com.snap.camerakit.c.a.c) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        vc0.j(cVar, "result");
        if (zBooleanValue && !vc0.f(this.b.f.put(this.c, cVar), cVar)) {
            long jA = this.b.d.a(TimeUnit.MILLISECONDS);
            this.b.b.a(new ur4("legal_prompt_interaction", jA, 1L).a("accepted", String.valueOf(cVar instanceof com.snap.camerakit.c.a.c.a)));
            cs1 cs1Var = this.b.a;
            String strA = this.c.a();
            if (cVar.equals(com.snap.camerakit.c.a.c.c.a)) {
                nu0Var = nu0.MISSING;
            } else if (cVar.equals(com.snap.camerakit.c.a.c.a.a)) {
                nu0Var = nu0.ACCEPTED;
            } else {
                if (!cVar.equals(com.snap.camerakit.c.a.c.b.a)) {
                    throw new vh3();
                }
                nu0Var = nu0.DISMISSED;
            }
            cs1Var.a(new g41(strA, nu0Var, jA));
        }
        this.d.accept(cVar);
        return u92.a;
    }
}
