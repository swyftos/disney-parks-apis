package com.braze.storage;

import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p091gb.h f24588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f24590c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Ca.e eVar) {
        super(2, eVar);
        this.f24590c = bVar;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new a(this.f24590c, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new a(this.f24590c, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        p091gb.h hVar;
        Object objF = Da.b.f();
        int i10 = this.f24589b;
        if (i10 == 0) {
            p337za.s.b(obj);
            p091gb.h hVar2 = this.f24590c.f24601a;
            this.f24588a = hVar2;
            this.f24589b = 1;
            if (hVar2.h(this) == objF) {
                return objF;
            }
            hVar = hVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = this.f24588a;
            p337za.s.b(obj);
        }
        try {
            return G.f62060a;
        } finally {
            hVar.a();
        }
    }
}
