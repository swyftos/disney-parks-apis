package com.disney.wdpro.park.fragments.tutorial;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class TutorialPageViewTransformer extends ViewPager {
    private float downX;

    private static class a extends Scroller {
        public a(Context context) {
            super(context);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, 600);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, 600);
        }
    }

    private static class b implements ViewPager.k {
        public void transformPage(View view, float f) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (f < -1.0f) {
                view.setAlpha(0.0f);
            } else {
                if (f > 1.0f) {
                    view.setAlpha(0.0f);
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
        this.downX = 0.0f;
        U();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void U() {
        Q(true, new b());
        setOverScrollMode(2);
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this, new a(getContext()));
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private MotionEvent V(MotionEvent motionEvent) {
        float width = getWidth();
        float height = getHeight();
        motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
        return motionEvent;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        V(motionEvent);
        if (motionEvent.getActionMasked() == 0) {
            this.downX = motionEvent.getX();
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        V(motionEvent);
        return zOnInterceptTouchEvent;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        V(motionEvent);
        if (getAdapter() != null) {
            int iC = getAdapter().c();
            if ((getCurrentItem() >= 0 || getCurrentItem() < iC) && motionEvent.getActionMasked() == 1) {
                float x = motionEvent.getX();
                float f = this.downX;
                if (f < x && x - f > 100.0f && getCurrentItem() > 0) {
                    N(getCurrentItem() - 1, true);
                    V(motionEvent);
                    return true;
                }
                float f2 = this.downX;
                if (f2 > x && f2 - x > 100.0f && getCurrentItem() < iC - 1) {
                    N(getCurrentItem() + 1, true);
                    V(motionEvent);
                    return true;
                }
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        V(motionEvent);
        return zOnTouchEvent;
    }
}
