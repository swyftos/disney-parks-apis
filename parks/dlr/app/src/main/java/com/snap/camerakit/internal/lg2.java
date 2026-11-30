package com.snap.camerakit.internal;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lg2 {
    public static final List d;
    public static final lg2 e;
    public static final lg2 f;
    public static final lg2 g;
    public static final lg2 h;
    public static final lg2 i;
    public static final lg2 j;
    public static final lg2 k;
    public static final lg2 l;
    public static final lg2 m;
    public static final lg2 n;
    public static final lg2 o;
    public static final sw0 p;
    public static final sw0 q;
    public final om1 a;
    public final String b;
    public final Throwable c;

    static {
        TreeMap treeMap = new TreeMap();
        for (om1 om1Var : om1.values()) {
            lg2 lg2Var = (lg2) treeMap.put(Integer.valueOf(om1Var.b()), new lg2(om1Var, null, null));
            if (lg2Var != null) {
                throw new IllegalStateException("Code value duplication between " + lg2Var.a.name() + " & " + om1Var.name());
            }
        }
        d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        e = om1.OK.a();
        f = om1.CANCELLED.a();
        g = om1.UNKNOWN.a();
        om1.INVALID_ARGUMENT.a();
        h = om1.DEADLINE_EXCEEDED.a();
        i = om1.NOT_FOUND.a();
        om1.ALREADY_EXISTS.a();
        j = om1.PERMISSION_DENIED.a();
        k = om1.UNAUTHENTICATED.a();
        l = om1.RESOURCE_EXHAUSTED.a();
        m = om1.FAILED_PRECONDITION.a();
        om1.ABORTED.a();
        om1.OUT_OF_RANGE.a();
        om1.UNIMPLEMENTED.a();
        n = om1.INTERNAL.a();
        o = om1.UNAVAILABLE.a();
        om1.DATA_LOSS.a();
        mw1 mw1Var = new mw1();
        BitSet bitSet = hm0.d;
        p = new sw0("grpc-status", false, mw1Var);
        q = new sw0("grpc-message", false, new r62());
    }

    public lg2(om1 om1Var, String str, Throwable th) {
        this.a = (om1) gt0.a(om1Var, "code");
        this.b = str;
        this.c = th;
    }

    public static lg2 c(byte[] bArr) {
        int i2;
        byte b;
        char c = 0;
        if (bArr.length == 1 && bArr[0] == 48) {
            return e;
        }
        int length = bArr.length;
        if (length != 1) {
            if (length == 2 && (b = bArr[0]) >= 48 && b <= 57) {
                i2 = (b - 48) * 10;
                c = 1;
            }
            return g.e("Unknown code ".concat(new String(bArr, ox0.a)));
        }
        i2 = 0;
        byte b2 = bArr[c];
        if (b2 >= 48 && b2 <= 57) {
            int i3 = (b2 - 48) + i2;
            List list = d;
            if (i3 < list.size()) {
                return (lg2) list.get(i3);
            }
        }
        return g.e("Unknown code ".concat(new String(bArr, ox0.a)));
    }

    public final lg2 a(String str) {
        if (str == null) {
            return this;
        }
        if (this.b == null) {
            return new lg2(this.a, str, this.c);
        }
        return new lg2(this.a, this.b + "\n" + str, this.c);
    }

    public final lg2 b(Throwable th) {
        return ur3.a(this.c, th) ? this : new lg2(this.a, this.b, th);
    }

    public final rv3 d() {
        return new rv3(this, null);
    }

    public final lg2 e(String str) {
        return ur3.a(this.b, str) ? this : new lg2(this.a, str, this.c);
    }

    public final boolean f() {
        return om1.OK == this.a;
    }

    public final String toString() {
        lx0 lx0VarA = new lx0(lg2.class.getSimpleName()).a(this.a.name(), "code").a(this.b, "description");
        Throwable th = this.c;
        Object string = th;
        if (th != null) {
            Object obj = yo.a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        return lx0VarA.a(string, "cause").toString();
    }
}
