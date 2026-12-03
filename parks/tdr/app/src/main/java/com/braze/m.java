package com.braze;

import Ca.e;
import com.braze.managers.j1;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Braze f14567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14568b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Braze braze, String str, e eVar) {
        super(2, eVar);
        this.f14567a = braze;
        this.f14568b = str;
    }

    public final e create(Object obj, e eVar) {
        return new m(this.f14567a, this.f14568b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new m(this.f14567a, this.f14568b, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        return kotlin.coroutines.jvm.internal.b.a(((j1) this.f14567a.getUdm$android_sdk_base_release()).f14637C.f(this.f14568b));
    }
}
