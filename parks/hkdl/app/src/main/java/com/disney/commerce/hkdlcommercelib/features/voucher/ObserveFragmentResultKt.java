package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.os.Bundle;
import androidx.compose.runtime.Composer;
import androidx.fragment.app.FragmentManager;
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
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"ObserveFragmentResult", C4Constants.LogDomain.DEFAULT, "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "requestKey", C4Constants.LogDomain.DEFAULT, "onResult", "Lkotlin/Function1;", "Landroid/os/Bundle;", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nObserveFragmentResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObserveFragmentResult.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/ObserveFragmentResultKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,29:1\n75#2:30\n1282#3,6:31\n66#4,5:37\n*S KotlinDebug\n*F\n+ 1 ObserveFragmentResult.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/ObserveFragmentResultKt\n*L\n17#1:30\n18#1:31,6\n25#1:37,5\n*E\n"})
public final class ObserveFragmentResultKt {
    public static final void ObserveFragmentResult(final FragmentManager fragmentManager, final String str, final Function1<? super Bundle, Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(function1, "onResult");
        Composer composerD = composer.D(-1287168641);
        if ((i & 6) == 0) {
            i2 = (composerD.R(fragmentManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1287168641, i2, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.ObserveFragmentResult (ObserveFragmentResult.kt:15)");
            }
            final androidx.lifecycle.e0 e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
            int i3 = i2 & 112;
            boolean zR = (i3 == 32) | ((i2 & 896) == 256) | composerD.R(fragmentManager) | composerD.R(e0Var);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.m0
                    public final Object invoke(Object obj) {
                        return ObserveFragmentResultKt.ObserveFragmentResult$lambda$0$0(fragmentManager, str, e0Var, function1, (k1.n0) obj);
                    }
                };
                composerD.I(objO);
            }
            k1.q0.b(e0Var, str, (Function1) objO, composerD, i3);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n0
                public final Object invoke(Object obj, Object obj2) {
                    return ObserveFragmentResultKt.ObserveFragmentResult$lambda$1(fragmentManager, str, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1.m0 ObserveFragmentResult$lambda$0$0(final FragmentManager fragmentManager, final String str, androidx.lifecycle.e0 e0Var, final Function1 function1, k1.n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "$this$DisposableEffect");
        fragmentManager.K1(str, e0Var, new androidx.fragment.app.i0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.l0
            public final void a(String str2, Bundle bundle) {
                ObserveFragmentResultKt.ObserveFragmentResult$lambda$0$0$0(str, function1, str2, bundle);
            }
        });
        return new k1.m0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.ObserveFragmentResultKt$ObserveFragmentResult$lambda$0$0$$inlined$onDispose$1
            public void dispose() {
                fragmentManager.y(str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ObserveFragmentResult$lambda$0$0$0(String str, Function1 function1, String str2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str2, "key");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Intrinsics.areEqual(str2, str)) {
            function1.invoke(bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ObserveFragmentResult$lambda$1(FragmentManager fragmentManager, String str, Function1 function1, int i, Composer composer, int i2) {
        ObserveFragmentResult(fragmentManager, str, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
