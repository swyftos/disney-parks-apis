package com.braze;

import Ca.e;
import Xa.J;
import com.braze.storage.n3;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f14520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f14521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14522c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(BrazeUser brazeUser, String str, e eVar) {
        super(2, eVar);
        this.f14521b = brazeUser;
        this.f14522c = str;
    }

    public static final String a(String str) {
        return "Successfully set LINE ID: " + str + ".";
    }

    public final e create(Object obj, e eVar) {
        j0 j0Var = new j0(this.f14521b, this.f14522c, eVar);
        j0Var.f14520a = obj;
        return j0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        za.s.b(obj);
        J j5 = (J) this.f14520a;
        n3 n3Var = this.f14521b.userCache;
        String str = this.f14522c;
        synchronized (n3Var) {
            n3Var.c("native_line_id", str);
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.W;
        final String str2 = this.f14522c;
        BrazeLogger.brazelog$default(brazeLogger, (Object) j5, priority, (Throwable) null, false, new Ka.a() { // from class: C2.t3
            public final Object invoke() {
                return com.braze.j0.a(str2);
            }
        }, 6, (Object) null);
        return G.a;
    }
}
