package x5;

import java.util.Objects;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f23149e = new b(0).e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f23150f = t0.F0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f23151g = t0.F0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f23152h = t0.F0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f23153i = t0.F0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23157d;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f23161d;

        public b(int i6) {
            this.f23158a = i6;
        }

        public k e() {
            com.google.common.base.p.d(this.f23159b <= this.f23160c);
            return new k(this);
        }

        public b f(int i6) {
            this.f23160c = i6;
            return this;
        }

        public b g(int i6) {
            this.f23159b = i6;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f23154a == kVar.f23154a && this.f23155b == kVar.f23155b && this.f23156c == kVar.f23156c && Objects.equals(this.f23157d, kVar.f23157d);
    }

    public int hashCode() {
        int i6 = (((((527 + this.f23154a) * 31) + this.f23155b) * 31) + this.f23156c) * 31;
        String str = this.f23157d;
        return i6 + (str == null ? 0 : str.hashCode());
    }

    private k(b bVar) {
        this.f23154a = bVar.f23158a;
        this.f23155b = bVar.f23159b;
        this.f23156c = bVar.f23160c;
        this.f23157d = bVar.f23161d;
    }
}
