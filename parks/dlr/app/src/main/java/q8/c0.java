package q8;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.seos.access.apdu.ApduCommand;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c0 implements j7.q {
    public static final j7.v l = new j7.v() { // from class: q8.b0
        @Override // j7.v
        public final j7.q[] createExtractors() {
            return c0.a();
        }
    };
    private final h6.l0 a;
    private final SparseArray<a> b;
    private final h6.c0 c;
    private final a0 d;
    private boolean e;
    private boolean f;
    private boolean g;
    private long h;
    private z i;
    private j7.s j;
    private boolean k;

    private static final class a {
        private final m a;
        private final h6.l0 b;
        private final h6.b0 c = new h6.b0(new byte[64]);
        private boolean d;
        private boolean e;
        private boolean f;
        private int g;
        private long h;

        public a(m mVar, h6.l0 l0Var) {
            this.a = mVar;
            this.b = l0Var;
        }

        private void b() {
            this.c.r(8);
            this.d = this.c.g();
            this.e = this.c.g();
            this.c.r(6);
            this.g = this.c.h(8);
        }

        private void c() {
            this.h = 0L;
            if (this.d) {
                this.c.r(4);
                long jH = ((long) this.c.h(3)) << 30;
                this.c.r(1);
                long jH2 = jH | ((long) (this.c.h(15) << 15));
                this.c.r(1);
                long jH3 = jH2 | ((long) this.c.h(15));
                this.c.r(1);
                if (!this.f && this.e) {
                    this.c.r(4);
                    long jH4 = ((long) this.c.h(3)) << 30;
                    this.c.r(1);
                    long jH5 = jH4 | ((long) (this.c.h(15) << 15));
                    this.c.r(1);
                    long jH6 = jH5 | ((long) this.c.h(15));
                    this.c.r(1);
                    this.b.b(jH6);
                    this.f = true;
                }
                this.h = this.b.b(jH3);
            }
        }

        public void a(h6.c0 c0Var) throws e6.w {
            c0Var.u(this.c.a, 0, 3);
            this.c.p(0);
            b();
            c0Var.u(this.c.a, 0, this.g);
            this.c.p(0);
            c();
            this.a.packetStarted(this.h, 4);
            this.a.a(c0Var);
            this.a.c(false);
        }

        public void d() {
            this.f = false;
            this.a.seek();
        }
    }

    public c0() {
        this(new h6.l0(0L));
    }

    public static /* synthetic */ j7.q[] a() {
        return new j7.q[]{new c0()};
    }

    private void g(long j) {
        if (this.k) {
            return;
        }
        this.k = true;
        if (this.d.c() == -9223372036854775807L) {
            this.j.e(new j7.n0.b(this.d.c()));
            return;
        }
        z zVar = new z(this.d.d(), this.d.c(), j);
        this.i = zVar;
        this.j.e(zVar.b());
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        this.j = sVar;
    }

    @Override // j7.q
    public int e(j7.r rVar, j7.m0 m0Var) throws IOException {
        m nVar;
        com.google.common.base.s.s(this.j);
        long length = rVar.getLength();
        if (length != -1 && !this.d.e()) {
            return this.d.g(rVar, m0Var);
        }
        g(length);
        z zVar = this.i;
        if (zVar != null && zVar.d()) {
            return this.i.c(rVar, m0Var);
        }
        rVar.resetPeekPosition();
        long peekPosition = length != -1 ? length - rVar.getPeekPosition() : -1L;
        if ((peekPosition != -1 && peekPosition < 4) || !rVar.peekFully(this.c.f(), 0, 4, true)) {
            return -1;
        }
        this.c.f0(0);
        int iZ = this.c.z();
        if (iZ == 441) {
            return -1;
        }
        if (iZ == 442) {
            rVar.peekFully(this.c.f(), 0, 10);
            this.c.f0(9);
            rVar.skipFully((this.c.Q() & 7) + 14);
            return 0;
        }
        if (iZ == 443) {
            rVar.peekFully(this.c.f(), 0, 2);
            this.c.f0(0);
            rVar.skipFully(this.c.Y() + 6);
            return 0;
        }
        if (((iZ & (-256)) >> 8) != 1) {
            rVar.skipFully(1);
            return 0;
        }
        int i = iZ & ApduCommand.APDU_DATA_MAX_LENGTH;
        a aVar = this.b.get(i);
        if (!this.e) {
            if (aVar == null) {
                if (i == 189) {
                    nVar = new c("video/mp2p");
                    this.f = true;
                    this.h = rVar.getPosition();
                } else if ((iZ & 224) == 192) {
                    nVar = new t("video/mp2p");
                    this.f = true;
                    this.h = rVar.getPosition();
                } else if ((iZ & 240) == 224) {
                    nVar = new n("video/mp2p");
                    this.g = true;
                    this.h = rVar.getPosition();
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    nVar.b(this.j, new l0.d(i, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
                    aVar = new a(nVar, this.a);
                    this.b.put(i, aVar);
                }
            }
            if (rVar.getPosition() > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = true;
                this.j.endTracks();
            }
        }
        rVar.peekFully(this.c.f(), 0, 2);
        this.c.f0(0);
        int iY = this.c.Y() + 6;
        if (aVar == null) {
            rVar.skipFully(iY);
        } else {
            this.c.b0(iY);
            rVar.readFully(this.c.f(), 0, iY);
            this.c.f0(6);
            aVar.a(this.c);
            h6.c0 c0Var = this.c;
            c0Var.e0(c0Var.b());
        }
        return 0;
    }

    @Override // j7.q
    public boolean f(j7.r rVar) throws IOException {
        byte[] bArr = new byte[14];
        rVar.peekFully(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        rVar.advancePeekPosition(bArr[13] & 7);
        rVar.peekFully(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        boolean z = this.a.f() == -9223372036854775807L;
        if (!z) {
            long jD = this.a.d();
            z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
        }
        if (z) {
            this.a.i(j2);
        }
        z zVar = this.i;
        if (zVar != null) {
            zVar.h(j2);
        }
        for (int i = 0; i < this.b.size(); i++) {
            this.b.valueAt(i).d();
        }
    }

    public c0(h6.l0 l0Var) {
        this.a = l0Var;
        this.c = new h6.c0(RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT);
        this.b = new SparseArray<>();
        this.d = new a0();
    }
}
