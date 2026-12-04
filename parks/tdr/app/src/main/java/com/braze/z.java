package com.braze;

import Ca.e;
import com.braze.storage.n3;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class z extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f15517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15518b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(BrazeUser brazeUser, String str, e eVar) {
        super(2, eVar);
        this.f15517a = brazeUser;
        this.f15518b = str;
    }

    public final e create(Object obj, e eVar) {
        return new z(this.f15517a, this.f15518b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new z(this.f15517a, this.f15518b, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        n3 n3Var = this.f15517a.userCache;
        String str = this.f15518b;
        synchronized (n3Var) {
            n3Var.c("country", str);
        }
        return G.a;
    }
}
