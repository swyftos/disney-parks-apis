package com.disney.wdpro.photopasslib.util;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.d0;
import androidx.core.view.f1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import androidx.core.view.r0;
import com.disney.wdpro.photopasslib.util.PhotoPassEdgeToEdgeExt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m4.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\n\u0010\t\u001a\u00020\u0005*\u00020\bJ\n\u0010\n\u001a\u00020\u0005*\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\n\u0010\u000e\u001a\u00020\u0005*\u00020\u0006¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/util/PhotoPassEdgeToEdgeExt;", "", "<init>", "()V", "applyEdgeToEdgeInsetsWithView", "", "Landroid/app/Activity;", "rootView", "Landroid/view/View;", "applyEdgeToEdgeMarginInsets", "applyEdgeToEdgeInsets", "applyARPlusEdgeToEdgeInsetsTopView", "applyARPlusEdgeToEdgeInsetsBottomView", "applyARPlusEdgeToEdgeInsetsMarginTopView", "setDarkStatusBars", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassEdgeToEdgeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassEdgeToEdgeExt.kt\ncom/disney/wdpro/photopasslib/util/PhotoPassEdgeToEdgeExt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,160:1\n339#2:161\n348#2:162\n357#2:163\n366#2:164\n161#2,8:165\n327#2,4:173\n161#2,8:177\n161#2,8:185\n161#2,8:193\n*S KotlinDebug\n*F\n+ 1 PhotoPassEdgeToEdgeExt.kt\ncom/disney/wdpro/photopasslib/util/PhotoPassEdgeToEdgeExt\n*L\n50#1:161\n51#1:162\n52#1:163\n53#1:164\n35#1:165,8\n62#1:173,4\n92#1:177,8\n110#1:185,8\n128#1:193,8\n*E\n"})
public final class PhotoPassEdgeToEdgeExt {
    public static final int $stable = 0;

    @NotNull
    public static final PhotoPassEdgeToEdgeExt INSTANCE = new PhotoPassEdgeToEdgeExt();

    private PhotoPassEdgeToEdgeExt() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 applyARPlusEdgeToEdgeInsetsBottomView$lambda$0(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        e eVarG = l1Var.g(l1.r.i() | l1.r.c());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        int i = eVarG.a;
        int i2 = eVarG.d;
        view.setPadding(i, view.getPaddingTop(), eVarG.c, i2);
        return l1.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 applyARPlusEdgeToEdgeInsetsMarginTopView$lambda$0(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        e eVarG = l1Var.g(l1.r.i() | l1.r.c());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        ConstraintLayout.b layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = eVarG.b;
        return l1.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 applyARPlusEdgeToEdgeInsetsTopView$lambda$0(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        e eVarG = l1Var.g(l1.r.i() | l1.r.c());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(eVarG.a, eVarG.b, eVarG.c, view.getPaddingBottom());
        return l1.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 applyEdgeToEdgeInsets$lambda$1(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        e eVarG = l1Var.g(l1.r.i() | l1.r.c() | l1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(eVarG.a, view.getPaddingTop(), eVarG.c, eVarG.d);
        return l1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 applyEdgeToEdgeInsetsWithView$lambda$1(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        e eVarG = l1Var.g(l1.r.i() | l1.r.c() | l1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(eVarG.a, eVarG.b, eVarG.c, view.getPaddingBottom());
        return l1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 applyEdgeToEdgeMarginInsets$lambda$0(int i, int i2, int i3, int i4, View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        e eVarG = l1Var.g(l1.r.i() | l1.r.c() | l1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(i + eVarG.a, i2 + eVarG.b, i3 + eVarG.c, i4 + eVarG.d);
        view.setLayoutParams(marginLayoutParams);
        return l1Var;
    }

    public final void applyARPlusEdgeToEdgeInsetsBottomView(@NotNull View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        r0.A0(rootView, new d0() { // from class: z40.e
            public final l1 a(View view, l1 l1Var) {
                return PhotoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsBottomView$lambda$0(view, l1Var);
            }
        });
    }

    public final void applyARPlusEdgeToEdgeInsetsMarginTopView(@NotNull View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        r0.A0(rootView, new d0() { // from class: z40.b
            public final l1 a(View view, l1 l1Var) {
                return PhotoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsMarginTopView$lambda$0(view, l1Var);
            }
        });
    }

    public final void applyARPlusEdgeToEdgeInsetsTopView(@NotNull View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        r0.A0(rootView, new d0() { // from class: z40.a
            public final l1 a(View view, l1 l1Var) {
                return PhotoPassEdgeToEdgeExt.applyARPlusEdgeToEdgeInsetsTopView$lambda$0(view, l1Var);
            }
        });
    }

    public final void applyEdgeToEdgeInsets(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        View viewFindViewById = activity.findViewById(R.id.content);
        n1 n1VarB = f1.b(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(n1VarB, "getInsetsController(...)");
        n1VarB.d(true);
        n1VarB.c(true);
        r0.A0(viewFindViewById, new d0() { // from class: z40.c
            public final l1 a(View view, l1 l1Var) {
                return PhotoPassEdgeToEdgeExt.applyEdgeToEdgeInsets$lambda$1(view, l1Var);
            }
        });
    }

    public final void applyEdgeToEdgeInsetsWithView(@NotNull Activity activity, @NotNull View view) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(view, "rootView");
        n1 n1VarB = f1.b(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(n1VarB, "getInsetsController(...)");
        n1VarB.d(true);
        n1VarB.c(true);
        r0.A0(view, new d0() { // from class: z40.f
            public final l1 a(View view2, l1 l1Var) {
                return PhotoPassEdgeToEdgeExt.applyEdgeToEdgeInsetsWithView$lambda$1(view2, l1Var);
            }
        });
    }

    public final void applyEdgeToEdgeMarginInsets(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        final int i = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        final int i2 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        final int i3 = marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0;
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        final int i4 = marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0;
        r0.A0(view, new d0() { // from class: z40.d
            public final l1 a(View view2, l1 l1Var) {
                return PhotoPassEdgeToEdgeExt.applyEdgeToEdgeMarginInsets$lambda$0(i, i2, i3, i4, view2, l1Var);
            }
        });
    }

    public final void setDarkStatusBars(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        n1 n1VarB = f1.b(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(n1VarB, "getInsetsController(...)");
        n1VarB.d(false);
        n1VarB.c(false);
    }
}
