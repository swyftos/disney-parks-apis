package com.disney.wdpro.ma.support.core.common;

import android.R;
import android.app.Activity;
import android.view.View;
import androidx.core.view.c0;
import androidx.core.view.e1;
import androidx.core.view.k1;
import androidx.core.view.m1;
import androidx.core.view.q0;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import i4.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006J\n\u0010\u0007\u001a\u00020\u0005*\u00020\u0006J\n\u0010\b\u001a\u00020\u0005*\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/MAEdgeToEdgeExt;", MMEConstants.EMPTY, "<init>", "()V", "configureEdgeToEdgeWindow", MMEConstants.EMPTY, "Landroid/app/Activity;", "installEdgeToEdgeInsetListener", "applyEdgeToEdgeInsetsWithTopOptional", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAEdgeToEdgeExt {
    public static final MAEdgeToEdgeExt INSTANCE = new MAEdgeToEdgeExt();

    private MAEdgeToEdgeExt() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final k1 installEdgeToEdgeInsetListener$lambda$0(Activity activity, View view, k1 k1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(k1Var, "windowInsets");
        e eVarG = k1Var.g(k1.r.h() | k1.r.i() | k1.r.c() | k1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        MAEdgeToEdgeActivityPreferences mAEdgeToEdgeActivityPreferences = activity instanceof MAEdgeToEdgeActivityPreferences ? (MAEdgeToEdgeActivityPreferences) activity : null;
        boolean z = mAEdgeToEdgeActivityPreferences != null && mAEdgeToEdgeActivityPreferences.shouldSkipTopPadding();
        boolean z2 = mAEdgeToEdgeActivityPreferences != null && mAEdgeToEdgeActivityPreferences.shouldSkipBottomPadding();
        view.setPadding(eVarG.a, z ? 0 : eVarG.b, eVarG.c, z2 ? 0 : eVarG.d);
        e eVarC = e.c(eVarG.a, eVarG.b, eVarG.c, z2 ? 0 : eVarG.d);
        Intrinsics.checkNotNullExpressionValue(eVarC, "of(...)");
        return k1Var.q(eVarC);
    }

    public final void applyEdgeToEdgeInsetsWithTopOptional(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        configureEdgeToEdgeWindow(activity);
        installEdgeToEdgeInsetListener(activity);
    }

    public final void configureEdgeToEdgeWindow(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        e1.c(activity.getWindow(), false);
        m1 m1VarB = e1.b(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(m1VarB, "getInsetsController(...)");
        m1VarB.d(true);
        m1VarB.c(true);
    }

    public final void installEdgeToEdgeInsetListener(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        q0.y0(activity.findViewById(R.id.content), new c0() { // from class: com.disney.wdpro.ma.support.core.common.a
            public final k1 b(View view, k1 k1Var) {
                return MAEdgeToEdgeExt.installEdgeToEdgeInsetListener$lambda$0(activity, view, k1Var);
            }
        });
    }
}
