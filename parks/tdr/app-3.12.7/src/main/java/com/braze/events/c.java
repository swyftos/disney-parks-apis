package com.braze.events;

import Ka.p;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;
import p337za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IEventSubscriber f23910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23911b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(IEventSubscriber iEventSubscriber, Object obj, Ca.e eVar) {
        super(2, eVar);
        this.f23910a = iEventSubscriber;
        this.f23911b = obj;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new c(this.f23910a, this.f23911b, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new c(this.f23910a, this.f23911b, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        s.b(obj);
        this.f23910a.trigger(this.f23911b);
        return G.f62060a;
    }
}
