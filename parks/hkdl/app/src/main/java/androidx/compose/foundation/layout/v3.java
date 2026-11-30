package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\n*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u001a2\b\b\u0002\u0010\u0015\u001a\u00020\u001a2\b\b\u0002\u0010\u0016\u001a\u00020\u001a2\b\b\u0002\u0010\u0017\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/s3;", "insets", "k", "(Landroidx/compose/foundation/layout/s3;Landroidx/compose/foundation/layout/s3;)Landroidx/compose/foundation/layout/s3;", "i", "e", "Landroidx/compose/foundation/layout/z3;", "sides", "j", "(Landroidx/compose/foundation/layout/s3;I)Landroidx/compose/foundation/layout/s3;", "Landroidx/compose/foundation/layout/r2;", "g", "(Landroidx/compose/foundation/layout/s3;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/r2;", "Lu3/d;", "density", "h", "(Landroidx/compose/foundation/layout/s3;Lu3/d;)Landroidx/compose/foundation/layout/r2;", "f", "(Landroidx/compose/foundation/layout/r2;)Landroidx/compose/foundation/layout/s3;", "", "left", "top", "right", "bottom", "a", "(IIII)Landroidx/compose/foundation/layout/s3;", "Lu3/h;", "c", "(FFFF)Landroidx/compose/foundation/layout/s3;", "Landroidx/compose/foundation/layout/p0;", "Landroidx/compose/foundation/layout/p0;", "EmptyWindowInsets", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/WindowInsetsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n75#2:716\n113#3:717\n113#3:718\n113#3:719\n113#3:720\n*S KotlinDebug\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/WindowInsetsKt\n*L\n221#1:716\n255#1:717\n256#1:718\n257#1:719\n258#1:720\n*E\n"})
public final class v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Insets f3655a = new Insets(0, 0, 0, 0);

    public static final s3 a(int i6, int i7, int i8, int i9) {
        return new Insets(i6, i7, i8, i9);
    }

    public static /* synthetic */ s3 b(int i6, int i7, int i8, int i9, int i10, Object obj) {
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

    public static final s3 c(float f6, float f7, float f8, float f9) {
        return new Insets(f6, f7, f8, f9, null);
    }

    public static /* synthetic */ s3 d(float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = u3.h.h(0);
        }
        if ((i6 & 2) != 0) {
            f7 = u3.h.h(0);
        }
        if ((i6 & 4) != 0) {
            f8 = u3.h.h(0);
        }
        if ((i6 & 8) != 0) {
            f9 = u3.h.h(0);
        }
        return c(f6, f7, f8, f9);
    }

    public static final s3 e(s3 s3Var, s3 s3Var2) {
        return new a(s3Var, s3Var2);
    }

    public static final s3 f(r2 r2Var) {
        return new PaddingValues(r2Var);
    }

    public static final r2 g(s3 s3Var, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1485016250, i6, -1, "androidx.compose.foundation.layout.asPaddingValues (WindowInsets.kt:220)");
        }
        InsetsPaddingValues insetsPaddingValues = new InsetsPaddingValues(s3Var, (u3.d) composer.p(androidx.compose.ui.platform.g1.f()));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return insetsPaddingValues;
    }

    public static final r2 h(s3 s3Var, u3.d dVar) {
        return new InsetsPaddingValues(s3Var, dVar);
    }

    public static final s3 i(s3 s3Var, s3 s3Var2) {
        return new l0(s3Var, s3Var2);
    }

    public static final s3 j(s3 s3Var, int i6) {
        return new b2(s3Var, i6, null);
    }

    public static final s3 k(s3 s3Var, s3 s3Var2) {
        return new m3(s3Var, s3Var2);
    }
}
