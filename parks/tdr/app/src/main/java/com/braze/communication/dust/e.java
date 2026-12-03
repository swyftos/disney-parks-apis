package com.braze.communication.dust;

import Ka.p;
import Xa.I;
import Xa.K;
import Xa.a0;
import Za.s;
import java.io.BufferedReader;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BufferedReader f14285c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(BufferedReader bufferedReader, Ca.e eVar) {
        super(2, eVar);
        this.f14285c = bufferedReader;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        e eVar2 = new e(this.f14285c, eVar);
        eVar2.f14284b = obj;
        return eVar2;
    }

    public final Object invoke(Object obj, Object obj2) {
        e eVar = new e(this.f14285c, (Ca.e) obj2);
        eVar.f14284b = (s) obj;
        return eVar.invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        s sVar;
        Object objF = Da.b.f();
        int i5 = this.f14283a;
        if (i5 == 0) {
            za.s.b(obj);
            sVar = (s) this.f14284b;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = (s) this.f14284b;
            za.s.b(obj);
        }
        while (K.d(sVar)) {
            I iB = a0.b();
            d dVar = new d(this.f14285c, sVar, null);
            this.f14284b = sVar;
            this.f14283a = 1;
            if (Xa.g.g(iB, dVar, this) == objF) {
                return objF;
            }
        }
        return G.a;
    }
}
