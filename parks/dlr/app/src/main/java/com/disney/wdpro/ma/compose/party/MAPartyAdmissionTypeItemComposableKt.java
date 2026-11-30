package com.disney.wdpro.ma.compose.party;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.selection.c;
import androidx.compose.ui.e;
import c1.oa;
import com.disney.wdpro.ma.compose.party.MAPartyAdmissionTypeItemComposableKt;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.checkbox.MAHyperionCheckboxComposableKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.google.ar.core.ImageMetadata;
import g3.g0;
import g3.j;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.h;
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
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;", "data", "", "MAPartyAdmissionTypeItemComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;Ln1/m;II)V", "MAPartyAdmissionTypeItemComposablePreview", "(Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;Ln1/m;I)V", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartyAdmissionTypeItemComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartyAdmissionTypeItemComposable.kt\ncom/disney/wdpro/ma/compose/party/MAPartyAdmissionTypeItemComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,117:1\n1282#2,6:118\n1282#2,6:162\n1282#2,3:213\n1285#2,3:217\n99#3:124\n96#3,9:125\n106#3:264\n80#4,6:134\n87#4,3:149\n90#4,2:158\n80#4,6:180\n87#4,3:195\n90#4,2:204\n94#4:210\n80#4,6:230\n87#4,3:245\n90#4,2:254\n94#4:259\n94#4:263\n391#5,9:140\n400#5:160\n391#5,9:186\n400#5:206\n401#5,2:208\n391#5,9:236\n400#5,3:256\n401#5,2:261\n4360#6,6:152\n4360#6,6:198\n4360#6,6:248\n113#7:161\n113#7:168\n113#7:169\n113#7:207\n113#7:212\n113#7:216\n70#8:170\n67#8,9:171\n77#8:211\n87#9:220\n84#9,9:221\n94#9:260\n*S KotlinDebug\n*F\n+ 1 MAPartyAdmissionTypeItemComposable.kt\ncom/disney/wdpro/ma/compose/party/MAPartyAdmissionTypeItemComposableKt\n*L\n40#1:118,6\n57#1:162,6\n75#1:213,3\n75#1:217,3\n49#1:124\n49#1:125,9\n49#1:264\n49#1:134,6\n49#1:149,3\n49#1:158,2\n63#1:180,6\n63#1:195,3\n63#1:204,2\n63#1:210\n78#1:230,6\n78#1:245,3\n78#1:254,2\n78#1:259\n49#1:263\n49#1:140,9\n49#1:160\n63#1:186,9\n63#1:206\n63#1:208,2\n78#1:236,9\n78#1:256,3\n49#1:261,2\n49#1:152,6\n63#1:198,6\n78#1:248,6\n56#1:161\n61#1:168\n65#1:169\n70#1:207\n74#1:212\n76#1:216\n63#1:170\n63#1:171,9\n63#1:211\n78#1:220\n78#1:221,9\n78#1:260\n*E\n"})
public final class MAPartyAdmissionTypeItemComposableKt {
    public static final void MAPartyAdmissionTypeItemComposable(@Nullable e eVar, @NotNull final MAPartyItemData mAPartyItemData, @Nullable m mVar, final int i, final int i2) {
        final e eVar2;
        int i3;
        e eVarF;
        String str;
        int i4;
        TextWithAccessibility textWithAccessibility;
        Intrinsics.checkNotNullParameter(mAPartyItemData, "data");
        m mVarA = mVar.A(1081859807);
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
            i3 |= mVarA.P(mAPartyItemData) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar3 = i5 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(1081859807, i3, -1, "com.disney.wdpro.ma.compose.party.MAPartyAdmissionTypeItemComposable (MAPartyAdmissionTypeItemComposable.kt:30)");
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = mAPartyItemData.getChecked();
            if (mAPartyItemData.isEligible()) {
                mVarA.s(251110100);
                mVarA.q();
                eVarF = c.c(eVar3, booleanRef.element, false, j.j(j.b.c()), (f0.m) null, new Function1() { // from class: ty.b
                    public final Object invoke(Object obj) {
                        return MAPartyAdmissionTypeItemComposableKt.MAPartyAdmissionTypeItemComposable$lambda$0(booleanRef, ((Boolean) obj).booleanValue());
                    }
                }, 10, (Object) null);
            } else {
                mVarA.s(251297991);
                boolean zP = mVarA.P(mAPartyItemData);
                Object objN = mVarA.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function1() { // from class: ty.c
                        public final Object invoke(Object obj) {
                            return MAPartyAdmissionTypeItemComposableKt.MAPartyAdmissionTypeItemComposable$lambda$1$0(mAPartyItemData, (g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                eVarF = u.f(eVar3, false, (Function1) objN, 1, (Object) null);
                mVarA.q();
            }
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarI = aVar.i();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            d0 d0VarB = c3.b(jVar.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            if (mAPartyItemData.isEligible()) {
                mVarA.s(1918884915);
                e.a aVar3 = e.a;
                e eVarR = i3.r(aVar3, x3.h.h(20));
                Object objN2 = mVarA.N();
                if (objN2 == m.a.a()) {
                    objN2 = new Function1() { // from class: ty.d
                        public final Object invoke(Object obj) {
                            return MAPartyAdmissionTypeItemComposableKt.MAPartyAdmissionTypeItemComposable$lambda$2$0$0((g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                str = null;
                i4 = 6;
                MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable(u.c(eVarR, (Function1) objN2), mAPartyItemData.getChecked(), mAPartyItemData.getOnCheckedChange(), false, mVarA, 0, 8);
                l3.a(i3.w(aVar3, x3.h.h(16)), mVarA, 6);
            } else {
                str = null;
                i4 = 6;
                mVarA.s(1916701151);
            }
            mVarA.q();
            e.a aVar4 = e.a;
            float f = 42;
            e eVarC = g3Var.c(i3.r(aVar4, x3.h.h(f)));
            d0 d0VarI = q.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarC);
            Function0 function0A2 = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarI, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            MAAssetComposableKt.MAAssetComposable(i3.r(aVar4, x3.h.h(f)), mAPartyItemData.getImageAssetType(), (String) null, (x2.h) null, mVarA, 6, 12);
            mVarA.i();
            float f2 = 8;
            l3.a(i3.w(aVar4, x3.h.h(f2)), mVarA, i4);
            Object objN3 = mVarA.N();
            if (objN3 == m.a.a()) {
                MATextStyleConfig descriptionConfig = mAPartyItemData.getDescriptionConfig();
                String text = (descriptionConfig == null || (textWithAccessibility = descriptionConfig.getTextWithAccessibility()) == null) ? str : textWithAccessibility.getText();
                if (text == null || StringsKt.isBlank(text)) {
                    f2 = 0;
                }
                objN3 = x3.h.e(x3.h.h(f2));
                mVarA.G(objN3);
            }
            e eVarR2 = p2.r(aVar4, 0.0f, ((x3.h) objN3).o(), 0.0f, 0.0f, 13, (Object) null);
            d0 d0VarA = c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode3 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF3 = mVarA.f();
            e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarR2);
            Function0 function0A3 = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarA, aVar2.e());
            z4.b(mVarA4, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            e eVar4 = eVar3;
            oa.l(mAPartyItemData.getNameConfig().getTextWithAccessibility().getText(), p2.q(aVar4, mAPartyItemData.getNameConfig().getPadding().getStart-D9Ej5fM(), mAPartyItemData.getNameConfig().getPadding().getTop-D9Ej5fM(), mAPartyItemData.getNameConfig().getPadding().getEnd-D9Ej5fM(), mAPartyItemData.getNameConfig().getPadding().getBottom-D9Ej5fM()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, mAPartyItemData.getNameConfig().getFontStyle(), mVarA, 0, 0, 65532);
            mVarA = mVarA;
            MATextStyleConfig descriptionConfig2 = mAPartyItemData.getDescriptionConfig();
            if (descriptionConfig2 == null) {
                mVarA.s(-2014810702);
            } else {
                mVarA.s(-2014810701);
                oa.l(descriptionConfig2.getTextWithAccessibility().getText(), p2.q(aVar4, descriptionConfig2.getPadding().getStart-D9Ej5fM(), descriptionConfig2.getPadding().getTop-D9Ej5fM(), descriptionConfig2.getPadding().getEnd-D9Ej5fM(), descriptionConfig2.getPadding().getBottom-D9Ej5fM()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, descriptionConfig2.getFontStyle(), mVarA, 0, 0, 65532);
                mVarA = mVarA;
                Unit unit = Unit.INSTANCE;
            }
            mVarA.q();
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ty.e
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyAdmissionTypeItemComposableKt.MAPartyAdmissionTypeItemComposable$lambda$3(eVar2, mAPartyItemData, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyAdmissionTypeItemComposable$lambda$0(Ref.BooleanRef booleanRef, boolean z) {
        booleanRef.element = !booleanRef.element;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyAdmissionTypeItemComposable$lambda$1$0(MAPartyItemData mAPartyItemData, g0 g0Var) {
        String accessibilityText;
        TextWithAccessibility textWithAccessibility;
        TextWithAccessibility textWithAccessibility2;
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        MATextStyleConfig descriptionConfig = mAPartyItemData.getDescriptionConfig();
        String accessibilityText2 = null;
        String accessibilityText3 = (descriptionConfig == null || (textWithAccessibility2 = descriptionConfig.getTextWithAccessibility()) == null) ? null : textWithAccessibility2.getAccessibilityText();
        if (accessibilityText3 == null || StringsKt.isBlank(accessibilityText3)) {
            accessibilityText = mAPartyItemData.getNameConfig().getTextWithAccessibility().getAccessibilityText();
        } else {
            String accessibilityText4 = mAPartyItemData.getNameConfig().getTextWithAccessibility().getAccessibilityText();
            MATextStyleConfig descriptionConfig2 = mAPartyItemData.getDescriptionConfig();
            if (descriptionConfig2 != null && (textWithAccessibility = descriptionConfig2.getTextWithAccessibility()) != null) {
                accessibilityText2 = textWithAccessibility.getAccessibilityText();
            }
            accessibilityText = accessibilityText4 + ", " + accessibilityText2;
        }
        g3.d0.f0(g0Var, accessibilityText);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyAdmissionTypeItemComposable$lambda$2$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyAdmissionTypeItemComposable$lambda$3(e eVar, MAPartyItemData mAPartyItemData, int i, int i2, m mVar, int i3) {
        MAPartyAdmissionTypeItemComposable(eVar, mAPartyItemData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MAPartyAdmissionTypeItemComposablePreview(@NotNull final MAPartyItemData mAPartyItemData, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mAPartyItemData, "data");
        m mVarA = mVar.A(-1444047252);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mAPartyItemData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1444047252, i2, -1, "com.disney.wdpro.ma.compose.party.MAPartyAdmissionTypeItemComposablePreview (MAPartyAdmissionTypeItemComposable.kt:113)");
            }
            MAPartyAdmissionTypeItemComposable(null, mAPartyItemData, mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ty.a
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyAdmissionTypeItemComposableKt.MAPartyAdmissionTypeItemComposablePreview$lambda$0(mAPartyItemData, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyAdmissionTypeItemComposablePreview$lambda$0(MAPartyItemData mAPartyItemData, int i, m mVar, int i2) {
        MAPartyAdmissionTypeItemComposablePreview(mAPartyItemData, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
