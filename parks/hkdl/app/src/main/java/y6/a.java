package y6;

import androidx.media3.exoplayer.offline.j;
import androidx.media3.exoplayer.upstream.o;
import c6.g;
import c6.k;
import com.google.common.base.p;
import d6.c;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import x5.r;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends j<x6.a> {

    public static final class b extends j.b<x6.a> {
        public b(c.c cVar) {
            super(cVar, new x6.b());
        }

        @Override // androidx.media3.exoplayer.offline.k
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(r rVar) {
            return new a(rVar.a().i(t0.F(((r.h) p.s(rVar.b)).a)).a(), this.b, this.a, this.c, this.d, this.e, this.f);
        }

        @Override // androidx.media3.exoplayer.offline.k
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public b c(long j) {
            super.e(j);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.k
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b d(Executor executor) {
            super.f(executor);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.k
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public b b(long j) {
            super.g(j);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.offline.j
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public List<j.d> i(g gVar, x6.a aVar, boolean z) {
        ArrayList arrayList = new ArrayList();
        long j = z ? 0L : this.a;
        long j2 = -9223372036854775807L;
        long j3 = z ? -9223372036854775807L : this.b;
        x6.a.b[] bVarArr = aVar.f;
        int length = bVarArr.length;
        int i = 0;
        while (i < length) {
            x6.a.b bVar = bVarArr[i];
            int i2 = 0;
            while (i2 < bVar.j.length) {
                int i3 = 0;
                while (i3 < bVar.k) {
                    long jE = bVar.e(i3);
                    if (jE + bVar.c(i3) > j) {
                        if (j3 != j2 && jE >= j + j3) {
                            break;
                        }
                        arrayList.add(new j.d(bVar.e(i3), new k(bVar.a(i2, i3))));
                    }
                    i3++;
                    j2 = -9223372036854775807L;
                }
                i2++;
                j2 = -9223372036854775807L;
            }
            i++;
            j2 = -9223372036854775807L;
        }
        return arrayList;
    }

    private a(r rVar, o.a<x6.a> aVar, c.c cVar, Executor executor, long j, long j2, long j3) {
        super(rVar, aVar, cVar, executor, j, j2, j3);
    }
}
