package com.braze.models.inappmessage;

import Ka.p;
import com.braze.events.internal.f0;
import com.braze.managers.m0;
import com.braze.managers.r;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.t;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InAppMessageBase f14792a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(InAppMessageBase inAppMessageBase, Ca.e eVar) {
        super(2, eVar);
        this.f14792a = inAppMessageBase;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new d(this.f14792a, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new d(this.f14792a, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        m0 brazeManager;
        Da.b.f();
        s.b(obj);
        if (this.f14792a.clickLogged.get() && (brazeManager = this.f14792a.getBrazeManager()) != null) {
            com.braze.triggers.events.d dVar = new com.braze.triggers.events.d(this.f14792a.getTriggerId());
            t.f(dVar, "triggerEvent");
            ((com.braze.events.d) ((r) brazeManager).f14700d).b(new f0(dVar), f0.class);
        }
        return G.a;
    }
}
