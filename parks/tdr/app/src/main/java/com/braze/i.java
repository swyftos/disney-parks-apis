package com.braze;

import Ca.e;
import Xa.g;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IValueCallback;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IValueCallback f14501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Braze f14502c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(IValueCallback iValueCallback, Braze braze, e eVar) {
        super(2, eVar);
        this.f14501b = iValueCallback;
        this.f14502c = braze;
    }

    public final e create(Object obj, e eVar) {
        return new i(this.f14501b, this.f14502c, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new i(this.f14501b, this.f14502c, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = Da.b.f();
        int i5 = this.f14500a;
        if (i5 == 0) {
            za.s.b(obj);
            Ca.i coroutineContext = BrazeCoroutineScope.INSTANCE.getCoroutineContext();
            h hVar = new h(this.f14501b, this.f14502c, null);
            this.f14500a = 1;
            if (g.g(coroutineContext, hVar, this) == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            za.s.b(obj);
        }
        return G.a;
    }
}
