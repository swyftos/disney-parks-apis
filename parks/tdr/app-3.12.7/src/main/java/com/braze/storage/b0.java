package com.braze.storage;

import Xa.L;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b0 extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.braze.events.e f24602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Throwable f24604c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(com.braze.events.e eVar, String str, Throwable th, Ca.e eVar2) {
        super(2, eVar2);
        this.f24602a = eVar;
        this.f24603b = str;
        this.f24604c = th;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new b0(this.f24602a, this.f24603b, this.f24604c, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b0) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        ((com.braze.events.d) this.f24602a).b(new com.braze.exceptions.b(this.f24603b, this.f24604c), com.braze.exceptions.b.class);
        return G.f62060a;
    }
}
