package n6;

import android.net.Uri;
import androidx.media3.exoplayer.offline.j;
import androidx.media3.exoplayer.upstream.o;
import c6.g;
import c6.k;
import d6.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import o6.f;
import o6.h;
import o6.i;
import x5.r;
import z5.q0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends j<i> {

    public static final class b extends j.b<i> {
        public b(c.c cVar) {
            super(cVar, new o6.j());
        }

        @Override // androidx.media3.exoplayer.offline.k
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(r rVar) {
            return new a(rVar, this.b, this.a, this.c, this.d, this.e, this.f);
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

    private void m(List<Uri> list, List<k> list2) {
        for (int i = 0; i < list.size(); i++) {
            list2.add(j.g(list.get(i)));
        }
    }

    private void n(f fVar, f.C0228f c0228f, HashSet<Uri> hashSet, ArrayList<j.d> arrayList) {
        String str = fVar.a;
        long j = fVar.h + c0228f.e;
        String str2 = c0228f.g;
        if (str2 != null) {
            Uri uriG = q0.g(str, str2);
            if (hashSet.add(uriG)) {
                arrayList.add(new j.d(j, j.g(uriG)));
            }
        }
        arrayList.add(new j.d(j, new k(q0.g(str, c0228f.a), c0228f.i, c0228f.j)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.offline.j
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public List<j.d> i(g gVar, i iVar, boolean z) throws InterruptedException, IOException {
        Iterator it;
        ArrayList arrayList = new ArrayList();
        if (iVar instanceof h) {
            m(((h) iVar).d, arrayList);
        } else {
            arrayList.add(j.g(Uri.parse(iVar.a)));
        }
        ArrayList<j.d> arrayList2 = new ArrayList<>();
        HashSet<Uri> hashSet = new HashSet<>();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            k kVar = (k) it2.next();
            arrayList2.add(new j.d(0L, kVar));
            try {
                f fVar = (f) h(gVar, kVar, z);
                List<f.C0228f> list = fVar.r;
                long j = z == 0 ? this.a : 0L;
                long j2 = z ? -9223372036854775807L : this.b;
                f.C0228f c0228f = null;
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        it = it2;
                        break;
                    }
                    f.C0228f c0228f2 = list.get(i);
                    it = it2;
                    long j3 = fVar.h + c0228f2.e;
                    if (j3 + c0228f2.c > j) {
                        if (j2 != -9223372036854775807L && j3 >= j + j2) {
                            break;
                        }
                        f.C0228f c0228f3 = c0228f2.b;
                        if (c0228f3 != null && c0228f3 != c0228f) {
                            n(fVar, c0228f3, hashSet, arrayList2);
                            c0228f = c0228f3;
                        }
                        n(fVar, c0228f2, hashSet, arrayList2);
                    }
                    i++;
                    it2 = it;
                }
            } catch (IOException e) {
                it = it2;
                if (!z) {
                    throw e;
                }
            }
            it2 = it;
        }
        return arrayList2;
    }

    private a(r rVar, o.a<i> aVar, c.c cVar, Executor executor, long j, long j2, long j3) {
        super(rVar, aVar, cVar, executor, j, j2, j3);
    }
}
