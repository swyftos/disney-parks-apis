package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u001a*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001bB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "Landroid/view/View;", "V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", AnalyticsConstants.SCREEN_VARIANT_CHILD, "Landroid/view/MotionEvent;", "event", "", "onInterceptTouchEvent", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "Lkotlin/Function0;", "", "onOutsideOfCollapseListClickListener", "Lkotlin/jvm/functions/Function0;", "getOnOutsideOfCollapseListClickListener", "()Lkotlin/jvm/functions/Function0;", "c", "(Lkotlin/jvm/functions/Function0;)V", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FinderBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {
    public static final double COLLAPSED_lIST_HEIGHT_PERCENTAGE = 0.75d;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private Function0<Unit> onOutsideOfCollapseListClickListener;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "b", "(Landroid/view/View;)Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "", "COLLAPSED_lIST_HEIGHT_PERCENTAGE", "D", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(FinderBottomSheetBehavior finderBottomSheetBehavior, View view) {
            finderBottomSheetBehavior.setPeekHeight((int) (((double) view.getHeight()) * 0.75d));
        }

        @NotNull
        public final FinderBottomSheetBehavior<?> b(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
            Intrinsics.checkNotNull(bottomSheetBehaviorFrom, "null cannot be cast to non-null type com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior<@[FlexibleNullability] android.view.View?>");
            final FinderBottomSheetBehavior<?> finderBottomSheetBehavior = (FinderBottomSheetBehavior) bottomSheetBehaviorFrom;
            Object parent = view.getParent();
            final View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view2.post(new Runnable() { // from class: com.disney.wdpro.facilityui.views.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        FinderBottomSheetBehavior.Companion.c(finderBottomSheetBehavior, view2);
                    }
                });
            }
            return finderBottomSheetBehavior;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderBottomSheetBehavior(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.onOutsideOfCollapseListClickListener = new Function0() { // from class: com.disney.wdpro.facilityui.views.a
            public final Object invoke() {
                return FinderBottomSheetBehavior.b();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b() {
        return Unit.INSTANCE;
    }

    public final void c(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onOutsideOfCollapseListClickListener = function0;
    }

    public boolean onInterceptTouchEvent(@NotNull CoordinatorLayout parent, @NotNull V child, @NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, AnalyticsConstants.SCREEN_VARIANT_CHILD);
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0 && getState() == 4) {
            Rect rect = new Rect();
            child.getGlobalVisibleRect(rect);
            if (!rect.contains((int) event.getRawX(), (int) event.getRawY())) {
                this.onOutsideOfCollapseListClickListener.invoke();
            }
        }
        return super.onInterceptTouchEvent(parent, child, event);
    }
}
