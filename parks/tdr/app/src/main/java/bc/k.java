package bc;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: UtilityFunctions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class k {
    private static final b a = new b();

    /* JADX INFO: compiled from: UtilityFunctions.java */
    private enum a implements Xb.d<Object, Boolean> {
        INSTANCE;

        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: UtilityFunctions.java */
    private static final class b<T0, T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements Callable, Xb.d<T0, R>, Xb.e<T0, T1, R>, Xb.f<R> {
        b() {
        }

        @Override // Xb.d
        public R a(T0 t0) {
            return null;
        }

        @Override // Xb.e
        public R b(T0 t0, T1 t1) {
            return null;
        }

        @Override // java.util.concurrent.Callable
        public R call() {
            return null;
        }

        @Override // Xb.f
        public R call(Object... objArr) {
            return null;
        }
    }

    public static <T> Xb.d<? super T, Boolean> a() {
        return a.INSTANCE;
    }
}
