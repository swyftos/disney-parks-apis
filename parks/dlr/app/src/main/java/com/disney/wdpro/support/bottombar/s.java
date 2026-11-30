package com.disney.wdpro.support.bottombar;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/bottombar/s;", "Lcom/disney/wdpro/support/bottombar/t;", "<init>", "()V", "Landroid/view/View;", "view1", "view2", "", "maxDepth", "Landroid/view/ViewParent;", "g", "(Landroid/view/View;Landroid/view/View;I)Landroid/view/ViewParent;", "Landroid/view/ViewGroup;", "contentContainer", "Landroid/widget/FrameLayout;", "tabContainer", "", "b", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)Z", "", "a", "(Landroid/view/ViewGroup;Landroid/widget/FrameLayout;)V", "d", "", "strategyName", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameLayoutStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameLayoutStrategy.kt\ncom/disney/wdpro/support/bottombar/FrameLayoutStrategy\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,192:1\n67#2,4:193\n37#2,2:197\n55#2:199\n72#2:200\n*S KotlinDebug\n*F\n+ 1 FrameLayoutStrategy.kt\ncom/disney/wdpro/support/bottombar/FrameLayoutStrategy\n*L\n161#1:193,4\n161#1:197,2\n161#1:199\n161#1:200\n*E\n"})
public final class s implements t {
    public static final int $stable = 0;
    private static final int MAX_ANCESTOR_SEARCH_DEPTH = 4;

    @NotNull
    private final String strategyName = "FrameLayout (margin-based positioning)";

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 FrameLayoutStrategy.kt\ncom/disney/wdpro/support/bottombar/FrameLayoutStrategy\n*L\n1#1,415:1\n70#2:416\n162#3,4:417\n*E\n"})
    public static final class b implements View.OnLayoutChangeListener {
        final /* synthetic */ ViewGroup $contentContainer$inlined;

        public b(ViewGroup viewGroup) {
            this.$contentContainer$inlined = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            ViewGroup.LayoutParams layoutParams = this.$contentContainer$inlined.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = view.getMeasuredHeight();
            this.$contentContainer$inlined.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(ViewGroup viewGroup, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        if (i9 != i8 - i7) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = i9;
            viewGroup.setLayoutParams(marginLayoutParams);
        }
    }

    private final ViewParent g(View view1, View view2, int maxDepth) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ViewParent parent = view1.getParent();
        for (int i = 0; parent != null && i < maxDepth; i++) {
            linkedHashSet.add(parent);
            parent = parent.getParent();
        }
        ViewParent parent2 = view2.getParent();
        for (int i2 = 0; parent2 != null && i2 < maxDepth; i2++) {
            if (linkedHashSet.contains(parent2)) {
                return parent2;
            }
            parent2 = parent2.getParent();
        }
        return null;
    }

    @Override // com.disney.wdpro.support.bottombar.t
    public void a(@NotNull final ViewGroup contentContainer, @NotNull FrameLayout tabContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        if (!tabContainer.isLaidOut() || tabContainer.isLayoutRequested()) {
            tabContainer.addOnLayoutChangeListener(new b(contentContainer));
        } else {
            ViewGroup.LayoutParams layoutParams = contentContainer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = tabContainer.getMeasuredHeight();
            contentContainer.setLayoutParams(marginLayoutParams);
        }
        tabContainer.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.support.bottombar.r
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                s.f(contentContainer, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    @Override // com.disney.wdpro.support.bottombar.t
    public boolean b(@NotNull ViewGroup contentContainer, @NotNull FrameLayout tabContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        return g(contentContainer, tabContainer, 4) != null;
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
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = 0;
        contentContainer.setLayoutParams(marginLayoutParams);
    }
}
