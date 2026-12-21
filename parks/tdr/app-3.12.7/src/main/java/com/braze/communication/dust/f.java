package com.braze.communication.dust;

import Ka.p;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;
import p337za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f23765b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Ca.e eVar) {
        super(2, eVar);
        this.f23765b = iVar;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new f(this.f23765b, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new f(this.f23765b, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i10 = this.f23764a;
        if (i10 == 0) {
            s.b(obj);
            i iVar = this.f23765b;
            this.f23764a = 1;
            String str = i.f23776d;
            if (iVar.a(this) == objF) {
                return objF;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
        }
        return G.f62060a;
    }
}
