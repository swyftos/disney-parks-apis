package k6;

import androidx.media3.exoplayer.offline.j;
import androidx.media3.exoplayer.upstream.o;
import com.google.common.base.w;
import com.google.common.collect.l0;
import e7.g;
import i6.f;
import i6.h;
import j6.c;
import j6.d;
import j6.i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import x5.r;
import z5.g0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b extends j<c> {
    private final i6.b n;

    class a extends g0<g, IOException> {
        final /* synthetic */ c6.g h;
        final /* synthetic */ int i;
        final /* synthetic */ j6.j j;

        a(c6.g gVar, int i, j6.j jVar) {
            this.h = gVar;
            this.i = i;
            this.j = jVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public g d() throws IOException {
            return i6.g.b(this.h, this.i, this.j);
        }
    }

    /* JADX INFO: renamed from: k6.b$b, reason: collision with other inner class name */
    public static final class C0200b extends j.b<c> {
        public C0200b(d6.c.c cVar) {
            super(cVar, new d());
        }

        @Override // androidx.media3.exoplayer.offline.k
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b a(r rVar) {
            return new b(rVar, this.b, this.a, this.c, this.d, this.e, this.f, null);
        }

        @Override // androidx.media3.exoplayer.offline.k
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public C0200b c(long j) {
            super.e(j);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.k
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C0200b d(Executor executor) {
            super.f(executor);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.k
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public C0200b b(long j) {
            super.g(j);
            return this;
        }
    }

    /* synthetic */ b(r rVar, o.a aVar, d6.c.c cVar, Executor executor, long j, long j2, long j3, a aVar2) {
        this(rVar, aVar, cVar, executor, j, j2, j3);
    }

    public static /* synthetic */ g0 m(b bVar, c6.g gVar, int i, j6.j jVar) {
        bVar.getClass();
        return bVar.new a(gVar, i, jVar);
    }

    private void n(c6.g gVar, j6.a aVar, long j, long j2, boolean z, ArrayList<j.d> arrayList) throws InterruptedException, IOException {
        for (int i = 0; i < aVar.c.size(); i++) {
            j6.j jVar = aVar.c.get(i);
            try {
                try {
                    f fVarP = p(gVar, aVar.b, jVar, z);
                    if (fVarP == null) {
                        throw new s6.b("Missing segment index");
                    }
                    long jG = fVarP.g(j2);
                    if (jG == -1) {
                        throw new s6.b("Unbounded segment index");
                    }
                    String str = ((j6.b) t0.i(this.n.j(jVar.c))).a;
                    i iVarN = jVar.n();
                    if (iVarN != null) {
                        arrayList.add(o(jVar, str, j, iVarN));
                    }
                    i iVarM = jVar.m();
                    b bVar = this;
                    if (iVarM != null) {
                        arrayList.add(bVar.o(jVar, str, j, iVarM));
                    }
                    long j3 = bVar.a - j;
                    j6.j jVar2 = jVar;
                    String str2 = str;
                    long j4 = bVar.b;
                    long j5 = j4 != -9223372036854775807L ? j4 + j3 : -9223372036854775807L;
                    long jH = (z || j3 <= 0) ? fVarP.h() : fVarP.f(j3, j2);
                    long jH2 = (j5 == -9223372036854775807L || z || j5 >= j + j2) ? (fVarP.h() + jG) - 1 : fVarP.f(j5, j2);
                    while (true) {
                        long j10 = jH;
                        if (j10 <= jH2) {
                            j6.j jVar3 = jVar2;
                            String str3 = str2;
                            arrayList.add(bVar.o(jVar3, str3, j + fVarP.a(j10), fVarP.i(j10)));
                            jH = j10 + 1;
                            bVar = this;
                            jVar2 = jVar3;
                            str2 = str3;
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    if (!z) {
                        throw e;
                    }
                }
            } catch (IOException e2) {
                e = e2;
            }
        }
    }

    private j.d o(j6.j jVar, String str, long j, i iVar) {
        return new j.d(j, i6.g.a(jVar, str, iVar, 0, l0.n()));
    }

    private f p(final c6.g gVar, final int i, final j6.j jVar, boolean z) throws InterruptedException, IOException {
        f fVarL = jVar.l();
        if (fVarL != null) {
            return fVarL;
        }
        g gVar2 = (g) f(new w() { // from class: k6.a
            public final Object get() {
                return b.m(this.a, gVar, i, jVar);
            }
        }, z);
        if (gVar2 == null) {
            return null;
        }
        return new h(gVar2, jVar.d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.offline.j
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public List<j.d> i(c6.g gVar, c cVar, boolean z) throws InterruptedException, IOException {
        int i;
        ArrayList<j.d> arrayList = new ArrayList<>();
        int i2 = 0;
        while (i2 < cVar.e()) {
            j6.g gVarD = cVar.d(i2);
            long jU0 = t0.U0(gVarD.b);
            long jG = cVar.g(i2);
            if (jG != -9223372036854775807L) {
                i = i2;
                if (jU0 + jG <= this.a) {
                    continue;
                }
                i2 = i + 1;
            } else {
                i = i2;
            }
            long j = this.b;
            if (j != -9223372036854775807L && jU0 >= this.a + j) {
                break;
            }
            List<j6.a> list = gVarD.c;
            int i3 = 0;
            while (i3 < list.size()) {
                this.n(gVar, list.get(i3), jU0, jG, z, arrayList);
                i3++;
                this = this;
            }
            i2 = i + 1;
        }
        return arrayList;
    }

    private b(r rVar, o.a<c> aVar, d6.c.c cVar, Executor executor, long j, long j2, long j3) {
        super(rVar, aVar, cVar, executor, j, j2, j3);
        this.n = new i6.b();
    }
}
