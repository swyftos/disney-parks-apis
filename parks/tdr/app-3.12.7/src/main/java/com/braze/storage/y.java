package com.braze.storage;

import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class y implements p012ab.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p012ab.e f24814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24815b;

    public y(p012ab.e eVar, z0.f.a aVar) {
        this.f24814a = eVar;
        this.f24815b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p012ab.e
    public final Object emit(Object obj, Ca.e eVar) {
        x xVar;
        if (eVar instanceof x) {
            xVar = (x) eVar;
            int i10 = xVar.f24812b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xVar.f24812b = i10 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, eVar);
            }
        } else {
            xVar = new x(this, eVar);
        }
        Object obj2 = xVar.f24811a;
        Object objF = Da.b.f();
        int i11 = xVar.f24812b;
        if (i11 == 0) {
            p337za.s.b(obj2);
            p012ab.e eVar2 = this.f24814a;
            Object objC = ((p327z0.f) obj).c(this.f24815b);
            xVar.f24812b = 1;
            if (eVar2.emit(objC, xVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj2);
        }
        return G.f62060a;
    }
}
