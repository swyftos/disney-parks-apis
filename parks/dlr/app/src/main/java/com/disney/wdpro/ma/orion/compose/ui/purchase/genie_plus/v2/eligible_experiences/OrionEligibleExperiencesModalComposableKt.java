package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences;

import a0.v2;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import c1.a5;
import c1.g5;
import c1.h1;
import c1.h5;
import c1.k0;
import c1.l4;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.model.EligibleExperienceItem;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import d0.w0;
import g3.d0;
import g3.g0;
import j3.g3;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.v4;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a?\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001f\u0010\u001e\u001a\u0019\u0010!\u001a\u00020\u00052\b\b\u0001\u0010 \u001a\u00020\u0002H\u0007¢\u0006\u0004\b!\u0010\"\"\u0014\u0010$\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006(²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState;", "state", "Lkotlin/Function0;", "", "modalDismissStateListener", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalConfig;", "modalConfig", "OrionEligibleExperiencesModalComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalConfig;Ln1/m;II)V", "Landroidx/compose/ui/graphics/i0;", "color", "", "visible", "Scrim-Iv8Zu3U", "(JZLn1/m;I)V", "Scrim", "EligibleExperiencesSheetContentComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalConfig;Ln1/m;II)V", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState$EligibleExperiencesRetrieved;", "EligibleExperiencesListComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState$EligibleExperiencesRetrieved;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$EligibleExperience;", "experience", "ExperienceItem", "(Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/model/EligibleExperienceItem$EligibleExperience;Ln1/m;I)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "TitleHeaderComposable", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ln1/m;I)V", "DescriptionComposable", "uiState", "Preview_EligibleExperienceComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState;Ln1/m;I)V", "", "LOADER_TAG", "Ljava/lang/String;", "", "alpha", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionEligibleExperiencesModalComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEligibleExperiencesModalComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,335:1\n1282#2,6:336\n1282#2,6:343\n1282#2,6:394\n1282#2,6:401\n1282#2,6:494\n1282#2,6:502\n113#3:342\n113#3:385\n113#3:386\n113#3:387\n113#3:388\n113#3:389\n113#3:400\n113#3:481\n113#3:482\n113#3:487\n113#3:488\n113#3:489\n113#3:500\n113#3:501\n87#4:349\n85#4,8:350\n94#4:393\n87#4:444\n84#4,9:445\n94#4:486\n80#5,6:358\n87#5,3:373\n90#5,2:382\n94#5:392\n80#5,6:417\n87#5,3:432\n90#5,2:441\n80#5,6:454\n87#5,3:469\n90#5,2:478\n94#5:485\n94#5:492\n391#6,9:364\n400#6:384\n401#6,2:390\n391#6,9:423\n400#6:443\n391#6,9:460\n400#6:480\n401#6,2:483\n401#6,2:490\n4360#7,6:376\n4360#7,6:435\n4360#7,6:472\n99#8:407\n96#8,9:408\n106#8:493\n85#9:508\n168#10,13:509\n*S KotlinDebug\n*F\n+ 1 OrionEligibleExperiencesModalComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalComposableKt\n*L\n103#1:336,6\n137#1:343,6\n201#1:394,6\n237#1:401,6\n294#1:494,6\n315#1:502,6\n115#1:342\n156#1:385\n159#1:386\n160#1:387\n166#1:388\n171#1:389\n236#1:400\n259#1:481\n270#1:482\n274#1:487\n277#1:488\n278#1:489\n299#1:500\n314#1:501\n149#1:349\n149#1:350,8\n149#1:393\n239#1:444\n239#1:445,9\n239#1:486\n149#1:358,6\n149#1:373,3\n149#1:382,2\n149#1:392\n232#1:417,6\n232#1:432,3\n232#1:441,2\n239#1:454,6\n239#1:469,3\n239#1:478,2\n239#1:485\n232#1:492\n149#1:364,9\n149#1:384\n149#1:390,2\n232#1:423,9\n232#1:443\n239#1:460,9\n239#1:480\n239#1:483,2\n232#1:490,2\n149#1:376,6\n232#1:435,6\n239#1:472,6\n232#1:407\n232#1:408,9\n232#1:493\n130#1:508\n202#1:509,13\n*E\n"})
public final class OrionEligibleExperiencesModalComposableKt {

