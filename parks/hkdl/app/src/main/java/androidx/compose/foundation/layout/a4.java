package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0015\u0010\u000e\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u0010\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\"\u0015\u0010\u0012\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r\"\u0015\u0010\u0014\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r\"\u0015\u0010\u0016\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006\u0017"}, d2 = {"Li4/e;", "Landroidx/compose/foundation/layout/r1;", "g", "(Li4/e;)Landroidx/compose/foundation/layout/r1;", "insets", "", "name", "Landroidx/compose/foundation/layout/q3;", "a", "(Li4/e;Ljava/lang/String;)Landroidx/compose/foundation/layout/q3;", "Landroidx/compose/foundation/layout/s3$a;", "Landroidx/compose/foundation/layout/s3;", "b", "(Landroidx/compose/foundation/layout/s3$a;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/s3;", "displayCutout", "c", "navigationBars", "e", "statusBars", "f", "systemBars", "d", "safeDrawing", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a4 {
    public static final q3 a(i4.e eVar, String str) {
        return new q3(g(eVar), str);
    }

    @JvmName(name = "getDisplayCutout")
    public static final s3 b(s3.Companion companion, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1324817724, i6, -1, "androidx.compose.foundation.layout.<get-displayCutout> (WindowInsets.android.kt:150)");
        }
        e eVarD = u3.INSTANCE.d(composer, 6).getDisplayCutout();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return eVarD;
    }

    @JvmName(name = "getNavigationBars")
    public static final s3 c(s3.Companion companion, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1596175702, i6, -1, "androidx.compose.foundation.layout.<get-navigationBars> (WindowInsets.android.kt:178)");
        }
        e eVarF = u3.INSTANCE.d(composer, 6).getNavigationBars();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return eVarF;
    }

    @JvmName(name = "getSafeDrawing")
    public static final s3 d(s3.Companion companion, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-49441252, i6, -1, "androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:205)");
        }
        s3 s3VarG = u3.INSTANCE.d(composer, 6).getSafeDrawing();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return s3VarG;
    }

    @JvmName(name = "getStatusBars")
    public static final s3 e(s3.Companion companion, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-675090670, i6, -1, "androidx.compose.foundation.layout.<get-statusBars> (WindowInsets.android.kt:182)");
        }
        e eVarH = u3.INSTANCE.d(composer, 6).getStatusBars();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return eVarH;
    }

    @JvmName(name = "getSystemBars")
    public static final s3 f(s3.Companion companion, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-282936756, i6, -1, "androidx.compose.foundation.layout.<get-systemBars> (WindowInsets.android.kt:186)");
        }
        e eVarI = u3.INSTANCE.d(composer, 6).getSystemBars();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return eVarI;
    }

    public static final InsetsValues g(i4.e eVar) {
        return new InsetsValues(eVar.f17353a, eVar.f17354b, eVar.f17355c, eVar.f17356d);
    }
}
