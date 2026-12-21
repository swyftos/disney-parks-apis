package com.braze.storage;

import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d0 implements p012ab.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p012ab.e f24615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24617c;

    public d0(p012ab.e eVar, z0.f.a aVar, Object obj) {
        this.f24615a = eVar;
        this.f24616b = aVar;
        this.f24617c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p012ab.e
    public final Object emit(Object obj, Ca.e eVar) {
        c0 c0Var;
        if (eVar instanceof c0) {
            c0Var = (c0) eVar;
            int i10 = c0Var.f24613b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0Var.f24613b = i10 - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(this, eVar);
            }
        } else {
            c0Var = new c0(this, eVar);
        }
        Object obj2 = c0Var.f24612a;
        Object objF = Da.b.f();
        int i11 = c0Var.f24613b;
        if (i11 == 0) {
            p337za.s.b(obj2);
            p012ab.e eVar2 = this.f24615a;
            Object objC = ((p327z0.f) obj).c(this.f24616b);
            if (objC == null) {
                objC = this.f24617c;
            }
            c0Var.f24613b = 1;
            if (eVar2.emit(objC, c0Var) == objF) {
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
