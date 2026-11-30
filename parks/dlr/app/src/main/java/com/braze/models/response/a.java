package com.braze.models.response;

import com.braze.support.p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class a {
    public final com.braze.communication.d a;
    public final Long b;

    public a(com.braze.requests.n nVar, com.braze.communication.d dVar) {
        Intrinsics.checkNotNullParameter(nVar, "request");
        Intrinsics.checkNotNullParameter(dVar, "connectionResult");
        this.a = dVar;
        String str = (String) dVar.b.get("retry-after");
        this.b = str != null ? p.a(str) : null;
    }
}
