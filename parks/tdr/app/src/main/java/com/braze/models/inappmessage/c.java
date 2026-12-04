package com.braze.models.inappmessage;

import Ka.p;
import Xa.J;
import com.braze.managers.m0;
import com.braze.managers.r;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f14789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InAppMessageBase f14790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f14791c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, InAppMessageBase inAppMessageBase, m0 m0Var, Ca.e eVar) {
        super(2, eVar);
        this.f14789a = str;
        this.f14790b = inAppMessageBase;
        this.f14791c = m0Var;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new c(this.f14789a, this.f14790b, this.f14791c, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        s.b(obj);
        com.braze.models.k kVarM = com.braze.models.outgoing.event.b.f14798g.m(this.f14789a, this.f14790b.getMessageExtras());
        if (kVarM != null) {
            ((r) this.f14791c).a(kVarM);
        }
        return G.a;
    }
}
