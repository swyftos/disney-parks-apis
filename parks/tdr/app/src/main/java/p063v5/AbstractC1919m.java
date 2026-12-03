package p063v5;

import java.util.Comparator;
import p075y5.f;
import p075y5.h;

/* JADX INFO: renamed from: v5.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComparisonChain.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1919m {
    private static final AbstractC1919m a = new a();
    private static final AbstractC1919m b = new b(-1);
    private static final AbstractC1919m c = new b(1);

    /* JADX INFO: renamed from: v5.m$a */
    /* JADX INFO: compiled from: ComparisonChain.java */
    class a extends AbstractC1919m {
        a() {
            super(null);
        }

        @Override // p063v5.AbstractC1919m
        public AbstractC1919m d(int i, int i2) {
            return k(f.e(i, i2));
        }

        @Override // p063v5.AbstractC1919m
        public AbstractC1919m e(long j, long j2) {
            return k(h.a(j, j2));
        }

        @Override // p063v5.AbstractC1919m
        public <T> AbstractC1919m f(T t, T t2, Comparator<T> comparator) {
            return k(comparator.compare(t, t2));
        }

        @Override // p063v5.AbstractC1919m
        public AbstractC1919m g(boolean z, boolean z2) {
            return k(p075y5.a.a(z, z2));
        }

        @Override // p063v5.AbstractC1919m
        public AbstractC1919m h(boolean z, boolean z2) {
            return k(p075y5.a.a(z2, z));
        }

        @Override // p063v5.AbstractC1919m
        public int i() {
            return 0;
        }

        AbstractC1919m k(int i) {
            if (i < 0) {
                return AbstractC1919m.b;
            }
            return i > 0 ? AbstractC1919m.c : AbstractC1919m.a;
        }
    }

    /* synthetic */ AbstractC1919m(a aVar) {
        this();
    }

    public static AbstractC1919m j() {
        return a;
    }

    public abstract AbstractC1919m d(int i, int i2);

    public abstract AbstractC1919m e(long j, long j2);

    public abstract <T> AbstractC1919m f(T t, T t2, Comparator<T> comparator);

    public abstract AbstractC1919m g(boolean z, boolean z2);

    public abstract AbstractC1919m h(boolean z, boolean z2);

    public abstract int i();

    private AbstractC1919m() {
    }

    /* JADX INFO: renamed from: v5.m$b */
    /* JADX INFO: compiled from: ComparisonChain.java */
    private static final class b extends AbstractC1919m {
        final int d;

        b(int i) {
            super(null);
            this.d = i;
        }

        @Override // p063v5.AbstractC1919m
        public int i() {
            return this.d;
        }

        @Override // p063v5.AbstractC1919m
        public AbstractC1919m d(int i, int i2) {
            return this;
        }

        @Override // p063v5.AbstractC1919m
        public AbstractC1919m e(long j, long j2) {
            return this;
        }

        @Override // p063v5.AbstractC1919m
        public AbstractC1919m g(boolean z, boolean z2) {
            return this;
        }

        @Override // p063v5.AbstractC1919m
        public AbstractC1919m h(boolean z, boolean z2) {
            return this;
        }

        @Override // p063v5.AbstractC1919m
        public <T> AbstractC1919m f(T t, T t2, Comparator<T> comparator) {
            return this;
        }
    }
}
