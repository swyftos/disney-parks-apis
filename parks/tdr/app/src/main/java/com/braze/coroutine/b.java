package com.braze.coroutine;

import Ka.p;
import Xa.J;
import Xa.K;
import Xa.U;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Number f14325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ka.l f14326d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Number number, Ka.l lVar, Ca.e eVar) {
        super(2, eVar);
        this.f14325c = number;
        this.f14326d = lVar;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        b bVar = new b(this.f14325c, this.f14326d, eVar);
        bVar.f14324b = obj;
        return bVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r7.invoke(r6) == r0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        J j5;
        Object objF = Da.b.f();
        int i5 = this.f14323a;
        if (i5 != 0) {
            if (i5 == 1) {
                j5 = (J) this.f14324b;
                s.b(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return G.a;
        }
        s.b(obj);
        j5 = (J) this.f14324b;
        long jLongValue = this.f14325c.longValue();
        this.f14324b = j5;
        this.f14323a = 1;
        if (U.a(jLongValue, this) != objF) {
        }
        return objF;
        if (K.d(j5)) {
            Ka.l lVar = this.f14326d;
            this.f14324b = null;
            this.f14323a = 2;
        }
        return G.a;
    }
}
