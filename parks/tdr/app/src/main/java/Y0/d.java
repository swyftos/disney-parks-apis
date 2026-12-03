package Y0;

import N0.C0574a;
import androidx.media3.exoplayer.T;
import androidx.media3.exoplayer.source.G;
import java.util.List;

/* JADX INFO: compiled from: CompositeSequenceableLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v5.t<a> f5262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5263b;

    /* JADX INFO: compiled from: CompositeSequenceableLoader.java */
    private static final class a implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G f5264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v5.t<Integer> f5265b;

        public a(G g5, List<Integer> list) {
            this.f5264a = g5;
            this.f5265b = v5.t.v(list);
        }

        @Override // androidx.media3.exoplayer.source.G
        public boolean a(T t5) {
            return this.f5264a.a(t5);
        }

        @Override // androidx.media3.exoplayer.source.G
        public long b() {
            return this.f5264a.b();
        }

        @Override // androidx.media3.exoplayer.source.G
        public boolean c() {
            return this.f5264a.c();
        }

        @Override // androidx.media3.exoplayer.source.G
        public long d() {
            return this.f5264a.d();
        }

        @Override // androidx.media3.exoplayer.source.G
        public void e(long j5) {
            this.f5264a.e(j5);
        }

        public v5.t<Integer> f() {
            return this.f5265b;
        }
    }

    public d(List<? extends G> list, List<List<Integer>> list2) {
        v5.t.a aVarS = v5.t.s();
        C0574a.a(list.size() == list2.size());
        for (int i5 = 0; i5 < list.size(); i5++) {
            aVarS.h(new a(list.get(i5), list2.get(i5)));
        }
        this.f5262a = aVarS.k();
        this.f5263b = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.G
    public boolean a(T t5) {
        boolean zA;
        boolean z4 = false;
        do {
            long jB = b();
            if (jB == Long.MIN_VALUE) {
                return z4;
            }
            zA = false;
            for (int i5 = 0; i5 < this.f5262a.size(); i5++) {
                long jB2 = ((a) this.f5262a.get(i5)).b();
                boolean z5 = jB2 != Long.MIN_VALUE && jB2 <= t5.f10216a;
                if (jB2 == jB || z5) {
                    zA |= ((a) this.f5262a.get(i5)).a(t5);
                }
            }
            z4 |= zA;
        } while (zA);
        return z4;
    }

    @Override // androidx.media3.exoplayer.source.G
    public long b() {
        long jMin = Long.MAX_VALUE;
        for (int i5 = 0; i5 < this.f5262a.size(); i5++) {
            long jB = ((a) this.f5262a.get(i5)).b();
            if (jB != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jB);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // androidx.media3.exoplayer.source.G
    public boolean c() {
        for (int i5 = 0; i5 < this.f5262a.size(); i5++) {
            if (((a) this.f5262a.get(i5)).c()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.G
    public long d() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i5 = 0; i5 < this.f5262a.size(); i5++) {
            a aVar = (a) this.f5262a.get(i5);
            long jD = aVar.d();
            if ((aVar.f().contains(1) || aVar.f().contains(2) || aVar.f().contains(4)) && jD != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jD);
            }
            if (jD != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jD);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f5263b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j5 = this.f5263b;
        return j5 != -9223372036854775807L ? j5 : jMin2;
    }

    @Override // androidx.media3.exoplayer.source.G
    public void e(long j5) {
        for (int i5 = 0; i5 < this.f5262a.size(); i5++) {
            ((a) this.f5262a.get(i5)).e(j5);
        }
    }
}
