package com.braze;

import Ca.e;
import Xa.L;
import com.braze.storage.n3;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a0 extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f23730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23732c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(BrazeUser brazeUser, String str, Object obj, e eVar) {
        super(2, eVar);
        this.f23730a = brazeUser;
        this.f23731b = str;
        this.f23732c = obj;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final e create(Object obj, e eVar) {
        return new a0(this.f23730a, this.f23731b, this.f23732c, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a0) create((L) obj, (e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        n3 n3Var = this.f23730a.userCache;
        String key = this.f23731b;
        Object value = this.f23732c;
        synchronized (n3Var) {
            C4448t.f(key, "key");
            C4448t.f(value, "value");
            n3Var.a(key, value);
        }
        return G.f62060a;
    }
}
