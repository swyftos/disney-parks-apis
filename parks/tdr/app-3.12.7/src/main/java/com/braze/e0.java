package com.braze;

import Ca.e;
import com.braze.storage.n3;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f23833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23834b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(BrazeUser brazeUser, String str, e eVar) {
        super(2, eVar);
        this.f23833a = brazeUser;
        this.f23834b = str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final e create(Object obj, e eVar) {
        return new e0(this.f23833a, this.f23834b, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new e0(this.f23833a, this.f23834b, (e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        n3 n3Var = this.f23833a.userCache;
        String str = this.f23834b;
        synchronized (n3Var) {
            n3Var.c("first_name", str);
        }
        return G.f62060a;
    }
}
