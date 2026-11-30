package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u001aB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0002\u0010\u0018J%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0002\u0010\u0018R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "V", "Landroid/view/View;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onOutsideOfCollapseListClickListener", "Lkotlin/Function0;", "", "getOnOutsideOfCollapseListClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnOutsideOfCollapseListClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onTouchEvent", "", "parent", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "child", "event", "Landroid/view/MotionEvent;", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {
    public static final double COLLAPSED_FILTER_HEIGHT_PERCENTAGE = 0.65d;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Function0 onOutsideOfCollapseListClickListener;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u001a\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior$Companion;", "", "<init>", "()V", "COLLAPSED_FILTER_HEIGHT_PERCENTAGE", "", "from", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "view", "Landroid/view/View;", "collapsedHeight", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void from$lambda$1$lambda$0(FinderBottomSheetBehavior finderBottomSheetBehavior, View view, double d) {
            finderBottomSheetBehavior.setPeekHeight((int) (((double) view.getHeight()) * d));
        }

        public final FinderBottomSheetBehavior<?> from(View view, final double collapsedHeight) {
            Intrinsics.checkNotNullParameter(view, "view");
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
            Intrinsics.checkNotNull(bottomSheetBehaviorFrom, "null cannot be cast to non-null type com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior<@[FlexibleNullability] android.view.View?>");
            final FinderBottomSheetBehavior<?> finderBottomSheetBehavior = (FinderBottomSheetBehavior) bottomSheetBehaviorFrom;
            Object parent = view.getParent();
            final View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                if (view2.getHeight() > 0) {
                    finderBottomSheetBehavior.setPeekHeight((int) (((double) view2.getHeight()) * collapsedHeight));
                    return finderBottomSheetBehavior;
                }
                view2.post(new Runnable() { // from class: com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior$Companion$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FinderBottomSheetBehavior.Companion.from$lambda$1$lambda$0(finderBottomSheetBehavior, view2, collapsedHeight);
                    }
                });
            }
            return finderBottomSheetBehavior;
        }

        public final FinderBottomSheetBehavior<?> from(View view, int collapsedHeight) {
            Intrinsics.checkNotNullParameter(view, "view");
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
            Intrinsics.checkNotNull(bottomSheetBehaviorFrom, "null cannot be cast to non-null type com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior<@[FlexibleNullability] android.view.View?>");
            FinderBottomSheetBehavior<?> finderBottomSheetBehavior = (FinderBottomSheetBehavior) bottomSheetBehaviorFrom;
            finderBottomSheetBehavior.setPeekHeight(collapsedHeight);
            return finderBottomSheetBehavior;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderBottomSheetBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.onOutsideOfCollapseListClickListener = new Function0() { // from class: com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return Unit.INSTANCE;
            }
        };
    }

    public final Function0 getOnOutsideOfCollapseListClickListener() {
        return this.onOutsideOfCollapseListClickListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (AccessibilityUtil.getInstance(parent.getContext()).isAccessibilityService()) {
            return false;
        }
        if (event.getAction() == 0 && getState() == 4) {
            Rect rect = new Rect();
            child.getGlobalVisibleRect(rect);
            if (!rect.contains((int) event.getRawX(), (int) event.getRawY())) {
                this.onOutsideOfCollapseListClickListener.mo3339invoke();
            }
        }
        return super.onInterceptTouchEvent(parent, child, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (AccessibilityUtil.getInstance(parent.getContext()).isAccessibilityService()) {
            return false;
        }
        return super.onTouchEvent(parent, child, event);
    }

    public final void setOnOutsideOfCollapseListClickListener(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onOutsideOfCollapseListClickListener = function0;
    }
}
