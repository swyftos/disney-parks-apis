package com.braze.communication.dust;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends p144kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f23753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f23754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f23755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23756d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, p144kotlin.coroutines.jvm.internal.d dVar) {
        super(dVar);
        this.f23755c = iVar;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f23754b = obj;
        this.f23756d |= Integer.MIN_VALUE;
        return this.f23755c.a(this);
    }
}
