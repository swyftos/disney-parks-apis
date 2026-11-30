package org.chromium.net.impl;

import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
class p extends t1 {
    private static final String g = t1.class.getSimpleName();

    private p(String str, Collection<Object> collection, org.chromium.net.f0.b bVar, int i, org.chromium.net.k0 k0Var, org.chromium.net.f fVar) {
        super(str, collection, bVar, i, k0Var, fVar);
    }

    static void a(i iVar, String str, Collection<Object> collection, d2 d2Var, int i, org.chromium.net.k0 k0Var, org.chromium.net.f fVar) {
        iVar.k(new p(str, collection, CronetMetrics.a(), i, k0Var, fVar), d2Var);
    }
}
