package com.braze;

import Ca.e;
import Xa.J;
import Xa.g;
import kotlin.coroutines.jvm.internal.l;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s extends l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f15103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f15105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f15106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Braze f15107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ka.p f15108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ka.a f15109g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(boolean z4, Object obj, boolean z5, boolean z6, Braze braze, Ka.p pVar, Ka.a aVar, e eVar) {
        super(2, eVar);
        this.f15103a = z4;
        this.f15104b = obj;
        this.f15105c = z5;
        this.f15106d = z6;
        this.f15107e = braze;
        this.f15108f = pVar;
        this.f15109g = aVar;
    }

    public final e create(Object obj, e eVar) {
        return new s(this.f15103a, this.f15104b, this.f15105c, this.f15106d, this.f15107e, this.f15108f, this.f15109g, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        if (this.f15103a && Braze.INSTANCE.isDisabled()) {
            return this.f15104b;
        }
        return (this.f15105c && Braze.INSTANCE.isDelayedInitializationEnabled()) ? this.f15104b : g.f((Ca.i) null, new q(this.f15106d, this.f15107e, this.f15104b, this.f15108f, this.f15109g, null), 1, (Object) null);
    }
}
