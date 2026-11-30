package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroAssetAndParagraph;", "assetAndParagraphModel", "Lkotlin/Function2;", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;", "", "", "paragraphLinkAction", "MAGenieIntroAssetParagraphComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroAssetAndParagraph;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "MAGenieIntroAssetParagraphComposablePreview", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGenieIntroAssetParagraphComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGenieIntroAssetParagraphComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroAssetParagraphComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n113#2:151\n113#2:185\n113#2:186\n113#2:187\n99#3,6:152\n106#3:262\n80#4,6:158\n87#4,3:173\n90#4,2:182\n80#4,6:197\n87#4,3:212\n90#4,2:221\n94#4:257\n94#4:261\n391#5,9:164\n400#5:184\n391#5,9:203\n400#5:223\n401#5,2:255\n401#5,2:259\n4360#6,6:176\n4360#6,6:215\n87#7:188\n85#7,8:189\n94#7:258\n1282#8,6:224\n1282#8,6:230\n1282#8,6:237\n1282#8,6:243\n1282#8,6:249\n1282#8,6:263\n1#9:236\n*S KotlinDebug\n*F\n+ 1 MAGenieIntroAssetParagraphComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroAssetParagraphComposableKt\n*L\n44#1:151\n50#1:185\n58#1:186\n60#1:187\n41#1:152,6\n41#1:262\n41#1:158,6\n41#1:173,3\n41#1:182,2\n56#1:197,6\n56#1:212,3\n56#1:221,2\n56#1:257\n41#1:261\n41#1:164,9\n41#1:184\n56#1:203,9\n56#1:223\n56#1:255,2\n41#1:259,2\n41#1:176,6\n56#1:215,6\n56#1:188\n56#1:189,8\n56#1:258\n64#1:224,6\n78#1:230,6\n98#1:237,6\n95#1:243,6\n101#1:249,6\n145#1:263,6\n*E\n"})
public final class MAGenieIntroAssetParagraphComposableKt {
    public static final void MAGenieIntroAssetParagraphComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAGenieIntroAssetAndParagraph mAGenieIntroAssetAndParagraph, @NotNull final Function2<? super GenieIntroLinkType, ? super String, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        int i4;
        int i5;
        n1.m mVar3;
        int i6;
        boolean z;
        Intrinsics.checkNotNullParameter(mAGenieIntroAssetAndParagraph, "assetAndParagraphModel");
        Intrinsics.checkNotNullParameter(function2, "paragraphLinkAction");
        n1.m mVarA = mVar.A(-314169558);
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
            i3 |= mVarA.P(mAGenieIntroAssetAndParagraph) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function2) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i7 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-314169558, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroAssetParagraphComposable (MAGenieIntroAssetParagraphComposable.kt:39)");
            }
            float f = 12;
            androidx.compose.ui.e eVarP = p2.p(i3.h(eVar4, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f), 1, (Object) null);
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarL = aVar.l();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarB = c3.b(jVar.j(), cVarL, mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarP);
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
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            MAAssetType asset = mAGenieIntroAssetAndParagraph.getAsset();
            if (asset == null) {
                mVarA.s(-653190878);
                mVarA.q();
                mVar3 = mVarA;
                i4 = 0;
                i5 = 1;
            } else {
                mVarA.s(-653190877);
                i4 = 0;
                i5 = 1;
                MAAssetComposableKt.MAAssetComposable(i3.r(androidx.compose.ui.e.a, x3.h.h(45)), asset, (String) null, (x2.h) null, mVarA, 6, 12);
                mVar3 = mVarA;
                Unit unit = Unit.INSTANCE;
                mVar3.q();
            }
            mVar3.s(533128138);
            final MAGenieIntroParagraph paragraph = mAGenieIntroAssetAndParagraph.getParagraph();
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(p2.r(aVar3, x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, i5, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.r(x3.h.h(4)), aVar.k(), mVar3, 6);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar3, i4));
            n1.i0 i0VarF2 = mVar3.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar3, eVarH);
            Function0 function0A2 = aVar2.a();
            if (mVar3.B() == null) {
                n1.h.d();
            }
            mVar3.k();
            if (mVar3.z()) {
                mVar3.T(function0A2);
            } else {
                mVar3.g();
            }
            n1.m mVarA3 = z4.a(mVar3);
            z4.b(mVarA3, d0VarA, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            boolean zP = mVar3.P(paragraph);
            Object objN = mVar3.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.j
                    public final Object invoke(Object obj) {
                        return MAGenieIntroAssetParagraphComposableKt.MAGenieIntroAssetParagraphComposable$lambda$0$1$0$0$0(paragraph, (g3.g0) obj);
                    }
                };
                mVar3.G(objN);
            }
            androidx.compose.ui.e eVarF = g3.u.f(aVar3, false, (Function1) objN, 1, (Object) null);
            String text = paragraph.getHeader().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            int i8 = i3;
            androidx.compose.ui.e eVar5 = eVar4;
            n1.m mVar4 = mVar3;
            oa.l(text, eVarF, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar4, 0, 0, 65532);
            boolean zP2 = mVar4.P(paragraph);
            Object objN2 = mVar4.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.k
                    public final Object invoke(Object obj) {
                        return MAGenieIntroAssetParagraphComposableKt.MAGenieIntroAssetParagraphComposable$lambda$0$1$0$1$0(paragraph, (g3.g0) obj);
                    }
                };
                mVar4.G(objN2);
            }
            oa.l(paragraph.getBody().getText(), g3.u.f(aVar3, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar4, 0, 0, 65532);
            TextWithAccessibility link = paragraph.getLink();
            String text2 = link != null ? link.getText() : null;
            if (text2 != null) {
                i6 = 1;
                z = !StringsKt.isBlank(text2);
            } else {
                i6 = 1;
                z = false;
            }
            String str = z ? text2 : null;
            if (str == null) {
                mVar4.s(-335677626);
                mVar4.q();
                mVar2 = mVar4;
            } else {
                mVar4.s(-335677625);
                Object objN3 = mVar4.N();
                n1.m.a aVar4 = n1.m.a;
                if (objN3 == aVar4.a()) {
                    objN3 = f0.l.a();
                    mVar4.G(objN3);
                }
                f0.m mVar5 = (f0.m) objN3;
                int i9 = (mVar4.P(paragraph) ? 1 : 0) | ((i8 & 896) == 256 ? i6 : 0);
                Object objN4 = mVar4.N();
                if (i9 != 0 || objN4 == aVar4.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.l
                        public final Object invoke() {
                            return MAGenieIntroAssetParagraphComposableKt.MAGenieIntroAssetParagraphComposable$lambda$0$1$0$3$1$0(function2, paragraph);
                        }
                    };
                    mVar4.G(objN4);
                }
                androidx.compose.ui.e eVarF2 = androidx.compose.foundation.z.f(aVar3, mVar5, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (Function0) objN4, 28, (Object) null);
                boolean zP3 = mVar4.P(paragraph);
                Object objN5 = mVar4.N();
                if (zP3 || objN5 == aVar4.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.m
                        public final Object invoke(Object obj) {
                            return MAGenieIntroAssetParagraphComposableKt.MAGenieIntroAssetParagraphComposable$lambda$0$1$0$3$2$0(paragraph, (g3.g0) obj);
                        }
                    };
                    mVar4.G(objN5);
                }
                mVar2 = mVar4;
                oa.l(str, g3.u.f(eVarF2, false, (Function1) objN5, i6, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65532);
                Unit unit2 = Unit.INSTANCE;
                mVar2.q();
            }
            mVar2.i();
            Unit unit3 = Unit.INSTANCE;
            mVar2.q();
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.n
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroAssetParagraphComposableKt.MAGenieIntroAssetParagraphComposable$lambda$1(eVar3, mAGenieIntroAssetAndParagraph, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroAssetParagraphComposable$lambda$0$1$0$0$0(MAGenieIntroParagraph mAGenieIntroParagraph, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        g3.d0.f0(g0Var, mAGenieIntroParagraph.getHeader().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroAssetParagraphComposable$lambda$0$1$0$1$0(MAGenieIntroParagraph mAGenieIntroParagraph, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAGenieIntroParagraph.getBody().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroAssetParagraphComposable$lambda$0$1$0$3$1$0(Function2 function2, MAGenieIntroParagraph mAGenieIntroParagraph) {
        function2.invoke(mAGenieIntroParagraph.getLinkType(), mAGenieIntroParagraph.getDeeplinkId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroAssetParagraphComposable$lambda$0$1$0$3$2$0(MAGenieIntroParagraph mAGenieIntroParagraph, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        TextWithAccessibility link = mAGenieIntroParagraph.getLink();
        g3.d0.f0(g0Var, (link != null ? link.getAccessibilityText() : null) + " Button");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroAssetParagraphComposable$lambda$1(androidx.compose.ui.e eVar, MAGenieIntroAssetAndParagraph mAGenieIntroAssetAndParagraph, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        MAGenieIntroAssetParagraphComposable(eVar, mAGenieIntroAssetAndParagraph, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MAGenieIntroAssetParagraphComposablePreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(390217520);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(390217520, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroAssetParagraphComposablePreview (MAGenieIntroAssetParagraphComposable.kt:120)");
            }
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            MAGenieIntroAssetAndParagraph mAGenieIntroAssetAndParagraph = new MAGenieIntroAssetAndParagraph(new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://secure.cdn1.wdpromedia.com/dam/genie/orion/lightning-lane-icon/xxxhdpi.png", (Integer) null, (Float) null, (MADrawableSpec) null), MAImageCropStrategy.NONE), new MAGenieIntroParagraph(new TextWithAccessibility("Lightning Lane Selections", "Lightning Lane Selections"), new TextWithAccessibility("This unique service lets you use our new Lightning Lane entrance at select attractions and experiences at the Walt Disney World theme parks. On average, guests can enter 2 to 3 Lightning Lane attractions or experiences per day using the Lightning Lane entrance if the first selection is made early in the day.", "This unique service lets you use our new Lightning Lane entrance at select attractions and experiences at the Walt Disney World theme parks. On average, guests can enter 2 to 3 Lightning Lane attractions or experiences per day using the Lightning Lane entrance if the first selection is made early in the day."), new TextWithAccessibility("See Eligible Experiences, accessibilityText=See Eligible Experiences", (String) null, 2, (DefaultConstructorMarker) null), GenieIntroLinkType.SEE_ELIGIBLE_EXPERIENCES, ""));
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.o
                    public final Object invoke(Object obj, Object obj2) {
                        return MAGenieIntroAssetParagraphComposableKt.MAGenieIntroAssetParagraphComposablePreview$lambda$0$0((GenieIntroLinkType) obj, (String) obj2);
                    }
                };
                mVarA.G(objN);
            }
            MAGenieIntroAssetParagraphComposable(eVarF, mAGenieIntroAssetAndParagraph, (Function2) objN, mVarA, 390, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.p
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroAssetParagraphComposableKt.MAGenieIntroAssetParagraphComposablePreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroAssetParagraphComposablePreview$lambda$0$0(GenieIntroLinkType genieIntroLinkType, String str) {
        Intrinsics.checkNotNullParameter(genieIntroLinkType, "linkType");
        Intrinsics.checkNotNullParameter(str, "deeplinkId");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroAssetParagraphComposablePreview$lambda$1(int i, n1.m mVar, int i2) {
        MAGenieIntroAssetParagraphComposablePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
