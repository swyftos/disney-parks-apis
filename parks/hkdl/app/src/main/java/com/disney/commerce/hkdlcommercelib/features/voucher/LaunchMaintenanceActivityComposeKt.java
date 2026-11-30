package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.content.Context;
import androidx.activity.result.ActivityResult;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.couchbase.lite.internal.core.C4Constants;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lln0/i;", C4Constants.LogDomain.DEFAULT, "routeToMaintenanceEvent", "Lkotlin/Function1;", "Landroidx/activity/result/ActivityResult;", C4Constants.LogDomain.DEFAULT, "onResult", "LaunchMaintenanceActivityCompose", "(Lln0/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLaunchMaintenanceActivityCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchMaintenanceActivityCompose.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/LaunchMaintenanceActivityComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,43:1\n1282#2,6:44\n1282#2,6:51\n1282#2,6:57\n75#3:50\n*S KotlinDebug\n*F\n+ 1 LaunchMaintenanceActivityCompose.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/LaunchMaintenanceActivityComposeKt\n*L\n18#1:44,6\n23#1:51,6\n27#1:57,6\n20#1:50\n*E\n"})
public final class LaunchMaintenanceActivityComposeKt {
    public static final void LaunchMaintenanceActivityCompose(final ln0.i<String> iVar, final Function1<? super ActivityResult, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(iVar, "routeToMaintenanceEvent");
        Composer composerD = composer.D(-8797717);
        if ((i & 6) == 0) {
            i3 = (composerD.R(iVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                Object objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.t
                        public final Object invoke(Object obj) {
                            return LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose$lambda$0$0((ActivityResult) obj);
                        }
                    };
                    composerD.I(objO);
                }
                function1 = (Function1) objO;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-8797717, i3, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.LaunchMaintenanceActivityCompose (LaunchMaintenanceActivityCompose.kt:18)");
            }
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            h.i iVar2 = new h.i();
            boolean z = (i3 & 112) == 32;
            Object objO2 = composerD.O();
            if (z || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.u
                    public final Object invoke(Object obj) {
                        return LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose$lambda$1$0(function1, (ActivityResult) obj);
                    }
                };
                composerD.I(objO2);
            }
            d.x xVarD = d.e.d(iVar2, (Function1) objO2, composerD, 0);
            boolean zR = composerD.R(iVar) | composerD.R(context) | composerD.R(xVarD);
            Object objO3 = composerD.O();
            if (zR || objO3 == Composer.a.a()) {
                objO3 = new LaunchMaintenanceActivityComposeKt$LaunchMaintenanceActivityCompose$2$1(iVar, context, xVarD, null);
                composerD.I(objO3);
            }
            k1.q0.g(iVar, (Function2) objO3, composerD, i3 & 14);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.v
                public final Object invoke(Object obj, Object obj2) {
                    return LaunchMaintenanceActivityComposeKt.LaunchMaintenanceActivityCompose$lambda$3(iVar, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LaunchMaintenanceActivityCompose$lambda$0$0(ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LaunchMaintenanceActivityCompose$lambda$1$0(Function1 function1, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        function1.invoke(activityResult);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LaunchMaintenanceActivityCompose$lambda$3(ln0.i iVar, Function1 function1, int i, int i2, Composer composer, int i3) {
        LaunchMaintenanceActivityCompose(iVar, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
