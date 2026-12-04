package com.braze.managers;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class z extends kotlin.coroutines.jvm.internal.l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f14760a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(g0 g0Var, Ca.e eVar) {
        super(1, eVar);
        this.f14760a = g0Var;
    }

    public static final String a() {
        return "Ending subscription after delay";
    }

    public final Ca.e create(Ca.e eVar) {
        return new z(this.f14760a, eVar);
    }

    public final Object invoke(Object obj) {
        return new z(this.f14760a, (Ca.e) obj).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        za.s.b(obj);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this.f14760a, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.Y3
            public final Object invoke() {
                return com.braze.managers.z.a();
            }
        }, 7, (Object) null);
        this.f14760a.a();
        return G.a;
    }
}
