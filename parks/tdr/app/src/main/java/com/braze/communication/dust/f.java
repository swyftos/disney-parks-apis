package com.braze.communication.dust;

import Ka.p;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f14287b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Ca.e eVar) {
        super(2, eVar);
        this.f14287b = iVar;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new f(this.f14287b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new f(this.f14287b, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i5 = this.f14286a;
        if (i5 == 0) {
            s.b(obj);
            i iVar = this.f14287b;
            this.f14286a = 1;
            String str = i.f14298d;
            if (iVar.a((kotlin.coroutines.jvm.internal.d) this) == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
        }
        return G.a;
    }
}
