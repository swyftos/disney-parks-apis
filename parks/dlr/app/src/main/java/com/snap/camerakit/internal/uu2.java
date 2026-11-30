package com.snap.camerakit.internal;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uu2 implements dk0.t {
    public final cs1 a;
    public final cs1 b;
    public final wj3 c;
    public final r8 d;
    public final jq1 e;
    public final LinkedHashMap f;

    public uu2(Context context, cs1 cs1Var, cs1 cs1Var2, wj3 wj3Var) {
        a aVar = a.a;
        jq1 jq1Var = new jq1(context);
        this.a = cs1Var;
        this.b = cs1Var2;
        this.c = wj3Var;
        this.d = aVar;
        this.e = jq1Var;
        this.f = new LinkedHashMap();
    }

    public static final void c(com.snap.camerakit.c cVar, Closeable closeable) throws IOException {
        vc0.j(cVar, "$processor");
        vc0.j(closeable, "$inputConnection");
        fu0.a.a("DefaultLegalProcessorSource", "Closing attachment for [" + cVar + ']', new Object[0]);
        closeable.close();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Closeable a(final com.snap.camerakit.c cVar) {
        vc0.j(cVar, "processor");
        fu0.a.a("DefaultLegalProcessorSource", "attach(" + cVar + ')', new Object[0]);
        final Closeable closeableConnectInput = cVar.connectInput(new kk2(this));
        return new Closeable() { // from class: com.snap.camerakit.internal.tu2
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                uu2.c(cVar, closeableConnectInput);
            }
        };
    }
}
