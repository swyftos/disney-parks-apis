package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j42 {
    public final boolean a;
    public String[] b;
    public String[] c;
    public boolean d;

    public j42() {
        this.a = true;
    }

    public final j42 a(aa0... aa0VarArr) {
        if (!this.a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(aa0VarArr.length);
        for (aa0 aa0Var : aa0VarArr) {
            arrayList.add(aa0Var.a());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        return d((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final j42 b(wq3... wq3VarArr) {
        vc0.j(wq3VarArr, "cipherSuites");
        if (!this.a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(wq3VarArr.length);
        for (wq3 wq3Var : wq3VarArr) {
            arrayList.add(wq3Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        return c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final j42 c(String... strArr) {
        vc0.j(strArr, "cipherSuites");
        if (!this.a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.b = (String[]) strArr.clone();
        return this;
    }

    public final j42 d(String... strArr) {
        vc0.j(strArr, "tlsVersions");
        if (!this.a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.c = (String[]) strArr.clone();
        return this;
    }

    public j42(fo2 fo2Var) {
        vc0.j(fo2Var, "connectionSpec");
        this.a = fo2Var.a;
        this.b = fo2Var.c;
        this.c = fo2Var.d;
        this.d = fo2Var.b;
    }
}
