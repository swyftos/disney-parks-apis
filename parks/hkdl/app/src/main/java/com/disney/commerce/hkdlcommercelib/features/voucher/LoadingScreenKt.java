package com.disney.commerce.hkdlcommercelib.features.voucher;

import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Map;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\u0006\u001a\u000f\u0010\t\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\u0006\u001a\u000f\u0010\n\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000f²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/hkdlcore/views/loading/LoadingState;", "loadingState", C4Constants.LogDomain.DEFAULT, "LoadingScreen", "(Lcom/disney/hkdlcore/views/loading/LoadingState;Landroidx/compose/runtime/Composer;I)V", "LoadingAnimation", "(Landroidx/compose/runtime/Composer;I)V", "FullScreenLoadingContainer", "FullScreenLoadingEnableToolbarContainer", "TransparentLoadingContainer", "PreviewLoadingScreen", "Lud/j;", "composition", C4Constants.LogDomain.DEFAULT, "progress", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLoadingScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingScreen.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/LoadingScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,167:1\n87#2,6:168\n94#2:204\n87#2,6:224\n94#2:260\n87#2:268\n83#2,10:269\n87#2,6:319\n94#2:355\n94#2:359\n87#2,6:372\n94#2:408\n80#3,6:174\n87#3,3:189\n90#3,2:198\n94#3:203\n80#3,6:230\n87#3,3:245\n90#3,2:254\n94#3:259\n80#3,6:279\n87#3,3:294\n90#3,2:303\n80#3,6:325\n87#3,3:340\n90#3,2:349\n94#3:354\n94#3:358\n80#3,6:378\n87#3,3:393\n90#3,2:402\n94#3:407\n391#4,9:180\n400#4,3:200\n391#4,9:236\n400#4,3:256\n391#4,9:285\n400#4:305\n391#4,9:331\n400#4,3:351\n401#4,2:356\n391#4,9:384\n400#4,3:404\n4360#5,6:192\n4360#5,6:248\n4360#5,6:297\n4360#5,6:343\n4360#5,6:396\n113#6:205\n113#6:306\n1282#7,6:206\n1282#7,6:212\n1282#7,6:218\n1282#7,6:261\n1282#7,6:307\n1282#7,6:313\n1282#7,6:360\n1282#7,6:366\n75#8:267\n85#9:409\n85#9:410\n*S KotlinDebug\n*F\n+ 1 LoadingScreen.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/LoadingScreenKt\n*L\n57#1:168,6\n57#1:204\n90#1:224,6\n90#1:260\n112#1:268\n112#1:269,10\n114#1:319,6\n114#1:355\n112#1:359\n138#1:372,6\n138#1:408\n57#1:174,6\n57#1:189,3\n57#1:198,2\n57#1:203\n90#1:230,6\n90#1:245,3\n90#1:254,2\n90#1:259\n112#1:279,6\n112#1:294,3\n112#1:303,2\n114#1:325,6\n114#1:340,3\n114#1:349,2\n114#1:354\n112#1:358\n138#1:378,6\n138#1:393,3\n138#1:402,2\n138#1:407\n57#1:180,9\n57#1:200,3\n90#1:236,9\n90#1:256,3\n112#1:285,9\n112#1:305\n114#1:331,9\n114#1:351,3\n112#1:356,2\n138#1:384,9\n138#1:404,3\n57#1:192,6\n90#1:248,6\n112#1:297,6\n114#1:343,6\n138#1:396,6\n81#1:205\n113#1:306\n84#1:206,6\n96#1:212,6\n99#1:218,6\n104#1:261,6\n124#1:307,6\n127#1:313,6\n148#1:360,6\n151#1:366,6\n111#1:267\n70#1:409\n75#1:410\n*E\n"})
public final class LoadingScreenKt {
    public static final void FullScreenLoadingContainer(Composer composer, final int i) {
        Composer composerD = composer.D(1089249120);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1089249120, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.FullScreenLoadingContainer (LoadingScreen.kt:88)");
            }
            Modifier modifierD = androidx.compose.foundation.h.d(g3.d(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.white_50_alpha, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = e0.l.a();
                composerD.I(objO);
            }
            e0.m mVar = (e0.m) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.e0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = androidx.compose.foundation.z.f(modifierD, mVar, (androidx.compose.foundation.e1) null, true, (String) null, (d3.j) null, (Function0) objO2, 24, (Object) null);
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            composerD.l();
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.f0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO3);
            }
            d.m.g(true, (Function0) objO3, composerD, 54, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.g0
                public final Object invoke(Object obj, Object obj2) {
                    return LoadingScreenKt.FullScreenLoadingContainer$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenLoadingContainer$lambda$4(int i, Composer composer, int i2) {
        FullScreenLoadingContainer(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FullScreenLoadingEnableToolbarContainer(Composer composer, final int i) {
        Composer composerD = composer.D(-143426766);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-143426766, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.FullScreenLoadingEnableToolbarContainer (LoadingScreen.kt:109)");
            }
            Modifier.a aVar = Modifier.a;
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar2.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            j3.a(g3.r(aVar, u3.h.h(45)), composerD, 6);
            Modifier modifierL = o2.l(androidx.compose.foundation.h.d(g3.d(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.white, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), v3.g(a4.e(s3.a, composerD, 6), composerD, 0));
            Object objO = composerD.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = e0.l.a();
                composerD.I(objO);
            }
            e0.m mVar = (e0.m) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar4.a()) {
                objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.b0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = androidx.compose.foundation.z.f(modifierL, mVar, (androidx.compose.foundation.e1) null, true, (String) null, (d3.j) null, (Function0) objO2, 24, (Object) null);
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.e(), aVar2.g(), composerD, 54);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA2, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.c0
                public final Object invoke(Object obj, Object obj2) {
                    return LoadingScreenKt.FullScreenLoadingEnableToolbarContainer$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenLoadingEnableToolbarContainer$lambda$1(int i, Composer composer, int i2) {
        FullScreenLoadingEnableToolbarContainer(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LoadingAnimation(Composer composer, final int i) {
        Composer composer2;
        Composer composerD = composer.D(51317208);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(51317208, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.LoadingAnimation (LoadingScreen.kt:68)");
            }
            yd.k kVarR = yd.q.r(yd.m.e.a(yd.m.e.b(R.raw.lottie_loader)), (String) null, (String) null, (String) null, (String) null, (Function3) null, composerD, 0, 62);
            final yd.h hVarC = yd.a.c(LoadingAnimation$lambda$0(kVarR), false, false, false, (yd.j) null, BitmapDescriptorFactory.HUE_RED, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (yd.i) null, false, false, composerD, 1572864, 958);
            Modifier modifierB = androidx.compose.foundation.layout.j.b(g3.r(Modifier.a, u3.h.h(100)), 1.0f, false, 2, (Object) null);
            ud.j jVarLoadingAnimation$lambda$0 = LoadingAnimation$lambda$0(kVarR);
            boolean zChanged = composerD.changed(hVarC);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.w
                    public final Object invoke() {
                        return Float.valueOf(LoadingScreenKt.LoadingAnimation$lambda$1(hVarC));
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            yd.e.a(jVarLoadingAnimation$lambda$0, (Function0) objO, modifierB, false, false, false, false, (ud.m0) null, false, (yd.n) null, (y1.e) null, (u2.h) null, false, false, (Map) null, (ud.a) null, false, composer2, 384, 0, 131064);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.y
                public final Object invoke(Object obj, Object obj2) {
                    return LoadingScreenKt.LoadingAnimation$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ud.j LoadingAnimation$lambda$0(yd.k kVar) {
        return (ud.j) kVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float LoadingAnimation$lambda$1(yd.h hVar) {
        return ((Number) hVar.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingAnimation$lambda$3(int i, Composer composer, int i2) {
        LoadingAnimation(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void LoadingScreen(final LoadingState loadingState, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        Composer composerD = composer.D(-508986583);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerD.changed(loadingState) : composerD.R(loadingState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-508986583, i2, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.LoadingScreen (LoadingScreen.kt:37)");
            }
            LoadingState.Completed completed = LoadingState.Completed.INSTANCE;
            if (Intrinsics.areEqual(loadingState, completed)) {
                composerD.v(-1984625284);
                composerD.t();
            } else if (Intrinsics.areEqual(loadingState, LoadingState.FullScreenLoading.INSTANCE)) {
                composerD.v(-1984552155);
                FullScreenLoadingContainer(composerD, 0);
                composerD.t();
            } else if (Intrinsics.areEqual(loadingState, LoadingState.FullScreenLoadingEnableToolbar.INSTANCE)) {
                composerD.v(-1984443624);
                FullScreenLoadingEnableToolbarContainer(composerD, 0);
                composerD.t();
            } else {
                if (!Intrinsics.areEqual(loadingState, LoadingState.TransparentLoading.INSTANCE)) {
                    composerD.v(490167744);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-1984334876);
                TransparentLoadingContainer(composerD, 0);
                composerD.t();
            }
            if (Intrinsics.areEqual(loadingState, completed)) {
                composerD.v(-1986344327);
            } else {
                composerD.v(490182460);
                Modifier modifierD = g3.d(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
                int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
                w2.g.a aVar = w2.g.y0;
                Function0 function0A = aVar.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                Composer composerA = q3.a(composerD);
                q3.b(composerA, d0VarA, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                Function2 function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                LoadingAnimation(composerD, 0);
                composerD.l();
            }
            composerD.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.x
                public final Object invoke(Object obj, Object obj2) {
                    return LoadingScreenKt.LoadingScreen$lambda$1(loadingState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit LoadingScreen$lambda$1(LoadingState loadingState, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        LoadingScreen(loadingState, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void PreviewLoadingScreen(Composer composer, final int i) throws NoWhenBranchMatchedException {
        Composer composerD = composer.D(-932094048);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-932094048, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.PreviewLoadingScreen (LoadingScreen.kt:161)");
            }
            LoadingScreen(LoadingState.FullScreenLoading.INSTANCE, composerD, LoadingState.FullScreenLoading.$stable);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.d0
                public final Object invoke(Object obj, Object obj2) {
                    return LoadingScreenKt.PreviewLoadingScreen$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PreviewLoadingScreen$lambda$0(int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        PreviewLoadingScreen(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TransparentLoadingContainer(Composer composer, final int i) {
        Composer composerD = composer.D(-1006591131);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1006591131, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.TransparentLoadingContainer (LoadingScreen.kt:136)");
            }
            Modifier modifierL = o2.l(androidx.compose.foundation.h.d(g3.d(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(R.color.transparent, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), v3.g(a4.e(s3.a, composerD, 6), composerD, 0));
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = e0.l.a();
                composerD.I(objO);
            }
            e0.m mVar = (e0.m) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.z
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = androidx.compose.foundation.z.f(modifierL, mVar, (androidx.compose.foundation.e1) null, true, (String) null, (d3.j) null, (Function0) objO2, 24, (Object) null);
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.a0
                public final Object invoke(Object obj, Object obj2) {
                    return LoadingScreenKt.TransparentLoadingContainer$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransparentLoadingContainer$lambda$3(int i, Composer composer, int i2) {
        TransparentLoadingContainer(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
