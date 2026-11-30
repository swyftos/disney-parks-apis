package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lb1/s2;", "", "<init>", "()V", "Lb1/d0;", "a", "(Landroidx/compose/runtime/Composer;I)Lb1/d0;", "colors", "Lb1/z5;", "c", "(Landroidx/compose/runtime/Composer;I)Lb1/z5;", "typography", "Lb1/w3;", "b", "(Landroidx/compose/runtime/Composer;I)Lb1/w3;", "shapes", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,112:1\n75#2:113\n75#2:114\n75#2:115\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material/MaterialTheme\n*L\n98#1:113\n106#1:114\n110#1:115\n*E\n"})
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s2 f9692a = new s2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9693b = 0;

    private s2() {
    }

    @JvmName(name = "getColors")
    public final Colors a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1462282791, i6, -1, "androidx.compose.material.MaterialTheme.<get-colors> (MaterialTheme.kt:97)");
        }
        Colors colors = (Colors) composer.p(f0.g());
        if (d.P()) {
            d.X();
        }
        return colors;
    }

    @JvmName(name = "getShapes")
    public final Shapes b(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1586253541, i6, -1, "androidx.compose.material.MaterialTheme.<get-shapes> (MaterialTheme.kt:109)");
        }
        Shapes shapes = (Shapes) composer.p(y3.c());
        if (d.P()) {
            d.X();
        }
        return shapes;
    }

    @JvmName(name = "getTypography")
    public final Typography c(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1630198856, i6, -1, "androidx.compose.material.MaterialTheme.<get-typography> (MaterialTheme.kt:105)");
        }
        Typography typography = (Typography) composer.p(b6.e());
        if (d.P()) {
            d.X();
        }
        return typography;
    }
}
