package p005g1;

import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import j1.t;
import j1.y;
import j1.z;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\r\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u00020\u0004*\u00020\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u001d¨\u0006\u001f"}, d2 = {"Lg1/a8;", "", "<init>", "()V", "Lg1/b8;", "g", "(Landroidx/compose/runtime/Composer;I)Lg1/b8;", "Lu3/h;", "b", "F", "f", "()F", "TonalElevation", "c", "d", "ShadowElevation", "Landroidx/compose/foundation/layout/r2;", "Landroidx/compose/foundation/layout/r2;", "()Landroidx/compose/foundation/layout/r2;", "DropdownMenuItemContentPadding", "Landroidx/compose/ui/graphics/x1;", "e", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "a", "(Landroidx/compose/runtime/Composer;I)J", "containerColor", "Lg1/a2;", "(Lg1/a2;)Lg1/b8;", "defaultMenuItemColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,535:1\n1#2:536\n113#3:537\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuDefaults\n*L\n256#1:537\n*E\n"})
public final class a8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8 f12634a = new a8();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TonalElevation = t.f18131a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ShadowElevation = z.f18414a.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final r2 DropdownMenuItemContentPadding = o2.f(f8.f13246c, h.h(0));

    private a8() {
    }

    @JvmName(name = "getContainerColor")
    public final long a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1787427929, i6, -1, "androidx.compose.material3.MenuDefaults.<get-containerColor> (Menu.kt:193)");
        }
        long jN = d2.n(z.f18414a.a(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return jN;
    }

    public final b8 b(ColorScheme a2Var) {
        b8 b8VarI = a2Var.getDefaultMenuItemColorsCached();
        if (b8VarI != null) {
            return b8VarI;
        }
        y yVar = y.f18383a;
        b8 b8Var = new b8(d2.l(a2Var, yVar.g()), d2.l(a2Var, yVar.h()), d2.l(a2Var, yVar.j()), i0.p(d2.l(a2Var, yVar.a()), yVar.b(), 0.0f, 0.0f, 0.0f, 14, null), i0.p(d2.l(a2Var, yVar.c()), yVar.d(), 0.0f, 0.0f, 0.0f, 14, null), i0.p(d2.l(a2Var, yVar.e()), yVar.f(), 0.0f, 0.0f, 0.0f, 14, null), null);
        a2Var.s0(b8Var);
        return b8Var;
    }

    public final r2 c() {
        return DropdownMenuItemContentPadding;
    }

    public final float d() {
        return ShadowElevation;
    }

    @JvmName(name = "getShape")
    public final x1 e(Composer composer, int i6) {
        if (d.P()) {
            d.Y(218702739, i6, -1, "androidx.compose.material3.MenuDefaults.<get-shape> (Menu.kt:189)");
        }
        x1 x1VarI = bc.i(z.f18414a.c(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    public final float f() {
        return TonalElevation;
    }

    public final b8 g(Composer composer, int i6) {
        if (d.P()) {
            d.Y(1326531516, i6, -1, "androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:199)");
        }
        b8 b8VarB = b(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return b8VarB;
    }
}
