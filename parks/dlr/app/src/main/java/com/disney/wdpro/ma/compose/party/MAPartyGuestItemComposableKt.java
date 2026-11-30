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
import com.disney.wdpro.ma.compose.party.MAPartyGuestItemComposableKt;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;", "data", "", "MAPartyGuestItemComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;Ln1/m;II)V", "MAPartyGuestItemComposablePreview", "(Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;Landroidx/compose/ui/e;Ln1/m;II)V", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartyGuestItemComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartyGuestItemComposable.kt\ncom/disney/wdpro/ma/compose/party/MAPartyGuestItemComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,119:1\n1282#2,6:120\n1282#2,6:164\n99#3:126\n96#3,9:127\n106#3:260\n80#4,6:136\n87#4,3:151\n90#4,2:160\n80#4,6:182\n87#4,3:197\n90#4,2:206\n94#4:212\n80#4,6:226\n87#4,3:241\n90#4,2:250\n94#4:255\n94#4:259\n391#5,9:142\n400#5:162\n391#5,9:188\n400#5:208\n401#5,2:210\n391#5,9:232\n400#5,3:252\n401#5,2:257\n4360#6,6:154\n4360#6,6:200\n4360#6,6:244\n113#7:163\n113#7:170\n113#7:171\n113#7:209\n113#7:214\n113#7:261\n70#8:172\n67#8,9:173\n77#8:213\n87#9:215\n83#9,10:216\n94#9:256\n*S KotlinDebug\n*F\n+ 1 MAPartyGuestItemComposable.kt\ncom/disney/wdpro/ma/compose/party/MAPartyGuestItemComposableKt\n*L\n41#1:120,6\n58#1:164,6\n50#1:126\n50#1:127,9\n50#1:260\n50#1:136,6\n50#1:151,3\n50#1:160,2\n64#1:182,6\n64#1:197,3\n64#1:206,2\n64#1:212\n76#1:226,6\n76#1:241,3\n76#1:250,2\n76#1:255\n50#1:259\n50#1:142,9\n50#1:162\n64#1:188,9\n64#1:208\n64#1:210,2\n76#1:232,9\n76#1:252,3\n50#1:257,2\n50#1:154,6\n64#1:200,6\n76#1:244,6\n57#1:163\n62#1:170\n66#1:171\n71#1:209\n75#1:214\n116#1:261\n64#1:172\n64#1:173,9\n64#1:213\n76#1:215\n76#1:216,10\n76#1:256\n*E\n"})
public final class MAPartyGuestItemComposableKt {
    public static final void MAPartyGuestItemComposable(@Nullable e eVar, @NotNull final MAPartyItemData mAPartyItemData, @Nullable m mVar, final int i, final int i2) {
        final e eVar2;
        int i3;
        e eVarF;
        int i4;
        Intrinsics.checkNotNullParameter(mAPartyItemData, "data");
        m mVarA = mVar.A(-549355595);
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
                w.Y(-549355595, i3, -1, "com.disney.wdpro.ma.compose.party.MAPartyGuestItemComposable (MAPartyGuestItemComposable.kt:31)");
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = mAPartyItemData.getChecked();
            if (mAPartyItemData.isEligible()) {
                mVarA.s(-2026951874);
                mVarA.q();
                eVarF = c.c(eVar3, booleanRef.element, false, j.j(j.b.c()), (f0.m) null, new Function1() { // from class: ty.f
                    public final Object invoke(Object obj) {
                        return MAPartyGuestItemComposableKt.MAPartyGuestItemComposable$lambda$0(booleanRef, ((Boolean) obj).booleanValue());
                    }
                }, 10, (Object) null);
            } else {
                mVarA.s(-2026763983);
                boolean zP = mVarA.P(mAPartyItemData);
                Object objN = mVarA.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function1() { // from class: ty.g
                        public final Object invoke(Object obj) {
                            return MAPartyGuestItemComposableKt.MAPartyGuestItemComposable$lambda$1$0(mAPartyItemData, (g0) obj);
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
                mVarA.s(-121029731);
                e.a aVar3 = e.a;
                e eVarR = i3.r(aVar3, x3.h.h(20));
                Object objN2 = mVarA.N();
                if (objN2 == m.a.a()) {
                    objN2 = new Function1() { // from class: ty.h
                        public final Object invoke(Object obj) {
                            return MAPartyGuestItemComposableKt.MAPartyGuestItemComposable$lambda$2$0$0((g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                i4 = 6;
                MAHyperionCheckboxComposableKt.MAHyperionCheckboxComposable(u.c(eVarR, (Function1) objN2), mAPartyItemData.getChecked(), mAPartyItemData.getOnCheckedChange(), false, mVarA, 0, 8);
                l3.a(i3.w(aVar3, x3.h.h(16)), mVarA, 6);
            } else {
                i4 = 6;
                mVarA.s(-123250199);
            }
            mVarA.q();
            e.a aVar4 = e.a;
            float f = 56;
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
            l3.a(i3.w(aVar4, x3.h.h(16)), mVarA, i4);
            d0 d0VarA = c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode3 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF3 = mVarA.f();
            e eVarE3 = androidx.compose.ui.c.e(mVarA, aVar4);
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
            MATextStyleConfig descriptionConfig = mAPartyItemData.getDescriptionConfig();
            if (descriptionConfig == null) {
                mVarA.s(-616849124);
            } else {
                mVarA.s(-616849123);
                oa.l(descriptionConfig.getTextWithAccessibility().getText(), p2.q(aVar4, descriptionConfig.getPadding().getStart-D9Ej5fM(), descriptionConfig.getPadding().getTop-D9Ej5fM(), descriptionConfig.getPadding().getEnd-D9Ej5fM(), descriptionConfig.getPadding().getBottom-D9Ej5fM()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, descriptionConfig.getFontStyle(), mVarA, 0, 0, 65532);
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
            w3VarC.a(new Function2() { // from class: ty.i
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyGuestItemComposableKt.MAPartyGuestItemComposable$lambda$3(eVar2, mAPartyItemData, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyGuestItemComposable$lambda$0(Ref.BooleanRef booleanRef, boolean z) {
        booleanRef.element = !booleanRef.element;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyGuestItemComposable$lambda$1$0(MAPartyItemData mAPartyItemData, g0 g0Var) {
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
    public static final Unit MAPartyGuestItemComposable$lambda$2$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyGuestItemComposable$lambda$3(e eVar, MAPartyItemData mAPartyItemData, int i, int i2, m mVar, int i3) {
        MAPartyGuestItemComposable(eVar, mAPartyItemData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MAPartyGuestItemComposablePreview(@NotNull final MAPartyItemData mAPartyItemData, @Nullable final e eVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(mAPartyItemData, "data");
        m mVarA = mVar.A(1685532751);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(mAPartyItemData) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                eVar = e.a;
            }
            if (w.P()) {
                w.Y(1685532751, i3, -1, "com.disney.wdpro.ma.compose.party.MAPartyGuestItemComposablePreview (MAPartyGuestItemComposable.kt:111)");
            }
            MAPartyGuestItemComposable(p2.n(i3.h(eVar, 0.0f, 1, (Object) null), x3.h.h(16)), mAPartyItemData, mVarA, (i3 << 3) & 112, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ty.j
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyGuestItemComposableKt.MAPartyGuestItemComposablePreview$lambda$0(mAPartyItemData, eVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyGuestItemComposablePreview$lambda$0(MAPartyItemData mAPartyItemData, e eVar, int i, int i2, m mVar, int i3) {
        MAPartyGuestItemComposablePreview(mAPartyItemData, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
