package com.disney.wdpro.opp.dine.mvvm.core.theme;

import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.v1;
import c1.b4;
import c1.l0;
import c1.n0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import j2.g;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.m;
import n1.w3;
import n3.a0;
import n3.e0;
import n3.z;
import nq.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.e;
import u3.a;
import u3.h;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import x3.w;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\t\"\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\t\"\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\t\"\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\t\"\u0017\u0010\u0014\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\t\"\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0017\u0010\t\"\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001c\"\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "content", "MobileOrderTheme", "(Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Landroidx/compose/ui/graphics/i0;", "MediaStoryBackground", "J", "getMediaStoryBackground", "()J", "LoaderScreenBackground", "getLoaderScreenBackground", "LoaderScreenBackgroundTranslucent", "getLoaderScreenBackgroundTranslucent", "StoreBannerColorLeft", "getStoreBannerColorLeft", "StoreBannerColorRight", "getStoreBannerColorRight", "AlcoholWarningGradientStart", "getAlcoholWarningGradientStart", "AlcoholWarningGradientEnd", "getAlcoholWarningGradientEnd", "DisneyUnevenCurrencyTextColor", "getDisneyUnevenCurrencyTextColor", "Lj3/g3;", "DisneyUnevenCurrencyTextStyleBig", "Lj3/g3;", "getDisneyUnevenCurrencyTextStyleBig", "()Lj3/g3;", "DisneyUnevenCurrencyTextStyleSmall", "getDisneyUnevenCurrencyTextStyleSmall", "Lc1/l0;", "LightColorPalette", "Lc1/l0;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ThemeKt {
    private static final long DisneyUnevenCurrencyTextColor;

    @NotNull
    private static final g3 DisneyUnevenCurrencyTextStyleBig;

    @NotNull
    private static final g3 DisneyUnevenCurrencyTextStyleSmall;

    @NotNull
    private static final l0 LightColorPalette;
    private static final long MediaStoryBackground = k0.d(4280034633L);
    private static final long LoaderScreenBackground = k0.d(4294967295L);
    private static final long LoaderScreenBackgroundTranslucent = k0.d(3187671039L);
    private static final long StoreBannerColorLeft = k0.d(4278864801L);
    private static final long StoreBannerColorRight = k0.d(4286071751L);
    private static final long AlcoholWarningGradientStart = k0.d(4279982754L);
    private static final long AlcoholWarningGradientEnd = k0.d(4283834491L);

    static {
        long jD = k0.d(4280630102L);
        DisneyUnevenCurrencyTextColor = jD;
        DisneyUnevenCurrencyTextStyleBig = new g3(jD, w.i(20), (e0) null, (z) null, (a0) null, c.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        DisneyUnevenCurrencyTextStyleSmall = new g3(jD, w.i(16), (e0) null, (z) null, (a0) null, c.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777180, (DefaultConstructorMarker) null);
        LightColorPalette = n0.j(nq.a.B(), nq.a.C(), nq.a.d(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4088, (Object) null);
    }

    public static final void MobileOrderTheme(@NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i) {
        int i2;
        final Function2<? super m, ? super Integer, Unit> function3;
        Intrinsics.checkNotNullParameter(function2, "content");
        m mVarA = mVar.A(1779290607);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1779290607, i2, -1, "com.disney.wdpro.opp.dine.mvvm.core.theme.MobileOrderTheme (Theme.kt:43)");
            }
            function3 = function2;
            b4.b(LightColorPalette, c.g(), ShapeKt.getShapes(), function3, mVarA, ((i2 << 9) & 7168) | 390, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function3 = function2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: q30.a
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.MobileOrderTheme$lambda$0(function3, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderTheme$lambda$0(Function2 function2, int i, m mVar, int i2) {
        MobileOrderTheme(function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final long getAlcoholWarningGradientEnd() {
        return AlcoholWarningGradientEnd;
    }

    public static final long getAlcoholWarningGradientStart() {
        return AlcoholWarningGradientStart;
    }

    public static final long getDisneyUnevenCurrencyTextColor() {
        return DisneyUnevenCurrencyTextColor;
    }

    @NotNull
    public static final g3 getDisneyUnevenCurrencyTextStyleBig() {
        return DisneyUnevenCurrencyTextStyleBig;
    }

    @NotNull
    public static final g3 getDisneyUnevenCurrencyTextStyleSmall() {
        return DisneyUnevenCurrencyTextStyleSmall;
    }

    public static final long getLoaderScreenBackground() {
        return LoaderScreenBackground;
    }

    public static final long getLoaderScreenBackgroundTranslucent() {
        return LoaderScreenBackgroundTranslucent;
    }

    public static final long getMediaStoryBackground() {
        return MediaStoryBackground;
    }

    public static final long getStoreBannerColorLeft() {
        return StoreBannerColorLeft;
    }

    public static final long getStoreBannerColorRight() {
        return StoreBannerColorRight;
    }
}
