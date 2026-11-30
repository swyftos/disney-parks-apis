package androidx.media3.exoplayer.hls;

import b7.b1;
import com.google.common.base.s;
import java.io.IOException;
import l6.w;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class i implements b1 {
    private final int a;
    private final m b;
    private int c = -1;

    public i(m mVar, int i) {
        this.b = mVar;
        this.a = i;
    }

    private boolean b() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    public void a() {
        s.d(this.c == -1);
        this.c = this.b.o(this.a);
    }

    public void c() {
        if (this.c != -1) {
            this.b.h0(this.a);
            this.c = -1;
        }
    }

    @Override // b7.b1
    public int e(w wVar, k6.f fVar, int i) {
        if (this.c == -3) {
            fVar.a(4);
            return -4;
        }
        if (b()) {
            return this.b.W(this.c, wVar, fVar, i);
        }
        return -3;
    }

    @Override // b7.b1
    public boolean isReady() {
        if (this.c != -3) {
            return b() && this.b.G(this.c);
        }
        return true;
    }

    @Override // b7.b1
    public void maybeThrowError() throws IOException {
        int i = this.c;
        if (i == -2) {
            throw new r6.j(this.b.getTrackGroups().b(this.a).a(0).o);
        }
        if (i == -1) {
            this.b.L();
        } else if (i != -3) {
            this.b.M(i);
        }
    }

    @Override // b7.b1
    public int skipData(long j) {
        if (b()) {
            return this.b.g0(this.c, j);
        }
        return 0;
    }
}
