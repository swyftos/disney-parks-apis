package com.disney.wdpro.commons.utils;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import androidx.activity.EdgeToEdge;
import androidx.activity.y0;
import androidx.core.view.d0;
import androidx.core.view.l1;
import androidx.core.view.r0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\n\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\"\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroid/app/Activity;", "", "f", "(Landroid/app/Activity;)V", "", "applyBottomInset", "c", "(Landroid/app/Activity;Z)V", "", "color", "g", "(Landroid/app/Activity;I)V", "DefaultLightScrim", "I", "getDefaultLightScrim", "()I", "DefaultDarkScrim", "getDefaultDarkScrim", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEdgeToEdgeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdgeExt.kt\ncom/disney/wdpro/commons/utils/EdgeToEdgeExtKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,93:1\n167#2,2:94\n*S KotlinDebug\n*F\n+ 1 EdgeToEdgeExt.kt\ncom/disney/wdpro/commons/utils/EdgeToEdgeExtKt\n*L\n35#1:94,2\n*E\n"})
public final class k {
    private static final int DefaultLightScrim = Color.argb(230, 255, 255, 255);
    private static final int DefaultDarkScrim = Color.argb(240, 27, 27, 27);

    @JvmOverloads
    public static final void c(@NotNull Activity activity, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        r0.A0(activity.findViewById(R.id.content), new d0() { // from class: com.disney.wdpro.commons.utils.j
            public final l1 a(View view, l1 l1Var) {
                return k.e(z, view, l1Var);
            }
        });
    }

    public static /* synthetic */ void d(Activity activity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        c(activity, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 e(boolean z, View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        m4.e eVarG = l1Var.g(l1.r.i() | l1.r.c());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(eVarG.a, eVarG.b, eVarG.c, z ? eVarG.d : 0);
        return l1Var;
    }

    public static final void f(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (activity instanceof androidx.activity.s) {
            EdgeToEdge.c((androidx.activity.s) activity, (y0) null, (y0) null, 3, (Object) null);
        }
    }

    public static final void g(@NotNull final Activity activity, final int i) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        r0.A0(activity.getWindow().getDecorView(), new d0() { // from class: com.disney.wdpro.commons.utils.i
            public final l1 a(View view, l1 l1Var) {
                return k.h(activity, i, view, l1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 h(Activity activity, int i, View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        boolean z = (activity.getResources().getConfiguration().uiMode & 48) == 32;
        m4.e eVarG = l1Var.g(l1.r.h());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        m4.e eVarG2 = l1Var.g(l1.r.g());
        Intrinsics.checkNotNullExpressionValue(eVarG2, "getInsets(...)");
        view.setBackground(new em.a(i, -1, z ? DefaultDarkScrim : DefaultLightScrim, eVarG.b, eVarG2.d));
        Window window = activity.getWindow();
        window.setStatusBarContrastEnforced(true);
        window.setNavigationBarContrastEnforced(true);
        return l1Var;
    }
}
