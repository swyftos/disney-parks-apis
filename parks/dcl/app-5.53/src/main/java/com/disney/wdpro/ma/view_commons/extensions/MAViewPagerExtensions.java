package com.disney.wdpro.ma.view_commons.extensions;

import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAViewPagerExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/extensions/MAViewPagerExtensions;", "", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MAViewPagerExtensions {

    /* JADX INFO: compiled from: MAViewPagerExtensions.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void receiveFakeDragsFrom(MAViewPagerExtensions mAViewPagerExtensions, final ViewPager2 receiver, View view) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(view, "view");
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.ma.view_commons.extensions.MAViewPagerExtensions$DefaultImpls$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return MAViewPagerExtensions.DefaultImpls.receiveFakeDragsFrom$lambda$0(receiver, view2, motionEvent);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean receiveFakeDragsFrom$lambda$0(ViewPager2 this_receiveFakeDragsFrom, View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(this_receiveFakeDragsFrom, "$this_receiveFakeDragsFrom");
            int action = motionEvent.getAction();
            if (action == 0) {
                this_receiveFakeDragsFrom.requestDisallowInterceptTouchEvent(true);
                this_receiveFakeDragsFrom.beginFakeDrag();
                return true;
            }
            if (action == 1) {
                this_receiveFakeDragsFrom.endFakeDrag();
                this_receiveFakeDragsFrom.requestDisallowInterceptTouchEvent(false);
                this_receiveFakeDragsFrom.performClick();
                return true;
            }
            if (action != 2) {
                return false;
            }
            if (motionEvent.getHistorySize() > 0) {
                this_receiveFakeDragsFrom.fakeDragBy(motionEvent.getX() - motionEvent.getHistoricalX(0));
            }
            return true;
        }
    }
}
