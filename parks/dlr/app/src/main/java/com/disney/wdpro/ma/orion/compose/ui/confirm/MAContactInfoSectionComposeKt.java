package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.l0;
import c1.oa;
import c1.s6;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactInfoSectionComposeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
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

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionModel;", "data", "", "MAContactInfoSectionCompose", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionModel;Ln1/m;II)V", "MAContactInfoSectionComposePreview", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAContactInfoSectionCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAContactInfoSectionCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,84:1\n113#2:85\n113#2:86\n113#2:87\n113#2:88\n113#2:163\n87#3:89\n84#3,9:90\n87#3:126\n84#3,9:127\n94#3:167\n94#3:171\n80#4,6:99\n87#4,3:114\n90#4,2:123\n80#4,6:136\n87#4,3:151\n90#4,2:160\n94#4:166\n94#4:170\n391#5,9:105\n400#5:125\n391#5,9:142\n400#5:162\n401#5,2:164\n401#5,2:168\n4360#6,6:117\n4360#6,6:154\n*S KotlinDebug\n*F\n+ 1 MAContactInfoSectionCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionComposeKt\n*L\n30#1:85\n31#1:86\n32#1:87\n33#1:88\n42#1:163\n27#1:89\n27#1:90,9\n37#1:126\n37#1:127,9\n37#1:167\n27#1:171\n27#1:99,6\n27#1:114,3\n27#1:123,2\n37#1:136,6\n37#1:151,3\n37#1:160,2\n37#1:166\n27#1:170\n27#1:105,9\n27#1:125\n37#1:142,9\n37#1:162\n37#1:164,2\n27#1:168,2\n27#1:117,6\n37#1:154,6\n*E\n"})
public final class MAContactInfoSectionComposeKt {
    public static final void MAContactInfoSectionCompose(@Nullable e eVar, @NotNull final MAContactInfoSectionModel mAContactInfoSectionModel, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        m mVar2;
        final e eVar3;
        Intrinsics.checkNotNullParameter(mAContactInfoSectionModel, "data");
        m mVarA = mVar.A(1183574551);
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
            i3 |= mVarA.P(mAContactInfoSectionModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(1183574551, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactInfoSectionCompose (MAContactInfoSectionCompose.kt:25)");
            }
            float f = 20;
            float f2 = 16;
            e eVarD = h.d(p2.q(eVar4, x3.h.h(f2), x3.h.h(f), x3.h.h(f2), x3.h.h(f)), i0.b.k(), (x1) null, 2, (Object) null);
            j jVar = j.a;
            j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarD);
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
            e.a aVar3 = e.a;
            d0 d0VarA2 = c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, aVar3);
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
            z4.b(mVarA3, d0VarA2, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            e eVarR = p2.r(aVar3, 0.0f, 0.0f, 0.0f, x3.h.h(6), 7, (Object) null);
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            mVar2 = mVarA;
            eVar3 = eVar4;
            oa.l(mAContactInfoSectionModel.getEmail().getLabel().getText(), eVarR, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar2, 48, 0, 65532);
            oa.l(mAContactInfoSectionModel.getEmail().getValue(), (e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65534);
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.i
                public final Object invoke(Object obj, Object obj2) {
                    return MAContactInfoSectionComposeKt.MAContactInfoSectionCompose$lambda$1(eVar3, mAContactInfoSectionModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAContactInfoSectionCompose$lambda$1(e eVar, MAContactInfoSectionModel mAContactInfoSectionModel, int i, int i2, m mVar, int i3) {
        MAContactInfoSectionCompose(eVar, mAContactInfoSectionModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MAContactInfoSectionComposePreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(165779736);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(165779736, i, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactInfoSectionComposePreview (MAContactInfoSectionCompose.kt:65)");
            }
            MAHyperionThemeKt.MAHyperionTheme((l0) null, (MAHyperionTypography) null, (s6) null, ComposableSingletons$MAContactInfoSectionComposeKt.INSTANCE.getLambda$1417819907$orion_compose_ui_release(), mVarA, 3072, 7);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.h
                public final Object invoke(Object obj, Object obj2) {
                    return MAContactInfoSectionComposeKt.MAContactInfoSectionComposePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAContactInfoSectionComposePreview$lambda$0(int i, m mVar, int i2) {
        MAContactInfoSectionComposePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
