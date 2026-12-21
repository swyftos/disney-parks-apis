package com.google.gson.internal.bind;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import p165m6.h;
import p165m6.k;
import p165m6.l;
import p165m6.m;
import p165m6.o;

/* JADX INFO: compiled from: JsonTreeWriter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c extends p229r6.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Writer f32264p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final o f32265q = new o("closed");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<k> f32266m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f32267n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k f32268o;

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
        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public c() {
        super(f32264p);
        this.f32266m = new ArrayList();
        this.f32268o = l.f47880a;
    }

    private k a1() {
        List<k> list = this.f32266m;
        return list.get(list.size() - 1);
    }

    private void b1(k kVar) {
        if (this.f32267n != null) {
            if (!kVar.n() || I()) {
                ((m) a1()).t(this.f32267n, kVar);
            }
            this.f32267n = null;
            return;
        }
        if (this.f32266m.isEmpty()) {
            this.f32268o = kVar;
            return;
        }
        k kVarA1 = a1();
        if (!(kVarA1 instanceof h)) {
            throw new IllegalStateException();
        }
        ((h) kVarA1).t(kVar);
    }

    @Override // p229r6.c
    public p229r6.c D() throws IOException {
        if (this.f32266m.isEmpty() || this.f32267n != null) {
            throw new IllegalStateException();
        }
        if (!(a1() instanceof h)) {
            throw new IllegalStateException();
        }
        List<k> list = this.f32266m;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p229r6.c
    public p229r6.c H() throws IOException {
        if (this.f32266m.isEmpty() || this.f32267n != null) {
            throw new IllegalStateException();
        }
        if (!(a1() instanceof m)) {
            throw new IllegalStateException();
        }
        List<k> list = this.f32266m;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p229r6.c
    public p229r6.c M0(long j10) throws IOException {
        b1(new o(Long.valueOf(j10)));
        return this;
    }

    @Override // p229r6.c
    public p229r6.c N0(Boolean bool) throws IOException {
        if (bool == null) {
            return W();
        }
        b1(new o(bool));
        return this;
    }

    @Override // p229r6.c
    public p229r6.c T(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f32266m.isEmpty() || this.f32267n != null) {
            throw new IllegalStateException();
        }
        if (!(a1() instanceof m)) {
            throw new IllegalStateException();
        }
        this.f32267n = str;
        return this;
    }

    @Override // p229r6.c
    public p229r6.c V0(Number number) throws IOException {
        if (number == null) {
            return W();
        }
        if (!R()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        b1(new o(number));
        return this;
    }

    @Override // p229r6.c
    public p229r6.c W() throws IOException {
        b1(l.f47880a);
        return this;
    }

    @Override // p229r6.c
    public p229r6.c W0(String str) throws IOException {
        if (str == null) {
            return W();
        }
        b1(new o(str));
        return this;
    }

    @Override // p229r6.c
    public p229r6.c X0(boolean z10) throws IOException {
        b1(new o(Boolean.valueOf(z10)));
        return this;
    }

    public k Z0() {
        if (this.f32266m.isEmpty()) {
            return this.f32268o;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f32266m);
    }

    @Override // p229r6.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f32266m.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f32266m.add(f32265q);
    }

    @Override // p229r6.c
    public p229r6.c h() throws IOException {
        h hVar = new h();
        b1(hVar);
        this.f32266m.add(hVar);
        return this;
    }

    @Override // p229r6.c
    public p229r6.c i() throws IOException {
        m mVar = new m();
        b1(mVar);
        this.f32266m.add(mVar);
        return this;
    }

    @Override // p229r6.c, java.io.Flushable
    public void flush() throws IOException {
    }
}
