package com.disney.wdpro.ma.orion.compose.ui.party.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.common.MAImageConfig;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.orion.compose.models.party.ProductHeaderData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "data", "", "MAPartyProductHeaderComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartyProductHeaderComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartyProductHeaderComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyProductHeaderComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,91:1\n113#2:92\n113#2:173\n1282#3,6:93\n1282#3,6:211\n1282#3,6:217\n99#4,6:99\n106#4:230\n80#5,6:105\n87#5,3:120\n90#5,2:129\n80#5,6:142\n87#5,3:157\n90#5,2:166\n94#5:171\n80#5,6:184\n87#5,3:199\n90#5,2:208\n94#5:225\n94#5:229\n391#6,9:111\n400#6:131\n391#6,9:148\n400#6,3:168\n391#6,9:190\n400#6:210\n401#6,2:223\n401#6,2:227\n4360#7,6:123\n4360#7,6:160\n4360#7,6:202\n70#8:132\n67#8,9:133\n77#8:172\n87#9:174\n84#9,9:175\n94#9:226\n*S KotlinDebug\n*F\n+ 1 MAPartyProductHeaderComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyProductHeaderComposableKt\n*L\n36#1:92\n56#1:173\n37#1:93,6\n66#1:211,6\n81#1:217,6\n34#1:99,6\n34#1:230\n34#1:105,6\n34#1:120,3\n34#1:129,2\n43#1:142,6\n43#1:157,3\n43#1:166,2\n43#1:171\n55#1:184,6\n55#1:199,3\n55#1:208,2\n55#1:225\n34#1:229\n34#1:111,9\n34#1:131\n43#1:148,9\n43#1:168,3\n55#1:190,9\n55#1:210\n55#1:223,2\n34#1:227,2\n34#1:123,6\n43#1:160,6\n55#1:202,6\n43#1:132\n43#1:133,9\n43#1:172\n55#1:174\n55#1:175,9\n55#1:226\n*E\n"})
public final class MAPartyProductHeaderComposableKt {
    public static final void MAPartyProductHeaderComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final ProductHeaderData productHeaderData, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(productHeaderData, "data");
        n1.m mVarA = mVar.A(288948385);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? mVarA.changed(productHeaderData) : mVarA.P(productHeaderData) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(288948385, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyProductHeaderComposable (MAPartyProductHeaderComposable.kt:29)");
            }
            MAImageConfig productAssetConfig = productHeaderData.getProductAssetConfig();
            final MATextStyleConfig titleConfig = productHeaderData.getTitleConfig();
            final MATextStyleConfig dateConfig = productHeaderData.getDateConfig();
            float f = 16;
            androidx.compose.ui.e eVarR = p2.r(eVar3, 0.0f, 0.0f, 0.0f, x3.h.h(f), 7, (Object) null);
            androidx.compose.ui.e eVar4 = eVar3;
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.d0
                    public final Object invoke(Object obj) {
                        return MAPartyProductHeaderComposableKt.MAPartyProductHeaderComposable$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = g3.u.e(eVarR, true, (Function1) objN);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.e eVarJ = jVar.j();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarB = c3.b(eVarJ, aVar2.i(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            z2.g.a aVar3 = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarC = g3Var.c(i3.r(aVar4, productAssetConfig.getImageSize-D9Ej5fM()));
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarC);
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
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarI, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            MAAssetComposableKt.MAAssetComposable(p2.n(i3.r(aVar4, productAssetConfig.getImageSize-D9Ej5fM()), productAssetConfig.getPadding().getStart-D9Ej5fM()), productAssetConfig.getImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            mVarA.i();
            androidx.compose.ui.e eVarR2 = p2.r(aVar4, x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVarA, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, eVarR2);
            Function0 function0A3 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            n1.m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarA, aVar3.e());
            z4.b(mVarA4, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE4, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarQ = p2.q(aVar4, titleConfig.getPadding().getStart-D9Ej5fM(), titleConfig.getPadding().getTop-D9Ej5fM(), titleConfig.getPadding().getEnd-D9Ej5fM(), titleConfig.getPadding().getBottom-D9Ej5fM());
            boolean zP = mVarA.P(titleConfig);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.e0
                    public final Object invoke(Object obj) {
                        return MAPartyProductHeaderComposableKt.MAPartyProductHeaderComposable$lambda$1$1$0$0(titleConfig, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            oa.l(titleConfig.getTextWithAccessibility().getText(), g3.u.f(eVarQ, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(titleConfig.getTextAlign-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, titleConfig.getFontStyle(), mVarA, 0, 0, 65020);
            androidx.compose.ui.e eVarQ2 = p2.q(aVar4, dateConfig.getPadding().getStart-D9Ej5fM(), dateConfig.getPadding().getTop-D9Ej5fM(), dateConfig.getPadding().getEnd-D9Ej5fM(), dateConfig.getPadding().getBottom-D9Ej5fM());
            boolean zP2 = mVarA.P(dateConfig);
            Object objN3 = mVarA.N();
            if (zP2 || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.f0
                    public final Object invoke(Object obj) {
                        return MAPartyProductHeaderComposableKt.MAPartyProductHeaderComposable$lambda$1$1$1$0(dateConfig, (g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            mVar2 = mVarA;
            oa.l(dateConfig.getTextWithAccessibility().getText(), g3.u.f(eVarQ2, false, (Function1) objN3, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(dateConfig.getTextAlign-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, dateConfig.getFontStyle(), mVar2, 0, 0, 65020);
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.g0
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyProductHeaderComposableKt.MAPartyProductHeaderComposable$lambda$2(eVar2, productHeaderData, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyProductHeaderComposable$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyProductHeaderComposable$lambda$1$1$0$0(MATextStyleConfig mATextStyleConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyProductHeaderComposable$lambda$1$1$1$0(MATextStyleConfig mATextStyleConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyProductHeaderComposable$lambda$2(androidx.compose.ui.e eVar, ProductHeaderData productHeaderData, int i, int i2, n1.m mVar, int i3) {
        MAPartyProductHeaderComposable(eVar, productHeaderData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
