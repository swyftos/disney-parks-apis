package com.disney.wdpro.ma.orion.compose.ui.common.banner;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.oa;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.banner.RetryBannerComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionRetryBannerModel;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionAssetWithBackgroundConfig;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.r0;
import u3.a;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import x2.d0;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionRetryBannerModel;", MMEConstants.ML_MODEL, "Landroidx/compose/ui/e;", "modifier", "", "RetryBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionRetryBannerModel;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "message", "retryCta", "Lkotlin/Function0;", "onClick", "", "addExtraSpace", "BannerBodyComposable", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;ZLn1/m;I)V", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "BannerCTAComposable", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "FillSpace", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRetryBannerComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetryBannerComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/banner/RetryBannerComposableKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,139:1\n99#2:140\n97#2,8:141\n106#2:179\n80#3,6:149\n87#3,3:164\n90#3,2:173\n94#3:178\n80#3,6:191\n87#3,3:206\n90#3,2:215\n94#3:232\n391#4,9:155\n400#4,3:175\n391#4,9:197\n400#4:217\n401#4,2:230\n4360#5,6:167\n4360#5,6:209\n113#6:180\n113#6:248\n87#7:181\n84#7,9:182\n94#7:233\n1282#8,6:218\n1282#8,6:224\n1282#8,6:241\n1574#9:234\n1394#9,6:235\n75#10:247\n60#11:249\n*S KotlinDebug\n*F\n+ 1 RetryBannerComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/banner/RetryBannerComposableKt\n*L\n42#1:140\n42#1:141,8\n42#1:179\n42#1:149,6\n42#1:164,3\n42#1:173,2\n42#1:178\n77#1:191,6\n77#1:206,3\n77#1:215,2\n77#1:232\n42#1:155,9\n42#1:175,3\n77#1:197,9\n77#1:217\n77#1:230,2\n42#1:167,6\n77#1:209,6\n78#1:180\n135#1:248\n77#1:181\n77#1:182,9\n77#1:233\n85#1:218,6\n95#1:224,6\n123#1:241,6\n116#1:234\n117#1:235,6\n134#1:247\n136#1:249\n*E\n"})
public final class RetryBannerComposableKt {
    private static final void BannerBodyComposable(final TextWithAccessibility textWithAccessibility, final TextWithAccessibility textWithAccessibility2, final TextWithAccessibility textWithAccessibility3, final Function0<Unit> function0, final boolean z, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(737079990);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(textWithAccessibility2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(textWithAccessibility3) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.t(z) ? 16384 : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (w.P()) {
                w.Y(737079990, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerBodyComposable (RetryBannerComposable.kt:75)");
            }
            e.a aVar = e.a;
            e eVarR = p2.r(aVar, h.h(10), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarR);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            String text = textWithAccessibility.getText();
            u3.j.a aVar3 = u3.j.b;
            int iF = aVar3.f();
            g3 bannerTitleTextStyle = BannerStateKt.getBannerTitleTextStyle();
            androidx.compose.ui.graphics.i0.a aVar4 = androidx.compose.ui.graphics.i0.b;
            g3 g3VarC = g3.c(bannerTitleTextStyle, aVar4.a(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777214, (Object) null);
            boolean zP = mVarA.P(textWithAccessibility);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: nz.c
                    public final Object invoke(Object obj) {
                        return RetryBannerComposableKt.BannerBodyComposable$lambda$0$0$0(textWithAccessibility, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            int i3 = i2;
            oa.l(text, g3.u.f(aVar, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(iF), 0L, 0, false, 0, 0, (Function1) null, g3VarC, mVarA, 0, 0, 65020);
            String text2 = textWithAccessibility2.getText();
            int iF2 = aVar3.f();
            g3 g3VarC2 = g3.c(BannerStateKt.getBannerMessageTextStyle(), aVar4.a(), 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777214, (Object) null);
            boolean zP2 = mVarA.P(textWithAccessibility2);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: nz.d
                    public final Object invoke(Object obj) {
                        return RetryBannerComposableKt.BannerBodyComposable$lambda$0$1$0(textWithAccessibility2, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            oa.l(text2, g3.u.f(aVar, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(iF2), 0L, 0, false, 0, 0, (Function1) null, g3VarC2, mVarA, 0, 0, 65020);
            mVarA = mVarA;
            BannerCTAComposable(textWithAccessibility3, function0, mVarA, (i3 >> 6) & 126);
            if (z) {
                mVarA.s(152048319);
                FillSpace(mVarA, 0);
            } else {
                mVarA.s(148113954);
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nz.e
                public final Object invoke(Object obj, Object obj2) {
                    return RetryBannerComposableKt.BannerBodyComposable$lambda$1(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, function0, z, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerBodyComposable$lambda$0$0$0(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerBodyComposable$lambda$0$1$0(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerBodyComposable$lambda$1(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Function0 function0, boolean z, int i, m mVar, int i2) {
        BannerBodyComposable(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, function0, z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void BannerCTAComposable(final TextWithAccessibility textWithAccessibility, final Function0<Unit> function0, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(813810550);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(813810550, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerCTAComposable (RetryBannerComposable.kt:113)");
            }
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW = bVar.w(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 12, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (n3.m) null, 8, (Object) null));
            try {
                bVar.n(textWithAccessibility.getText());
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                int i3 = i2;
                j3.e eVarX = bVar.x();
                boolean z = (i3 & 112) == 32;
                Object objN = mVarA.N();
                if (z || objN == m.a.a()) {
                    objN = new Function1() { // from class: nz.f
                        public final Object invoke(Object obj) {
                            return RetryBannerComposableKt.BannerCTAComposable$lambda$1$0(function0, ((Integer) obj).intValue());
                        }
                    };
                    mVarA.G(objN);
                }
                r0.d(eVarX, (e) null, (g3) null, false, 0, 0, (Function1) null, (Function1) objN, mVarA, 0, 126);
                if (w.P()) {
                    w.X();
                }
            } catch (Throwable th) {
                bVar.s(iW);
                throw th;
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nz.g
                public final Object invoke(Object obj, Object obj2) {
                    return RetryBannerComposableKt.BannerCTAComposable$lambda$2(textWithAccessibility, function0, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerCTAComposable$lambda$1$0(Function0 function0, int i) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerCTAComposable$lambda$2(TextWithAccessibility textWithAccessibility, Function0 function0, int i, m mVar, int i2) {
        BannerCTAComposable(textWithAccessibility, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void FillSpace(m mVar, final int i) {
        m mVarA = mVar.A(1041904807);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(1041904807, i, -1, "com.disney.wdpro.ma.orion.compose.ui.common.banner.FillSpace (RetryBannerComposable.kt:132)");
            }
            l3.a(p2.n(e.a, h.h(h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenHeightDp) / 4)), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nz.b
                public final Object invoke(Object obj, Object obj2) {
                    return RetryBannerComposableKt.FillSpace$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FillSpace$lambda$0(int i, m mVar, int i2) {
        FillSpace(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x0149  */
    /* JADX WARN: Code duplicated, block: B:48:0x014d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0157  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public static final void RetryBannerComposable(@NotNull final OrionRetryBannerModel orionRetryBannerModel, @Nullable e eVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        e eVar2;
        boolean z;
        final e eVar3;
        w3 w3VarC;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        Intrinsics.checkNotNullParameter(orionRetryBannerModel, MMEConstants.ML_MODEL);
        m mVarA2 = mVar.A(1097992594);
        if ((i & 6) == 0) {
            i3 = (mVarA2.P(orionRetryBannerModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (w.P()) {
                    w.Y(1097992594, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.common.banner.RetryBannerComposable (RetryBannerComposable.kt:38)");
                }
                e eVarF = i3.f(eVar3, 0.0f, 1, (Object) null);
                d0 d0VarB = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 6);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                e eVarE = c.e(mVarA2, eVarF);
                g.a aVar = g.k0;
                function0A = aVar.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                OrionWarningMessageIconKt.m276OrionAssetWithBackgroundComposable3JVO9M(e3.a.a(R.color.hyperion_violet_200, mVarA2, 0), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(OrionWarningMessageIconKt.ORION_WARNING_ICON, 0.0f, new MAColorType.MAResourceColor(R.color.hyperion_violet_900), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new OrionAssetWithBackgroundConfig(0.0f, 0.0f, 0.0f, 0.0f, null, 31, null), mVarA2, 0);
                BannerBodyComposable(orionRetryBannerModel.getHeader(), orionRetryBannerModel.getBody(), orionRetryBannerModel.getRetryLabel(), orionRetryBannerModel.getOnRetryClick(), orionRetryBannerModel.getAddExtraSpace(), mVarA2, 0);
                mVarA2 = mVarA2;
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: nz.h
                    public final Object invoke(Object obj, Object obj2) {
                        return RetryBannerComposableKt.RetryBannerComposable$lambda$1(orionRetryBannerModel, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = e.a;
            } else {
                eVar3 = eVar2;
            }
            if (w.P()) {
                w.Y(1097992594, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.common.banner.RetryBannerComposable (RetryBannerComposable.kt:38)");
            }
            e eVarF2 = i3.f(eVar3, 0.0f, 1, (Object) null);
            d0 d0VarB2 = c3.b(j.a.j(), b2.e.a.l(), mVarA2, 6);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            e eVarE2 = c.e(mVarA2, eVarF2);
            g.a aVar2 = g.k0;
            function0A = aVar2.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB2, aVar2.e());
            z4.b(mVarA, i0VarF2, aVar2.g());
            function2B = aVar2.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
            OrionWarningMessageIconKt.m276OrionAssetWithBackgroundComposable3JVO9M(e3.a.a(R.color.hyperion_violet_200, mVarA2, 0), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(OrionWarningMessageIconKt.ORION_WARNING_ICON, 0.0f, new MAColorType.MAResourceColor(R.color.hyperion_violet_900), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new OrionAssetWithBackgroundConfig(0.0f, 0.0f, 0.0f, 0.0f, null, 31, null), mVarA2, 0);
            BannerBodyComposable(orionRetryBannerModel.getHeader(), orionRetryBannerModel.getBody(), orionRetryBannerModel.getRetryLabel(), orionRetryBannerModel.getOnRetryClick(), orionRetryBannerModel.getAddExtraSpace(), mVarA2, 0);
            mVarA2 = mVarA2;
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nz.h
                public final Object invoke(Object obj, Object obj2) {
                    return RetryBannerComposableKt.RetryBannerComposable$lambda$1(orionRetryBannerModel, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RetryBannerComposable$lambda$1(OrionRetryBannerModel orionRetryBannerModel, e eVar, int i, int i2, m mVar, int i3) {
        RetryBannerComposable(orionRetryBannerModel, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
