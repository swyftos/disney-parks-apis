package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rp3 {
    public static final /* synthetic */ boolean i = true;
    public final xe3 a;
    public final String b;
    public final String c;
    public final v43 d;
    public final v43 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public rp3(xe3 xe3Var, String str, v43 v43Var, v43 v43Var2, boolean z, boolean z2, boolean z3) {
        new AtomicReferenceArray(2);
        if (!i && z2 && !z) {
            throw new AssertionError("safe should imply idempotent");
        }
        this.a = (xe3) gt0.a(xe3Var, "type");
        this.b = (String) gt0.a(str, "fullMethodName");
        int iLastIndexOf = str.lastIndexOf(47);
        this.c = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
        this.d = (v43) gt0.a(v43Var, "requestMarshaller");
        this.e = (v43) gt0.a(v43Var2, "responseMarshaller");
        this.f = z;
        this.g = z2;
        this.h = z3;
    }

    public static xu2 a() {
        xu2 xu2Var = new xu2();
        xu2Var.a = null;
        xu2Var.b = null;
        return xu2Var;
    }

    public static String b(String str, String str2) {
        return ((String) gt0.a(str, "fullServiceName")) + Constants.SEPARATOR + ((String) gt0.a(str2, "methodName"));
    }

    public final String toString() {
        lx0 lx0VarA = new lx0(rp3.class.getSimpleName()).a(this.b, "fullMethodName").a(this.a, "type").a(String.valueOf(this.f), "idempotent").a(String.valueOf(this.g), "safe").a(String.valueOf(this.h), "sampledToLocalTracing").a(this.d, "requestMarshaller").a(this.e, "responseMarshaller").a(null, "schemaDescriptor");
        lx0VarA.d = true;
        return lx0VarA.toString();
    }
}
