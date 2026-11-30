package p004i1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.u;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0087\u0001\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015JK\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ[\u0010*\u001a\u00020)2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\u00072\b\b\u0002\u0010$\u001a\u00020\u00072\b\b\u0002\u0010%\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020\u00072\b\b\u0002\u0010'\u001a\u00020\u00162\b\b\u0002\u0010(\u001a\u00020\u0016H\u0007¢\u0006\u0004\b*\u0010+R\u0017\u0010/\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010.R\u0017\u00101\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b0\u0010.R\u0018\u00105\u001a\u00020\u0004*\u0002028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00109\u001a\u0002068G¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Li1/g7;", "", "<init>", "()V", "Li1/oc;", "b", "(Ln1/m;I)Li1/oc;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "labelColor", "iconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "c", "(JJJJJJJJJJJJLn1/m;III)Li1/oc;", "Lx3/h;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Li1/pc;", "d", "(FFFFFFLn1/m;II)Li1/pc;", "", "enabled", "selected", "borderColor", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "Landroidx/compose/foundation/t;", "a", "(ZZJJJJFFLn1/m;II)Landroidx/compose/foundation/t;", "F", "f", "()F", "Height", "getIconSize-D9Ej5fM", "IconSize", "Li1/e2;", "e", "(Li1/e2;)Li1/oc;", "defaultFilterChipColors", "Landroidx/compose/ui/graphics/x1;", "g", "(Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "shape", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/FilterChipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2969:1\n1#2:2970\n*E\n"})
public final class g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g7 f13434a = new g7();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float Height;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13437d = 0;

    static {
        x xVar = x.f18925a;
        Height = xVar.a();
        IconSize = xVar.v();
    }

    private g7() {
    }

    @NotNull
    public final BorderStroke a(boolean z5, boolean z6, long j6, long j7, long j8, long j9, float f6, float f7, @Nullable m mVar, int i6, int i7) {
        long jQ;
        long jN = (i7 & 4) != 0 ? h2.n(x.f18925a.t(), mVar, 6) : j6;
        long jI = (i7 & 8) != 0 ? i0.INSTANCE.i() : j7;
        if ((i7 & 16) != 0) {
            x xVar = x.f18925a;
            jQ = i0.q(h2.n(xVar.m(), mVar, 6), xVar.n(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jQ = j8;
        }
        long jI2 = (i7 & 32) != 0 ? i0.INSTANCE.i() : j9;
        float fU = (i7 & 64) != 0 ? x.f18925a.u() : f6;
        float fR = (i7 & 128) != 0 ? x.f18925a.r() : f7;
        if (w.P()) {
            w.Y(-1138342447, i6, -1, "androidx.compose.material3.FilterChipDefaults.filterChipBorder (Chip.kt:1409)");
        }
        if (!z5) {
            jN = z6 ? jI2 : jQ;
        } else if (z6) {
            jN = jI;
        }
        if (z6) {
            fU = fR;
        }
        BorderStroke borderStrokeA = u.a(fU, jN);
        if (w.P()) {
            w.X();
        }
        return borderStrokeA;
    }

    @NotNull
    public final oc b(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1743772077, i6, -1, "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1267)");
        }
        oc ocVarE = e(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return ocVarE;
    }

    @NotNull
    public final oc c(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, @Nullable m mVar, int i6, int i7, int i8) {
        long j18 = (i8 & 1) != 0 ? i0.INSTANCE.j() : j6;
        long j19 = (i8 & 2) != 0 ? i0.INSTANCE.j() : j7;
        long j20 = (i8 & 4) != 0 ? i0.INSTANCE.j() : j8;
        long j21 = (i8 & 8) != 0 ? i0.INSTANCE.j() : j9;
        long j22 = (i8 & 16) != 0 ? i0.INSTANCE.j() : j10;
        long j23 = (i8 & 32) != 0 ? i0.INSTANCE.j() : j11;
        long j24 = (i8 & 64) != 0 ? i0.INSTANCE.j() : j12;
        long j25 = (i8 & 128) != 0 ? i0.INSTANCE.j() : j13;
        long j26 = j18;
        long j27 = (i8 & 256) != 0 ? i0.INSTANCE.j() : j14;
        long j28 = (i8 & 512) != 0 ? i0.INSTANCE.j() : j15;
        long j29 = (i8 & 1024) != 0 ? i0.INSTANCE.j() : j16;
        long j30 = (i8 & 2048) != 0 ? i0.INSTANCE.j() : j17;
        if (w.P()) {
            w.Y(-1831479801, i6, i7, "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1302)");
        }
        oc ocVarB = e(z7.f15925a.a(mVar, 6)).b(j26, j19, j20, j20, j21, j22, j23, j24, j25, j27, j28, j29, j30);
        if (w.P()) {
            w.X();
        }
        return ocVarB;
    }

    @NotNull
    public final pc d(float f6, float f7, float f8, float f9, float f10, float f11, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = x.f18925a.j();
        }
        if ((i7 & 2) != 0) {
            f7 = x.f18925a.s();
        }
        if ((i7 & 4) != 0) {
            f8 = x.f18925a.p();
        }
        if ((i7 & 8) != 0) {
            f9 = x.f18925a.q();
        }
        if ((i7 & 16) != 0) {
            f10 = x.f18925a.i();
        }
        float f12 = f10;
        if ((i7 & 32) != 0) {
            f11 = f6;
        }
        if (w.P()) {
            w.Y(-757972185, i6, -1, "androidx.compose.material3.FilterChipDefaults.filterChipElevation (Chip.kt:1372)");
        }
        float f13 = f11;
        float f14 = f8;
        float f15 = f6;
        pc pcVar = new pc(f15, f7, f14, f9, f12, f13, null);
        if (w.P()) {
            w.X();
        }
        return pcVar;
    }

    @NotNull
    public final oc e(@NotNull ColorScheme colorScheme) {
        oc defaultFilterChipColorsCached = colorScheme.getDefaultFilterChipColorsCached();
        if (defaultFilterChipColorsCached != null) {
            return defaultFilterChipColorsCached;
        }
        i0.Companion companion = i0.INSTANCE;
        long jI = companion.i();
        x xVar = x.f18925a;
        oc ocVar = new oc(jI, h2.l(colorScheme, xVar.A()), h2.l(colorScheme, xVar.B()), h2.l(colorScheme, xVar.C()), companion.i(), i0.q(h2.l(colorScheme, xVar.c()), xVar.d(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, xVar.e()), xVar.f(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, xVar.g()), xVar.h(), 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, xVar.o()), i0.q(h2.l(colorScheme, xVar.k()), xVar.l(), 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, xVar.x()), h2.l(colorScheme, xVar.y()), h2.l(colorScheme, xVar.z()), null);
        colorScheme.u0(ocVar);
        return ocVar;
    }

    public final float f() {
        return Height;
    }

    @JvmName(name = "getShape")
    @NotNull
    public final x1 g(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1598643637, i6, -1, "androidx.compose.material3.FilterChipDefaults.<get-shape> (Chip.kt:1541)");
        }
        x1 x1VarI = vc.i(x.f18925a.b(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }
}
