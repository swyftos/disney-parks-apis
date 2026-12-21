package p267u5;

import java.util.Comparator;
import p306x5.f;
import p306x5.h;

/* JADX INFO: renamed from: u5.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComparisonChain.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5167m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC5167m f55214a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC5167m f55215b = new b(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC5167m f55216c = new b(1);

    /* JADX INFO: renamed from: u5.m$a */
    /* JADX INFO: compiled from: ComparisonChain.java */
    class a extends AbstractC5167m {
        a() {
            super(null);
        }

        @Override // p267u5.AbstractC5167m
        public AbstractC5167m d(int i10, int i11) {
            return k(f.e(i10, i11));
        }

        @Override // p267u5.AbstractC5167m
        public AbstractC5167m e(long j10, long j11) {
            return k(h.a(j10, j11));
        }

        @Override // p267u5.AbstractC5167m
        public <T> AbstractC5167m f(T t10, T t11, Comparator<T> comparator) {
            return k(comparator.compare(t10, t11));
        }

        @Override // p267u5.AbstractC5167m
        public AbstractC5167m g(boolean z10, boolean z11) {
            return k(p306x5.a.a(z10, z11));
        }

        @Override // p267u5.AbstractC5167m
        public AbstractC5167m h(boolean z10, boolean z11) {
            return k(p306x5.a.a(z11, z10));
        }

        @Override // p267u5.AbstractC5167m
        public int i() {
            return 0;
        }

        AbstractC5167m k(int i10) {
            if (i10 < 0) {
                return AbstractC5167m.f55215b;
            }
            return i10 > 0 ? AbstractC5167m.f55216c : AbstractC5167m.f55214a;
        }
    }

    /* synthetic */ AbstractC5167m(a aVar) {
        this();
    }

    public static AbstractC5167m j() {
        return f55214a;
    }

    public abstract AbstractC5167m d(int i10, int i11);

    public abstract AbstractC5167m e(long j10, long j11);

    public abstract <T> AbstractC5167m f(T t10, T t11, Comparator<T> comparator);

    public abstract AbstractC5167m g(boolean z10, boolean z11);

    public abstract AbstractC5167m h(boolean z10, boolean z11);

    public abstract int i();

    private AbstractC5167m() {
    }

    /* JADX INFO: renamed from: u5.m$b */
    /* JADX INFO: compiled from: ComparisonChain.java */
    private static final class b extends AbstractC5167m {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f55217d;

        b(int i10) {
            super(null);
            this.f55217d = i10;
        }

        @Override // p267u5.AbstractC5167m
        public int i() {
            return this.f55217d;
        }

        @Override // p267u5.AbstractC5167m
        public AbstractC5167m d(int i10, int i11) {
            return this;
        }

        @Override // p267u5.AbstractC5167m
        public AbstractC5167m e(long j10, long j11) {
            return this;
        }

        @Override // p267u5.AbstractC5167m
        public AbstractC5167m g(boolean z10, boolean z11) {
            return this;
        }

        @Override // p267u5.AbstractC5167m
        public AbstractC5167m h(boolean z10, boolean z11) {
            return this;
        }

        @Override // p267u5.AbstractC5167m
        public <T> AbstractC5167m f(T t10, T t11, Comparator<T> comparator) {
            return this;
        }
    }
}
