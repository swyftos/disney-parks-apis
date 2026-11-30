package com.disney.wdpro.hawkeye.ui.common;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a4\u0010\t\u001a\u00020\b*\u00020\u00002!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/viewpager2/widget/ViewPager2;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isRightPadding", "", "paddingClickedListener", "", "b", "(Landroidx/viewpager2/widget/ViewPager2;Lkotlin/jvm/functions/Function1;)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class i {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/common/i$a", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ Function1<Boolean, Object> $paddingClickedListener;
        final /* synthetic */ ViewPager2 $this_handlePaddingScrollsAndClicks;

        /* JADX WARN: Multi-variable type inference failed */
        a(ViewPager2 viewPager2, Function1<? super Boolean, ? extends Object> function1) {
            this.$this_handlePaddingScrollsAndClicks = viewPager2;
            this.$paddingClickedListener = function1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            if (e.getX() < this.$this_handlePaddingScrollsAndClicks.getPaddingLeft()) {
                this.$paddingClickedListener.invoke(Boolean.FALSE);
                return true;
            }
            if (e.getX() <= this.$this_handlePaddingScrollsAndClicks.getWidth() - this.$this_handlePaddingScrollsAndClicks.getPaddingRight()) {
                return true;
            }
            this.$paddingClickedListener.invoke(Boolean.TRUE);
            return true;
        }
    }

    public static final void b(@NotNull final ViewPager2 viewPager2, @NotNull Function1<? super Boolean, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(viewPager2, "<this>");
        Intrinsics.checkNotNullParameter(function1, "paddingClickedListener");
        final GestureDetector gestureDetector = new GestureDetector(viewPager2.getContext(), new a(viewPager2, function1));
        viewPager2.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.hawkeye.ui.common.h
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return i.c(viewPager2, gestureDetector, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public static final boolean c(ViewPager2 viewPager2, GestureDetector gestureDetector, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            viewPager2.requestDisallowInterceptTouchEvent(true);
            viewPager2.a();
        } else if (action == 1) {
            viewPager2.b();
            viewPager2.requestDisallowInterceptTouchEvent(false);
            viewPager2.performClick();
        } else if (action != 2) {
            if (action == 3) {
                viewPager2.b();
                viewPager2.requestDisallowInterceptTouchEvent(false);
                viewPager2.performClick();
            }
        } else if (motionEvent.getHistorySize() > 0) {
            viewPager2.d(motionEvent.getX() - motionEvent.getHistoricalX(0));
        }
        gestureDetector.onTouchEvent(motionEvent);
        return true;
    }
}
