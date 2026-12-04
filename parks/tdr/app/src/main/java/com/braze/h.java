package com.braze;

import Ca.e;
import com.braze.events.IValueCallback;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IValueCallback f14496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f14497b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(IValueCallback iValueCallback, Braze braze, e eVar) {
        super(2, eVar);
        this.f14496a = iValueCallback;
        this.f14497b = braze;
    }

    public final e create(Object obj, e eVar) {
        return new h(this.f14496a, this.f14497b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new h(this.f14496a, this.f14497b, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        if (Braze.INSTANCE.isSdkDisabledOrDelayed()) {
            this.f14496a.onError();
            return G.a;
        }
        IValueCallback iValueCallback = this.f14496a;
        BrazeUser brazeUser = this.f14497b.brazeUser;
        if (brazeUser == null) {
            kotlin.jvm.internal.t.w("brazeUser");
            brazeUser = null;
        }
        iValueCallback.onSuccess(brazeUser);
        return G.a;
    }
}
