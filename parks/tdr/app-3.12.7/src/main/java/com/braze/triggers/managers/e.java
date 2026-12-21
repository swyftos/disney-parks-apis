package com.braze.triggers.managers;

import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;
import p337za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e extends l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.actions.a f24939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f24940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.events.b f24941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24942d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(com.braze.triggers.actions.a aVar, f fVar, com.braze.triggers.events.b bVar, long j10, Ca.e eVar) {
        super(1, eVar);
        this.f24939a = aVar;
        this.f24940b = fVar;
        this.f24941c = bVar;
        this.f24942d = j10;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Ca.e eVar) {
        return new e(this.f24939a, this.f24940b, this.f24941c, this.f24942d, eVar);
    }

    @Override // Ka.l
    public final Object invoke(Object obj) {
        return ((e) create((Ca.e) obj)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        s.b(obj);
        com.braze.triggers.actions.a aVar = this.f24939a;
        f fVar = this.f24940b;
        aVar.a(fVar.f24945a, fVar.f24947c, this.f24941c, this.f24942d);
        return G.f62060a;
    }
}
