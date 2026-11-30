package c7;

import android.util.SparseArray;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import e6.v;
import h6.c0;
import h6.q0;
import j7.m0;
import j7.n0;
import j7.q;
import j7.r;
import j7.s;
import j7.u0;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import m6.k2;

/* JADX INFO: loaded from: classes13.dex */
public final class d implements s, g {

    @Deprecated
    public static final c k = new c();
    private static final m0 l = new m0();
    private final q a;
    private final int b;
    private final androidx.media3.common.a c;
    private final SparseArray<b> d;
    private final InterfaceC0071d e;
    private boolean f;
    private g.b g;
    private long h;
    private n0 i;
    private androidx.media3.common.a[] j;

    private static final class b implements u0 {
        private final int a;
        private final int b;
        private final androidx.media3.common.a c;
        private final j7.o d;
        private final InterfaceC0071d e;
        public androidx.media3.common.a f;
        private u0 g;
        private long h;

        @Override // j7.u0
        public void a(c0 c0Var, int i, int i2) {
            ((u0) q0.i(this.g)).e(c0Var, i);
        }

        @Override // j7.u0
        public void c(long j, int i, int i2, int i3, u0.a aVar) {
            long j2 = this.h;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.g = this.d;
            }
            ((u0) q0.i(this.g)).c(j, i, i2, i3, aVar);
        }

        @Override // j7.u0
        public void d(androidx.media3.common.a aVar) {
            this.f = this.e.a(aVar, this.c);
            ((u0) q0.i(this.g)).d(this.f);
        }

        @Override // j7.u0
        public int f(e6.h hVar, int i, boolean z, int i2) throws IOException {
            return ((u0) q0.i(this.g)).g(hVar, i, z);
        }

        public void h(g.b bVar, long j) {
            if (bVar == null) {
                this.g = this.d;
                return;
            }
            this.h = j;
            u0 u0VarTrack = bVar.track(this.a, this.b);
            this.g = u0VarTrack;
            androidx.media3.common.a aVar = this.f;
            if (aVar != null) {
                u0VarTrack.d(aVar);
            }
        }

        private b(int i, int i2, androidx.media3.common.a aVar, InterfaceC0071d interfaceC0071d) {
            this.a = i;
            this.b = i2;
            this.c = aVar;
            this.d = new j7.o();
            this.e = interfaceC0071d;
        }
    }

    public static final class c implements g.a {
        private g8.s.a a = new g8.h();
        private boolean b;
        private int c;

        @Override // c7.g.a
        public androidx.media3.common.a d(androidx.media3.common.a aVar) {
            String str;
            if (!this.b || !this.a.a(aVar)) {
                return aVar;
            }
            androidx.media3.common.a.b bVarY = aVar.b().y0("application/x-media3-cues").Y(this.a.b(aVar));
            StringBuilder sb = new StringBuilder();
            sb.append(aVar.o);
            if (aVar.k != null) {
                str = " " + aVar.k;
            } else {
                str = ResidentOffersDataFactory.EMPTY_STRING;
            }
            sb.append(str);
            return bVarY.U(sb.toString()).C0(Long.MAX_VALUE).P();
        }

        @Override // c7.g.a
        public g e(int i, androidx.media3.common.a aVar, boolean z, List<androidx.media3.common.a> list, u0 u0Var, k2 k2Var) {
            q hVar;
            String str = aVar.n;
            if (!v.s(str)) {
                if (v.r(str)) {
                    hVar = new b8.e(this.a, this.b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    hVar = new r7.a(1);
                } else if (Objects.equals(str, "image/png")) {
                    hVar = new f8.a();
                } else {
                    int i2 = z ? 4 : 0;
                    if (!this.b) {
                        i2 |= 32;
                    }
                    hVar = new d8.h(this.a, i2 | d8.h.j(this.c), null, null, list, u0Var);
                }
            } else {
                if (!this.b) {
                    return null;
                }
                hVar = new g8.o(this.a.c(aVar), aVar);
            }
            return new d(hVar, i, aVar);
        }

        @Override // c7.g.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public c b(boolean z) {
            this.b = z;
            return this;
        }

        @Override // c7.g.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public c c(int i) {
            this.c = i;
            return this;
        }

        @Override // c7.g.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public c a(g8.s.a aVar) {
            this.a = (g8.s.a) com.google.common.base.s.s(aVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: c7.d$d, reason: collision with other inner class name */
    public interface InterfaceC0071d {
        public static final InterfaceC0071d a = new InterfaceC0071d() { // from class: c7.e
            @Override // c7.d.InterfaceC0071d
            public final androidx.media3.common.a a(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
                return d.InterfaceC0071d.b(aVar, aVar2);
            }
        };

        static /* synthetic */ androidx.media3.common.a b(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
            return aVar2 != null ? aVar.i(aVar2) : aVar;
        }

        androidx.media3.common.a a(androidx.media3.common.a aVar, androidx.media3.common.a aVar2);
    }

    public d(q qVar, int i, androidx.media3.common.a aVar) {
        this(qVar, i, aVar, InterfaceC0071d.a);
    }

    @Override // c7.g
    public boolean a(r rVar) throws IOException {
        int iE = this.a.e(rVar, l);
        com.google.common.base.s.y(iE != 1);
        return iE == 0;
    }

    @Override // c7.g
    public void b(g.b bVar, long j, long j2) {
        this.g = bVar;
        this.h = j2;
        if (!this.f) {
            this.a.b(this);
            if (j != -9223372036854775807L) {
                this.a.seek(0L, j);
            }
            this.f = true;
            return;
        }
        q qVar = this.a;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        qVar.seek(0L, j);
        for (int i = 0; i < this.d.size(); i++) {
            this.d.valueAt(i).h(bVar, j2);
        }
    }

    @Override // j7.s
    public void e(n0 n0Var) {
        this.i = n0Var;
    }

    @Override // j7.s
    public void endTracks() {
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[this.d.size()];
        for (int i = 0; i < this.d.size(); i++) {
            aVarArr[i] = (androidx.media3.common.a) com.google.common.base.s.s(this.d.valueAt(i).f);
        }
        this.j = aVarArr;
    }

    @Override // c7.g
    public j7.g getChunkIndex() {
        n0 n0Var = this.i;
        if (n0Var instanceof j7.g) {
            return (j7.g) n0Var;
        }
        if (n0Var instanceof j7.i) {
            return ((j7.i) n0Var).getChunkIndex();
        }
        return null;
    }

    @Override // c7.g
    public androidx.media3.common.a[] getSampleFormats() {
        return this.j;
    }

    @Override // c7.g
    public void release() {
        this.a.release();
    }

    @Override // j7.s
    public u0 track(int i, int i2) {
        b bVar = this.d.get(i);
        if (bVar != null) {
            return bVar;
        }
        com.google.common.base.s.y(this.j == null);
        b bVar2 = new b(i, i2, i2 == this.b ? this.c : null, this.e);
        bVar2.h(this.g, this.h);
        this.d.put(i, bVar2);
        return bVar2;
    }

    public d(q qVar, int i, androidx.media3.common.a aVar, InterfaceC0071d interfaceC0071d) {
        this.a = qVar;
        this.b = i;
        this.c = aVar;
        this.d = new SparseArray<>();
        this.e = interfaceC0071d;
    }
}
