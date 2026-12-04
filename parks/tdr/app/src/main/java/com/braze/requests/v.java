package com.braze.requests;

import Xa.L;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.storage.b3;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.communication.e f15085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.e f15086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.braze.events.e f15087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b3 f15088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.braze.storage.p f15089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.braze.managers.r f15090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.braze.requests.util.a f15091g;

    public v(com.braze.communication.e eVar, com.braze.events.e eVar2, com.braze.events.e eVar3, b3 b3Var, com.braze.storage.p pVar, com.braze.managers.r rVar, com.braze.requests.util.a aVar) {
        kotlin.jvm.internal.t.f(eVar, "httpConnector");
        kotlin.jvm.internal.t.f(eVar2, "internalEventPublisher");
        kotlin.jvm.internal.t.f(eVar3, "externalEventPublisher");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(pVar, "contentCardsStorageProvider");
        kotlin.jvm.internal.t.f(rVar, "brazeManager");
        kotlin.jvm.internal.t.f(aVar, "endpointMetadataProvider");
        this.f15085a = eVar;
        this.f15086b = eVar2;
        this.f15087c = eVar3;
        this.f15088d = b3Var;
        this.f15089e = pVar;
        this.f15090f = rVar;
        this.f15091g = aVar;
    }

    @Override // com.braze.requests.q
    public final void a(com.braze.requests.framework.h hVar, com.braze.requests.framework.c cVar, boolean z4) {
        kotlin.jvm.internal.t.f(hVar, "requestInfo");
        kotlin.jvm.internal.t.f(cVar, "requestDispatchCallback");
        if (z4) {
            new e(hVar, this.f15085a, this.f15086b, this.f15087c, this.f15090f, this.f15088d, this.f15089e, this.f15091g, cVar).c();
        } else {
            Xa.g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new u(this, hVar, cVar, null), 3, (Object) null);
        }
    }
}
