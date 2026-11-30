package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0015\u0010\u000e\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u0010\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\"\u0015\u0010\u0012\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r\"\u0015\u0010\u0014\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r\"\u0015\u0010\u0016\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r\"\u0015\u0010\u0018\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\r\"\u001e\u0010\u001e\u001a\u00020\u0019*\u00020\n8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lm4/e;", "Landroidx/compose/foundation/layout/s1;", "i", "(Lm4/e;)Landroidx/compose/foundation/layout/s1;", "insets", "", "name", "Landroidx/compose/foundation/layout/s3;", "a", "(Lm4/e;Ljava/lang/String;)Landroidx/compose/foundation/layout/s3;", "Landroidx/compose/foundation/layout/u3$a;", "Landroidx/compose/foundation/layout/u3;", "b", "(Landroidx/compose/foundation/layout/u3$a;Ln1/m;I)Landroidx/compose/foundation/layout/u3;", "displayCutout", "c", "ime", "d", "navigationBars", "f", "statusBars", "g", "systemBars", "e", "safeDrawing", "", "h", "(Landroidx/compose/foundation/layout/u3$a;Ln1/m;I)Z", "isImeVisible$annotations", "(Landroidx/compose/foundation/layout/u3$a;)V", "isImeVisible", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c4 {
    @NotNull
    public static final s3 a(@NotNull m4.e eVar, @NotNull String str) {
        return new s3(i(eVar), str);
    }

    @JvmName(name = "getDisplayCutout")
    @NotNull
    public static final u3 b(@NotNull u3.Companion companion, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(1324817724, i6, -1, "androidx.compose.foundation.layout.<get-displayCutout> (WindowInsets.android.kt:150)");
        }
        f fVarD = w3.INSTANCE.d(mVar, 6).getDisplayCutout();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return fVarD;
    }

    @JvmName(name = "getIme")
    @NotNull
    public static final u3 c(@NotNull u3.Companion companion, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-1466917860, i6, -1, "androidx.compose.foundation.layout.<get-ime> (WindowInsets.android.kt:162)");
        }
        f fVarE = w3.INSTANCE.d(mVar, 6).getIme();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return fVarE;
    }

    @JvmName(name = "getNavigationBars")
    @NotNull
    public static final u3 d(@NotNull u3.Companion companion, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(1596175702, i6, -1, "androidx.compose.foundation.layout.<get-navigationBars> (WindowInsets.android.kt:178)");
        }
        f fVarF = w3.INSTANCE.d(mVar, 6).getNavigationBars();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return fVarF;
    }

    @JvmName(name = "getSafeDrawing")
    @NotNull
    public static final u3 e(@NotNull u3.Companion companion, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-49441252, i6, -1, "androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:205)");
        }
        u3 u3VarG = w3.INSTANCE.d(mVar, 6).getSafeDrawing();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return u3VarG;
    }

    @JvmName(name = "getStatusBars")
    @NotNull
    public static final u3 f(@NotNull u3.Companion companion, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-675090670, i6, -1, "androidx.compose.foundation.layout.<get-statusBars> (WindowInsets.android.kt:182)");
        }
        f fVarH = w3.INSTANCE.d(mVar, 6).getStatusBars();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return fVarH;
    }

    @JvmName(name = "getSystemBars")
    @NotNull
    public static final u3 g(@NotNull u3.Companion companion, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-282936756, i6, -1, "androidx.compose.foundation.layout.<get-systemBars> (WindowInsets.android.kt:186)");
        }
        f fVarI = w3.INSTANCE.d(mVar, 6).getSystemBars();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return fVarI;
    }

    @JvmName(name = "isImeVisible")
    public static final boolean h(@NotNull u3.Companion companion, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-1873571424, i6, -1, "androidx.compose.foundation.layout.<get-isImeVisible> (WindowInsets.android.kt:289)");
        }
        boolean zF = w3.INSTANCE.d(mVar, 6).getIme().f();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return zF;
    }

    @NotNull
    public static final InsetsValues i(@NotNull m4.e eVar) {
        return new InsetsValues(eVar.f19367a, eVar.f19368b, eVar.f19369c, eVar.f19370d);
    }
}
