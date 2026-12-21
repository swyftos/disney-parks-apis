package com.braze.communication.dust;

import Ka.p;
import Xa.C2042c0;
import Xa.C2053i;
import Xa.K;
import Xa.M;
import Za.s;
import java.io.BufferedReader;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f23762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BufferedReader f23763c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(BufferedReader bufferedReader, Ca.e eVar) {
        super(2, eVar);
        this.f23763c = bufferedReader;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        e eVar2 = new e(this.f23763c, eVar);
        eVar2.f23762b = obj;
        return eVar2;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        e eVar = new e(this.f23763c, (Ca.e) obj2);
        eVar.f23762b = (s) obj;
        return eVar.invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        s sVar;
        Object objF = Da.b.f();
        int i10 = this.f23761a;
        if (i10 == 0) {
            p337za.s.b(obj);
            sVar = (s) this.f23762b;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = (s) this.f23762b;
            p337za.s.b(obj);
        }
        while (M.d(sVar)) {
            K kB = C2042c0.b();
            d dVar = new d(this.f23763c, sVar, null);
            this.f23762b = sVar;
            this.f23761a = 1;
            if (C2053i.g(kB, dVar, this) == objF) {
                return objF;
            }
        }
        return G.f62060a;
    }
}
