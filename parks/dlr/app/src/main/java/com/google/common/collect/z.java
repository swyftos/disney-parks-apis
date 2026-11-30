package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class z {
    private static final z a = new a();
    private static final z b = new b(-1);
    private static final z c = new b(1);

    class a extends z {
        a() {
            super(null);
        }

        @Override // com.google.common.collect.z
        public z d(int i, int i2) {
            return l(Integer.compare(i, i2));
        }

        @Override // com.google.common.collect.z
        public z e(long j, long j2) {
            return l(Long.compare(j, j2));
        }

        @Override // com.google.common.collect.z
        public z f(Comparable<?> comparable, Comparable<?> comparable2) {
            return l(comparable.compareTo(comparable2));
        }

        @Override // com.google.common.collect.z
        public <T> z g(T t, T t2, Comparator<T> comparator) {
            return l(comparator.compare(t, t2));
        }

        @Override // com.google.common.collect.z
        public z h(boolean z, boolean z2) {
            return l(Boolean.compare(z, z2));
        }

        @Override // com.google.common.collect.z
        public z i(boolean z, boolean z2) {
            return l(Boolean.compare(z2, z));
        }

        @Override // com.google.common.collect.z
        public int j() {
            return 0;
        }

        z l(int i) {
            if (i < 0) {
                return z.b;
            }
            return i > 0 ? z.c : z.a;
        }
    }

    private static final class b extends z {
        final int d;

        b(int i) {
            super(null);
            this.d = i;
        }

        @Override // com.google.common.collect.z
        public z d(int i, int i2) {
            return this;
        }

        @Override // com.google.common.collect.z
        public z e(long j, long j2) {
            return this;
        }

        @Override // com.google.common.collect.z
        public z f(Comparable<?> comparable, Comparable<?> comparable2) {
            return this;
        }

        @Override // com.google.common.collect.z
        public <T> z g(T t, T t2, Comparator<T> comparator) {
            return this;
        }

        @Override // com.google.common.collect.z
        public z h(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.z
        public z i(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.z
        public int j() {
            return this.d;
        }
    }

    /* synthetic */ z(a aVar) {
        this();
    }

    public static z k() {
        return a;
    }

    public abstract z d(int i, int i2);

    public abstract z e(long j, long j2);

    public abstract z f(Comparable<?> comparable, Comparable<?> comparable2);

    public abstract <T> z g(T t, T t2, Comparator<T> comparator);

    public abstract z h(boolean z, boolean z2);

    public abstract z i(boolean z, boolean z2);

    public abstract int j();

    private z() {
    }
}
