package z;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "v1", "Lz/o;", "a", "(F)Lz/o;", "v2", "Lz/p;", "b", "(FF)Lz/p;", "v3", "Lz/q;", "c", "(FFF)Lz/q;", "v4", "Lz/r;", "d", "(FFFF)Lz/r;", "Lz/s;", "T", "g", "(Lz/s;)Lz/s;", "e", "source", "", "f", "(Lz/s;Lz/s;)V", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t {
    public static final o a(float f6) {
        return new o(f6);
    }

    public static final p b(float f6, float f7) {
        return new p(f6, f7);
    }

    public static final q c(float f6, float f7, float f8) {
        return new q(f6, f7, f8);
    }

    public static final r d(float f6, float f7, float f8, float f9) {
        return new r(f6, f7, f8, f9);
    }

    public static final <T extends s> T e(T t6) {
        T t7 = (T) g(t6);
        int size = t7.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            t7.e(i6, t6.a(i6));
        }
        return t7;
    }

    public static final <T extends s> void f(T t6, T t7) {
        int size = t6.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            t6.e(i6, t7.a(i6));
        }
    }

    public static final <T extends s> T g(T t6) {
        T t7 = (T) t6.c();
        Intrinsics.checkNotNull(t7, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return t7;
    }
}
