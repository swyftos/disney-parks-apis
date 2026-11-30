package com.disney.wdpro.ma.orion.compose.ui.product.selection;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.orion.compose.ui.product.selection.LegalDisclaimerComposableKt;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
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

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/product/selection/LegalDisclaimerComposableData;", "data", "", "LegalDisclaimerComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/product/selection/LegalDisclaimerComposableData;Ln1/m;II)V", "LegalDisclaimerComposablePreview", "(Lcom/disney/wdpro/ma/orion/compose/ui/product/selection/LegalDisclaimerComposableData;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLegalDisclaimerComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegalDisclaimerComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/product/selection/LegalDisclaimerComposableKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,68:1\n99#2:69\n95#2,10:70\n106#2:157\n80#3,6:80\n87#3,3:95\n90#3,2:104\n80#3,6:117\n87#3,3:132\n90#3,2:141\n94#3:152\n94#3:156\n391#4,9:86\n400#4:106\n391#4,9:123\n400#4:143\n401#4,2:150\n401#4,2:154\n4360#5,6:98\n4360#5,6:135\n87#6:107\n84#6,9:108\n94#6:153\n1282#7,6:144\n*S KotlinDebug\n*F\n+ 1 LegalDisclaimerComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/product/selection/LegalDisclaimerComposableKt\n*L\n26#1:69\n26#1:70,10\n26#1:157\n26#1:80,6\n26#1:95,3\n26#1:104,2\n30#1:117,6\n30#1:132,3\n30#1:141,2\n30#1:152\n26#1:156\n26#1:86,9\n26#1:106\n30#1:123,9\n30#1:143\n30#1:150,2\n26#1:154,2\n26#1:98,6\n30#1:135,6\n30#1:107\n30#1:108,9\n30#1:153\n41#1:144,6\n*E\n"})
public final class LegalDisclaimerComposableKt {
    public static final void LegalDisclaimerComposable(@Nullable e eVar, @NotNull final LegalDisclaimerComposableData legalDisclaimerComposableData, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        m mVar2;
        final e eVar3;
        Intrinsics.checkNotNullParameter(legalDisclaimerComposableData, "data");
        m mVarA = mVar.A(182280349);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(legalDisclaimerComposableData) : mVarA.P(legalDisclaimerComposableData) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(182280349, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.product.selection.LegalDisclaimerComposable (LegalDisclaimerComposable.kt:23)");
            }
            final MATextStyleConfig titleConfig = legalDisclaimerComposableData.getTitleConfig();
            j jVar = j.a;
            j.e eVarJ = jVar.j();
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarI = aVar.i();
            e.a aVar2 = e.a;
            d0 d0VarB = c3.b(eVarJ, cVarI, mVarA, 54);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, aVar2);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            g3 g3Var = g3.a;
            d0 d0VarA = c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, eVar4);
            Function0 function0A2 = aVar3.a();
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
            z4.b(mVarA3, d0VarA, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            g0 g0Var = g0.a;
            e eVarQ = p2.q(aVar2, titleConfig.getPadding().getStart-D9Ej5fM(), titleConfig.getPadding().getTop-D9Ej5fM(), titleConfig.getPadding().getEnd-D9Ej5fM(), titleConfig.getPadding().getBottom-D9Ej5fM());
            boolean zP = mVarA.P(titleConfig);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: f00.b
                    public final Object invoke(Object obj) {
                        return LegalDisclaimerComposableKt.LegalDisclaimerComposable$lambda$0$0$0$0(titleConfig, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarF = u.f(eVarQ, false, (Function1) objN, 1, (Object) null);
            String text = titleConfig.getTextWithAccessibility().getText();
            j3.g3 fontStyle = titleConfig.getFontStyle();
            mVar2 = mVarA;
            eVar3 = eVar4;
            oa.l(text, eVarF, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.f()), 0L, 0, false, 0, 0, (Function1) null, fontStyle, mVar2, 0, 0, 65020);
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
            w3VarC.a(new Function2() { // from class: f00.c
                public final Object invoke(Object obj, Object obj2) {
                    return LegalDisclaimerComposableKt.LegalDisclaimerComposable$lambda$1(eVar3, legalDisclaimerComposableData, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegalDisclaimerComposable$lambda$0$0$0$0(MATextStyleConfig mATextStyleConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegalDisclaimerComposable$lambda$1(e eVar, LegalDisclaimerComposableData legalDisclaimerComposableData, int i, int i2, m mVar, int i3) {
        LegalDisclaimerComposable(eVar, legalDisclaimerComposableData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void LegalDisclaimerComposablePreview(@NotNull final LegalDisclaimerComposableData legalDisclaimerComposableData, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(legalDisclaimerComposableData, "data");
        m mVarA = mVar.A(23934186);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(legalDisclaimerComposableData) : mVarA.P(legalDisclaimerComposableData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(23934186, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.product.selection.LegalDisclaimerComposablePreview (LegalDisclaimerComposable.kt:63)");
            }
            LegalDisclaimerComposable(null, legalDisclaimerComposableData, mVarA, (MATextStyleConfig.$stable << 3) | ((i2 << 3) & 112), 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: f00.a
                public final Object invoke(Object obj, Object obj2) {
                    return LegalDisclaimerComposableKt.LegalDisclaimerComposablePreview$lambda$0(legalDisclaimerComposableData, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegalDisclaimerComposablePreview$lambda$0(LegalDisclaimerComposableData legalDisclaimerComposableData, int i, m mVar, int i2) {
        LegalDisclaimerComposablePreview(legalDisclaimerComposableData, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
