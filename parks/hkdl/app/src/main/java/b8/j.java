package b8;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class j extends e6.h<p, q, m> implements l {
    private final String o;

    class a extends q {
        a() {
        }

        public void r() {
            j.this.t(this);
        }
    }

    protected j(String str) {
        super(new p[2], new q[2]);
        this.o = str;
        w(BmLocated.HALF_TOP);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final m k(Throwable th2) {
        return new m("Unexpected decode error", th2);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    protected abstract k B(byte[] bArr, int i, boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final m l(p pVar, q qVar, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.common.base.p.s(((e6.f) pVar).d);
            qVar.s(((e6.f) pVar).f, B(byteBuffer.array(), byteBuffer.limit(), z), pVar.j);
            ((e6.g) qVar).d = false;
            return null;
        } catch (m e) {
            return e;
        }
    }

    @Override // b8.l
    public void f(long j) {
    }

    public final String getName() {
        return this.o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final p i() {
        return new p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final q j() {
        return new a();
    }
}
