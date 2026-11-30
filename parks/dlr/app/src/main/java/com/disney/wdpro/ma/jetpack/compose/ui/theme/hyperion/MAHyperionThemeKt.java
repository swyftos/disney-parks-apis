package com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion;

import c1.l0;
import c1.oa;
import c1.s6;
import c1.z3;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.h0;
import n1.m;
import n1.w;
import n1.w3;
import n1.x2;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lc1/l0;", "colors", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;", "typography", "Lc1/s6;", "shapes", "Lkotlin/Function0;", "", "content", "MAHyperionTheme", "(Lc1/l0;Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography;Lc1/s6;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "ma-jetpack-compose_release"}, k = BERTags.INTEGER, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class MAHyperionThemeKt {
    public static final void MAHyperionTheme(@Nullable l0 l0Var, @Nullable final MAHyperionTypography mAHyperionTypography, @Nullable s6 s6Var, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(function2, "content");
        m mVarA = mVar.A(1917168546);
        if ((i & 48) == 0) {
            i3 = (((i2 & 2) == 0 && mVarA.changed(mAHyperionTypography)) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1041) != 1040, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 1) != 0) {
                    l0Var = z3.a.a(mVarA, z3.b);
                    i3 &= -15;
                }
                if ((i2 & 2) != 0) {
                    mAHyperionTypography = MAHyperionTheme.INSTANCE.getTypography(mVarA, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    s6Var = z3.a.b(mVarA, z3.b);
                    i3 &= -897;
                }
            } else {
                mVarA.n();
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
            mVarA.H();
            if (w.P()) {
                w.Y(1917168546, i3, -1, "com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme (MAHyperionTheme.kt:17)");
            }
            h0.c(MAHyperionTypographyKt.getLocalHyperionTypography().d(mAHyperionTypography), v.e(-1064116126, true, new Function2() { // from class: gz.b
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionThemeKt.MAHyperionTheme$lambda$0(mAHyperionTypography, function2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final l0 l0Var2 = l0Var;
        final MAHyperionTypography mAHyperionTypography2 = mAHyperionTypography;
        final s6 s6Var2 = s6Var;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: gz.c
                public final Object invoke(Object obj, Object obj2) {
                    return MAHyperionThemeKt.MAHyperionTheme$lambda$1(l0Var2, mAHyperionTypography2, s6Var2, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionTheme$lambda$0(MAHyperionTypography mAHyperionTypography, Function2 function2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1064116126, i, -1, "com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme.<anonymous> (MAHyperionTheme.kt:22)");
            }
            oa.j(mAHyperionTypography.getAvenirRoman400(mVar, 0), function2, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAHyperionTheme$lambda$1(l0 l0Var, MAHyperionTypography mAHyperionTypography, s6 s6Var, Function2 function2, int i, int i2, m mVar, int i3) {
        MAHyperionTheme(l0Var, mAHyperionTypography, s6Var, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
