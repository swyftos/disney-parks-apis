package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0000*\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017\u001a5\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00182\b\b\u0002\u0010\u0013\u001a\u00020\u00182\b\b\u0002\u0010\u0014\u001a\u00020\u00182\b\b\u0002\u0010\u0015\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/layout/u3;", "insets", "j", "(Landroidx/compose/foundation/layout/u3;Landroidx/compose/foundation/layout/u3;)Landroidx/compose/foundation/layout/u3;", "h", "e", "Landroidx/compose/foundation/layout/b4;", "sides", "i", "(Landroidx/compose/foundation/layout/u3;I)Landroidx/compose/foundation/layout/u3;", "Lx3/d;", "density", "Landroidx/compose/foundation/layout/s2;", "g", "(Landroidx/compose/foundation/layout/u3;Lx3/d;)Landroidx/compose/foundation/layout/s2;", "f", "(Landroidx/compose/foundation/layout/s2;)Landroidx/compose/foundation/layout/u3;", "", "left", "top", "right", "bottom", "a", "(IIII)Landroidx/compose/foundation/layout/u3;", "Lx3/h;", "c", "(FFFF)Landroidx/compose/foundation/layout/u3;", "Landroidx/compose/foundation/layout/q0;", "Landroidx/compose/foundation/layout/q0;", "EmptyWindowInsets", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/WindowInsetsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n75#2:716\n113#3:717\n113#3:718\n113#3:719\n113#3:720\n*S KotlinDebug\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/WindowInsetsKt\n*L\n221#1:716\n255#1:717\n256#1:718\n257#1:719\n258#1:720\n*E\n"})
public final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Insets f3859a = new Insets(0, 0, 0, 0);

    @NotNull
    public static final u3 a(int i6, int i7, int i8, int i9) {
        return new Insets(i6, i7, i8, i9);
    }

    public static /* synthetic */ u3 b(int i6, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = 0;
        }
        if ((i10 & 2) != 0) {
            i7 = 0;
        }
        if ((i10 & 4) != 0) {
            i8 = 0;
        }
        if ((i10 & 8) != 0) {
            i9 = 0;
        }
        return a(i6, i7, i8, i9);
    }

    @NotNull
    public static final u3 c(float f6, float f7, float f8, float f9) {
        return new Insets(f6, f7, f8, f9, null);
    }

    public static /* synthetic */ u3 d(float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.h(0);
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.h(0);
        }
        if ((i6 & 4) != 0) {
            f8 = x3.h.h(0);
        }
        if ((i6 & 8) != 0) {
            f9 = x3.h.h(0);
        }
        return c(f6, f7, f8, f9);
    }

    @NotNull
    public static final u3 e(@NotNull u3 u3Var, @NotNull u3 u3Var2) {
        return new a(u3Var, u3Var2);
    }

    @NotNull
    public static final u3 f(@NotNull s2 s2Var) {
        return new PaddingValues(s2Var);
    }

    @NotNull
    public static final s2 g(@NotNull u3 u3Var, @NotNull x3.d dVar) {
        return new InsetsPaddingValues(u3Var, dVar);
    }

    @NotNull
    public static final u3 h(@NotNull u3 u3Var, @NotNull u3 u3Var2) {
        return new m0(u3Var, u3Var2);
    }

    @NotNull
    public static final u3 i(@NotNull u3 u3Var, int i6) {
        return new c2(u3Var, i6, null);
    }

    @NotNull
    public static final u3 j(@NotNull u3 u3Var, @NotNull u3 u3Var2) {
        return new o3(u3Var, u3Var2);
    }
}
