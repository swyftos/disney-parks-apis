package com.braze.models.response;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class n extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(com.braze.requests.n nVar, com.braze.communication.d dVar) {
        super(nVar, dVar);
        Intrinsics.checkNotNullParameter(nVar, "request");
        Intrinsics.checkNotNullParameter(dVar, "connectionResult");
    }
}
