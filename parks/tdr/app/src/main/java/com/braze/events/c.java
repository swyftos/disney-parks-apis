package com.braze.events;

import Ka.p;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IEventSubscriber f14432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14433b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(IEventSubscriber iEventSubscriber, Object obj, Ca.e eVar) {
        super(2, eVar);
        this.f14432a = iEventSubscriber;
        this.f14433b = obj;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new c(this.f14432a, this.f14433b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new c(this.f14432a, this.f14433b, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        s.b(obj);
        this.f14432a.trigger(this.f14433b);
        return G.a;
    }
}