    @NotNull
    private static final String LOADER_TAG = "OrionEligibleExperiencesLoader";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DescriptionComposable(final TextWithAccessibility textWithAccessibility, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(971356870);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(971356870, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.DescriptionComposable (OrionEligibleExperiencesModalComposable.kt:304)");
            }
            String text = textWithAccessibility.getText();
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null);
            androidx.compose.ui.e eVarN = p2.n(androidx.compose.ui.e.a, x3.h.h(16));
            boolean zP = mVarA.P(textWithAccessibility);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.e
                    public final Object invoke(Object obj) {
                        return OrionEligibleExperiencesModalComposableKt.DescriptionComposable$lambda$0$0(textWithAccessibility, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            oa.l(text, g3.u.f(eVarN, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar2, 0, 0, 65532);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.f
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.DescriptionComposable$lambda$1(textWithAccessibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DescriptionComposable$lambda$0$0(TextWithAccessibility textWithAccessibility, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DescriptionComposable$lambda$1(TextWithAccessibility textWithAccessibility, int i, n1.m mVar, int i2) {
        DescriptionComposable(textWithAccessibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void EligibleExperiencesListComposable(final OrionEligibleExperiencesScreenState.EligibleExperiencesRetrieved eligibleExperiencesRetrieved, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-531750681);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(eligibleExperiencesRetrieved) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-531750681, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.EligibleExperiencesListComposable (OrionEligibleExperiencesModalComposable.kt:197)");
            }
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            boolean zP = mVarA.P(eligibleExperiencesRetrieved);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.j
                    public final Object invoke(Object obj) {
                        return OrionEligibleExperiencesModalComposableKt.EligibleExperiencesListComposable$lambda$0$0(eligibleExperiencesRetrieved, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            LazyDslKt.LazyColumn(eVarF, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVarA, 6, 510);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.k
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.EligibleExperiencesListComposable$lambda$1(eligibleExperiencesRetrieved, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EligibleExperiencesListComposable$lambda$0$0(OrionEligibleExperiencesScreenState.EligibleExperiencesRetrieved eligibleExperiencesRetrieved, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        final List<EligibleExperienceItem> items = eligibleExperiencesRetrieved.getItems();
        final OrionEligibleExperiencesModalComposableKt$EligibleExperiencesListComposable$lambda$0$0$$inlined$items$default$1 orionEligibleExperiencesModalComposableKt$EligibleExperiencesListComposable$lambda$0$0$$inlined$items$default$1 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposableKt$EligibleExperiencesListComposable$lambda$0$0$$inlined$items$default$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m327invoke(EligibleExperienceItem eligibleExperienceItem) {
                return null;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m327invoke((EligibleExperienceItem) obj);
            }
        };
        lazyListScope.items(items.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposableKt$EligibleExperiencesListComposable$lambda$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return orionEligibleExperiencesModalComposableKt$EligibleExperiencesListComposable$lambda$0$0$$inlined$items$default$1.invoke(items.get(i));
            }
        }, v1.v.c(802480018, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposableKt$EligibleExperiencesListComposable$lambda$0$0$$inlined$items$default$4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:41:0x00ea  */
            /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
            public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
                int i3;
                n1.m mVar2;
                if ((i2 & 6) == 0) {
                    i3 = (mVar.changed(hVar) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar.w(i) ? 32 : 16;
                }
                if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                    mVar.n();
                    return;
                }
                if (n1.w.P()) {
                    n1.w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                EligibleExperienceItem eligibleExperienceItem = (EligibleExperienceItem) items.get(i);
                mVar.s(-948847612);
                if (!(eligibleExperienceItem instanceof EligibleExperienceItem.TitleHeader)) {
                    if (eligibleExperienceItem instanceof EligibleExperienceItem.Description) {
                        mVar.s(-948718002);
                        OrionEligibleExperiencesModalComposableKt.DescriptionComposable(((EligibleExperienceItem.Description) eligibleExperienceItem).getText(), mVar, 0);
                        mVar.q();
                    } else if (eligibleExperienceItem instanceof EligibleExperienceItem.Divider) {
                        mVar.s(-948582687);
                        EligibleExperienceItem.Divider divider = (EligibleExperienceItem.Divider) eligibleExperienceItem;
                        mVar2 = mVar;
                        h1.b(p2.q(androidx.compose.ui.e.a, divider.getPadding().getStart-D9Ej5fM(), divider.getPadding().getTop-D9Ej5fM(), divider.getPadding().getEnd-D9Ej5fM(), divider.getPadding().getBottom-D9Ej5fM()), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVar2, 384, 8);
                        mVar2.q();
                    } else {
                        mVar2 = mVar;
                        if (!(eligibleExperienceItem instanceof EligibleExperienceItem.EligibleExperience)) {
                            mVar2.s(-1554628641);
                            mVar2.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVar2.s(-948101350);
                        OrionEligibleExperiencesModalComposableKt.ExperienceItem((EligibleExperienceItem.EligibleExperience) eligibleExperienceItem, mVar2, 0);
                        mVar2.q();
                    }
                    mVar2.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                }
                mVar.s(-948824146);
                OrionEligibleExperiencesModalComposableKt.TitleHeaderComposable(((EligibleExperienceItem.TitleHeader) eligibleExperienceItem).getText(), mVar, 0);
                mVar.q();
                mVar2 = mVar;
                mVar2.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EligibleExperiencesListComposable$lambda$1(OrionEligibleExperiencesScreenState.EligibleExperiencesRetrieved eligibleExperiencesRetrieved, int i, n1.m mVar, int i2) {
        EligibleExperiencesListComposable(eligibleExperiencesRetrieved, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void EligibleExperiencesSheetContentComposable(androidx.compose.ui.e eVar, final OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenState, final OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig, n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig2;
        final androidx.compose.ui.e eVar3;
        n1.m mVarA = mVar.A(144398734);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= mVarA.changed(orionEligibleExperiencesScreenState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            orionEligibleExperiencesModalConfig2 = orionEligibleExperiencesModalConfig;
            i3 |= mVarA.changed(orionEligibleExperiencesModalConfig2) ? 256 : Gestures.TYPE_LONG_PRESS;
        } else {
            orionEligibleExperiencesModalConfig2 = orionEligibleExperiencesModalConfig;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(144398734, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.EligibleExperiencesSheetContentComposable (OrionEligibleExperiencesModalComposable.kt:147)");
            }
            androidx.compose.ui.e eVarC = i3.c(eVar3, orionEligibleExperiencesModalConfig2.getMaxBottomSheetHeightPercentage());
            androidx.compose.foundation.layout.j.m mVarD = androidx.compose.foundation.layout.j.a.d();
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarA = c0.a(mVarD, aVar.k(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarC);
            z2.g.a aVar2 = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            if (orionEligibleExperiencesModalConfig2.getShouldDisplayModalDash()) {
                mVarA.s(125797020);
                float f = 8;
                o0.g gVarD = o0.h.d(x3.h.h(f));
                androidx.compose.ui.graphics.i0.a aVar3 = androidx.compose.ui.graphics.i0.b;
                k0.a(g0Var.b(i3.i(i3.w(eVar3, x3.h.h(36)), x3.h.h(5)), aVar.g()), gVarD, aVar3.k(), 0L, (androidx.compose.foundation.t) null, 0.0f, ComposableSingletons$OrionEligibleExperiencesModalComposableKt.INSTANCE.getLambda$1790619162$orion_compose_ui_release(), mVarA, 1573248, 56);
                l3.a(androidx.compose.foundation.h.d(i3.i(eVar3, x3.h.h(f)), aVar3.i(), (x1) null, 2, (Object) null), mVarA, 0);
            } else {
                mVarA.s(118776202);
            }
            mVarA.q();
            float f2 = 16;
            v7.c(f2.e.a(androidx.compose.ui.e.a, o0.h.f(x3.h.h(f2), x3.h.h(f2), 0.0f, 0.0f, 12, (Object) null)), (x1) null, androidx.compose.ui.graphics.i0.b.k(), 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(777073564, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.o
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.EligibleExperiencesSheetContentComposable$lambda$0$0(orionEligibleExperiencesScreenState, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 1573248, 58);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.p
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.EligibleExperiencesSheetContentComposable$lambda$1(eVar3, orionEligibleExperiencesScreenState, orionEligibleExperiencesModalConfig, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit EligibleExperiencesSheetContentComposable$lambda$0$0(OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenState, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        n1.m mVar2;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(777073564, i, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.EligibleExperiencesSheetContentComposable.<anonymous>.<anonymous> (OrionEligibleExperiencesModalComposable.kt:173)");
            }
            if (orionEligibleExperiencesScreenState == null) {
                mVar.s(-75136202);
                mVar.q();
            } else {
                mVar.s(-75136201);
                if (orionEligibleExperiencesScreenState instanceof OrionEligibleExperiencesScreenState.EligibleExperiencesRetrieved) {
                    mVar.s(-1692533125);
                    EligibleExperiencesListComposable((OrionEligibleExperiencesScreenState.EligibleExperiencesRetrieved) orionEligibleExperiencesScreenState, mVar, 0);
                    mVar.q();
                } else {
                    if (orionEligibleExperiencesScreenState instanceof OrionEligibleExperiencesScreenState.UnableToDisplayExperiences) {
                        mVar.s(-1692389905);
                        OrionUnableToDisplayExperiencesComposableKt.OrionUnableToDisplayExperiencesComposable(null, ((OrionEligibleExperiencesScreenState.UnableToDisplayExperiences) orionEligibleExperiencesScreenState).getModel(), mVar, 0, 1);
                        mVar.q();
                    } else {
                        if (!(orionEligibleExperiencesScreenState instanceof OrionEligibleExperiencesScreenState.Loading)) {
                            mVar.s(1885063194);
                            mVar.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVar.s(-1692188715);
                        mVar2 = mVar;
                        OrionVistaLoaderComposableKt.OrionVistaLoaderComposable(LOADER_TAG, "OrionEligibleExperiencesModalComposable", null, ((OrionEligibleExperiencesScreenState.Loading) orionEligibleExperiencesScreenState).getText(), null, null, null, null, mVar2, 54, 244);
                        mVar2.q();
                    }
                    mVar2.q();
                }
                mVar2 = mVar;
                mVar2.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EligibleExperiencesSheetContentComposable$lambda$1(androidx.compose.ui.e eVar, OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenState, OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig, int i, int i2, n1.m mVar, int i3) {
        EligibleExperiencesSheetContentComposable(eVar, orionEligibleExperiencesScreenState, orionEligibleExperiencesModalConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExperienceItem(final EligibleExperienceItem.EligibleExperience eligibleExperience, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        androidx.compose.ui.e eVar;
        n1.m mVarA = mVar.A(433478870);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(eligibleExperience) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(433478870, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.ExperienceItem (OrionEligibleExperiencesModalComposable.kt:230)");
            }
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarL = aVar.l();
            androidx.compose.ui.e eVar2 = androidx.compose.ui.e.a;
            float f = 16;
            androidx.compose.ui.e eVarN = p2.n(i3.h(eVar2, 0.0f, 1, (Object) null), x3.h.h(f));
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.m
                    public final Object invoke(Object obj) {
                        return OrionEligibleExperiencesModalComposableKt.ExperienceItem$lambda$0$0((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = g3.u.e(eVarN, true, (Function1) objN);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarB = c3.b(jVar.j(), cVarL, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            z2.g.a aVar2 = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            androidx.compose.ui.e eVarD = f3.d(androidx.compose.foundation.layout.g3.a, eVar2, 1.0f, false, 2, (Object) null);
            x2.d0 d0VarA = c0.a(jVar.k(), aVar.k(), mVarA, 48);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarD);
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
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            String text = eligibleExperience.getExperienceName().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            oa.l(text, (androidx.compose.ui.e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 0, 0, 65534);
            String text2 = eligibleExperience.getParkName().getText();
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
            float f2 = 4;
            oa.l(text2, p2.r(eVar2, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA, 48, 0, 65532);
            n1.m mVar3 = mVarA;
            if (eligibleExperience.getHeight().getText().length() > 0) {
                mVar3.s(-904318187);
                String text3 = eligibleExperience.getHeight().getText();
                g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null);
                eVar = eVar2;
                oa.l(text3, p2.r(eVar2, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar3, 48, 0, 65532);
                mVar3 = mVar3;
            } else {
                eVar = eVar2;
                mVar3.s(-915038638);
            }
            mVar3.q();
            mVar3.i();
            l3.a(i3.w(eVar, x3.h.h(f)), mVar3, 6);
            MAAssetComposableKt.MAAssetComposable(f2.e.a(i3.r(eVar, x3.h.h(60)), o0.h.d(x3.h.h(10))), eligibleExperience.getAsset(), (String) null, (x2.h) null, mVar3, 0, 12);
            mVar2 = mVar3;
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.n
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.ExperienceItem$lambda$2(eligibleExperience, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExperienceItem$lambda$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExperienceItem$lambda$2(EligibleExperienceItem.EligibleExperience eligibleExperience, int i, n1.m mVar, int i2) {
        ExperienceItem(eligibleExperience, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e A[PHI: r1 r4 r7
  0x009e: PHI (r1v8 androidx.compose.ui.e) = (r1v5 androidx.compose.ui.e), (r1v10 androidx.compose.ui.e) binds: [B:64:0x00ad, B:56:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x009e: PHI (r4v16 int) = (r4v10 int), (r4v18 int) binds: [B:64:0x00ad, B:56:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x009e: PHI (r7v14 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r7v4 kotlin.jvm.functions.Function0<kotlin.Unit>), (r7v2 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:64:0x00ad, B:56:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:80:0x014d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0151  */
    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void OrionEligibleExperiencesModalComposable(@Nullable androidx.compose.ui.e eVar, @Nullable final OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenState, @Nullable Function0<Unit> function0, @Nullable OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        Function0<Unit> function1;
        OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function2;
        final OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig3;
        w3 w3VarC;
        int i4;
        int i5;
        final g5 g5VarH;
        boolean z2;
        boolean z3;
        Object objN;
        int i6;
        n1.m mVarA = mVar.A(-1133586682);
        int i7 = i2 & 1;
        if (i7 != 0) {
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
            i3 |= mVarA.changed(orionEligibleExperiencesScreenState) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= mVarA.P(function1) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    orionEligibleExperiencesModalConfig2 = orionEligibleExperiencesModalConfig;
                    if (mVarA.changed(orionEligibleExperiencesModalConfig2)) {
                        i6 = 2048;
                    }
                    i3 |= i6;
                } else {
                    orionEligibleExperiencesModalConfig2 = orionEligibleExperiencesModalConfig;
                }
                i6 = Defaults.RESPONSE_BODY_LIMIT;
                i3 |= i6;
            } else {
                orionEligibleExperiencesModalConfig2 = orionEligibleExperiencesModalConfig;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i7 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i8 != 0) {
                        function1 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i4 = i3 & (-7169);
                        orionEligibleExperiencesModalConfig3 = new OrionEligibleExperiencesModalConfig(0.9285714f, true);
                        function2 = function1;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1133586682, i4, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposable (OrionEligibleExperiencesModalComposable.kt:97)");
                    }
                    i5 = i4;
                    g5VarH = a5.H(h5.Hidden, (a0.k) null, (Function1) null, true, mVarA, 3078, 6);
                    boolean zP = mVarA.P(g5VarH);
                    if ((i5 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zP;
                    objN = mVarA.N();
                    if (z3 || objN == n1.m.a.a()) {
                        objN = new OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1(g5VarH, function2, null);
                        mVarA.G(objN);
                    }
                    int i9 = g5.e;
                    z0.g(g5VarH, (Function2) objN, mVarA, i9);
                    androidx.compose.ui.graphics.i0.a aVar = androidx.compose.ui.graphics.i0.b;
                    a5.p(v1.v.e(-2053698664, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return OrionEligibleExperiencesModalComposableKt.OrionEligibleExperiencesModalComposable$lambda$1(eVar3, orionEligibleExperiencesScreenState, orionEligibleExperiencesModalConfig3, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), (androidx.compose.ui.e) null, g5VarH, false, (x1) null, x3.h.h(0), aVar.i(), 0L, aVar.i(), v1.v.e(-1282507841, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.c
                        public final Object invoke(Object obj, Object obj2) {
                            return OrionEligibleExperiencesModalComposableKt.OrionEligibleExperiencesModalComposable$lambda$2(g5VarH, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, (i9 << 6) | 907739142, 154);
                    mVarA = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } else {
                    mVarA.n();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    eVar3 = eVar2;
                }
                i4 = i3;
                function2 = function1;
                orionEligibleExperiencesModalConfig3 = orionEligibleExperiencesModalConfig2;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1133586682, i4, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposable (OrionEligibleExperiencesModalComposable.kt:97)");
                }
                i5 = i4;
                g5VarH = a5.H(h5.Hidden, (a0.k) null, (Function1) null, true, mVarA, 3078, 6);
                boolean zP2 = mVarA.P(g5VarH);
                if ((i5 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zP2;
                objN = mVarA.N();
                if (z3) {
                    objN = new OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1(g5VarH, function2, null);
                    mVarA.G(objN);
                } else {
                    objN = new OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1(g5VarH, function2, null);
                    mVarA.G(objN);
                }
                int i10 = g5.e;
                z0.g(g5VarH, (Function2) objN, mVarA, i10);
                androidx.compose.ui.graphics.i0.a aVar2 = androidx.compose.ui.graphics.i0.b;
                a5.p(v1.v.e(-2053698664, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OrionEligibleExperiencesModalComposableKt.OrionEligibleExperiencesModalComposable$lambda$1(eVar3, orionEligibleExperiencesScreenState, orionEligibleExperiencesModalConfig3, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), (androidx.compose.ui.e) null, g5VarH, false, (x1) null, x3.h.h(0), aVar2.i(), 0L, aVar2.i(), v1.v.e(-1282507841, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.c
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionEligibleExperiencesModalComposableKt.OrionEligibleExperiencesModalComposable$lambda$2(g5VarH, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, (i10 << 6) | 907739142, 154);
                mVarA = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
                function2 = function1;
                orionEligibleExperiencesModalConfig3 = orionEligibleExperiencesModalConfig2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.d
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionEligibleExperiencesModalComposableKt.OrionEligibleExperiencesModalComposable$lambda$3(eVar3, orionEligibleExperiencesScreenState, function2, orionEligibleExperiencesModalConfig3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                orionEligibleExperiencesModalConfig2 = orionEligibleExperiencesModalConfig;
                if (mVarA.changed(orionEligibleExperiencesModalConfig2)) {
                    i6 = 2048;
                }
                i3 |= i6;
            } else {
                orionEligibleExperiencesModalConfig2 = orionEligibleExperiencesModalConfig;
            }
            i6 = Defaults.RESPONSE_BODY_LIMIT;
            i3 |= i6;
        } else {
            orionEligibleExperiencesModalConfig2 = orionEligibleExperiencesModalConfig;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i8 != 0) {
                    function1 = null;
                }
                if ((i2 & 8) != 0) {
                    i4 = i3 & (-7169);
                    orionEligibleExperiencesModalConfig3 = new OrionEligibleExperiencesModalConfig(0.9285714f, true);
                    function2 = function1;
                } else {
                    i4 = i3;
                    function2 = function1;
                    orionEligibleExperiencesModalConfig3 = orionEligibleExperiencesModalConfig2;
                }
            } else {
                if (i7 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i8 != 0) {
                    function1 = null;
                }
                if ((i2 & 8) != 0) {
                    i4 = i3 & (-7169);
                    orionEligibleExperiencesModalConfig3 = new OrionEligibleExperiencesModalConfig(0.9285714f, true);
                    function2 = function1;
                } else {
                    i4 = i3;
                    function2 = function1;
                    orionEligibleExperiencesModalConfig3 = orionEligibleExperiencesModalConfig2;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1133586682, i4, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposable (OrionEligibleExperiencesModalComposable.kt:97)");
            }
            i5 = i4;
            g5VarH = a5.H(h5.Hidden, (a0.k) null, (Function1) null, true, mVarA, 3078, 6);
            boolean zP3 = mVarA.P(g5VarH);
            if ((i5 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | zP3;
            objN = mVarA.N();
            if (z3) {
                objN = new OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1(g5VarH, function2, null);
                mVarA.G(objN);
            } else {
                objN = new OrionEligibleExperiencesModalComposableKt$OrionEligibleExperiencesModalComposable$1$1(g5VarH, function2, null);
                mVarA.G(objN);
            }
            int i11 = g5.e;
            z0.g(g5VarH, (Function2) objN, mVarA, i11);
            androidx.compose.ui.graphics.i0.a aVar3 = androidx.compose.ui.graphics.i0.b;
            a5.p(v1.v.e(-2053698664, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return OrionEligibleExperiencesModalComposableKt.OrionEligibleExperiencesModalComposable$lambda$1(eVar3, orionEligibleExperiencesScreenState, orionEligibleExperiencesModalConfig3, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), (androidx.compose.ui.e) null, g5VarH, false, (x1) null, x3.h.h(0), aVar3.i(), 0L, aVar3.i(), v1.v.e(-1282507841, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.c
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.OrionEligibleExperiencesModalComposable$lambda$2(g5VarH, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (i11 << 6) | 907739142, 154);
            mVarA = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
            function2 = function1;
            orionEligibleExperiencesModalConfig3 = orionEligibleExperiencesModalConfig2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.d
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.OrionEligibleExperiencesModalComposable$lambda$3(eVar3, orionEligibleExperiencesScreenState, function2, orionEligibleExperiencesModalConfig3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionEligibleExperiencesModalComposable$lambda$1(androidx.compose.ui.e eVar, OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenState, OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig, f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$ModalBottomSheetLayout");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2053698664, i, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposable.<anonymous> (OrionEligibleExperiencesModalComposable.kt:115)");
            }
            EligibleExperiencesSheetContentComposable(eVar, orionEligibleExperiencesScreenState, orionEligibleExperiencesModalConfig, mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionEligibleExperiencesModalComposable$lambda$2(g5 g5Var, n1.m mVar, int i) {
        boolean z = true;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1282507841, i, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalComposable.<anonymous> (OrionEligibleExperiencesModalComposable.kt:117)");
            }
            long jC = l4.a.c(mVar, l4.d);
            h5 h5VarK = g5Var.k();
            h5 h5Var = h5.Hidden;
            if (h5VarK == h5Var && g5Var.i() == h5Var) {
                z = false;
            }
            m326ScrimIv8Zu3U(jC, z, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionEligibleExperiencesModalComposable$lambda$3(androidx.compose.ui.e eVar, OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenState, Function0 function0, OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig, int i, int i2, n1.m mVar, int i3) {
        OrionEligibleExperiencesModalComposable(eVar, orionEligibleExperiencesScreenState, function0, orionEligibleExperiencesModalConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void Preview_EligibleExperienceComposable(@NotNull OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenState, @Nullable n1.m mVar, final int i) {
        int i2;
        final OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenState2;
        Intrinsics.checkNotNullParameter(orionEligibleExperiencesScreenState, "uiState");
        n1.m mVarA = mVar.A(-1279894309);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(orionEligibleExperiencesScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1279894309, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.Preview_EligibleExperienceComposable (OrionEligibleExperiencesModalComposable.kt:324)");
            }
            orionEligibleExperiencesScreenState2 = orionEligibleExperiencesScreenState;
            EligibleExperiencesSheetContentComposable(null, orionEligibleExperiencesScreenState2, new OrionEligibleExperiencesModalConfig(0.9285714f, true), mVarA, (i2 << 3) & 112, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            orionEligibleExperiencesScreenState2 = orionEligibleExperiencesScreenState;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.l
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.Preview_EligibleExperienceComposable$lambda$0(orionEligibleExperiencesScreenState2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_EligibleExperienceComposable$lambda$0(OrionEligibleExperiencesScreenState orionEligibleExperiencesScreenState, int i, n1.m mVar, int i2) {
        Preview_EligibleExperienceComposable(orionEligibleExperiencesScreenState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Scrim-Iv8Zu3U, reason: not valid java name */
    private static final void m326ScrimIv8Zu3U(final long j, final boolean z, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(621144743);
        if ((i & 6) == 0) {
            i2 = (mVarA.x(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        int i3 = i2;
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(621144743, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.Scrim (OrionEligibleExperiencesModalComposable.kt:128)");
            }
            boolean z2 = true;
            final v4 v4VarE = a0.e.e(z ? 1.0f : 0.0f, new v2(0, 0, (a0.e0) null, 7, (DefaultConstructorMarker) null), 0.0f, (String) null, (Function1) null, mVarA, 48, 28);
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            if ((i3 & 14) != 4) {
                z2 = false;
            }
            boolean zChanged = mVarA.changed(v4VarE) | z2;
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.b
                    public final Object invoke(Object obj) {
                        return OrionEligibleExperiencesModalComposableKt.Scrim_Iv8Zu3U$lambda$1$0(j, v4VarE, (j2.f) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.foundation.w.b(eVarF, (Function1) objN, mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.i
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.Scrim_Iv8Zu3U$lambda$2(j, z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float Scrim_Iv8Zu3U$lambda$0(v4<Float> v4Var) {
        return ((Number) v4Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Scrim_Iv8Zu3U$lambda$1$0(long j, v4 v4Var, j2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        j2.f.O1(fVar, j, 0L, 0L, Scrim_Iv8Zu3U$lambda$0(v4Var), (j2.g) null, (j0) null, 0, 118, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Scrim_Iv8Zu3U$lambda$2(long j, boolean z, int i, n1.m mVar, int i2) {
        m326ScrimIv8Zu3U(j, z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TitleHeaderComposable(final TextWithAccessibility textWithAccessibility, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(937073295);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(937073295, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.TitleHeaderComposable (OrionEligibleExperiencesModalComposable.kt:284)");
            }
            String text = textWithAccessibility.getText();
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            boolean zP = mVarA.P(textWithAccessibility);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.g
                    public final Object invoke(Object obj) {
                        return OrionEligibleExperiencesModalComposableKt.TitleHeaderComposable$lambda$0$0(textWithAccessibility, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            oa.l(text, p2.n(i3.h(g3.u.f(aVar, false, (Function1) objN, 1, (Object) null), 0.0f, 1, (Object) null), x3.h.h(16)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar2, 0, 0, 65020);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.h
                public final Object invoke(Object obj, Object obj2) {
                    return OrionEligibleExperiencesModalComposableKt.TitleHeaderComposable$lambda$1(textWithAccessibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleHeaderComposable$lambda$0$0(TextWithAccessibility textWithAccessibility, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.u(g0Var);
        d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleHeaderComposable$lambda$1(TextWithAccessibility textWithAccessibility, int i, n1.m mVar, int i2) {
        TitleHeaderComposable(textWithAccessibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
