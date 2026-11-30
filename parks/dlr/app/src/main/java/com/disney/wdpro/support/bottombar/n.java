package com.disney.wdpro.support.bottombar;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/bottombar/n;", "Lcom/disney/wdpro/support/bottombar/t;", "<init>", "()V", "Landroid/view/ViewGroup;", "contentContainer", "Landroid/widget/FrameLayout;", "tabContainer", "", "b", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)Z", "", "a", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)V", "d", "", "strategyName", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoordinatorLayoutStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoordinatorLayoutStrategy.kt\ncom/disney/wdpro/support/bottombar/CoordinatorLayoutStrategy\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,161:1\n67#2,4:162\n37#2,2:166\n55#2:168\n72#2:169\n*S KotlinDebug\n*F\n+ 1 CoordinatorLayoutStrategy.kt\ncom/disney/wdpro/support/bottombar/CoordinatorLayoutStrategy\n*L\n109#1:162,4\n109#1:166,2\n109#1:168\n109#1:169\n*E\n"})
public final class n implements t {
    public static final int $stable = 0;

    @NotNull
    private final String strategyName = "CoordinatorLayout (behavior-aware positioning)";

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 CoordinatorLayoutStrategy.kt\ncom/disney/wdpro/support/bottombar/CoordinatorLayoutStrategy\n*L\n1#1,415:1\n70#2:416\n110#3,4:417\n*E\n"})
    public static final class a implements View.OnLayoutChangeListener {
        final /* synthetic */ ViewGroup $contentContainer$inlined;

        public a(ViewGroup viewGroup) {
            this.$contentContainer$inlined = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            CoordinatorLayout.f layoutParams = this.$contentContainer$inlined.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.f fVar = layoutParams;
            ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = view.getMeasuredHeight();
            this.$contentContainer$inlined.setLayoutParams(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(ViewGroup viewGroup, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        if (i9 != i8 - i7) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) layoutParams;
            ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = i9;
            viewGroup.setLayoutParams(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(FrameLayout frameLayout) {
        frameLayout.setVisibility(0);
    }

    @Override // com.disney.wdpro.support.bottombar.t
    public void a(@NotNull final ViewGroup contentContainer, @NotNull FrameLayout tabContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        if (!tabContainer.isLaidOut() || tabContainer.isLayoutRequested()) {
            tabContainer.addOnLayoutChangeListener(new a(contentContainer));
        } else {
            ViewGroup.LayoutParams layoutParams = contentContainer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) layoutParams;
            ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = tabContainer.getMeasuredHeight();
            contentContainer.setLayoutParams(fVar);
        }
        tabContainer.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.support.bottombar.m
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                n.g(contentContainer, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    @Override // com.disney.wdpro.support.bottombar.t
    public boolean b(@NotNull ViewGroup contentContainer, @NotNull FrameLayout tabContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        ViewParent parent = contentContainer.getParent();
        return parent == tabContainer.getParent() && (parent instanceof CoordinatorLayout);
    }

    @Override // com.disney.wdpro.support.bottombar.t
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getStrategyName() {
        return this.strategyName;
    }

    @Override // com.disney.wdpro.support.bottombar.t
    public void d(@NotNull ViewGroup contentContainer, @NotNull final FrameLayout tabContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        ViewGroup.LayoutParams layoutParams = contentContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) layoutParams;
        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = 0;
        contentContainer.setLayoutParams(fVar);
        tabContainer.setVisibility(4);
        tabContainer.post(new Runnable() { // from class: com.disney.wdpro.support.bottombar.l
            @Override // java.lang.Runnable
            public final void run() {
                n.h(tabContainer);
            }
        });
    }
}
