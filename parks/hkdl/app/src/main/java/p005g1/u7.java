package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.x;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lg1/u7;", "", "<init>", "()V", "Lg1/a2;", "a", "(Landroidx/compose/runtime/Composer;I)Lg1/a2;", "colorScheme", "Lg1/xh;", "e", "(Landroidx/compose/runtime/Composer;I)Lg1/xh;", "typography", "Lg1/zb;", "d", "(Landroidx/compose/runtime/Composer;I)Lg1/zb;", "shapes", "Lg1/m9;", "c", "(Landroidx/compose/runtime/Composer;I)Lg1/m9;", "motionScheme", "Lk1/x;", "b", "()Lk1/x;", "LocalMotionScheme", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,234:1\n75#2:235\n75#2:236\n75#2:237\n75#2:238\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialTheme\n*L\n122#1:235\n130#1:236\n138#1:237\n142#1:238\n*E\n"})
public final class u7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u7 f14993a = new u7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f14994b = 0;

    private u7() {
    }

    @JvmName(name = "getColorScheme")
    public final ColorScheme a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-561618718, i6, -1, "androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:121)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.p(d2.m());
        if (d.P()) {
            d.X();
        }
        return colorScheme;
    }

    public final x<m9> b() {
        return z7.f15569b;
    }

    @JvmName(name = "getMotionScheme")
    public final m9 c(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-506613891, i6, -1, "androidx.compose.material3.MaterialTheme.<get-motionScheme> (MaterialTheme.kt:141)");
        }
        m9 m9Var = (m9) composer.p(b());
        if (d.P()) {
            d.X();
        }
        return m9Var;
    }

    @JvmName(name = "getShapes")
    public final Shapes d(Composer composer, int i6) {
        if (d.P()) {
            d.Y(419509830, i6, -1, "androidx.compose.material3.MaterialTheme.<get-shapes> (MaterialTheme.kt:137)");
        }
        Shapes shapes = (Shapes) composer.p(bc.h());
        if (d.P()) {
            d.X();
        }
        return shapes;
    }

    @JvmName(name = "getTypography")
    public final Typography e(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-942794935, i6, -1, "androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:129)");
        }
        Typography xhVar = (Typography) composer.p(zh.d());
        if (d.P()) {
            d.X();
        }
        return xhVar;
    }
}
