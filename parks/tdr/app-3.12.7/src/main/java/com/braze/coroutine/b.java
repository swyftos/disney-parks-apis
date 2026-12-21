package com.braze.coroutine;

import Ka.p;
import Xa.L;
import Xa.M;
import Xa.W;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;
import p337za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f23802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Number f23803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ka.l f23804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Number number, Ka.l lVar, Ca.e eVar) {
        super(2, eVar);
        this.f23803c = number;
        this.f23804d = lVar;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        b bVar = new b(this.f23803c, this.f23804d, eVar);
        bVar.f23802b = obj;
        return bVar;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r7.invoke(r6) == r0) goto L17;
     */
    @Override // p144kotlin.coroutines.jvm.internal.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        L l10;
        Object objF = Da.b.f();
        int i10 = this.f23801a;
        if (i10 != 0) {
            if (i10 == 1) {
                l10 = (L) this.f23802b;
                s.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return G.f62060a;
        }
        s.b(obj);
        l10 = (L) this.f23802b;
        long jLongValue = this.f23803c.longValue();
        this.f23802b = l10;
        this.f23801a = 1;
        if (W.a(jLongValue, this) != objF) {
        }
        return objF;
        if (M.d(l10)) {
            Ka.l lVar = this.f23804d;
            this.f23802b = null;
            this.f23801a = 2;
        }
        return G.f62060a;
    }
}
