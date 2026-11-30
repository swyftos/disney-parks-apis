package com.disney.wdpro.ma.view_commons.extensions;

import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.ma.view_commons.extensions.MAViewPagerExtensions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MAViewPagerExtensions;", "", "receiveFakeDragsFrom", "", "Landroidx/viewpager2/widget/ViewPager2;", "view", "Landroid/view/View;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAViewPagerExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void receiveFakeDragsFrom(@NotNull MAViewPagerExtensions mAViewPagerExtensions, @NotNull ViewPager2 viewPager2, @NotNull View view) {
            Intrinsics.checkNotNullParameter(viewPager2, "$receiver");
            Intrinsics.checkNotNullParameter(view, "view");
            MAViewPagerExtensions.super.receiveFakeDragsFrom(viewPager2, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean receiveFakeDragsFrom$lambda$0(ViewPager2 viewPager2, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            viewPager2.requestDisallowInterceptTouchEvent(true);
            viewPager2.a();
            return true;
        }
        if (action == 1) {
            viewPager2.b();
            viewPager2.requestDisallowInterceptTouchEvent(false);
            viewPager2.performClick();
            return true;
        }
        if (action != 2) {
            return false;
        }
        if (motionEvent.getHistorySize() > 0) {
            viewPager2.d(motionEvent.getX() - motionEvent.getHistoricalX(0));
        }
        return true;
    }

    default void receiveFakeDragsFrom(@NotNull final ViewPager2 viewPager2, @NotNull View view) {
        Intrinsics.checkNotNullParameter(viewPager2, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnTouchListener(new View.OnTouchListener() { // from class: j20.a
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return MAViewPagerExtensions.receiveFakeDragsFrom$lambda$0(viewPager2, view2, motionEvent);
            }
        });
    }
}
