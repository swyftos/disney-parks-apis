package com.braze.managers;

import Xa.U;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f14695b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Ca.e eVar) {
        super(2, eVar);
        this.f14695b = rVar;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new q(this.f14695b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new q(this.f14695b, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i5 = this.f14694a;
        if (i5 == 0) {
            za.s.b(obj);
            this.f14694a = 1;
            if (U.a(1000L, this) == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            za.s.b(obj);
        }
        r rVar = this.f14695b;
        rVar.getClass();
        rVar.a(new com.braze.models.outgoing.j());
        return G.a;
    }
}
