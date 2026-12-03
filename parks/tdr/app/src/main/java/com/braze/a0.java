package com.braze;

import Ca.e;
import Xa.J;
import com.braze.storage.n3;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f14252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14254c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(BrazeUser brazeUser, String str, Object obj, e eVar) {
        super(2, eVar);
        this.f14252a = brazeUser;
        this.f14253b = str;
        this.f14254c = obj;
    }

    public final e create(Object obj, e eVar) {
        return new a0(this.f14252a, this.f14253b, this.f14254c, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        n3 n3Var = this.f14252a.userCache;
        String str = this.f14253b;
        Object obj2 = this.f14254c;
        synchronized (n3Var) {
            kotlin.jvm.internal.t.f(str, "key");
            kotlin.jvm.internal.t.f(obj2, "value");
            n3Var.a(str, obj2);
        }
        return G.a;
    }
}
