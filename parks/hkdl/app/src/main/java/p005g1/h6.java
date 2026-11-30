package p005g1;

import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.material3.e;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import c2.k;
import h1.m1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lg1/h6;", "", "<init>", "()V", "", "expanded", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/r2;", "Landroidx/compose/foundation/layout/r2;", "getItemContentPadding", "()Landroidx/compose/foundation/layout/r2;", "ItemContentPadding", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1537:1\n75#2:1538\n75#2:1539\n75#2:1540\n75#2:1541\n75#2:1542\n75#2:1543\n113#3:1544\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuDefaults\n*L\n579#1:1538\n740#1:1539\n866#1:1540\n978#1:1541\n1089#1:1542\n1188#1:1543\n845#1:1544\n*E\n"})
public final class h6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h6 f13465a = new h6();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final r2 ItemContentPadding = o2.f(e.f4417a, h.h(0));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13467c = 0;

    private h6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(h6 h6Var, boolean z6, Modifier modifier, int i6, int i7, Composer composer, int i8) {
        h6Var.b(z6, modifier, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public final void b(final boolean z6, Modifier modifier, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(-1732824199);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.changed(modifier) ? 32 : 16;
        }
        if (composerD.g((i8 & 19) != 18, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (d.P()) {
                d.Y(-1732824199, i8, -1, "androidx.compose.material3.ExposedDropdownMenuDefaults.TrailingIcon (ExposedDropdownMenu.kt:511)");
            }
            k7.e(m1.f16244a.a(), null, k.a(modifier, z6 ? 180.0f : 0.0f), 0L, composerD, 48, 8);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        final Modifier modifier2 = modifier;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.g6
                public final Object invoke(Object obj, Object obj2) {
                    return h6.c(this.f13385a, z6, modifier2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
