package androidx.compose.ui.graphics;

import android.graphics.BlendMode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/x;", "Landroid/graphics/BlendMode;", "a", "(I)Landroid/graphics/BlendMode;", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    @NotNull
    public static final BlendMode a(int i6) {
        x.Companion companion = x.INSTANCE;
        if (x.G(i6, companion.a())) {
            return BlendMode.CLEAR;
        }
        if (x.G(i6, companion.x())) {
            return BlendMode.SRC;
        }
        if (x.G(i6, companion.g())) {
            return BlendMode.DST;
        }
        if (x.G(i6, companion.B())) {
            return BlendMode.SRC_OVER;
        }
        if (x.G(i6, companion.k())) {
            return BlendMode.DST_OVER;
        }
        if (x.G(i6, companion.z())) {
            return BlendMode.SRC_IN;
        }
        if (x.G(i6, companion.i())) {
            return BlendMode.DST_IN;
        }
        if (x.G(i6, companion.A())) {
            return BlendMode.SRC_OUT;
        }
        if (x.G(i6, companion.j())) {
            return BlendMode.DST_OUT;
        }
        if (x.G(i6, companion.y())) {
            return BlendMode.SRC_ATOP;
        }
        if (x.G(i6, companion.h())) {
            return BlendMode.DST_ATOP;
        }
        if (x.G(i6, companion.C())) {
            return BlendMode.XOR;
        }
        if (x.G(i6, companion.t())) {
            return BlendMode.PLUS;
        }
        if (x.G(i6, companion.q())) {
            return BlendMode.MODULATE;
        }
        if (x.G(i6, companion.v())) {
            return BlendMode.SCREEN;
        }
        if (x.G(i6, companion.s())) {
            return BlendMode.OVERLAY;
        }
        if (x.G(i6, companion.e())) {
            return BlendMode.DARKEN;
        }
        if (x.G(i6, companion.o())) {
            return BlendMode.LIGHTEN;
        }
        if (x.G(i6, companion.d())) {
            return BlendMode.COLOR_DODGE;
        }
        if (x.G(i6, companion.c())) {
            return BlendMode.COLOR_BURN;
        }
        if (x.G(i6, companion.m())) {
            return BlendMode.HARD_LIGHT;
        }
        if (x.G(i6, companion.w())) {
            return BlendMode.SOFT_LIGHT;
        }
        if (x.G(i6, companion.f())) {
            return BlendMode.DIFFERENCE;
        }
        if (x.G(i6, companion.l())) {
            return BlendMode.EXCLUSION;
        }
        if (x.G(i6, companion.r())) {
            return BlendMode.MULTIPLY;
        }
        if (x.G(i6, companion.n())) {
            return BlendMode.HUE;
        }
        if (x.G(i6, companion.u())) {
            return BlendMode.SATURATION;
        }
        if (x.G(i6, companion.b())) {
            return BlendMode.COLOR;
        }
        return x.G(i6, companion.p()) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }
}
