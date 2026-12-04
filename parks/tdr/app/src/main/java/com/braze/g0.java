package com.braze;

import Ca.e;
import com.braze.storage.n3;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f14494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14495b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(BrazeUser brazeUser, String str, e eVar) {
        super(2, eVar);
        this.f14494a = brazeUser;
        this.f14495b = str;
    }

    public final e create(Object obj, e eVar) {
        return new g0(this.f14494a, this.f14495b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new g0(this.f14494a, this.f14495b, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        n3 n3Var = this.f14494a.userCache;
        String str = this.f14495b;
        synchronized (n3Var) {
            n3Var.c("home_city", str);
        }
        return G.a;
    }
}
