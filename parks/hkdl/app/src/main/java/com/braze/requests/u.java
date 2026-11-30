package com.braze.requests;

import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.storage.p1;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u implements p {
    public final com.braze.communication.e a;
    public final com.braze.events.e b;
    public final com.braze.events.e c;
    public final p1 d;
    public final com.braze.storage.l e;
    public final com.braze.managers.q f;
    public final com.braze.requests.util.a g;

    public u(com.braze.communication.e eVar, com.braze.events.e eVar2, com.braze.events.e eVar3, p1 p1Var, com.braze.storage.l lVar, com.braze.managers.q qVar, com.braze.requests.util.a aVar) {
        Intrinsics.checkNotNullParameter(eVar, "httpConnector");
        Intrinsics.checkNotNullParameter(eVar2, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(eVar3, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(lVar, "contentCardsStorageProvider");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        Intrinsics.checkNotNullParameter(aVar, "endpointMetadataProvider");
        this.a = eVar;
        this.b = eVar2;
        this.c = eVar3;
        this.d = p1Var;
        this.e = lVar;
        this.f = qVar;
        this.g = aVar;
    }

    @Override // com.braze.requests.p
    public final void a(com.braze.requests.framework.h hVar, com.braze.requests.framework.c cVar, boolean z) {
        Intrinsics.checkNotNullParameter(hVar, "requestInfo");
        Intrinsics.checkNotNullParameter(cVar, "requestDispatchCallback");
        if (z) {
            new d(hVar, this.a, this.b, this.c, this.f, this.d, this.e, this.g, cVar).c();
        } else {
            kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (r0) null, new t(this, hVar, cVar, null), 3, (Object) null);
        }
    }
}
