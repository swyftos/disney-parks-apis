package com.braze.storage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x extends kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f15335c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, Ca.e eVar) {
        super(eVar);
        this.f15335c = yVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.f15333a = obj;
        this.f15334b |= Integer.MIN_VALUE;
        return this.f15335c.emit(null, this);
    }
}
