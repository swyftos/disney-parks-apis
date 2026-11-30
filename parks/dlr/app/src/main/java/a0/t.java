package a0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "v1", "La0/o;", "a", "(F)La0/o;", "v2", "La0/p;", "b", "(FF)La0/p;", "v3", "La0/q;", "c", "(FFF)La0/q;", "v4", "La0/r;", "d", "(FFFF)La0/r;", "La0/s;", "T", "g", "(La0/s;)La0/s;", "e", "source", "", "f", "(La0/s;La0/s;)V", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t {
    @NotNull
    public static final o a(float f6) {
        return new o(f6);
    }

    @NotNull
    public static final p b(float f6, float f7) {
        return new p(f6, f7);
    }

    @NotNull
    public static final q c(float f6, float f7, float f8) {
        return new q(f6, f7, f8);
    }

    @NotNull
    public static final r d(float f6, float f7, float f8, float f9) {
        return new r(f6, f7, f8, f9);
    }

    @NotNull
    public static final <T extends s> T e(@NotNull T t5) {
        T t6 = (T) g(t5);
        int size = t6.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            t6.e(i6, t5.a(i6));
        }
        return t6;
    }

    public static final <T extends s> void f(@NotNull T t5, @NotNull T t6) {
        int size = t5.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            t5.e(i6, t6.a(i6));
        }
    }

    @NotNull
    public static final <T extends s> T g(@NotNull T t5) {
        T t6 = (T) t5.c();
        Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return t6;
    }
}
