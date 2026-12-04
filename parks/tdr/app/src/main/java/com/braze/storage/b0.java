package com.braze.storage;

import Xa.J;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b0 extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.braze.events.e f15124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Throwable f15126c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(com.braze.events.e eVar, String str, Throwable th, Ca.e eVar2) {
        super(2, eVar2);
        this.f15124a = eVar;
        this.f15125b = str;
        this.f15126c = th;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new b0(this.f15124a, this.f15125b, this.f15126c, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        za.s.b(obj);
        ((com.braze.events.d) this.f15124a).b(new com.braze.exceptions.b(this.f15125b, this.f15126c), com.braze.exceptions.b.class);
        return G.a;
    }
}
