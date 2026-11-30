package com.disney.wdpro.photopasslib.ui.accessibility;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.disney.wdpro.support.util.e0;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"setupTalkBackAccessibilityDelegate", "", "Landroidx/recyclerview/widget/RecyclerView;", "layoutManager", "Landroidx/recyclerview/widget/StaggeredGridLayoutManager;", "PEEK_OFFSET_DP", "", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityExtensionsKt {
    private static final float PEEK_OFFSET_DP = 60.0f;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.accessibility.AccessibilityExtensionsKt$setupTalkBackAccessibilityDelegate$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/photopasslib/ui/accessibility/AccessibilityExtensionsKt$setupTalkBackAccessibilityDelegate$1", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "newState", "", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 extends RecyclerView.v {
        final /* synthetic */ StaggeredGridLayoutManager $layoutManager;
        final /* synthetic */ Ref.IntRef $pendingFocusPos;
        final /* synthetic */ Ref.BooleanRef $programmaticScroll;

        AnonymousClass1(Ref.BooleanRef booleanRef, Ref.IntRef intRef, StaggeredGridLayoutManager staggeredGridLayoutManager) {
            this.$programmaticScroll = booleanRef;
            this.$pendingFocusPos = intRef;
            this.$layoutManager = staggeredGridLayoutManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onScrollStateChanged$lambda$0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
            View viewFindViewByPosition = staggeredGridLayoutManager.findViewByPosition(i);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.performAccessibilityAction(64, null);
            }
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.sendAccessibilityEvent(8);
            }
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            Ref.IntRef intRef;
            final int i;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState != 0) {
                return;
            }
            Ref.BooleanRef booleanRef = this.$programmaticScroll;
            if (booleanRef.element && (i = (intRef = this.$pendingFocusPos).element) != -1) {
                intRef.element = -1;
                booleanRef.element = false;
                final StaggeredGridLayoutManager staggeredGridLayoutManager = this.$layoutManager;
                recyclerView.post(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.accessibility.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AccessibilityExtensionsKt.AnonymousClass1.onScrollStateChanged$lambda$0(staggeredGridLayoutManager, i);
                    }
                });
            }
        }
    }

    public static final void setupTalkBackAccessibilityDelegate(@NotNull final RecyclerView recyclerView, @NotNull final StaggeredGridLayoutManager staggeredGridLayoutManager) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(staggeredGridLayoutManager, "layoutManager");
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        recyclerView.addOnScrollListener(new AnonymousClass1(booleanRef, intRef, staggeredGridLayoutManager));
        r0.n0(recyclerView, new androidx.core.view.a() { // from class: com.disney.wdpro.photopasslib.ui.accessibility.AccessibilityExtensionsKt.setupTalkBackAccessibilityDelegate.2
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                RecyclerView.h adapter = recyclerView.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                int[] iArrY = staggeredGridLayoutManager.y((int[]) null);
                Intrinsics.checkNotNullExpressionValue(iArrY, "findLastVisibleItemPositions(...)");
                Integer numMaxOrNull = ArraysKt.maxOrNull(iArrY);
                int iIntValue = numMaxOrNull != null ? numMaxOrNull.intValue() : 0;
                int[] iArrV = staggeredGridLayoutManager.v((int[]) null);
                Intrinsics.checkNotNullExpressionValue(iArrV, "findFirstVisibleItemPositions(...)");
                Integer numMinOrNull = ArraysKt.minOrNull(iArrV);
                int iIntValue2 = numMinOrNull != null ? numMinOrNull.intValue() : 0;
                info.U0(true);
                if (iIntValue < itemCount - 1) {
                    info.b(j.a.q);
                }
                if (iIntValue2 > 0) {
                    info.b(j.a.r);
                }
            }

            public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getEventType() == 32768) {
                    int iD = e0.d(AccessibilityExtensionsKt.PEEK_OFFSET_DP, host.getContext());
                    int height = (host.getHeight() - host.getPaddingBottom()) - iD;
                    int paddingTop = host.getPaddingTop() + iD;
                    if (child.getBottom() > height) {
                        ((RecyclerView) host).smoothScrollBy(0, child.getBottom() - height);
                    } else if (child.getTop() < paddingTop) {
                        ((RecyclerView) host).smoothScrollBy(0, child.getTop() - paddingTop);
                    }
                }
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }

            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                int i;
                Intrinsics.checkNotNullParameter(host, "host");
                RecyclerView recyclerView2 = (RecyclerView) host;
                RecyclerView.h adapter = recyclerView2.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                if (itemCount <= 0) {
                    return super.performAccessibilityAction(host, action, args);
                }
                int[] iArrY = staggeredGridLayoutManager.y((int[]) null);
                Intrinsics.checkNotNullExpressionValue(iArrY, "findLastVisibleItemPositions(...)");
                Integer numMaxOrNull = ArraysKt.maxOrNull(iArrY);
                int iIntValue = numMaxOrNull != null ? numMaxOrNull.intValue() : -1;
                int[] iArrV = staggeredGridLayoutManager.v((int[]) null);
                Intrinsics.checkNotNullExpressionValue(iArrV, "findFirstVisibleItemPositions(...)");
                Integer numMinOrNull = ArraysKt.minOrNull(iArrV);
                int iIntValue2 = numMinOrNull != null ? numMinOrNull.intValue() : -1;
                if ((action == 4096 || action == 16908346) && iIntValue < (i = itemCount - 1)) {
                    intRef.element = RangesKt.coerceAtMost(iIntValue + 1, i);
                    booleanRef.element = true;
                    recyclerView2.smoothScrollToPosition(intRef.element);
                    return true;
                }
                if ((action != 8192 && action != 16908344) || iIntValue2 <= 0) {
                    return super.performAccessibilityAction(host, action, args);
                }
                intRef.element = RangesKt.coerceAtLeast(iIntValue2 - 1, 0);
                booleanRef.element = true;
                recyclerView2.smoothScrollToPosition(intRef.element);
                return true;
            }
        });
    }
}
