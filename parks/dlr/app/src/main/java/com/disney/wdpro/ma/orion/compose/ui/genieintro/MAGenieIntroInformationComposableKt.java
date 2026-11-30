package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationModel;", MMEConstants.ML_MODEL, "Lkotlin/Function2;", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;", "", "", "linkAction", "MAGenieIntroInformationComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationModel;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "MAGenieIntroInformationComposablePreview", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGenieIntroInformationComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGenieIntroInformationComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationComposableKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n87#2:209\n84#2,9:210\n94#2:299\n80#3,6:219\n87#3,3:234\n90#3,2:243\n94#3:298\n391#4,9:225\n400#4:245\n401#4,2:296\n4360#5,6:237\n113#6:246\n113#6:248\n113#6:256\n113#6:257\n113#6:258\n113#6:259\n113#6:261\n113#6:268\n113#6:269\n113#6:276\n113#6:277\n1869#7:247\n1870#7:255\n1282#8,6:249\n1282#8,6:262\n1282#8,6:270\n1282#8,6:278\n1282#8,6:284\n1282#8,6:290\n1282#8,6:300\n1#9:260\n*S KotlinDebug\n*F\n+ 1 MAGenieIntroInformationComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationComposableKt\n*L\n34#1:209\n34#1:210,9\n34#1:299\n34#1:219,6\n34#1:234,3\n34#1:243,2\n34#1:298\n34#1:225,9\n34#1:245\n34#1:296,2\n34#1:237,6\n38#1:246\n44#1:248\n63#1:256\n65#1:257\n66#1:258\n67#1:259\n74#1:261\n92#1:268\n93#1:269\n109#1:276\n110#1:277\n42#1:247\n42#1:255\n56#1:249,6\n75#1:262,6\n94#1:270,6\n115#1:278,6\n112#1:284,6\n118#1:290,6\n176#1:300,6\n*E\n"})
public final class MAGenieIntroInformationComposableKt {
    public static final void MAGenieIntroInformationComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAGenieIntroInformationModel mAGenieIntroInformationModel, @NotNull final Function2<? super GenieIntroLinkType, ? super String, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        int i4;
        n1.m mVar3;
        int i5;
        String text;
        Intrinsics.checkNotNullParameter(mAGenieIntroInformationModel, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(function2, "linkAction");
        n1.m mVarA = mVar.A(-1950994620);
        int i6 = i2 & 1;
        if (i6 != 0) {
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
            i3 |= mVarA.P(mAGenieIntroInformationModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function2) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        int i7 = i3;
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            androidx.compose.ui.e eVar4 = i6 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1950994620, i7, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroInformationComposable (MAGenieIntroInformationComposable.kt:32)");
            }
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar4);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            float f = 16;
            float f2 = 0.0f;
            Object obj = null;
            MAGenieIntroTopParagraphComposableKt.MAGenieIntroTopParagraphComposable(p2.p(androidx.compose.ui.e.a, x3.h.h(f), 0.0f, 2, (Object) null), mAGenieIntroInformationModel.getTopParagraph(), mVarA, 6, 0);
            mVarA.s(-1994115555);
            Iterator it = mAGenieIntroInformationModel.getBulletList().iterator();
            while (it.hasNext()) {
                MAGenieIntroAssetAndParagraph mAGenieIntroAssetAndParagraph = (MAGenieIntroAssetAndParagraph) it.next();
                androidx.compose.ui.e eVarP = p2.p(androidx.compose.ui.e.a, x3.h.h(f), f2, 2, obj);
                float f3 = f2;
                MAGenieIntroAssetAndParagraph mAGenieIntroAssetAndParagraph2 = new MAGenieIntroAssetAndParagraph(mAGenieIntroAssetAndParagraph.getAsset(), new MAGenieIntroParagraph(mAGenieIntroAssetAndParagraph.getParagraph().getHeader(), mAGenieIntroAssetAndParagraph.getParagraph().getBody(), mAGenieIntroAssetAndParagraph.getParagraph().getLink(), mAGenieIntroAssetAndParagraph.getParagraph().getLinkType(), mAGenieIntroAssetAndParagraph.getParagraph().getDeeplinkId()));
                boolean z = (i7 & 896) == 256;
                Object objN = mVarA.N();
                if (z || objN == n1.m.a.a()) {
                    objN = new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.r0
                        public final Object invoke(Object obj2, Object obj3) {
                            return MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposable$lambda$0$0$0$0(function2, (GenieIntroLinkType) obj2, (String) obj3);
                        }
                    };
                    mVarA.G(objN);
                }
                MAGenieIntroAssetParagraphComposableKt.MAGenieIntroAssetParagraphComposable(eVarP, mAGenieIntroAssetAndParagraph2, (Function2) objN, mVarA, 6, 0);
                obj = null;
                f2 = f3;
                it = it;
                eVar4 = eVar4;
            }
            androidx.compose.ui.e eVar5 = eVar4;
            float f4 = f2;
            mVarA.q();
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            long j = mAHyperionColors.getCoolGrey().getColor300-0d7_KjU();
            float fH = x3.h.h(1);
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            c1.h1.b(p2.r(aVar2, x3.h.h(f), x3.h.h(12), x3.h.h(f), 0.0f, 8, (Object) null), j, fH, 0.0f, mVarA, 384, 8);
            String string = StringsKt.trim(mAGenieIntroInformationModel.getBottomParagraph().getHeader().getText()).toString();
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                mVarA.s(-1686965352);
                mVarA.q();
                mVar3 = mVarA;
                i4 = 24;
            } else {
                mVarA.s(-1686965351);
                androidx.compose.ui.e eVarP2 = p2.p(aVar2, x3.h.h(f), f4, 2, (Object) null);
                boolean zP = mVarA.P(mAGenieIntroInformationModel);
                Object objN2 = mVarA.N();
                if (zP || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.s0
                        public final Object invoke(Object obj2) {
                            return MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposable$lambda$0$2$0$0(mAGenieIntroInformationModel, (g3.g0) obj2);
                        }
                    };
                    mVarA.G(objN2);
                }
                i4 = 24;
                oa.l(string, g3.u.f(eVarP2, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 18, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA, 0, 0, 65532);
                mVar3 = mVarA;
                Unit unit = Unit.INSTANCE;
                mVar3.q();
            }
            String string2 = StringsKt.trim(mAGenieIntroInformationModel.getBottomParagraph().getBody().getText()).toString();
            String str = string2.length() > 0 ? string2 : null;
            if (str == null) {
                mVar3.s(-1686290048);
                mVar3.q();
                i5 = i7;
            } else {
                mVar3.s(-1686290047);
                androidx.compose.ui.e eVarR = p2.r(p2.p(aVar2, x3.h.h(f), f4, 2, (Object) null), 0.0f, x3.h.h(i4), 0.0f, 0.0f, 13, (Object) null);
                boolean zP2 = mVar3.P(mAGenieIntroInformationModel);
                Object objN3 = mVar3.N();
                if (zP2 || objN3 == n1.m.a.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t0
                        public final Object invoke(Object obj2) {
                            return MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposable$lambda$0$4$0$0(mAGenieIntroInformationModel, (g3.g0) obj2);
                        }
                    };
                    mVar3.G(objN3);
                }
                i5 = i7;
                n1.m mVar4 = mVar3;
                oa.l(str, g3.u.f(eVarR, false, (Function1) objN3, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar4, 0, 0, 65532);
                mVar3 = mVar4;
                Unit unit2 = Unit.INSTANCE;
                mVar3.q();
            }
            androidx.compose.ui.e eVarR2 = p2.r(p2.p(aVar2, x3.h.h(f), f4, 2, (Object) null), 0.0f, x3.h.h(24), 0.0f, 0.0f, 13, (Object) null);
            Object objN4 = mVar3.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN4 == aVar3.a()) {
                objN4 = f0.l.a();
                mVar3.G(objN4);
            }
            f0.m mVar5 = (f0.m) objN4;
            boolean z2 = (i5 & 896) == 256;
            Object objN5 = mVar3.N();
            if (z2 || objN5 == aVar3.a()) {
                objN5 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u0
                    public final Object invoke() {
                        return MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposable$lambda$0$6$0(function2);
                    }
                };
                mVar3.G(objN5);
            }
            androidx.compose.ui.e eVarF = androidx.compose.foundation.z.f(eVarR2, mVar5, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (Function0) objN5, 28, (Object) null);
            boolean zP3 = mVar3.P(mAGenieIntroInformationModel);
            Object objN6 = mVar3.N();
            if (zP3 || objN6 == aVar3.a()) {
                objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v0
                    public final Object invoke(Object obj2) {
                        return MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposable$lambda$0$7$0(mAGenieIntroInformationModel, (g3.g0) obj2);
                    }
                };
                mVar3.G(objN6);
            }
            androidx.compose.ui.e eVarF2 = g3.u.f(eVarF, false, (Function1) objN6, 1, (Object) null);
            TextWithAccessibility link = mAGenieIntroInformationModel.getBottomParagraph().getLink();
            if (link == null || (text = link.getText()) == null) {
                text = "";
            }
            mVar2 = mVar3;
            oa.l(text, eVarF2, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65532);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w0
                public final Object invoke(Object obj2, Object obj3) {
                    return MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposable$lambda$1(eVar3, mAGenieIntroInformationModel, function2, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroInformationComposable$lambda$0$0$0$0(Function2 function2, GenieIntroLinkType genieIntroLinkType, String str) {
        Intrinsics.checkNotNullParameter(genieIntroLinkType, "linkType");
        Intrinsics.checkNotNullParameter(str, "deeplinkId");
        function2.invoke(genieIntroLinkType, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroInformationComposable$lambda$0$2$0$0(MAGenieIntroInformationModel mAGenieIntroInformationModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        g3.d0.f0(g0Var, mAGenieIntroInformationModel.getBottomParagraph().getHeader().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroInformationComposable$lambda$0$4$0$0(MAGenieIntroInformationModel mAGenieIntroInformationModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAGenieIntroInformationModel.getBottomParagraph().getBody().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroInformationComposable$lambda$0$6$0(Function2 function2) {
        function2.invoke(GenieIntroLinkType.TERMS_AND_CONDITIONS, "");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroInformationComposable$lambda$0$7$0(MAGenieIntroInformationModel mAGenieIntroInformationModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        TextWithAccessibility link = mAGenieIntroInformationModel.getBottomParagraph().getLink();
        g3.d0.f0(g0Var, (link != null ? link.getAccessibilityText() : null) + " Button");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroInformationComposable$lambda$1(androidx.compose.ui.e eVar, MAGenieIntroInformationModel mAGenieIntroInformationModel, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        MAGenieIntroInformationComposable(eVar, mAGenieIntroInformationModel, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void MAGenieIntroInformationComposablePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-942523312);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-942523312, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroInformationComposablePreview (MAGenieIntroInformationComposable.kt:134)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Top Header", "Top Header Accessibility");
            TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("Top Body", "Top Body Accessibility");
            GenieIntroLinkType genieIntroLinkType = GenieIntroLinkType.NONE;
            MAGenieIntroInformationModel mAGenieIntroInformationModel = new MAGenieIntroInformationModel(new MAGenieIntroParagraph(textWithAccessibility, textWithAccessibility2, null, genieIntroLinkType, ""), new MAGenieIntroParagraph(new TextWithAccessibility("", "Bottom Header Accessibility"), new TextWithAccessibility("", "Bottom Body Accessibility"), new TextWithAccessibility("Terms and Conditions", "Terms and Conditions Accessibility"), GenieIntroLinkType.TERMS_AND_CONDITIONS, ""), CollectionsKt.listOf(new MAGenieIntroAssetAndParagraph[]{new MAGenieIntroAssetAndParagraph(null, new MAGenieIntroParagraph(new TextWithAccessibility("Bullet 1 Header", "Bullet 1 Header Accessibility"), new TextWithAccessibility("Bullet 1 Body", "Bullet 1 Body Accessibility"), null, genieIntroLinkType, "")), new MAGenieIntroAssetAndParagraph(null, new MAGenieIntroParagraph(new TextWithAccessibility("Bullet 2 Header", "Bullet 2 Header Accessibility"), new TextWithAccessibility("Bullet 2 Body", "Bullet 2 Body Accessibility"), null, genieIntroLinkType, ""))}), false);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.x0
                    public final Object invoke(Object obj, Object obj2) {
                        return MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposablePreview$lambda$0$0((GenieIntroLinkType) obj, (String) obj2);
                    }
                };
                mVarA.G(objN);
            }
            MAGenieIntroInformationComposable(null, mAGenieIntroInformationModel, (Function2) objN, mVarA, 384, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.y0
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposablePreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroInformationComposablePreview$lambda$0$0(GenieIntroLinkType genieIntroLinkType, String str) {
        Intrinsics.checkNotNullParameter(genieIntroLinkType, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroInformationComposablePreview$lambda$1(int i, n1.m mVar, int i2) {
        MAGenieIntroInformationComposablePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
