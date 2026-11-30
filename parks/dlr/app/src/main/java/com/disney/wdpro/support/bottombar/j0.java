package com.disney.wdpro.support.bottombar;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/bottombar/j0;", "Lcom/disney/wdpro/support/bottombar/t;", "<init>", "()V", "Landroid/view/ViewGroup;", "contentContainer", "Landroid/widget/FrameLayout;", "tabContainer", "", "b", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)Z", "", "a", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)V", "d", "", "strategyName", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j0 implements t {
    public static final int $stable = 0;

    @NotNull
    private final String strategyName = "RelativeLayout (rule-based positioning)";

    @Override // com.disney.wdpro.support.bottombar.t
    public void a(@NotNull ViewGroup contentContainer, @NotNull FrameLayout tabContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        ViewGroup.LayoutParams layoutParams = contentContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(2, tabContainer.getId());
        layoutParams2.removeRule(12);
        layoutParams2.bottomMargin = 0;
        contentContainer.setLayoutParams(layoutParams2);
    }

    @Override // com.disney.wdpro.support.bottombar.t
    public boolean b(@NotNull ViewGroup contentContainer, @NotNull FrameLayout tabContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        ViewParent parent = contentContainer.getParent();
        return parent == tabContainer.getParent() && (parent instanceof RelativeLayout);
    }

    @Override // com.disney.wdpro.support.bottombar.t
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getStrategyName() {
        return this.strategyName;
    }

    @Override // com.disney.wdpro.support.bottombar.t
    public void d(@NotNull ViewGroup contentContainer, @NotNull FrameLayout tabContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        ViewGroup.LayoutParams layoutParams = contentContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.removeRule(2);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = 0;
        contentContainer.setLayoutParams(layoutParams2);
    }
}
