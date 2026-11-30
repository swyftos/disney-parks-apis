package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u001a*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001bB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "Landroid/view/View;", "V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "Landroid/view/MotionEvent;", "event", "", "o", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "Lkotlin/Function0;", "", "onOutsideOfCollapseListClickListener", "Lkotlin/jvm/functions/Function0;", "getOnOutsideOfCollapseListClickListener", "()Lkotlin/jvm/functions/Function0;", "p1", "(Lkotlin/jvm/functions/Function0;)V", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FinderBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Function0<Unit> onOutsideOfCollapseListClickListener;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "b", "(Landroid/view/View;)Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "", "COLLAPSED_lIST_HEIGHT_PERCENTAGE", "D", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(FinderBottomSheetBehavior finderBottomSheetBehavior, View view) {
            finderBottomSheetBehavior.U0((int) (((double) view.getHeight()) * 0.75d));
        }

        public final FinderBottomSheetBehavior<?> b(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            BottomSheetBehavior bottomSheetBehaviorQ0 = BottomSheetBehavior.q0(view);
            Intrinsics.checkNotNull(bottomSheetBehaviorQ0, "null cannot be cast to non-null type com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior<@[FlexibleNullability] android.view.View?>");
            final FinderBottomSheetBehavior<?> finderBottomSheetBehavior = (FinderBottomSheetBehavior) bottomSheetBehaviorQ0;
            Object parent = view.getParent();
            final View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view2.post(new Runnable() { // from class: ju.b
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
    public FinderBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.onOutsideOfCollapseListClickListener = new Function0() { // from class: ju.a
            public final Object invoke() {
                return FinderBottomSheetBehavior.o1();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o1() {
        return Unit.INSTANCE;
    }

    public boolean o(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0 && u0() == 4) {
            Rect rect = new Rect();
            child.getGlobalVisibleRect(rect);
            if (!rect.contains((int) event.getRawX(), (int) event.getRawY())) {
                this.onOutsideOfCollapseListClickListener.invoke();
            }
        }
        return super.o(parent, child, event);
    }

    public final void p1(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onOutsideOfCollapseListClickListener = function0;
    }
}
