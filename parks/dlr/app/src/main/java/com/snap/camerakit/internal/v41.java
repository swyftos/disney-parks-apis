package com.snap.camerakit.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v41 {
    public static final v41 j;
    public final c66 a;
    public final Executor b;
    public final i5 c;
    public final String d;
    public final Object[][] e;
    public final List f;
    public final Boolean g;
    public final Integer h;
    public final Integer i;

    static {
        nk0 nk0Var = new nk0();
        nk0Var.e = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        nk0Var.f = Collections.EMPTY_LIST;
        j = new v41(nk0Var);
    }

    public v41(nk0 nk0Var) {
        this.a = nk0Var.a;
        this.b = nk0Var.b;
        this.c = nk0Var.c;
        this.d = nk0Var.d;
        this.e = nk0Var.e;
        this.f = nk0Var.f;
        this.g = nk0Var.g;
        this.h = nk0Var.h;
        this.i = nk0Var.i;
    }

    public static nk0 a(v41 v41Var) {
        nk0 nk0Var = new nk0();
        nk0Var.a = v41Var.a;
        nk0Var.b = v41Var.b;
        nk0Var.c = v41Var.c;
        nk0Var.d = v41Var.d;
        nk0Var.e = v41Var.e;
        nk0Var.f = v41Var.f;
        nk0Var.g = v41Var.g;
        nk0Var.h = v41Var.h;
        nk0Var.i = v41Var.i;
        return nk0Var;
    }

    public final v41 b(bv0 bv0Var, Object obj) {
        gt0.a(bv0Var, "key");
        gt0.a(obj, "value");
        nk0 nk0VarA = a(this);
        int i = 0;
        while (true) {
            Object[][] objArr = this.e;
            if (i >= objArr.length) {
                i = -1;
                break;
            }
            if (bv0Var.equals(objArr[i][0])) {
                break;
            }
            i++;
        }
        Object[][] objArr2 = this.e;
        Object[][] objArr3 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr2.length + (i == -1 ? 1 : 0), 2);
        nk0VarA.e = objArr3;
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        if (i == -1) {
            nk0VarA.e[this.e.length] = new Object[]{bv0Var, obj};
        } else {
            nk0VarA.e[i] = new Object[]{bv0Var, obj};
        }
        return new v41(nk0VarA);
    }

    public final Object c(bv0 bv0Var) {
        gt0.a(bv0Var, "key");
        int i = 0;
        while (true) {
            Object[][] objArr = this.e;
            if (i >= objArr.length) {
                return null;
            }
            if (bv0Var.equals(objArr[i][0])) {
                return this.e[i][1];
            }
            i++;
        }
    }

    public final String toString() {
        lx0 lx0VarA = new lx0(v41.class.getSimpleName()).a(this.a, "deadline").a(null, "authority").a(this.c, "callCredentials");
        Executor executor = this.b;
        return lx0VarA.a(executor != null ? executor.getClass() : null, "executor").a(this.d, "compressorName").a(Arrays.deepToString(this.e), "customOptions").a(String.valueOf(Boolean.TRUE.equals(this.g)), "waitForReady").a(this.h, "maxInboundMessageSize").a(this.i, "maxOutboundMessageSize").a(null, "onReadyThreshold").a(this.f, "streamTracerFactories").toString();
    }
}
