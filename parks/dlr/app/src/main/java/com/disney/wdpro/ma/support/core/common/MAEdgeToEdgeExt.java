package com.disney.wdpro.ma.support.core.common;

import android.R;
import android.app.Activity;
import android.view.View;
import androidx.core.view.d0;
import androidx.core.view.f1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import androidx.core.view.r0;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m4.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006J\n\u0010\u0007\u001a\u00020\u0005*\u00020\u0006J\n\u0010\b\u001a\u00020\u0005*\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/MAEdgeToEdgeExt;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "configureEdgeToEdgeWindow", OppStringUtils.EMPTY_STRING, "Landroid/app/Activity;", "installEdgeToEdgeInsetListener", "applyEdgeToEdgeInsetsWithTopOptional", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAEdgeToEdgeExt {

    @NotNull
    public static final MAEdgeToEdgeExt INSTANCE = new MAEdgeToEdgeExt();

    private MAEdgeToEdgeExt() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final l1 installEdgeToEdgeInsetListener$lambda$0(Activity activity, View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        e eVarG = l1Var.g(l1.r.h() | l1.r.i() | l1.r.c() | l1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        MAEdgeToEdgeActivityPreferences mAEdgeToEdgeActivityPreferences = activity instanceof MAEdgeToEdgeActivityPreferences ? (MAEdgeToEdgeActivityPreferences) activity : null;
        boolean z = mAEdgeToEdgeActivityPreferences != null && mAEdgeToEdgeActivityPreferences.shouldSkipTopPadding();
        boolean z2 = mAEdgeToEdgeActivityPreferences != null && mAEdgeToEdgeActivityPreferences.shouldSkipBottomPadding();
        view.setPadding(eVarG.a, z ? 0 : eVarG.b, eVarG.c, z2 ? 0 : eVarG.d);
        e eVarC = e.c(eVarG.a, eVarG.b, eVarG.c, z2 ? 0 : eVarG.d);
        Intrinsics.checkNotNullExpressionValue(eVarC, "of(...)");
        return l1Var.r(eVarC);
    }

    public final void applyEdgeToEdgeInsetsWithTopOptional(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        configureEdgeToEdgeWindow(activity);
        installEdgeToEdgeInsetListener(activity);
    }

    public final void configureEdgeToEdgeWindow(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        f1.c(activity.getWindow(), false);
        n1 n1VarB = f1.b(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(n1VarB, "getInsetsController(...)");
        n1VarB.d(true);
        n1VarB.c(true);
    }

    public final void installEdgeToEdgeInsetListener(@NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        r0.A0(activity.findViewById(R.id.content), new d0() { // from class: com.disney.wdpro.ma.support.core.common.a
            public final l1 a(View view, l1 l1Var) {
                return MAEdgeToEdgeExt.installEdgeToEdgeInsetListener$lambda$0(activity, view, l1Var);
            }
        });
    }
}
