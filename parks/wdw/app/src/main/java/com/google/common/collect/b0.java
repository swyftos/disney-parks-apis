package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes34.dex */
public abstract class b0 {
    private static final b0 a = new a();
    private static final b0 b = new b(-1);
    private static final b0 c = new b(1);

    class a extends b0 {
        a() {
            super(null);
        }

        @Override // com.google.common.collect.b0
        public b0 d(int i, int i2) {
            return l(Integer.compare(i, i2));
        }

        @Override // com.google.common.collect.b0
        public b0 e(long j, long j2) {
            return l(Long.compare(j, j2));
        }

        @Override // com.google.common.collect.b0
        public b0 f(Comparable<?> comparable, Comparable<?> comparable2) {
            return l(comparable.compareTo(comparable2));
        }

        @Override // com.google.common.collect.b0
        public <T> b0 g(T t, T t2, Comparator<T> comparator) {
            return l(comparator.compare(t, t2));
        }

        @Override // com.google.common.collect.b0
        public b0 h(boolean z, boolean z2) {
            return l(Boolean.compare(z, z2));
        }

        @Override // com.google.common.collect.b0
        public b0 i(boolean z, boolean z2) {
            return l(Boolean.compare(z2, z));
        }

        @Override // com.google.common.collect.b0
        public int j() {
            return 0;
        }

        b0 l(int i) {
            if (i < 0) {
                return b0.b;
            }
            return i > 0 ? b0.c : b0.a;
        }
    }

    private static final class b extends b0 {
        final int d;

        b(int i) {
            super(null);
            this.d = i;
        }

        @Override // com.google.common.collect.b0
        public b0 d(int i, int i2) {
            return this;
        }

        @Override // com.google.common.collect.b0
        public b0 e(long j, long j2) {
            return this;
        }

        @Override // com.google.common.collect.b0
        public b0 f(Comparable<?> comparable, Comparable<?> comparable2) {
            return this;
        }

        @Override // com.google.common.collect.b0
        public <T> b0 g(T t, T t2, Comparator<T> comparator) {
            return this;
        }

        @Override // com.google.common.collect.b0
        public b0 h(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.b0
        public b0 i(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.b0
        public int j() {
            return this.d;
        }
    }

    /* synthetic */ b0(a aVar) {
        this();
    }

    public static b0 k() {
        return a;
    }

    public abstract b0 d(int i, int i2);

    public abstract b0 e(long j, long j2);

    public abstract b0 f(Comparable<?> comparable, Comparable<?> comparable2);

    public abstract <T> b0 g(T t, T t2, Comparator<T> comparator);

    public abstract b0 h(boolean z, boolean z2);

    public abstract b0 i(boolean z, boolean z2);

    public abstract int j();

    private b0() {
    }
}
