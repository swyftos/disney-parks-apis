package Eb;

import java.io.IOException;
import java.io.OutputStream;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Eb.r, reason: from toString */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"LEb/r;", "LEb/y;", "Ljava/io/OutputStream;", "out", "LEb/B;", "timeout", "<init>", "(Ljava/io/OutputStream;LEb/B;)V", "LEb/d;", "source", "", "byteCount", "Lza/G;", "R0", "(LEb/d;J)V", "flush", "()V", "close", "()LEb/B;", "", "toString", "()Ljava/lang/String;", "a", "Ljava/io/OutputStream;", "b", "LEb/B;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class sink implements y {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final OutputStream out;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final B timeout;

    public sink(OutputStream out, B timeout) {
        C1346t.f(out, "out");
        C1346t.f(timeout, "timeout");
        this.out = out;
        this.timeout = timeout;
    }

    @Override // Eb.y
    public void R0(C0325d source, long byteCount) throws IOException {
        C1346t.f(source, "source");
        C0323b.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            this.timeout.f();
            v vVar = source.head;
            C1346t.c(vVar);
            int iMin = (int) Math.min(byteCount, vVar.limit - vVar.pos);
            this.out.write(vVar.data, vVar.pos, iMin);
            vVar.pos += iMin;
            long j = iMin;
            byteCount -= j;
            source.a1(source.getSize() - j);
            if (vVar.pos == vVar.limit) {
                source.head = vVar.b();
                w.b(vVar);
            }
        }
    }

    @Override // Eb.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
    }

    @Override // Eb.y, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // Eb.y
    /* JADX INFO: renamed from: timeout, reason: from getter */
    public B getTimeout() {
        return this.timeout;
    }

    public String toString() {
        return "sink(" + this.out + ')';
    }
}
