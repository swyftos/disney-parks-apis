package p004i1;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.d0;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Li1/z7;", "", "<init>", "()V", "Li1/e2;", "a", "(Ln1/m;I)Li1/e2;", "colorScheme", "Li1/fj;", "e", "(Ln1/m;I)Li1/fj;", "typography", "Li1/tc;", "d", "(Ln1/m;I)Li1/tc;", "shapes", "Li1/r9;", "c", "(Ln1/m;I)Li1/r9;", "motionScheme", "Ln1/d0;", "b", "()Ln1/d0;", "LocalMotionScheme", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,234:1\n75#2:235\n75#2:236\n75#2:237\n75#2:238\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialTheme\n*L\n122#1:235\n130#1:236\n138#1:237\n142#1:238\n*E\n"})
public final class z7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final z7 f15925a = new z7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15926b = 0;

    private z7() {
    }

    @JvmName(name = "getColorScheme")
    @NotNull
    public final ColorScheme a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-561618718, i6, -1, "androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:121)");
        }
        ColorScheme colorScheme = (ColorScheme) mVar.l(h2.m());
        if (w.P()) {
            w.X();
        }
        return colorScheme;
    }

    @NotNull
    public final d0<r9> b() {
        return e8.f13180b;
    }

    @JvmName(name = "getMotionScheme")
    @NotNull
    public final r9 c(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-506613891, i6, -1, "androidx.compose.material3.MaterialTheme.<get-motionScheme> (MaterialTheme.kt:141)");
        }
        r9 r9Var = (r9) mVar.l(b());
        if (w.P()) {
            w.X();
        }
        return r9Var;
    }

    @JvmName(name = "getShapes")
    @NotNull
    public final Shapes d(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(419509830, i6, -1, "androidx.compose.material3.MaterialTheme.<get-shapes> (MaterialTheme.kt:137)");
        }
        Shapes shapes = (Shapes) mVar.l(vc.h());
        if (w.P()) {
            w.X();
        }
        return shapes;
    }

    @JvmName(name = "getTypography")
    @NotNull
    public final Typography e(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-942794935, i6, -1, "androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:129)");
        }
        Typography fjVar = (Typography) mVar.l(hj.d());
        if (w.P()) {
            w.X();
        }
        return fjVar;
    }
}
