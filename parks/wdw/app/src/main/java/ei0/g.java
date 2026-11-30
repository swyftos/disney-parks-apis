package ei0;

import com.newrelic.com.google.gson.q;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends ii0.c {
    private static final Writer o = new a();
    private static final q p = new q("closed");
    private final List<com.newrelic.com.google.gson.k> l;
    private String m;
    private com.newrelic.com.google.gson.k n;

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

    public g() {
        super(o);
        this.l = new ArrayList();
        this.n = com.newrelic.com.google.gson.m.a;
    }

    private com.newrelic.com.google.gson.k h1() {
        List<com.newrelic.com.google.gson.k> list = this.l;
        return list.get(list.size() - 1);
    }

    private void j1(com.newrelic.com.google.gson.k kVar) {
        if (this.m != null) {
            if (!kVar.l() || M()) {
                ((com.newrelic.com.google.gson.n) h1()).q(this.m, kVar);
            }
            this.m = null;
            return;
        }
        if (this.l.isEmpty()) {
            this.n = kVar;
            return;
        }
        com.newrelic.com.google.gson.k kVarH1 = h1();
        if (!(kVarH1 instanceof com.newrelic.com.google.gson.h)) {
            throw new IllegalStateException();
        }
        ((com.newrelic.com.google.gson.h) kVarH1).q(kVar);
    }

    @Override // ii0.c
    public ii0.c E() throws IOException {
        com.newrelic.com.google.gson.n nVar = new com.newrelic.com.google.gson.n();
        j1(nVar);
        this.l.add(nVar);
        return this;
    }

    @Override // ii0.c
    public ii0.c H() throws IOException {
        if (this.l.isEmpty() || this.m != null) {
            throw new IllegalStateException();
        }
        if (!(h1() instanceof com.newrelic.com.google.gson.h)) {
            throw new IllegalStateException();
        }
        List<com.newrelic.com.google.gson.k> list = this.l;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // ii0.c
    public ii0.c H0(Boolean bool) throws IOException {
        if (bool == null) {
            return b0();
        }
        j1(new q(bool));
        return this;
    }

    @Override // ii0.c
    public ii0.c I0(Number number) throws IOException {
        if (number == null) {
            return b0();
        }
        if (!U()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        j1(new q(number));
        return this;
    }

    @Override // ii0.c
    public ii0.c K() throws IOException {
        if (this.l.isEmpty() || this.m != null) {
            throw new IllegalStateException();
        }
        if (!(h1() instanceof com.newrelic.com.google.gson.n)) {
            throw new IllegalStateException();
        }
        List<com.newrelic.com.google.gson.k> list = this.l;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // ii0.c
    public ii0.c L0(String str) throws IOException {
        if (str == null) {
            return b0();
        }
        j1(new q(str));
        return this;
    }

    @Override // ii0.c
    public ii0.c N0(boolean z) throws IOException {
        j1(new q(Boolean.valueOf(z)));
        return this;
    }

    @Override // ii0.c
    public ii0.c V(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.l.isEmpty() || this.m != null) {
            throw new IllegalStateException();
        }
        if (!(h1() instanceof com.newrelic.com.google.gson.n)) {
            throw new IllegalStateException();
        }
        this.m = str;
        return this;
    }

    @Override // ii0.c
    public ii0.c b0() throws IOException {
        j1(com.newrelic.com.google.gson.m.a);
        return this;
    }

    @Override // ii0.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.l.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.l.add(p);
    }

    @Override // ii0.c, java.io.Flushable
    public void flush() throws IOException {
    }

    public com.newrelic.com.google.gson.k g1() {
        if (this.l.isEmpty()) {
            return this.n;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.l);
    }

    @Override // ii0.c
    public ii0.c q() throws IOException {
        com.newrelic.com.google.gson.h hVar = new com.newrelic.com.google.gson.h();
        j1(hVar);
        this.l.add(hVar);
        return this;
    }

    @Override // ii0.c
    public ii0.c z0(long j) throws IOException {
        j1(new q(Long.valueOf(j)));
        return this;
    }
}
