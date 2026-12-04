package com.braze;

import Ca.e;
import com.braze.storage.n3;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f14503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14504b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(BrazeUser brazeUser, String str, e eVar) {
        super(2, eVar);
        this.f14503a = brazeUser;
        this.f14504b = str;
    }

    public final e create(Object obj, e eVar) {
        return new i0(this.f14503a, this.f14504b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new i0(this.f14503a, this.f14504b, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        n3 n3Var = this.f14503a.userCache;
        String str = this.f14504b;
        synchronized (n3Var) {
            n3Var.c("last_name", str);
        }
        return G.a;
    }
}
