package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g8 extends jd0 {
    public static final nb6 n = new nb6();
    public static final sb4 o = new sb4("closed");
    public final ArrayList k;
    public String l;
    public rb2 m;

    public g8() {
        super(n);
        this.k = new ArrayList();
        this.m = bw2.a;
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void H(String str) {
        if (str == null) {
            b0(bw2.a);
        } else {
            b0(new sb4(str));
        }
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void K() {
        r12 r12Var = new r12();
        b0(r12Var);
        this.k.add(r12Var);
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void O() {
        w53 w53Var = new w53();
        b0(w53Var);
        this.k.add(w53Var);
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void P() {
        if (this.k.isEmpty() || this.l != null) {
            throw new IllegalStateException();
        }
        ArrayList arrayList = this.k;
        if (!(((rb2) arrayList.get(arrayList.size() - 1)) instanceof r12)) {
            throw new IllegalStateException();
        }
        ArrayList arrayList2 = this.k;
        arrayList2.remove(arrayList2.size() - 1);
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void Q() {
        if (this.k.isEmpty() || this.l != null) {
            throw new IllegalStateException();
        }
        ArrayList arrayList = this.k;
        if (!(((rb2) arrayList.get(arrayList.size() - 1)) instanceof w53)) {
            throw new IllegalStateException();
        }
        ArrayList arrayList2 = this.k;
        arrayList2.remove(arrayList2.size() - 1);
    }

    @Override // com.snap.camerakit.internal.jd0
    public final jd0 W() {
        b0(bw2.a);
        return this;
    }

    public final void b0(rb2 rb2Var) {
        if (this.l != null) {
            if (!(rb2Var instanceof bw2) || this.h) {
                ArrayList arrayList = this.k;
                ((w53) ((rb2) arrayList.get(arrayList.size() - 1))).a.put(this.l, rb2Var);
            }
            this.l = null;
            return;
        }
        if (this.k.isEmpty()) {
            this.m = rb2Var;
            return;
        }
        ArrayList arrayList2 = this.k;
        rb2 rb2Var2 = (rb2) arrayList2.get(arrayList2.size() - 1);
        if (!(rb2Var2 instanceof r12)) {
            throw new IllegalStateException();
        }
        ((r12) rb2Var2).a.add(rb2Var);
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void c(Boolean bool) {
        if (bool == null) {
            b0(bw2.a);
        } else {
            b0(new sb4(bool));
        }
    }

    @Override // com.snap.camerakit.internal.jd0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.k.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.k.add(o);
    }

    @Override // com.snap.camerakit.internal.jd0, java.io.Flushable
    public final void flush() {
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void m(Number number) {
        if (number == null) {
            b0(bw2.a);
            return;
        }
        if (!this.e) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        b0(new sb4(number));
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void n(boolean z) {
        b0(new sb4(Boolean.valueOf(z)));
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void u(long j) {
        b0(new sb4(Long.valueOf(j)));
    }

    @Override // com.snap.camerakit.internal.jd0
    public final void w(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.k.isEmpty() || this.l != null) {
            throw new IllegalStateException();
        }
        ArrayList arrayList = this.k;
        if (!(((rb2) arrayList.get(arrayList.size() - 1)) instanceof w53)) {
            throw new IllegalStateException();
        }
        this.l = str;
    }
}
