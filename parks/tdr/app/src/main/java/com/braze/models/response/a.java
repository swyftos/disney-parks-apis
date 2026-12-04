package com.braze.models.response;

import com.braze.requests.o;
import com.braze.support.q;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.communication.d f14840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f14841b;

    public a(o oVar, com.braze.communication.d dVar) {
        t.f(oVar, "request");
        t.f(dVar, "connectionResult");
        this.f14840a = dVar;
        String str = (String) dVar.f14264b.get("retry-after");
        this.f14841b = str != null ? q.a(str) : null;
    }
}
