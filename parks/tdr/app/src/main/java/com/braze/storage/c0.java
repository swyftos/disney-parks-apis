package com.braze.storage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c0 extends kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f15136c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, Ca.e eVar) {
        super(eVar);
        this.f15136c = d0Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.f15134a = obj;
        this.f15135b |= Integer.MIN_VALUE;
        return this.f15136c.emit(null, this);
    }
}
