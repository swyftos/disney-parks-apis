package com.braze.storage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c0 extends p144kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f24614c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, Ca.e eVar) {
        super(eVar);
        this.f24614c = d0Var;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f24612a = obj;
        this.f24613b |= Integer.MIN_VALUE;
        return this.f24614c.emit(null, this);
    }
}
