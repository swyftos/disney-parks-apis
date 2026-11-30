package com.disney.wdpro.ma.orion.compose.ui.tipboard;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import c1.l0;
import c1.oa;
import c1.s6;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.MAPeptasiaColorStatesListComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionActionItemComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionActionItemDisplayType;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusStandByActionItemComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposableKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import f0.l;
import f0.p;
import g3.u;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.b;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", MMEConstants.ML_MODEL, "", "OrionTipBoardActionItemComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;Ln1/m;II)V", "actionItem", "PreviewActionItems", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;Ln1/m;I)V", "", "isPressed", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardActionItemComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardActionItemComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardActionItemComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,337:1\n1282#2,6:338\n1282#2,6:495\n1282#2,6:505\n1282#2,6:567\n1282#2,6:574\n85#3:344\n87#4:345\n83#4,10:346\n94#4:566\n80#5,6:356\n87#5,3:371\n90#5,2:380\n80#5,6:392\n87#5,3:407\n90#5,2:416\n80#5,6:429\n87#5,3:444\n90#5,2:453\n80#5,6:467\n87#5,3:482\n90#5,2:491\n94#5:503\n94#5:514\n94#5:518\n80#5,6:531\n87#5,3:546\n90#5,2:555\n94#5:561\n94#5:565\n391#6,9:362\n400#6:382\n391#6,9:398\n400#6:418\n391#6,9:435\n400#6:455\n391#6,9:473\n400#6:493\n401#6,2:501\n401#6,2:512\n401#6,2:516\n391#6,9:537\n400#6:557\n401#6,2:559\n401#6,2:563\n4360#7,6:374\n4360#7,6:410\n4360#7,6:447\n4360#7,6:485\n4360#7,6:549\n99#8:383\n97#8,8:384\n99#8:456\n95#8,10:457\n106#8:504\n106#8:519\n99#8:520\n95#8,10:521\n106#8:562\n70#9:419\n67#9,9:420\n77#9:515\n113#10:494\n113#10:511\n113#10:558\n113#10:573\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardActionItemComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardActionItemComposableKt\n*L\n56#1:338,6\n93#1:495,6\n117#1:505,6\n127#1:567,6\n166#1:574,6\n57#1:344\n69#1:345\n69#1:346,10\n69#1:566\n69#1:356,6\n69#1:371,3\n69#1:380,2\n70#1:392,6\n70#1:407,3\n70#1:416,2\n75#1:429,6\n75#1:444,3\n75#1:453,2\n76#1:467,6\n76#1:482,3\n76#1:491,2\n76#1:503\n75#1:514\n70#1:518\n143#1:531,6\n143#1:546,3\n143#1:555,2\n143#1:561\n69#1:565\n69#1:362,9\n69#1:382\n70#1:398,9\n70#1:418\n75#1:435,9\n75#1:455\n76#1:473,9\n76#1:493\n76#1:501,2\n75#1:512,2\n70#1:516,2\n143#1:537,9\n143#1:557\n143#1:559,2\n69#1:563,2\n69#1:374,6\n70#1:410,6\n75#1:447,6\n76#1:485,6\n143#1:549,6\n70#1:383\n70#1:384,8\n76#1:456\n76#1:457,10\n76#1:504\n70#1:519\n143#1:520\n143#1:521,10\n143#1:562\n75#1:419\n75#1:420,9\n75#1:515\n81#1:494\n118#1:511\n148#1:558\n165#1:573\n*E\n"})
public final class OrionTipBoardActionItemComposableKt {
    public static final void OrionTipBoardActionItemComposable(@Nullable e eVar, @NotNull final OrionActionItemConfigurationModel orionActionItemConfigurationModel, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        final e eVar3;
        Intrinsics.checkNotNullParameter(orionActionItemConfigurationModel, MMEConstants.ML_MODEL);
        m mVarA = mVar.A(1230798549);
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
            i3 |= mVarA.P(orionActionItemConfigurationModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(1230798549, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposable (OrionTipBoardActionItemComposable.kt:54)");
            }
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            final f0.m mVar2 = (f0.m) objN;
            final v4 v4VarA = p.a(mVar2, mVarA, 6);
            final OrionExperienceActionItemColorInformation colorInformation = orionActionItemConfigurationModel.getColorInformation();
            e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
            OrionActionItemDisplayType actionItemDisplayType = colorInformation.getActionItemDisplayType();
            boolean zIsEnabled = orionActionItemConfigurationModel.isEnabled();
            Function0<Unit> onClick = orionActionItemConfigurationModel.getOnClick();
            String contentDescription = orionActionItemConfigurationModel.getContentDescription();
            b bVarE = v.e(247014453, true, new Function3() { // from class: n00.i
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable$lambda$2(orionActionItemConfigurationModel, v4VarA, colorInformation, mVar2, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54);
            eVar3 = eVar4;
            OrionActionItemComposableKt.OrionActionItemComposable(eVarH, actionItemDisplayType, onClick, zIsEnabled, null, mVar2, contentDescription, 0L, bVarE, mVarA, 100859904, 144);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.j
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable$lambda$3(eVar3, orionActionItemConfigurationModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean OrionTipBoardActionItemComposable$lambda$1(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardActionItemComposable$lambda$2(final OrionActionItemConfigurationModel orionActionItemConfigurationModel, v4 v4Var, OrionExperienceActionItemColorInformation orionExperienceActionItemColorInformation, f0.m mVar, f3 f3Var, m mVar2, int i) {
        e eVar;
        int i2;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$OrionActionItemComposable");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(247014453, i, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposable.<anonymous> (OrionTipBoardActionItemComposable.kt:66)");
            }
            boolean zIsEnabled = orionActionItemConfigurationModel.isEnabled();
            Boolean highlightInfoText = orionActionItemConfigurationModel.getHighlightInfoText();
            boolean zBooleanValue = highlightInfoText != null ? highlightInfoText.booleanValue() : zIsEnabled;
            e eVar2 = e.a;
            j jVar = j.a;
            j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar.k(), mVar2, 0);
            int iHashCode = Long.hashCode(h.b(mVar2, 0));
            i0 i0VarF = mVar2.f();
            e eVarE = c.e(mVar2, eVar2);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVar2.B() == null) {
                h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            m mVarA = z4.a(mVar2);
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            e eVarH = i3.h(eVar2, 0.0f, 1, (Object) null);
            d0 d0VarB = c3.b(jVar.h(), aVar.l(), mVar2, 6);
            int iHashCode2 = Long.hashCode(h.b(mVar2, 0));
            i0 i0VarF2 = mVar2.f();
            e eVarE2 = c.e(mVar2, eVarH);
            Function0 function0A2 = aVar2.a();
            if (mVar2.B() == null) {
                h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A2);
            } else {
                mVar2.g();
            }
            m mVarA2 = z4.a(mVar2);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar2.f());
            g3 g3Var = g3.a;
            e eVarH2 = i3.h(eVar2, 0.0f, 1, (Object) null);
            d0 d0VarI = q.i(aVar.o(), false);
            int iHashCode3 = Long.hashCode(h.b(mVar2, 0));
            i0 i0VarF3 = mVar2.f();
            e eVarE3 = c.e(mVar2, eVarH2);
            Function0 function0A3 = aVar2.a();
            if (mVar2.B() == null) {
                h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A3);
            } else {
                mVar2.g();
            }
            m mVarA3 = z4.a(mVar2);
            z4.b(mVarA3, d0VarI, aVar2.e());
            z4.b(mVarA3, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE3, aVar2.f());
            final androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            d0 d0VarB2 = c3.b(jVar.j(), aVar.l(), mVar2, 0);
            int iHashCode4 = Long.hashCode(h.b(mVar2, 0));
            i0 i0VarF4 = mVar2.f();
            e eVarE4 = c.e(mVar2, eVar2);
            Function0 function0A4 = aVar2.a();
            if (mVar2.B() == null) {
                h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A4);
            } else {
                mVar2.g();
            }
            m mVarA4 = z4.a(mVar2);
            z4.b(mVarA4, d0VarB2, aVar2.e());
            z4.b(mVarA4, i0VarF4, aVar2.g());
            Function2 function2B4 = aVar2.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA4, eVarE4, aVar2.f());
            OrionActionItemIconConfiguration itemTypeIconConfiguration = orionActionItemConfigurationModel.getItemTypeIconConfiguration();
            if (itemTypeIconConfiguration == null) {
                mVar2.s(-580309545);
                mVar2.q();
            } else {
                mVar2.s(-580309544);
                MAAssetComposableKt.MAAssetComposable(g3Var.b(p2.r(eVar2, x3.h.h(4), 0.0f, x3.h.h(8), 0.0f, 10, (Object) null), aVar.i()), OrionTipBoardActionItemComposable$lambda$1(v4Var) ? itemTypeIconConfiguration.getPressedStateIcon() : itemTypeIconConfiguration.getIcon(), (String) null, (x2.h) null, mVar2, 0, 12);
                Unit unit = Unit.INSTANCE;
                mVar2.q();
            }
            String itemTypeText = orionActionItemConfigurationModel.getItemTypeText();
            Object objN = mVar2.N();
            m.a aVar3 = m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: n00.e
                    public final Object invoke(Object obj) {
                        return OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable$lambda$2$0$0$0$0$1$0((g3.g0) obj);
                    }
                };
                mVar2.G(objN);
            }
            oa.l(itemTypeText, u.c(eVar2, (Function1) objN), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 14, androidx.compose.ui.graphics.i0.b.j(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65532);
            m mVar3 = mVar2;
            mVar3.i();
            if (orionActionItemConfigurationModel.getShowEllipsis()) {
                mVar3.s(1786355097);
                MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = new MAImageAssetType.MAPeptasiaIcon("\ue313", 16.0f, new MAColorType.MAResourceColor(OrionTipBoardActionItemComposable$lambda$1(v4Var) ? R.color.white : R.color.hyperion_green_800));
                Object objN2 = mVar3.N();
                if (objN2 == aVar3.a()) {
                    objN2 = new Function1() { // from class: n00.f
                        public final Object invoke(Object obj) {
                            return OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable$lambda$2$0$0$0$1$0((g3.g0) obj);
                        }
                    };
                    mVar3.G(objN2);
                }
                eVar = eVar2;
                i2 = 8;
                MAAssetComposableKt.MAAssetComposable(wVar.h(p2.r(u.c(eVar, (Function1) objN2), 0.0f, 0.0f, x3.h.h(8), 0.0f, 11, (Object) null), aVar.f()), new MAAssetType.MAImageAsset(mAPeptasiaIcon, (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), (String) null, (x2.h) null, mVar3, 0, 12);
                mVar3.q();
                Unit unit2 = Unit.INSTANCE;
                z2 = zIsEnabled;
                z = true;
            } else {
                i2 = 8;
                mVar3.s(1787277161);
                final String ctaText = orionActionItemConfigurationModel.getCtaText();
                if (ctaText == null) {
                    eVar = eVar2;
                    mVar3.s(1787277160);
                    mVar3.q();
                    z2 = zIsEnabled;
                    z = true;
                } else {
                    eVar = eVar2;
                    mVar3.s(1787277161);
                    z = true;
                    z2 = zIsEnabled;
                    OrionGPlusStandByActionItemComposableKt.ProvideCtaTextColor(orionExperienceActionItemColorInformation.getCtaColorStates(), z2, OrionTipBoardActionItemComposable$lambda$1(v4Var), v.e(-1265969118, true, new Function2() { // from class: n00.g
                        public final Object invoke(Object obj, Object obj2) {
                            return OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable$lambda$2$0$0$0$2$0(wVar, ctaText, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar3, 54), mVar3, MAHyperionColorSelectionStates.$stable | 3072);
                    Unit unit3 = Unit.INSTANCE;
                    mVar3.q();
                }
                mVar3.q();
            }
            mVar3.i();
            mVar3.i();
            d0 d0VarB3 = c3.b(jVar.j(), aVar.l(), mVar3, 0);
            int iHashCode5 = Long.hashCode(h.b(mVar3, 0));
            i0 i0VarF5 = mVar3.f();
            e eVarE5 = c.e(mVar3, eVar);
            Function0 function0A5 = aVar2.a();
            if (mVar3.B() == null) {
                h.d();
            }
            mVar3.k();
            if (mVar3.z()) {
                mVar3.T(function0A5);
            } else {
                mVar3.g();
            }
            m mVarA5 = z4.a(mVar3);
            z4.b(mVarA5, d0VarB3, aVar2.e());
            z4.b(mVarA5, i0VarF5, aVar2.g());
            Function2 function2B5 = aVar2.b();
            if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode5))) {
                mVarA5.G(Integer.valueOf(iHashCode5));
                mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
            }
            z4.b(mVarA5, eVarE5, aVar2.f());
            if (orionActionItemConfigurationModel.getShowBookingIcon()) {
                mVar3.s(650583438);
                MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable(p2.r(g3Var.b(eVar, aVar.a()), 0.0f, 0.0f, x3.h.h(i2), x3.h.h(2), 3, (Object) null), "\ue241", orionExperienceActionItemColorInformation.getBookingColorStates(), 16.0f, null, mVar, z2, null, mVar2, 199728, 144);
                mVar3 = mVar2;
            } else {
                mVar3.s(643303708);
            }
            mVar3.q();
            OrionGPlusStandByActionItemComposableKt.ProvideCtaTextColor(orionExperienceActionItemColorInformation.getItemSubTextColorStates(), zBooleanValue, OrionTipBoardActionItemComposable$lambda$1(v4Var), v.e(1325387007, z, new Function2() { // from class: n00.h
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable$lambda$2$0$1$0(orionActionItemConfigurationModel, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar3, 54), mVar3, MAHyperionColorSelectionStates.$stable | 3072);
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardActionItemComposable$lambda$2$0$0$0$0$1$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardActionItemComposable$lambda$2$0$0$0$1$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardActionItemComposable$lambda$2$0$0$0$2$0(androidx.compose.foundation.layout.v vVar, String str, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1265969118, i, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionTipBoardActionItemComposable.kt:124)");
            }
            e.a aVar = e.a;
            Object objN = mVar.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: n00.d
                    public final Object invoke(Object obj) {
                        return OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable$lambda$2$0$0$0$2$0$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            oa.l(str, vVar.h(u.c(aVar, (Function1) objN), b2.e.a.f()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 14, androidx.compose.ui.graphics.i0.b.j(), (n3.m) null, 18, 8, (Object) null), mVar, 0, 0, 65532);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardActionItemComposable$lambda$2$0$0$0$2$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardActionItemComposable$lambda$2$0$1$0(final OrionActionItemConfigurationModel orionActionItemConfigurationModel, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1325387007, i, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionTipBoardActionItemComposable.kt:161)");
            }
            MAHyperionThemeKt.MAHyperionTheme((l0) null, (MAHyperionTypography) null, (s6) null, v.e(-1556757260, true, new Function2() { // from class: n00.b
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable$lambda$2$0$1$0$0(orionActionItemConfigurationModel, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 3072, 7);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardActionItemComposable$lambda$2$0$1$0$0(OrionActionItemConfigurationModel orionActionItemConfigurationModel, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1556757260, i, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardActionItemComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionTipBoardActionItemComposable.kt:162)");
            }
            e eVarR = p2.r(e.a, 0.0f, x3.h.h(3), 0.0f, 0.0f, 13, (Object) null);
            Object objN = mVar.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: n00.k
                    public final Object invoke(Object obj) {
                        return OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable$lambda$2$0$1$0$0$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            oa.m(orionActionItemConfigurationModel.getInfoText(), u.c(eVarR, (Function1) objN), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (j3.g3) null, mVar, 0, 0, 262140);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardActionItemComposable$lambda$2$0$1$0$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardActionItemComposable$lambda$3(e eVar, OrionActionItemConfigurationModel orionActionItemConfigurationModel, int i, int i2, m mVar, int i3) {
        OrionTipBoardActionItemComposable(eVar, orionActionItemConfigurationModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewActionItems(@NotNull final OrionActionItemConfigurationModel orionActionItemConfigurationModel, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orionActionItemConfigurationModel, "actionItem");
        m mVarA = mVar.A(-80949528);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orionActionItemConfigurationModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-80949528, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.PreviewActionItems (OrionTipBoardActionItemComposable.kt:331)");
            }
            OrionTipBoardActionItemComposable(null, orionActionItemConfigurationModel, mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.c
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardActionItemComposableKt.PreviewActionItems$lambda$0(orionActionItemConfigurationModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewActionItems$lambda$0(OrionActionItemConfigurationModel orionActionItemConfigurationModel, int i, m mVar, int i2) {
        PreviewActionItems(orionActionItemConfigurationModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
