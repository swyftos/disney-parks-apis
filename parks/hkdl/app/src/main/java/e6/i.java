package e6;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class i extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g.a<i> f12231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f12232f;

    public i(g.a<i> aVar) {
        this.f12231e = aVar;
    }

    @Override // e6.g, e6.a
    public void g() {
        super.g();
        ByteBuffer byteBuffer = this.f12232f;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // e6.g
    public void r() {
        this.f12231e.a(this);
    }
}
