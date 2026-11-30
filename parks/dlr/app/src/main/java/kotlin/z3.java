package kotlin;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lc1/z3;", "", "<init>", "()V", "Lc1/l0;", "a", "(Ln1/m;I)Lc1/l0;", "colors", "Lc1/qa;", "c", "(Ln1/m;I)Lc1/qa;", "typography", "Lc1/s6;", "b", "(Ln1/m;I)Lc1/s6;", "shapes", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,112:1\n75#2:113\n75#2:114\n75#2:115\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialTheme\n*L\n98#1:113\n106#1:114\n110#1:115\n*E\n"})
public final class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final z3 f10204a = new z3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10205b = 0;

    private z3() {
    }

    @JvmName(name = "getColors")
    @NotNull
    public final Colors a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1462282791, i6, -1, "androidx.compose.material.MaterialTheme.<get-colors> (MaterialTheme.kt:97)");
        }
        Colors colors = (Colors) mVar.l(n0.g());
        if (w.P()) {
            w.X();
        }
        return colors;
    }

    @JvmName(name = "getShapes")
    @NotNull
    public final Shapes b(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1586253541, i6, -1, "androidx.compose.material.MaterialTheme.<get-shapes> (MaterialTheme.kt:109)");
        }
        Shapes shapes = (Shapes) mVar.l(u6.c());
        if (w.P()) {
            w.X();
        }
        return shapes;
    }

    @JvmName(name = "getTypography")
    @NotNull
    public final Typography c(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1630198856, i6, -1, "androidx.compose.material.MaterialTheme.<get-typography> (MaterialTheme.kt:105)");
        }
        Typography typography = (Typography) mVar.l(sa.e());
        if (w.P()) {
            w.X();
        }
        return typography;
    }
}
