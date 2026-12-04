package com.braze.storage;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public gb.h f15110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f15112c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Ca.e eVar) {
        super(2, eVar);
        this.f15112c = bVar;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new a(this.f15112c, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new a(this.f15112c, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        gb.h hVar;
        Object objF = Da.b.f();
        int i5 = this.f15111b;
        if (i5 == 0) {
            za.s.b(obj);
            gb.h hVar2 = this.f15112c.f15123a;
            this.f15110a = hVar2;
            this.f15111b = 1;
            if (hVar2.h(this) == objF) {
                return objF;
            }
            hVar = hVar2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = this.f15110a;
            za.s.b(obj);
        }
        try {
            return G.a;
        } finally {
            hVar.a();
        }
    }
}
