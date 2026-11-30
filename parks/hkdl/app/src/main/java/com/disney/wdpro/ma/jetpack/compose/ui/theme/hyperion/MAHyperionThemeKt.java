package com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import b1.d0;
import b1.s2;
import b1.w3;
import b1.y5;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.google.ar.core.ImageMetadata;
import k1.b0;
import k1.d3;
import k1.h2;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lb1/d0;", "colors", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;", "typography", "Lb1/w3;", "shapes", "Lkotlin/Function0;", "", "content", "MAHyperionTheme", "(Lb1/d0;Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;Lb1/w3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public final class MAHyperionThemeKt {
    public static final void MAHyperionTheme(d0 d0Var, final MAHyperionTypography mAHyperionTypography, w3 w3Var, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer composerD = composer.D(1917168546);
        if ((i & 48) == 0) {
            i3 = (((i2 & 2) == 0 && composerD.changed(mAHyperionTypography)) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function2) ? 2048 : 1024;
        }
        if (composerD.g((i3 & 1041) != 1040, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 1) != 0) {
                    d0Var = s2.a.a(composerD, s2.b);
                    i3 &= -15;
                }
                if ((i2 & 2) != 0) {
                    mAHyperionTypography = MAHyperionTheme.INSTANCE.getTypography(composerD, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    w3Var = s2.a.b(composerD, s2.b);
                    i3 &= -897;
                }
            } else {
                composerD.r();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(1917168546, i3, -1, "com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme (MAHyperionTheme.kt:17)");
            }
            b0.c(MAHyperionTypographyKt.getLocalHyperionTypography().d(mAHyperionTypography), v.e(-1064116126, true, new Function2() { // from class: gx.b
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionThemeKt.MAHyperionTheme$lambda$0(mAHyperionTypography, function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, h2.i | 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        final d0 d0Var2 = d0Var;
        final MAHyperionTypography mAHyperionTypography2 = mAHyperionTypography;
        final w3 w3Var2 = w3Var;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gx.c
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionThemeKt.MAHyperionTheme$lambda$1(d0Var2, mAHyperionTypography2, w3Var2, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionTheme$lambda$0(MAHyperionTypography mAHyperionTypography, Function2 function2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-1064116126, i, -1, "com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme.<anonymous> (MAHyperionTheme.kt:22)");
            }
            y5.j(mAHyperionTypography.getAvenirRoman400(composer, 0), function2, composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionTheme$lambda$1(d0 d0Var, MAHyperionTypography mAHyperionTypography, w3 w3Var, Function2 function2, int i, int i2, Composer composer, int i3) {
        MAHyperionTheme(d0Var, mAHyperionTypography, w3Var, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
