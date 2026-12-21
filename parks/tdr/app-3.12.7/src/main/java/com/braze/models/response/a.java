package com.braze.models.response;

import com.braze.requests.o;
import com.braze.support.q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.communication.d f24318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f24319b;

    public a(o request, com.braze.communication.d connectionResult) {
        C4448t.f(request, "request");
        C4448t.f(connectionResult, "connectionResult");
        this.f24318a = connectionResult;
        String str = (String) connectionResult.f23742b.get("retry-after");
        this.f24319b = str != null ? q.a(str) : null;
    }
}
