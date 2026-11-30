package com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner;

import android.annotation.SuppressLint;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import c1.g0;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickType;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.RecommenderPremierPassBannerComposableKt;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.preview.RecommenderLLPremierBannerPreviewKt;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import e3.d;
import g3.u;
import java.util.List;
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
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u000f\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "lLPremierBannerItem", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "recommenderItemActions", "", "RecommenderPremierPassBannerComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;Ln1/m;II)V", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "premierBannerUIContent", "RecommenderPremierPassBannerContentComposable", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;Ln1/m;I)V", "RecommenderPremierPassBannerCTAComposable", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ln1/m;I)V", "PreviewRecommenderPremierPassBannerComposable", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ln1/m;I)V", "PreviewPremierPassBannerComposableWithPrimaryButton", "recommender-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPremierPassBannerComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPremierPassBannerComposable.kt\ncom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/RecommenderPremierPassBannerComposableKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,312:1\n70#2:313\n66#2,10:314\n77#2:453\n80#3,6:324\n87#3,3:339\n90#3,2:348\n80#3,6:362\n87#3,3:377\n90#3,2:386\n80#3,6:400\n87#3,3:415\n90#3,2:424\n94#3:444\n94#3:448\n94#3:452\n80#3,6:465\n87#3,3:480\n90#3,2:489\n80#3,6:502\n87#3,3:517\n90#3,2:526\n94#3:538\n94#3:545\n80#3,6:558\n87#3,3:573\n90#3,2:582\n80#3,6:608\n87#3,3:623\n90#3,2:632\n94#3:638\n94#3:642\n391#4,9:330\n400#4:350\n391#4,9:368\n400#4:388\n391#4,9:406\n400#4:426\n401#4,2:442\n401#4,2:446\n401#4,2:450\n391#4,9:471\n400#4:491\n391#4,9:508\n400#4:528\n401#4,2:536\n401#4,2:543\n391#4,9:564\n400#4:584\n391#4,9:614\n400#4:634\n401#4,2:636\n401#4,2:640\n4360#5,6:342\n4360#5,6:380\n4360#5,6:418\n4360#5,6:483\n4360#5,6:520\n4360#5,6:576\n4360#5,6:626\n113#6:351\n113#6:389\n113#6:427\n113#6:428\n113#6:429\n113#6:454\n113#6:535\n113#6:540\n113#6:541\n113#6:542\n113#6:547\n113#6:585\n113#6:635\n87#7:352\n84#7,9:353\n94#7:449\n87#7:492\n84#7,9:493\n94#7:539\n99#8:390\n96#8,9:391\n106#8:445\n99#8:455\n96#8,9:456\n106#8:546\n99#8:548\n96#8,9:549\n99#8:598\n96#8,9:599\n106#8:639\n106#8:643\n1282#9,6:430\n1282#9,6:436\n1282#9,6:529\n1282#9,6:586\n1282#9,6:592\n*S KotlinDebug\n*F\n+ 1 RecommenderPremierPassBannerComposable.kt\ncom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/RecommenderPremierPassBannerComposableKt\n*L\n71#1:313\n71#1:314,10\n71#1:453\n71#1:324,6\n71#1:339,3\n71#1:348,2\n85#1:362,6\n85#1:377,3\n85#1:386,2\n90#1:400,6\n90#1:415,3\n90#1:424,2\n90#1:444\n85#1:448\n71#1:452\n163#1:465,6\n163#1:480,3\n163#1:489,2\n168#1:502,6\n168#1:517,3\n168#1:526,2\n168#1:538\n163#1:545\n218#1:558,6\n218#1:573,3\n218#1:582,2\n253#1:608,6\n253#1:623,3\n253#1:632,2\n253#1:638\n218#1:642\n71#1:330,9\n71#1:350\n85#1:368,9\n85#1:388\n90#1:406,9\n90#1:426\n90#1:442,2\n85#1:446,2\n71#1:450,2\n163#1:471,9\n163#1:491\n168#1:508,9\n168#1:528\n168#1:536,2\n163#1:543,2\n218#1:564,9\n218#1:584\n253#1:614,9\n253#1:634\n253#1:636,2\n218#1:640,2\n71#1:342,6\n85#1:380,6\n90#1:418,6\n163#1:483,6\n168#1:520,6\n218#1:576,6\n253#1:626,6\n88#1:351\n93#1:389\n98#1:427\n112#1:428\n117#1:429\n166#1:454\n180#1:535\n200#1:540\n204#1:541\n205#1:542\n221#1:547\n239#1:585\n280#1:635\n85#1:352\n85#1:353,9\n85#1:449\n168#1:492\n168#1:493,9\n168#1:539\n90#1:390\n90#1:391,9\n90#1:445\n163#1:455\n163#1:456,9\n163#1:546\n218#1:548\n218#1:549,9\n253#1:598\n253#1:599,9\n253#1:639\n218#1:643\n119#1:430,6\n122#1:436,6\n170#1:529,6\n226#1:586,6\n255#1:592,6\n*E\n"})
public final class RecommenderPremierPassBannerComposableKt {
    public static final void PreviewPremierPassBannerComposableWithPrimaryButton(@NotNull UIRecommenderItem uIRecommenderItem, @Nullable m mVar, final int i) {
        int i2;
        final UIRecommenderItem uIRecommenderItem2;
        Intrinsics.checkNotNullParameter(uIRecommenderItem, "lLPremierBannerItem");
        m mVarA = mVar.A(1522230867);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(uIRecommenderItem) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1522230867, i2, -1, "com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.PreviewPremierPassBannerComposableWithPrimaryButton (RecommenderPremierPassBannerComposable.kt:305)");
            }
            uIRecommenderItem2 = uIRecommenderItem;
            RecommenderPremierPassBannerComposable(null, uIRecommenderItem2, RecommenderLLPremierBannerPreviewKt.getRecommenderLLPremierBannerItemActionsPreview(), mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            uIRecommenderItem2 = uIRecommenderItem;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u50.g
                public final Object invoke(Object obj, Object obj2) {
                    return RecommenderPremierPassBannerComposableKt.PreviewPremierPassBannerComposableWithPrimaryButton$lambda$0(uIRecommenderItem2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPremierPassBannerComposableWithPrimaryButton$lambda$0(UIRecommenderItem uIRecommenderItem, int i, m mVar, int i2) {
        PreviewPremierPassBannerComposableWithPrimaryButton(uIRecommenderItem, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewRecommenderPremierPassBannerComposable(@NotNull UIRecommenderItem uIRecommenderItem, @Nullable m mVar, final int i) {
        int i2;
        final UIRecommenderItem uIRecommenderItem2;
        Intrinsics.checkNotNullParameter(uIRecommenderItem, "lLPremierBannerItem");
        m mVarA = mVar.A(-595666552);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(uIRecommenderItem) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-595666552, i2, -1, "com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.PreviewRecommenderPremierPassBannerComposable (RecommenderPremierPassBannerComposable.kt:294)");
            }
            uIRecommenderItem2 = uIRecommenderItem;
            RecommenderPremierPassBannerComposable(null, uIRecommenderItem2, RecommenderLLPremierBannerPreviewKt.getRecommenderLLPremierBannerItemActionsPreview(), mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            uIRecommenderItem2 = uIRecommenderItem;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u50.h
                public final Object invoke(Object obj, Object obj2) {
                    return RecommenderPremierPassBannerComposableKt.PreviewRecommenderPremierPassBannerComposable$lambda$0(uIRecommenderItem2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewRecommenderPremierPassBannerComposable$lambda$0(UIRecommenderItem uIRecommenderItem, int i, m mVar, int i2) {
        PreviewRecommenderPremierPassBannerComposable(uIRecommenderItem, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    @SuppressLint({"VisibleForTests"})
    private static final void RecommenderPremierPassBannerCTAComposable(final RecommenderPremierPassBannerContent recommenderPremierPassBannerContent, final UIRecommenderItem uIRecommenderItem, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(-1722391971);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(recommenderPremierPassBannerContent) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(uIRecommenderItem) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-1722391971, i2, -1, "com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.RecommenderPremierPassBannerCTAComposable (RecommenderPremierPassBannerComposable.kt:216)");
            }
            e.a aVar = e.a;
            e eVarR = p2.r(i3.h(aVar, 0.0f, 1, (Object) null), 0.0f, h.h(8), 0.0f, 0.0f, 13, (Object) null);
            j jVar = j.a;
            j.e eVarJ = jVar.j();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarB = c3.b(eVarJ, aVar2.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarR);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            g3 g3Var = g3.a;
            final Function1<Action.DeepLink, Unit> premierPassBannerAction = recommenderPremierPassBannerContent != null ? recommenderPremierPassBannerContent.getPremierPassBannerAction() : null;
            if (premierPassBannerAction == null) {
                mVarA.s(-286536323);
            } else {
                mVarA.s(-286536322);
                String primaryCTATitle = recommenderPremierPassBannerContent.getPrimaryCTATitle();
                MAHyperionButtonConfiguration mAHyperionButtonConfiguration = new MAHyperionButtonConfiguration((s2) null, o0.h.a(50), h.h(2), 1, (DefaultConstructorMarker) null);
                MAHyperionButtonType.SECONDARY secondary = MAHyperionButtonType.SECONDARY.INSTANCE;
                MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration = new MAHyperionButtonTextContentConfiguration(recommenderPremierPassBannerContent.getPrimaryCTATitle(), (MAHyperionTypography.HyperionFontWeight) null, 14, (n3.m) null, 10, (DefaultConstructorMarker) null);
                boolean zP = mVarA.P(uIRecommenderItem) | mVarA.P(recommenderPremierPassBannerContent) | mVarA.changed(premierPassBannerAction);
                Object objN = mVarA.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function0() { // from class: u50.i
                        public final Object invoke() {
                            return RecommenderPremierPassBannerComposableKt.RecommenderPremierPassBannerCTAComposable$lambda$0$0$0$0(uIRecommenderItem, premierPassBannerAction, recommenderPremierPassBannerContent);
                        }
                    };
                    mVarA.G(objN);
                }
                MAHyperionButtonComposableKt.MAHyperionButtonComposable((e) null, secondary, (Function0) objN, true, mAHyperionButtonConfiguration, primaryCTATitle, mAHyperionButtonTextContentConfiguration, (MAHyperionButtonIconConfiguration) null, 0L, (g0) null, mVarA, (MAHyperionButtonType.SECONDARY.$stable << 3) | 3072 | (MAHyperionButtonConfiguration.$stable << 12) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 897);
                l3.a(f3.d(g3Var, aVar, 2.0f, false, 2, (Object) null), mVarA, 0);
                if (recommenderPremierPassBannerContent.isRedeemed()) {
                    mVarA.s(-618813299);
                } else {
                    mVarA.s(396044311);
                    final String secondaryCTATitle = recommenderPremierPassBannerContent.getSecondaryCTATitle();
                    if (secondaryCTATitle == null) {
                        mVarA.s(-607528246);
                    } else {
                        mVarA.s(-607528245);
                        final Action.DeepLink secondaryDeepLink = recommenderPremierPassBannerContent.getSecondaryDeepLink();
                        if (secondaryDeepLink == null) {
                            mVarA.s(2011704600);
                        } else {
                            mVarA.s(2011704601);
                            e eVarB = g3Var.b(aVar, aVar2.i());
                            boolean zP2 = mVarA.P(uIRecommenderItem) | mVarA.changed(secondaryCTATitle) | mVarA.changed(premierPassBannerAction) | mVarA.P(secondaryDeepLink);
                            Object objN2 = mVarA.N();
                            if (zP2 || objN2 == m.a.a()) {
                                objN2 = new Function0() { // from class: u50.j
                                    public final Object invoke() {
                                        return RecommenderPremierPassBannerComposableKt.RecommenderPremierPassBannerCTAComposable$lambda$0$0$1$0$0$0(uIRecommenderItem, premierPassBannerAction, secondaryDeepLink, secondaryCTATitle);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            e eVarJ2 = z.j(eVarB, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
                            d0 d0VarB2 = c3.b(jVar.j(), aVar2.l(), mVarA, 0);
                            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
                            i0 i0VarF2 = mVarA.f();
                            e eVarE2 = c.e(mVarA, eVarJ2);
                            Function0 function0A2 = aVar3.a();
                            if (mVarA.B() == null) {
                                n1.h.d();
                            }
                            mVarA.k();
                            if (mVarA.z()) {
                                mVarA.T(function0A2);
                            } else {
                                mVarA.g();
                            }
                            m mVarA3 = z4.a(mVarA);
                            z4.b(mVarA3, d0VarB2, aVar3.e());
                            z4.b(mVarA3, i0VarF2, aVar3.g());
                            Function2 function2B2 = aVar3.b();
                            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                                mVarA3.G(Integer.valueOf(iHashCode2));
                                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                            }
                            z4.b(mVarA3, eVarE2, aVar3.f());
                            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
                            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
                            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
                            oa.l(secondaryCTATitle, (e) null, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 0, 0, 65534);
                            mVarA = mVarA;
                            d1.c(d.c(R.drawable.secondary_cta_arrow, mVarA, 0), "", p2.r(g3Var.b(aVar, aVar2.i()), h.h(6), 0.0f, 0.0f, 0.0f, 14, (Object) null), (b2.e) null, (x2.h) null, 0.0f, j0.a.b(j0.b, mAHyperionColors.getBlue().getColor700-0d7_KjU(), 0, 2, (Object) null), mVarA, 48, 56);
                            mVarA.i();
                            Unit unit = Unit.INSTANCE;
                        }
                        mVarA.q();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    mVarA.q();
                }
                mVarA.q();
                Unit unit3 = Unit.INSTANCE;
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
            w3VarC.a(new Function2() { // from class: u50.k
                public final Object invoke(Object obj, Object obj2) {
                    return RecommenderPremierPassBannerComposableKt.RecommenderPremierPassBannerCTAComposable$lambda$1(recommenderPremierPassBannerContent, uIRecommenderItem, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommenderPremierPassBannerCTAComposable$lambda$0$0$0$0(UIRecommenderItem uIRecommenderItem, Function1 function1, RecommenderPremierPassBannerContent recommenderPremierPassBannerContent) {
        Function2 analyticsTracker = uIRecommenderItem.getAnalyticsTracker();
        if (analyticsTracker != null) {
            analyticsTracker.invoke(uIRecommenderItem.getCardTrackingContent(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.PRIMARY_CTA, recommenderPremierPassBannerContent.getPrimaryCTATitle()));
        }
        function1.invoke(recommenderPremierPassBannerContent.getPrimaryDeepLink());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommenderPremierPassBannerCTAComposable$lambda$0$0$1$0$0$0(UIRecommenderItem uIRecommenderItem, Function1 function1, Action.DeepLink deepLink, String str) {
        Function2 analyticsTracker = uIRecommenderItem.getAnalyticsTracker();
        if (analyticsTracker != null) {
            analyticsTracker.invoke(uIRecommenderItem.getCardTrackingContent(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.PRIMARY_CTA, str));
        }
        function1.invoke(deepLink);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommenderPremierPassBannerCTAComposable$lambda$1(RecommenderPremierPassBannerContent recommenderPremierPassBannerContent, UIRecommenderItem uIRecommenderItem, int i, m mVar, int i2) {
        RecommenderPremierPassBannerCTAComposable(recommenderPremierPassBannerContent, uIRecommenderItem, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    @SuppressLint({"VisibleForTests"})
    public static final void RecommenderPremierPassBannerComposable(@Nullable e eVar, @NotNull final UIRecommenderItem uIRecommenderItem, @NotNull final RecommenderItemActions recommenderItemActions, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        final e eVar3;
        e eVar4;
        MAImageCropStrategy mAImageCropStrategy;
        int i4;
        e eVar5;
        e eVarB;
        char c;
        Intrinsics.checkNotNullParameter(uIRecommenderItem, "lLPremierBannerItem");
        Intrinsics.checkNotNullParameter(recommenderItemActions, "recommenderItemActions");
        m mVarA = mVar.A(-286399474);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(uIRecommenderItem) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? mVarA.changed(recommenderItemActions) : mVarA.P(recommenderItemActions) ? 256 : 128;
        }
        int i6 = i3;
        if (mVarA.e((i6 & 147) != 146, i6 & 1)) {
            e eVar6 = i5 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-286399474, i6, -1, "com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.RecommenderPremierPassBannerComposable (RecommenderPremierPassBannerComposable.kt:64)");
            }
            RecommenderPremierPassBannerContent premierBannerUIContent = uIRecommenderItem.getPremierBannerUIContent();
            List<androidx.compose.ui.graphics.i0> backgroundGradient = premierBannerUIContent != null ? premierBannerUIContent.getBackgroundGradient() : null;
            e eVar7 = e.a;
            b2.e.a aVar = b2.e.a;
            d0 d0VarI = q.i(aVar.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVar7);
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
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            if (backgroundGradient != null) {
                eVar4 = eVar7;
                mAImageCropStrategy = null;
                i4 = 0;
                mVarA.s(-2124607334);
            } else {
                if ((premierBannerUIContent != null ? premierBannerUIContent.getBackgroundImage() : null) != null) {
                    mVarA.s(-2120540537);
                    eVar4 = eVar7;
                    mAImageCropStrategy = null;
                    i4 = 0;
                    MAAssetComposableKt.MAAssetComposable(wVar.i(eVar7), premierBannerUIContent.getBackgroundImage(), (String) null, x2.h.a.d(), mVarA, 3072, 4);
                } else {
                    eVar4 = eVar7;
                    mAImageCropStrategy = null;
                    i4 = 0;
                    mVarA.s(-2124607334);
                }
            }
            mVarA.q();
            if (backgroundGradient != null) {
                e eVar8 = eVar4;
                eVarB = androidx.compose.foundation.h.b(eVar8, a0.a.i(a0.b, backgroundGradient, 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null);
                eVar5 = eVar8;
            } else {
                eVar5 = eVar4;
                eVarB = eVar5;
            }
            float f = 16;
            e eVarR = p2.r(eVarB.then(eVar6), h.h(f), 0.0f, h.h(f), h.h(f), 2, (Object) null);
            j jVar = j.a;
            d0 d0VarA = c0.a(jVar.k(), aVar.k(), mVarA, i4);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, i4));
            i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarR);
            Function0 function0A2 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            e eVarR2 = p2.r(i3.h(eVar5, 0.0f, 1, mAImageCropStrategy), 0.0f, h.h(8), 0.0f, 0.0f, 13, (Object) null);
            d0 d0VarB = c3.b(jVar.j(), aVar.l(), mVarA, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF3 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarR2);
            Function0 function0A3 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarB, aVar2.e());
            z4.b(mVarA4, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar2.f());
            g3 g3Var = g3.a;
            MAImageCropStrategy headerIcon = premierBannerUIContent != null ? premierBannerUIContent.getHeaderIcon() : mAImageCropStrategy;
            if (headerIcon == null) {
                mVarA.s(-1766631494);
                mVarA.q();
                c = 2;
            } else {
                mVarA.s(-1766631493);
                c = 2;
                MAAssetComposableKt.MAAssetComposable(i3.r(eVar5, h.h(f)), new MAAssetType.MAImageAsset(headerIcon, mAImageCropStrategy, 2, mAImageCropStrategy), (String) null, (x2.h) null, mVarA, 6, 12);
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            String activityType = uIRecommenderItem.getActivityType();
            if (activityType == null) {
                activityType = "";
            }
            e eVar9 = eVar5;
            e eVar10 = eVar6;
            oa.l(activityType, p2.r(eVar5, h.h(6), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 12, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 48, 0, 65532);
            mVarA = mVarA;
            l3.a(f3.d(g3Var, eVar9, 1.0f, false, 2, (Object) null), mVarA, 0);
            e eVarB2 = g3Var.b(i3.t(eVar9, h.h(40), h.h(f)), aVar.i());
            boolean zP = mVarA.P(uIRecommenderItem);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: u50.d
                    public final Object invoke(Object obj) {
                        return RecommenderPremierPassBannerComposableKt.RecommenderPremierPassBannerComposable$lambda$0$0$0$1$0(uIRecommenderItem, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarF = u.f(eVarB2, false, (Function1) objN, 1, (Object) null);
            boolean zP2 = mVarA.P(uIRecommenderItem) | ((i6 & 896) == 256 || ((i6 & 512) != 0 && mVarA.P(recommenderItemActions)));
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new Function0() { // from class: u50.e
                    public final Object invoke() {
                        return RecommenderPremierPassBannerComposableKt.RecommenderPremierPassBannerComposable$lambda$0$0$0$2$0(uIRecommenderItem, recommenderItemActions);
                    }
                };
                mVarA.G(objN2);
            }
            MAAssetComposableKt.MAAssetComposable(z.j(eVarF, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(e3.h.a(R.string.rec_ellipsis_icon, mVarA, 0), 16.0f, new MAColorType.MAResourceColor(R.color.hyperion_slate_600)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), (String) null, (x2.h) null, mVarA, 0, 12);
            mVarA.i();
            RecommenderPremierPassBannerContentComposable(uIRecommenderItem, premierBannerUIContent, mVarA, (i6 >> 3) & 14);
            RecommenderPremierPassBannerCTAComposable(premierBannerUIContent, uIRecommenderItem, mVarA, i6 & 112);
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar10;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u50.f
                public final Object invoke(Object obj, Object obj2) {
                    return RecommenderPremierPassBannerComposableKt.RecommenderPremierPassBannerComposable$lambda$1(eVar3, uIRecommenderItem, recommenderItemActions, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommenderPremierPassBannerComposable$lambda$0$0$0$1$0(UIRecommenderItem uIRecommenderItem, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        String ellipsesMenuButtonAccessibilityLabel = uIRecommenderItem.getEllipsesMenuButtonAccessibilityLabel();
        if (ellipsesMenuButtonAccessibilityLabel == null) {
            ellipsesMenuButtonAccessibilityLabel = "";
        }
        g3.d0.f0(g0Var, ellipsesMenuButtonAccessibilityLabel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommenderPremierPassBannerComposable$lambda$0$0$0$2$0(UIRecommenderItem uIRecommenderItem, RecommenderItemActions recommenderItemActions) {
        Function2 analyticsTracker = uIRecommenderItem.getAnalyticsTracker();
        if (analyticsTracker != null) {
            analyticsTracker.invoke(uIRecommenderItem.getCardTrackingContent(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.ADDITIONAL_CTA, "Ellipsis"));
        }
        RecommenderItemActions.displayTopSubMenu$default(recommenderItemActions, uIRecommenderItem, null, null, false, 14, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommenderPremierPassBannerComposable$lambda$1(e eVar, UIRecommenderItem uIRecommenderItem, RecommenderItemActions recommenderItemActions, int i, int i2, m mVar, int i3) {
        RecommenderPremierPassBannerComposable(eVar, uIRecommenderItem, recommenderItemActions, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    @SuppressLint({"VisibleForTests"})
    private static final void RecommenderPremierPassBannerContentComposable(final UIRecommenderItem uIRecommenderItem, final RecommenderPremierPassBannerContent recommenderPremierPassBannerContent, m mVar, final int i) {
        int i2;
        m mVar2;
        String arrivalTime;
        m mVarA = mVar.A(1872081478);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(uIRecommenderItem) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(recommenderPremierPassBannerContent) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(1872081478, i2, -1, "com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.RecommenderPremierPassBannerContentComposable (RecommenderPremierPassBannerComposable.kt:161)");
            }
            e.a aVar = e.a;
            e eVarR = p2.r(i3.h(aVar, 0.0f, 1, (Object) null), 0.0f, h.h(19), 0.0f, 0.0f, 13, (Object) null);
            j jVar = j.a;
            j.e eVarJ = jVar.j();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarB = c3.b(eVarJ, aVar2.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarR);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            e eVarD = f3.d(g3.a, aVar, 2.0f, false, 2, (Object) null);
            d0 d0VarA = c0.a(jVar.k(), aVar2.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarD);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: u50.b
                    public final Object invoke(Object obj) {
                        return RecommenderPremierPassBannerComposableKt.RecommenderPremierPassBannerContentComposable$lambda$0$0$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarF = u.f(aVar, false, (Function1) objN, 1, (Object) null);
            String name = uIRecommenderItem.getName();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            oa.l(name, eVarF, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 0, 0, 65532);
            m mVar3 = mVarA;
            TextWithAccessibility subtitle = recommenderPremierPassBannerContent != null ? recommenderPremierPassBannerContent.getSubtitle() : null;
            if (subtitle == null) {
                mVar3.s(1889781816);
                mVar3.q();
            } else {
                mVar3.s(1889781817);
                oa.l(subtitle.getText(), p2.r(aVar, 0.0f, h.h(12), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar3, 48, 0, 65532);
                Unit unit = Unit.INSTANCE;
                mVar3.q();
            }
            if (recommenderPremierPassBannerContent != null) {
                mVar3 = mVar3;
                arrivalTime = recommenderPremierPassBannerContent.getArrivalTime();
            } else {
                mVar3 = mVar3;
                arrivalTime = null;
            }
            if (arrivalTime == null) {
                mVar3.s(1890219195);
            } else {
                mVar3.s(1890219196);
                m mVar4 = mVar3;
                oa.l(arrivalTime, (e) null, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar4, 0, 0, 65534);
                mVar3 = mVar4;
                Unit unit2 = Unit.INSTANCE;
            }
            mVar3.q();
            mVar3.i();
            l3.a(i3.w(aVar, h.h(16)), mVar3, 6);
            if (recommenderPremierPassBannerContent == null) {
                mVar3.s(-1004680414);
                mVar3.q();
                mVar2 = mVar3;
            } else {
                mVar3.s(-1004680413);
                MAAssetComposableKt.MAAssetComposable(f2.e.a(i3.r(aVar, h.h(72)), o0.h.d(h.h(8))), recommenderPremierPassBannerContent.getImageAsset(), (String) null, (x2.h) null, mVar3, 0, 12);
                mVar2 = mVar3;
                Unit unit3 = Unit.INSTANCE;
                mVar2.q();
            }
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u50.c
                public final Object invoke(Object obj, Object obj2) {
                    return RecommenderPremierPassBannerComposableKt.RecommenderPremierPassBannerContentComposable$lambda$1(uIRecommenderItem, recommenderPremierPassBannerContent, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommenderPremierPassBannerContentComposable$lambda$0$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommenderPremierPassBannerContentComposable$lambda$1(UIRecommenderItem uIRecommenderItem, RecommenderPremierPassBannerContent recommenderPremierPassBannerContent, int i, m mVar, int i2) {
        RecommenderPremierPassBannerContentComposable(uIRecommenderItem, recommenderPremierPassBannerContent, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
