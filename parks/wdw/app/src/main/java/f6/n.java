package f6;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes13.dex */
public abstract class n implements l {
    protected l.a b;
    protected l.a c;
    private l.a d;
    private l.a e;
    private ByteBuffer f;
    private ByteBuffer g;
    private boolean h;

    public n() {
        ByteBuffer byteBuffer = l.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        l.a aVar = l.a.e;
        this.d = aVar;
        this.e = aVar;
        this.b = aVar;
        this.c = aVar;
    }

    @Override // f6.l
    public final l.a a(l.a aVar) throws l.c {
        this.d = aVar;
        this.e = e(aVar);
        return isActive() ? this.e : l.a.e;
    }

    @Override // f6.l
    public final void b(l.b bVar) {
        this.g = l.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        g(bVar);
    }

    protected final boolean d() {
        return this.g.hasRemaining();
    }

    protected abstract l.a e(l.a aVar) throws l.c;

    @Deprecated
    protected void f() {
    }

    @Override // f6.l
    @Deprecated
    public final void flush() {
        b(l.b.b);
    }

    protected void g(l.b bVar) {
        f();
    }

    @Override // f6.l
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.g;
        this.g = l.a;
        return byteBuffer;
    }

    protected void h() {
    }

    protected void i() {
    }

    @Override // f6.l
    public boolean isActive() {
        return this.e != l.a.e;
    }

    @Override // f6.l
    public boolean isEnded() {
        return this.h && this.g == l.a;
    }

    protected final ByteBuffer j(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // f6.l
    public final void queueEndOfStream() {
        this.h = true;
        h();
    }

    @Override // f6.l
    public final void reset() {
        ByteBuffer byteBuffer = l.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        l.a aVar = l.a.e;
        this.d = aVar;
        this.e = aVar;
        this.b = aVar;
        this.c = aVar;
        i();
    }
}
