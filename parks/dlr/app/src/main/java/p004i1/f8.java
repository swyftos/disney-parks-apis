package p004i1;

import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.a0;
import m1.t;
import m1.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\r\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u00020\u0004*\u00020\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u001d¨\u0006\u001f"}, d2 = {"Li1/f8;", "", "<init>", "()V", "Li1/g8;", "g", "(Ln1/m;I)Li1/g8;", "Lx3/h;", "b", "F", "f", "()F", "TonalElevation", "c", "d", "ShadowElevation", "Landroidx/compose/foundation/layout/s2;", "Landroidx/compose/foundation/layout/s2;", "()Landroidx/compose/foundation/layout/s2;", "DropdownMenuItemContentPadding", "Landroidx/compose/ui/graphics/x1;", "e", "(Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "a", "(Ln1/m;I)J", "containerColor", "Li1/e2;", "(Li1/e2;)Li1/g8;", "defaultMenuItemColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,535:1\n1#2:536\n113#3:537\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuDefaults\n*L\n256#1:537\n*E\n"})
public final class f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f8 f13232a = new f8();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TonalElevation = t.f18750a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ShadowElevation = a0.f18165a.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final s2 DropdownMenuItemContentPadding = p2.f(k8.f14022c, h.h(0));

    private f8() {
    }

    @JvmName(name = "getContainerColor")
    public final long a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1787427929, i6, -1, "androidx.compose.material3.MenuDefaults.<get-containerColor> (Menu.kt:193)");
        }
        long jN = h2.n(a0.f18165a.a(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @NotNull
    public final g8 b(@NotNull ColorScheme e2Var) {
        g8 g8VarJ = e2Var.getDefaultMenuItemColorsCached();
        if (g8VarJ != null) {
            return g8VarJ;
        }
        z zVar = z.f19084a;
        g8 g8Var = new g8(h2.l(e2Var, zVar.g()), h2.l(e2Var, zVar.h()), h2.l(e2Var, zVar.j()), i0.q(h2.l(e2Var, zVar.a()), zVar.b(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(e2Var, zVar.c()), zVar.d(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(e2Var, zVar.e()), zVar.f(), 0.0f, 0.0f, 0.0f, 14, null), null);
        e2Var.w0(g8Var);
        return g8Var;
    }

    @NotNull
    public final s2 c() {
        return DropdownMenuItemContentPadding;
    }

    public final float d() {
        return ShadowElevation;
    }

    @JvmName(name = "getShape")
    @NotNull
    public final x1 e(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(218702739, i6, -1, "androidx.compose.material3.MenuDefaults.<get-shape> (Menu.kt:189)");
        }
        x1 x1VarI = vc.i(a0.f18165a.c(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    public final float f() {
        return TonalElevation;
    }

    @NotNull
    public final g8 g(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1326531516, i6, -1, "androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:199)");
        }
        g8 g8VarB = b(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return g8VarB;
    }
}
