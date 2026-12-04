package com.google.gson.internal.bind;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import p047q6.h;
import p047q6.k;
import p047q6.l;
import p047q6.m;
import p047q6.o;

/* JADX INFO: compiled from: JsonTreeWriter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c extends p064v6.c {
    private static final Writer p = new a();
    private static final o q = new o("closed");
    private final List<k> m;
    private String n;
    private k o;

    /* JADX INFO: compiled from: JsonTreeWriter.java */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public c() {
        super(p);
        this.m = new ArrayList();
        this.o = l.a;
    }

    private k a1() {
        List<k> list = this.m;
        return list.get(list.size() - 1);
    }

    private void b1(k kVar) {
        if (this.n != null) {
            if (!kVar.n() || O()) {
                ((m) a1()).t(this.n, kVar);
            }
            this.n = null;
            return;
        }
        if (this.m.isEmpty()) {
            this.o = kVar;
            return;
        }
        k kVarA1 = a1();
        if (!(kVarA1 instanceof h)) {
            throw new IllegalStateException();
        }
        ((h) kVarA1).t(kVar);
    }

    @Override // p064v6.c
    public p064v6.c E() throws IOException {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(a1() instanceof h)) {
            throw new IllegalStateException();
        }
        List<k> list = this.m;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p064v6.c
    public p064v6.c G() throws IOException {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(a1() instanceof m)) {
            throw new IllegalStateException();
        }
        List<k> list = this.m;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p064v6.c
    public p064v6.c N0(long j) throws IOException {
        b1(new o(Long.valueOf(j)));
        return this;
    }

    @Override // p064v6.c
    public p064v6.c T(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(a1() instanceof m)) {
            throw new IllegalStateException();
        }
        this.n = str;
        return this;
    }

    @Override // p064v6.c
    public p064v6.c U0(Boolean bool) throws IOException {
        if (bool == null) {
            return Y();
        }
        b1(new o(bool));
        return this;
    }

    @Override // p064v6.c
    public p064v6.c V0(Number number) throws IOException {
        if (number == null) {
            return Y();
        }
        if (!Q()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        b1(new o(number));
        return this;
    }

    @Override // p064v6.c
    public p064v6.c W0(String str) throws IOException {
        if (str == null) {
            return Y();
        }
        b1(new o(str));
        return this;
    }

    @Override // p064v6.c
    public p064v6.c X0(boolean z) throws IOException {
        b1(new o(Boolean.valueOf(z)));
        return this;
    }

    @Override // p064v6.c
    public p064v6.c Y() throws IOException {
        b1(l.a);
        return this;
    }

    public k Z0() {
        if (this.m.isEmpty()) {
            return this.o;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.m);
    }

    @Override // p064v6.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.m.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.m.add(q);
    }

    @Override // p064v6.c
    public p064v6.c h() throws IOException {
        h hVar = new h();
        b1(hVar);
        this.m.add(hVar);
        return this;
    }

    @Override // p064v6.c
    public p064v6.c i() throws IOException {
        m mVar = new m();
        b1(mVar);
        this.m.add(mVar);
        return this;
    }

    @Override // p064v6.c, java.io.Flushable
    public void flush() throws IOException {
    }
}
