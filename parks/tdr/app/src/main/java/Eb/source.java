package Eb;

import java.io.IOException;
import java.io.InputStream;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Eb.m, reason: from toString */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"LEb/m;", "LEb/A;", "Ljava/io/InputStream;", "input", "LEb/B;", "timeout", "<init>", "(Ljava/io/InputStream;LEb/B;)V", "LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "Lza/G;", "close", "()V", "()LEb/B;", "", "toString", "()Ljava/lang/String;", "a", "Ljava/io/InputStream;", "b", "LEb/B;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
class source implements A {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final InputStream input;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final B timeout;

    public source(InputStream input, B timeout) {
        C1346t.f(input, "input");
        C1346t.f(timeout, "timeout");
        this.input = input;
        this.timeout = timeout;
    }

    @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.input.close();
    }

    @Override // Eb.A
    public long read(C0325d sink, long byteCount) throws IOException {
        C1346t.f(sink, "sink");
        if (byteCount == 0) {
            return 0L;
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        try {
            this.timeout.f();
            v vVarE1 = sink.e1(1);
            int i = this.input.read(vVarE1.data, vVarE1.limit, (int) Math.min(byteCount, 8192 - vVarE1.limit));
            if (i != -1) {
                vVarE1.limit += i;
                long j = i;
                sink.a1(sink.getSize() + j);
                return j;
            }
            if (vVarE1.pos != vVarE1.limit) {
                return -1L;
            }
            sink.head = vVarE1.b();
            w.b(vVarE1);
            return -1L;
        } catch (AssertionError e) {
            if (n.c(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // Eb.A
    /* JADX INFO: renamed from: timeout, reason: from getter */
    public B getTimeout() {
        return this.timeout;
    }

    public String toString() {
        return "source(" + this.input + ')';
    }
}
