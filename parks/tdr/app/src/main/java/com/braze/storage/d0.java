package com.braze.storage;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d0 implements ab.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ab.e f15137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15139c;

    public d0(ab.e eVar, A0.f.a aVar, Object obj) {
        this.f15137a = eVar;
        this.f15138b = aVar;
        this.f15139c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object emit(Object obj, Ca.e eVar) {
        c0 c0Var;
        if (eVar instanceof c0) {
            c0Var = (c0) eVar;
            int i5 = c0Var.f15135b;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c0Var.f15135b = i5 - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(this, eVar);
            }
        } else {
            c0Var = new c0(this, eVar);
        }
        Object obj2 = c0Var.f15134a;
        Object objF = Da.b.f();
        int i6 = c0Var.f15135b;
        if (i6 == 0) {
            za.s.b(obj2);
            ab.e eVar2 = this.f15137a;
            Object objC = ((A0.f) obj).c(this.f15138b);
            if (objC == null) {
                objC = this.f15139c;
            }
            c0Var.f15135b = 1;
            if (eVar2.emit(objC, c0Var) == objF) {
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
