package p6;

import android.net.Uri;
import com.google.common.base.s;
import com.google.common.collect.v0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class j {
    public final long a;
    public final androidx.media3.common.a b;
    public final v0<p6.b> c;
    public final long d;
    public final List<e> e;
    public final List<e> f;
    public final List<e> g;
    private final i h;

    public static class b extends j implements o6.f {
        final k.a i;

        public b(long j, androidx.media3.common.a aVar, List<p6.b> list, k.a aVar2, List<e> list2, List<e> list3, List<e> list4) {
            super(j, aVar, list, aVar2, list2, list3, list4);
            this.i = aVar2;
        }

        @Override // o6.f
        public boolean a() {
            return this.i.l();
        }

        @Override // o6.f
        public long b(long j, long j2) {
            return this.i.h(j, j2);
        }

        @Override // o6.f
        public long c(long j, long j2) {
            return this.i.d(j, j2);
        }

        @Override // o6.f
        public long d(long j, long j2) {
            return this.i.f(j, j2);
        }

        @Override // o6.f
        public long e(long j, long j2) {
            return this.i.i(j, j2);
        }

        @Override // o6.f
        public long f(long j) {
            return this.i.g(j);
        }

        @Override // o6.f
        public long g() {
            return this.i.e();
        }

        @Override // o6.f
        public long getTimeUs(long j) {
            return this.i.j(j);
        }

        @Override // o6.f
        public i h(long j) {
            return this.i.k(this, j);
        }

        @Override // o6.f
        public long i(long j, long j2) {
            return this.i.c(j, j2);
        }

        @Override // p6.j
        public String j() {
            return null;
        }

        @Override // p6.j
        public o6.f k() {
            return this;
        }

        @Override // p6.j
        public i l() {
            return null;
        }
    }

    public static class c extends j {
        public final Uri i;
        public final long j;
        private final String k;
        private final i l;
        private final m m;

        public c(long j, androidx.media3.common.a aVar, List<p6.b> list, k.e eVar, List<e> list2, List<e> list3, List<e> list4, String str, long j2) {
            super(j, aVar, list, eVar, list2, list3, list4);
            this.i = Uri.parse(list.get(0).a);
            i iVarC = eVar.c();
            this.l = iVarC;
            this.k = str;
            this.j = j2;
            this.m = iVarC != null ? null : new m(new i(null, 0L, j2));
        }

        @Override // p6.j
        public String j() {
            return this.k;
        }

        @Override // p6.j
        public o6.f k() {
            return this.m;
        }

        @Override // p6.j
        public i l() {
            return this.l;
        }
    }

    public static j n(long j, androidx.media3.common.a aVar, List<p6.b> list, k kVar, List<e> list2, List<e> list3, List<e> list4, String str) {
        if (kVar instanceof k.e) {
            return new c(j, aVar, list, (k.e) kVar, list2, list3, list4, str, -1L);
        }
        if (kVar instanceof k.a) {
            return new b(j, aVar, list, (k.a) kVar, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    public abstract String j();

    public abstract o6.f k();

    public abstract i l();

    public i m() {
        return this.h;
    }

    private j(long j, androidx.media3.common.a aVar, List<p6.b> list, k kVar, List<e> list2, List<e> list3, List<e> list4) {
        s.d(!list.isEmpty());
        this.a = j;
        this.b = aVar;
        this.c = v0.r(list);
        this.e = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f = list3;
        this.g = list4;
        this.h = kVar.a(this);
        this.d = kVar.b();
    }
}
