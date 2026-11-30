package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.app.Activity;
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
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lln0/i;", C4Constants.LogDomain.DEFAULT, "routeToLoginEvent", "Lkotlin/Function1;", "Landroidx/activity/result/ActivityResult;", "onResult", "LaunchSignInActivity", "(Lln0/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLoginCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginCompose.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/LoginComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,44:1\n1282#2,6:45\n1282#2,6:52\n1282#2,6:58\n75#3:51\n*S KotlinDebug\n*F\n+ 1 LoginCompose.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/LoginComposeKt\n*L\n17#1:45,6\n25#1:52,6\n28#1:58,6\n19#1:51\n*E\n"})
public final class LoginComposeKt {
    public static final void LaunchSignInActivity(final ln0.i<Unit> iVar, final Function1<? super ActivityResult, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        d3 d3VarF;
        Function2 function2;
        Intrinsics.checkNotNullParameter(iVar, "routeToLoginEvent");
        Composer composerD = composer.D(945035270);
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
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h0
                        public final Object invoke(Object obj) {
                            return LoginComposeKt.LaunchSignInActivity$lambda$0$0((ActivityResult) obj);
                        }
                    };
                    composerD.I(objO);
                }
                function1 = (Function1) objO;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(945035270, i3, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.LaunchSignInActivity (LoginCompose.kt:17)");
            }
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return LoginComposeKt.LaunchSignInActivity$lambda$1$0(iVar, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                h.i iVar2 = new h.i();
                boolean z = (i3 & 112) == 32;
                Object objO2 = composerD.O();
                if (z || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j0
                        public final Object invoke(Object obj) {
                            return LoginComposeKt.LaunchSignInActivity$lambda$2$0(function1, (ActivityResult) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                d.x xVarD = d.e.d(iVar2, (Function1) objO2, composerD, 0);
                boolean zR = composerD.R(iVar) | composerD.R(activity) | composerD.R(xVarD);
                Object objO3 = composerD.O();
                if (zR || objO3 == Composer.a.a()) {
                    objO3 = new LoginComposeKt$LaunchSignInActivity$2$1(iVar, activity, xVarD, null);
                    composerD.I(objO3);
                }
                k1.q0.g(iVar, (Function2) objO3, composerD, i3 & 14);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            d3VarF.a(function2);
        }
        composerD.r();
        d3VarF = composerD.F();
        if (d3VarF != null) {
            function2 = new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k0
                public final Object invoke(Object obj, Object obj2) {
                    return LoginComposeKt.LaunchSignInActivity$lambda$4(iVar, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            d3VarF.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LaunchSignInActivity$lambda$0$0(ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LaunchSignInActivity$lambda$1$0(ln0.i iVar, Function1 function1, int i, int i2, Composer composer, int i3) {
        LaunchSignInActivity(iVar, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LaunchSignInActivity$lambda$2$0(Function1 function1, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        function1.invoke(activityResult);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LaunchSignInActivity$lambda$4(ln0.i iVar, Function1 function1, int i, int i2, Composer composer, int i3) {
        LaunchSignInActivity(iVar, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
