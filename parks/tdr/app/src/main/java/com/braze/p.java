package com.braze;

import Ca.e;
import Xa.J;
import Xa.g;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f14929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f14930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f14931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Braze f14932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ka.a f14933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ka.a f14934f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z4, boolean z5, boolean z6, Braze braze, Ka.a aVar, Ka.a aVar2, e eVar) {
        super(2, eVar);
        this.f14929a = z4;
        this.f14930b = z5;
        this.f14931c = z6;
        this.f14932d = braze;
        this.f14933e = aVar;
        this.f14934f = aVar2;
    }

    public final e create(Object obj, e eVar) {
        return new p(this.f14929a, this.f14930b, this.f14931c, this.f14932d, this.f14933e, this.f14934f, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        g.f((Ca.i) null, new o(this.f14929a, this.f14930b, this.f14931c, this.f14932d, this.f14933e, this.f14934f, null), 1, (Object) null);
        return G.a;
    }
}
