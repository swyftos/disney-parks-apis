package com.braze.managers;

import Xa.U;
import com.braze.Braze;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f14729b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Ca.e eVar) {
        super(2, eVar);
        this.f14729b = wVar;
    }

    public static final String a() {
        return "Requesting data flush on internal session close flush timer.";
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new v(this.f14729b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new v(this.f14729b, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objF = Da.b.f();
        int i5 = this.f14728a;
        if (i5 == 0) {
            za.s.b(obj);
            long j5 = w.f14734o;
            this.f14728a = 1;
            if (U.a(j5, this) == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            za.s.b(obj);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, w.f14733n, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.l3
            public final Object invoke() {
                return com.braze.managers.v.a();
            }
        }, 14, (Object) null);
        Braze.INSTANCE.getInstance(this.f14729b.f14736a).requestImmediateDataFlush();
        return G.a;
    }
}
