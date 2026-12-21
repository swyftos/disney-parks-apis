package X0;

import M0.C1466a;
import androidx.media3.exoplayer.T;
import androidx.media3.exoplayer.source.G;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: CompositeSequenceableLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC5173t<a> f13019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f13020b;

    /* JADX INFO: compiled from: CompositeSequenceableLoader.java */
    private static final class a implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G f13021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AbstractC5173t<Integer> f13022b;

        public a(G g10, List<Integer> list) {
            this.f13021a = g10;
            this.f13022b = AbstractC5173t.v(list);
        }

        @Override // androidx.media3.exoplayer.source.G
        public boolean a(T t10) {
            return this.f13021a.a(t10);
        }

        @Override // androidx.media3.exoplayer.source.G
        public long b() {
            return this.f13021a.b();
        }

        @Override // androidx.media3.exoplayer.source.G
        public boolean c() {
            return this.f13021a.c();
        }

        @Override // androidx.media3.exoplayer.source.G
        public long d() {
            return this.f13021a.d();
        }

        @Override // androidx.media3.exoplayer.source.G
        public void e(long j10) {
            this.f13021a.e(j10);
        }

        public AbstractC5173t<Integer> f() {
            return this.f13022b;
        }
    }

    public d(List<? extends G> list, List<List<Integer>> list2) {
        AbstractC5173t.a aVarS = AbstractC5173t.s();
        C1466a.a(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarS.a(new a(list.get(i10), list2.get(i10)));
        }
        this.f13019a = aVarS.k();
        this.f13020b = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.G
    public boolean a(T t10) {
        boolean zA;
        boolean z10 = false;
        do {
            long jB = b();
            if (jB == Long.MIN_VALUE) {
                return z10;
            }
            zA = false;
            for (int i10 = 0; i10 < this.f13019a.size(); i10++) {
                long jB2 = this.f13019a.get(i10).b();
                boolean z11 = jB2 != Long.MIN_VALUE && jB2 <= t10.f19568a;
                if (jB2 == jB || z11) {
                    zA |= this.f13019a.get(i10).a(t10);
                }
            }
            z10 |= zA;
        } while (zA);
        return z10;
    }

    @Override // androidx.media3.exoplayer.source.G
    public long b() {
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f13019a.size(); i10++) {
            long jB = this.f13019a.get(i10).b();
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
        for (int i10 = 0; i10 < this.f13019a.size(); i10++) {
            if (this.f13019a.get(i10).c()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.G
    public long d() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f13019a.size(); i10++) {
            a aVar = this.f13019a.get(i10);
            long jD = aVar.d();
            if ((aVar.f().contains(1) || aVar.f().contains(2) || aVar.f().contains(4)) && jD != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jD);
            }
            if (jD != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jD);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f13020b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f13020b;
        return j10 != -9223372036854775807L ? j10 : jMin2;
    }

    @Override // androidx.media3.exoplayer.source.G
    public void e(long j10) {
        for (int i10 = 0; i10 < this.f13019a.size(); i10++) {
            this.f13019a.get(i10).e(j10);
        }
    }
}
