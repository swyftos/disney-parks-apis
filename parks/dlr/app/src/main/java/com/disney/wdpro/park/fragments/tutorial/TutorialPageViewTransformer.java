package com.disney.wdpro.park.fragments.tutorial;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class TutorialPageViewTransformer extends ViewPager {
    private static final int SCROLL_DURATION = 600;
    private static final float SWIPE_THRESHOLD = 100.0f;
    private float downX;

    private static class a extends Scroller {
        public a(Context context) {
            super(context);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, TutorialPageViewTransformer.SCROLL_DURATION);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, TutorialPageViewTransformer.SCROLL_DURATION);
        }
    }

    private static class b implements ViewPager.k {
        public void transformPage(View view, float f) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (f < -1.0f) {
                view.setAlpha(ActionSheetAnimator.FINAL_POSITION_ZERO);
            } else {
                if (f > 1.0f) {
                    view.setAlpha(ActionSheetAnimator.FINAL_POSITION_ZERO);
                    return;
                }
                view.setAlpha(1.0f);
                view.setTranslationX(width * (-f));
                view.setTranslationY(f * height);
            }
        }

        private b() {
        }
    }

    public TutorialPageViewTransformer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.downX = ActionSheetAnimator.FINAL_POSITION_ZERO;
        init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private MotionEvent a(MotionEvent motionEvent) {
        float width = getWidth();
        float height = getHeight();
        motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
        return motionEvent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init() {
        setPageTransformer(true, new b());
        setOverScrollMode(2);
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this, new a(getContext()));
        } catch (Exception unused) {
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a(motionEvent);
        if (motionEvent.getActionMasked() == 0) {
            this.downX = motionEvent.getX();
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        a(motionEvent);
        return zOnInterceptTouchEvent;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        a(motionEvent);
        if (getAdapter() != null) {
            int count = getAdapter().getCount();
            if ((getCurrentItem() >= 0 || getCurrentItem() < count) && motionEvent.getActionMasked() == 1) {
                float x = motionEvent.getX();
                float f = this.downX;
                if (f < x && x - f > 100.0f && getCurrentItem() > 0) {
                    setCurrentItem(getCurrentItem() - 1, true);
                    a(motionEvent);
                    return true;
                }
                float f2 = this.downX;
                if (f2 > x && f2 - x > 100.0f && getCurrentItem() < count - 1) {
                    setCurrentItem(getCurrentItem() + 1, true);
                    a(motionEvent);
                    return true;
                }
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        a(motionEvent);
        return zOnTouchEvent;
    }
}
