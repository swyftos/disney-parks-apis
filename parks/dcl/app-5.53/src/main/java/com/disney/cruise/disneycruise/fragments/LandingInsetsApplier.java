package com.disney.cruise.disneycruise.fragments;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LandingInsetsApplier.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/LandingInsetsApplier;", "", "<init>", "()V", "marginFor", "", "insetPx", "baseMarginPx", "applyTopInset", "", "view", "Landroid/view/View;", "statusBarInsetPx", "applyBottomInset", "navBarInsetPx", "apply", "Landroidx/core/view/WindowInsetsCompat;", "windowInsets", "logo", "Lcom/disney/cruise/disneycruise/fragments/LandingInsetsApplier$InsetTarget;", "bottomTargets", "", "InsetTarget", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLandingInsetsApplier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LandingInsetsApplier.kt\ncom/disney/cruise/disneycruise/fragments/LandingInsetsApplier\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1863#2,2:40\n*S KotlinDebug\n*F\n+ 1 LandingInsetsApplier.kt\ncom/disney/cruise/disneycruise/fragments/LandingInsetsApplier\n*L\n35#1:40,2\n*E\n"})
public final class LandingInsetsApplier {
    public static final LandingInsetsApplier INSTANCE = new LandingInsetsApplier();

    public final int marginFor(int insetPx, int baseMarginPx) {
        return insetPx + baseMarginPx;
    }

    private LandingInsetsApplier() {
    }

    /* JADX INFO: compiled from: LandingInsetsApplier.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/LandingInsetsApplier$InsetTarget;", "", "Landroid/view/View;", "view", "", "baseMarginPx", "<init>", "(Landroid/view/View;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "getView", "()Landroid/view/View;", "I", "getBaseMarginPx", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class InsetTarget {
        private final int baseMarginPx;
        private final View view;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InsetTarget)) {
                return false;
            }
            InsetTarget insetTarget = (InsetTarget) other;
            return Intrinsics.areEqual(this.view, insetTarget.view) && this.baseMarginPx == insetTarget.baseMarginPx;
        }

        public int hashCode() {
            return (this.view.hashCode() * 31) + Integer.hashCode(this.baseMarginPx);
        }

        public String toString() {
            return "InsetTarget(view=" + this.view + ", baseMarginPx=" + this.baseMarginPx + ")";
        }

        public InsetTarget(View view, int i) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
            this.baseMarginPx = i;
        }

        public final int getBaseMarginPx() {
            return this.baseMarginPx;
        }

        public final View getView() {
            return this.view;
        }
    }

    public final void applyTopInset(View view, int statusBarInsetPx, int baseMarginPx) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = INSTANCE.marginFor(statusBarInsetPx, baseMarginPx);
            view.setLayoutParams(layoutParams2);
        }
    }

    public final void applyBottomInset(View view, int navBarInsetPx, int baseMarginPx) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = INSTANCE.marginFor(navBarInsetPx, baseMarginPx);
            view.setLayoutParams(layoutParams2);
        }
    }

    public final WindowInsetsCompat apply(WindowInsetsCompat windowInsets, InsetTarget logo, List<InsetTarget> bottomTargets) {
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(bottomTargets, "bottomTargets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        applyTopInset(logo.getView(), insets.top, logo.getBaseMarginPx());
        for (InsetTarget insetTarget : bottomTargets) {
            INSTANCE.applyBottomInset(insetTarget.getView(), insets.bottom, insetTarget.getBaseMarginPx());
        }
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.CONSUMED;
        Intrinsics.checkNotNullExpressionValue(windowInsetsCompat, "CONSUMED");
        return windowInsetsCompat;
    }
}
