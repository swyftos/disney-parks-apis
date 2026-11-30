package com.disney.wdpro.ma.orion.ui.review.flex.mods;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import c1.l0;
import c1.oa;
import c1.s6;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewSelectionOriginalFooterViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.v;
import x2.d0;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "data", "Landroidx/compose/ui/e;", "modifier", "", "OrionReviewSelectionOriginalFooterComposable", "(Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;Landroidx/compose/ui/e;Ln1/m;II)V", "Lkotlin/Function0;", "content", "OrionReviewSelectionOriginalFooterTheme", "(Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "DefaultPreview", "(Ln1/m;I)V", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewSelectionOriginalFooterView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewSelectionOriginalFooterView.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewSelectionOriginalFooterViewKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,170:1\n113#2:171\n113#2:282\n113#2:287\n113#2:288\n113#2:289\n113#2:294\n113#2:295\n113#2:296\n87#3:172\n84#3,9:173\n87#3:245\n84#3,9:246\n94#3:286\n94#3:300\n80#4,6:182\n87#4,3:197\n90#4,2:206\n80#4,6:218\n87#4,3:233\n90#4,2:242\n80#4,6:255\n87#4,3:270\n90#4,2:279\n94#4:285\n94#4:292\n94#4:299\n391#5,9:188\n400#5:208\n391#5,9:224\n400#5:244\n391#5,9:261\n400#5:281\n401#5,2:283\n401#5,2:290\n401#5,2:297\n4360#6,6:200\n4360#6,6:236\n4360#6,6:273\n99#7:209\n97#7,8:210\n106#7:293\n*S KotlinDebug\n*F\n+ 1 OrionReviewSelectionOriginalFooterView.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewSelectionOriginalFooterViewKt\n*L\n38#1:171\n59#1:282\n66#1:287\n67#1:288\n68#1:289\n80#1:294\n91#1:295\n102#1:296\n36#1:172\n36#1:173,9\n41#1:245\n41#1:246,9\n41#1:286\n36#1:300\n36#1:182,6\n36#1:197,3\n36#1:206,2\n40#1:218,6\n40#1:233,3\n40#1:242,2\n41#1:255,6\n41#1:270,3\n41#1:279,2\n41#1:285\n40#1:292\n36#1:299\n36#1:188,9\n36#1:208\n40#1:224,9\n40#1:244\n41#1:261,9\n41#1:281\n41#1:283,2\n40#1:290,2\n36#1:297,2\n36#1:200,6\n40#1:236,6\n41#1:273,6\n40#1:209\n40#1:210,8\n40#1:293\n*E\n"})
public final class OrionReviewSelectionOriginalFooterViewKt {
    public static final void DefaultPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-331800343);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-331800343, i, -1, "com.disney.wdpro.ma.orion.ui.review.flex.mods.DefaultPreview (OrionReviewSelectionOriginalFooterView.kt:121)");
            }
            OrionReviewSelectionOriginalFooterTheme(ComposableSingletons$OrionReviewSelectionOriginalFooterViewKt.INSTANCE.m842getLambda$1480286516$orion_ui_release(), mVarA, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: a20.c
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewSelectionOriginalFooterViewKt.DefaultPreview$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DefaultPreview$lambda$0(int i, m mVar, int i2) {
        DefaultPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:47:0x013b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0147  */
    /* JADX WARN: Code duplicated, block: B:51:0x014b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0178  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:68:0x0203  */
    /* JADX WARN: Code duplicated, block: B:71:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:76:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void OrionReviewSelectionOriginalFooterComposable(@NotNull final OrionReviewOriginalFooterType orionReviewOriginalFooterType, @Nullable e eVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        final e eVar2;
        boolean z;
        m mVar2;
        w3 w3VarC;
        e eVar3;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        e.a aVar;
        int iHashCode2;
        Function0 function0A2;
        m mVarA2;
        Function2 function2B2;
        int iHashCode3;
        Function0 function0A3;
        m mVarA3;
        Function2 function2B3;
        Intrinsics.checkNotNullParameter(orionReviewOriginalFooterType, "data");
        m mVarA4 = mVar.A(1394642056);
        if ((i & 6) == 0) {
            i3 = (mVarA4.changed(orionReviewOriginalFooterType) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA4.changed(eVar2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (w.P()) {
                    w.Y(1394642056, i3, -1, "com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewSelectionOriginalFooterComposable (OrionReviewSelectionOriginalFooterView.kt:34)");
                }
                b2.e.a aVar2 = b2.e.a;
                b2.e.b bVarK = aVar2.k();
                float f = 16;
                float f2 = 20;
                e eVarQ = p2.q(eVar3, h.h(f), h.h(f2), h.h(f), h.h(f2));
                j jVar = j.a;
                d0 d0VarA = c0.a(jVar.k(), bVarK, mVarA4, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF = mVarA4.f();
                e eVarE = c.e(mVarA4, eVarQ);
                g.a aVar3 = g.k0;
                function0A = aVar3.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarA, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                g0 g0Var = g0.a;
                aVar = e.a;
                e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
                d0 d0VarB = c3.b(jVar.j(), aVar2.l(), mVarA4, 6);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF2 = mVarA4.f();
                e eVarE2 = c.e(mVarA4, eVarH);
                function0A2 = aVar3.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarB, aVar3.e());
                z4.b(mVarA2, i0VarF2, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar3.f());
                e eVarD = f3.d(g3.a, aVar, 1.0f, false, 2, (Object) null);
                d0 d0VarA2 = c0.a(jVar.k(), aVar2.k(), mVarA4, 0);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF3 = mVarA4.f();
                e eVarE3 = c.e(mVarA4, eVarD);
                function0A3 = aVar3.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarA2, aVar3.e());
                z4.b(mVarA3, i0VarF3, aVar3.g());
                function2B3 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE3, aVar3.f());
                String originalTitle = orionReviewOriginalFooterType.getOriginalTitle();
                MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
                e eVar4 = eVar3;
                MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
                MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
                oa.l(originalTitle, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA4, 0, 0, 65534);
                String description = orionReviewOriginalFooterType.getDescription();
                MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
                float f3 = 0;
                float f4 = 4;
                oa.l(description, p2.q(aVar, h.h(f3), h.h(f4), h.h(23), h.h(f3)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVarA4, 48, 0, 65532);
                mVarA4.i();
                if (orionReviewOriginalFooterType instanceof OrionReviewOriginalFooterType.OrionReviewOriginalExperienceFooter) {
                    mVarA4.s(-1824596387);
                    float f5 = 48;
                    MAAssetComposableKt.MAAssetComposable(f2.e.a(i3.i(i3.w(aVar, h.h(f5)), h.h(f5)), o0.h.d(h.h(10))), ((OrionReviewOriginalFooterType.OrionReviewOriginalExperienceFooter) orionReviewOriginalFooterType).getThumbnail(), (String) null, (x2.h) null, mVarA4, 0, 12);
                } else {
                    mVarA4.s(-1827497088);
                }
                mVarA4.q();
                mVarA4.i();
                mVar2 = mVarA4;
                oa.l(orionReviewOriginalFooterType.getExperienceName(), p2.q(aVar, h.h(f3), h.h(f), h.h(f3), h.h(f3)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar2, 48, 0, 65532);
                oa.l(orionReviewOriginalFooterType.getRedeemBetween(), p2.q(aVar, h.h(f3), h.h(f4), h.h(f3), h.h(f3)), mAHyperionColors.getSlate().getColor900-0d7_KjU(), 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 48, 0, 65528);
                oa.l(orionReviewOriginalFooterType.getPartySize(), p2.q(aVar, h.h(f3), h.h(f4), h.h(f3), h.h(f3)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 48, 0, 65532);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar4;
            } else {
                mVar2 = mVarA4;
                mVar2.n();
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: a20.f
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionReviewSelectionOriginalFooterViewKt.OrionReviewSelectionOriginalFooterComposable$lambda$1(orionReviewOriginalFooterType, eVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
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
        if (mVarA4.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = e.a;
            } else {
                eVar3 = eVar2;
            }
            if (w.P()) {
                w.Y(1394642056, i3, -1, "com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewSelectionOriginalFooterComposable (OrionReviewSelectionOriginalFooterView.kt:34)");
            }
            b2.e.a aVar4 = b2.e.a;
            b2.e.b bVarK2 = aVar4.k();
            float f6 = 16;
            float f7 = 20;
            e eVarQ2 = p2.q(eVar3, h.h(f6), h.h(f7), h.h(f6), h.h(f7));
            j jVar2 = j.a;
            d0 d0VarA3 = c0.a(jVar2.k(), bVarK2, mVarA4, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
            i0 i0VarF4 = mVarA4.f();
            e eVarE4 = c.e(mVarA4, eVarQ2);
            g.a aVar5 = g.k0;
            function0A = aVar5.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A);
            } else {
                mVarA4.g();
            }
            mVarA = z4.a(mVarA4);
            z4.b(mVarA, d0VarA3, aVar5.e());
            z4.b(mVarA, i0VarF4, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar5.f());
            g0 g0Var2 = g0.a;
            aVar = e.a;
            e eVarH2 = i3.h(aVar, 0.0f, 1, (Object) null);
            d0 d0VarB2 = c3.b(jVar2.j(), aVar4.l(), mVarA4, 6);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
            i0 i0VarF5 = mVarA4.f();
            e eVarE5 = c.e(mVarA4, eVarH2);
            function0A2 = aVar5.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A2);
            } else {
                mVarA4.g();
            }
            mVarA2 = z4.a(mVarA4);
            z4.b(mVarA2, d0VarB2, aVar5.e());
            z4.b(mVarA2, i0VarF5, aVar5.g());
            function2B2 = aVar5.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE5, aVar5.f());
            e eVarD2 = f3.d(g3.a, aVar, 1.0f, false, 2, (Object) null);
            d0 d0VarA4 = c0.a(jVar2.k(), aVar4.k(), mVarA4, 0);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
            i0 i0VarF6 = mVarA4.f();
            e eVarE6 = c.e(mVarA4, eVarD2);
            function0A3 = aVar5.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A3);
            } else {
                mVarA4.g();
            }
            mVarA3 = z4.a(mVarA4);
            z4.b(mVarA3, d0VarA4, aVar5.e());
            z4.b(mVarA3, i0VarF6, aVar5.g());
            function2B3 = aVar5.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE6, aVar5.f());
            String originalTitle2 = orionReviewOriginalFooterType.getOriginalTitle();
            MAHyperionTypography.Companion companion2 = MAHyperionTypography.Companion;
            e eVar5 = eVar3;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight3 = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors2 = MAHyperionColors.INSTANCE;
            oa.l(originalTitle2, (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight3, 16, mAHyperionColors2.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA4, 0, 0, 65534);
            String description2 = orionReviewOriginalFooterType.getDescription();
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight4 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
            float f8 = 0;
            float f9 = 4;
            oa.l(description2, p2.q(aVar, h.h(f8), h.h(f9), h.h(23), h.h(f8)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight4, 14, mAHyperionColors2.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVarA4, 48, 0, 65532);
            mVarA4.i();
            if (orionReviewOriginalFooterType instanceof OrionReviewOriginalFooterType.OrionReviewOriginalExperienceFooter) {
                mVarA4.s(-1824596387);
                float f11 = 48;
                MAAssetComposableKt.MAAssetComposable(f2.e.a(i3.i(i3.w(aVar, h.h(f11)), h.h(f11)), o0.h.d(h.h(10))), ((OrionReviewOriginalFooterType.OrionReviewOriginalExperienceFooter) orionReviewOriginalFooterType).getThumbnail(), (String) null, (x2.h) null, mVarA4, 0, 12);
            } else {
                mVarA4.s(-1827497088);
            }
            mVarA4.q();
            mVarA4.i();
            mVar2 = mVarA4;
            oa.l(orionReviewOriginalFooterType.getExperienceName(), p2.q(aVar, h.h(f8), h.h(f6), h.h(f8), h.h(f8)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight3, 16, mAHyperionColors2.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar2, 48, 0, 65532);
            oa.l(orionReviewOriginalFooterType.getRedeemBetween(), p2.q(aVar, h.h(f8), h.h(f9), h.h(f8), h.h(f8)), mAHyperionColors2.getSlate().getColor900-0d7_KjU(), 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight4, 14, mAHyperionColors2.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 48, 0, 65528);
            oa.l(orionReviewOriginalFooterType.getPartySize(), p2.q(aVar, h.h(f8), h.h(f9), h.h(f8), h.h(f8)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion2, hyperionFontWeight4, 14, mAHyperionColors2.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 48, 0, 65532);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar5;
        } else {
            mVar2 = mVarA4;
            mVar2.n();
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: a20.f
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewSelectionOriginalFooterViewKt.OrionReviewSelectionOriginalFooterComposable$lambda$1(orionReviewOriginalFooterType, eVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionReviewSelectionOriginalFooterComposable$lambda$1(OrionReviewOriginalFooterType orionReviewOriginalFooterType, e eVar, int i, int i2, m mVar, int i3) {
        OrionReviewSelectionOriginalFooterComposable(orionReviewOriginalFooterType, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void OrionReviewSelectionOriginalFooterTheme(@NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function2, "content");
        m mVarA = mVar.A(605482617);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(605482617, i2, -1, "com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewSelectionOriginalFooterTheme (OrionReviewSelectionOriginalFooterView.kt:108)");
            }
            MAHyperionThemeKt.MAHyperionTheme((l0) null, (MAHyperionTypography) null, (s6) null, v.e(-1770245404, true, new Function2() { // from class: a20.d
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewSelectionOriginalFooterViewKt.OrionReviewSelectionOriginalFooterTheme$lambda$0(function2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 3072, 7);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: a20.e
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewSelectionOriginalFooterViewKt.OrionReviewSelectionOriginalFooterTheme$lambda$1(function2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionReviewSelectionOriginalFooterTheme$lambda$0(final Function2 function2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1770245404, i, -1, "com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewSelectionOriginalFooterTheme.<anonymous> (OrionReviewSelectionOriginalFooterView.kt:110)");
            }
            v7.c(i3.A(e.a, b2.e.a.l(), false, 2, (Object) null), (x1) null, MAHyperionColors.INSTANCE.getCoolGrey().getColor100-0d7_KjU(), 0L, (t) null, 0.0f, v.e(2145643560, true, new Function2() { // from class: a20.b
                public final Object invoke(Object obj, Object obj2) {
                    return OrionReviewSelectionOriginalFooterViewKt.OrionReviewSelectionOriginalFooterTheme$lambda$0$0(function2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 1572870, 58);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionReviewSelectionOriginalFooterTheme$lambda$0$0(Function2 function2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(2145643560, i, -1, "com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewSelectionOriginalFooterTheme.<anonymous>.<anonymous> (OrionReviewSelectionOriginalFooterView.kt:114)");
            }
            function2.invoke(mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionReviewSelectionOriginalFooterTheme$lambda$1(Function2 function2, int i, m mVar, int i2) {
        OrionReviewSelectionOriginalFooterTheme(function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
