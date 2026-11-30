package g8;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class j extends k6.h<p, q, m> implements l {
    private final String o;

    class a extends q {
        a() {
        }

        @Override // k6.g
        public void l() {
            j.this.p(this);
        }
    }

    protected j(String str) {
        super(new p[2], new q[2]);
        this.o = str;
        s(1024);
    }

    @Override // g8.l
    public void setPositionUs(long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k6.h
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final p e() {
        return new p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k6.h
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final q f() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k6.h
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final m g(Throwable th2) {
        return new m("Unexpected decode error", th2);
    }

    protected abstract k x(byte[] bArr, int i, boolean z) throws m;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k6.h
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final m h(p pVar, q qVar, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.common.base.s.s(pVar.d);
            qVar.o(pVar.f, x(byteBuffer.array(), byteBuffer.limit(), z), pVar.j);
            qVar.d = false;
            return null;
        } catch (m e) {
            return e;
        }
    }
}
