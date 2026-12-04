package com.braze.storage;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y implements ab.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ab.e f15336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15337b;

    public y(ab.e eVar, A0.f.a aVar) {
        this.f15336a = eVar;
        this.f15337b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object emit(Object obj, Ca.e eVar) {
        x xVar;
        if (eVar instanceof x) {
            xVar = (x) eVar;
            int i5 = xVar.f15334b;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                xVar.f15334b = i5 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, eVar);
            }
        } else {
            xVar = new x(this, eVar);
        }
        Object obj2 = xVar.f15333a;
        Object objF = Da.b.f();
        int i6 = xVar.f15334b;
        if (i6 == 0) {
            za.s.b(obj2);
            ab.e eVar2 = this.f15336a;
            Object objC = ((A0.f) obj).c(this.f15337b);
            xVar.f15334b = 1;
            if (eVar2.emit(objC, xVar) == objF) {
                return objF;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            za.s.b(obj2);
        }
        return G.a;
    }
}
