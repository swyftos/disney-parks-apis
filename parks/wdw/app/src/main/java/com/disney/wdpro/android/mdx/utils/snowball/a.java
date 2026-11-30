package com.disney.wdpro.android.mdx.utils.snowball;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes33.dex */
public class a {
    private static final float COMPLETED_INTERPOLATOR_TIME = 1.0f;
    private static final int DEFAULT_ANIMATION_TIME = 500;

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.utils.snowball.a$a, reason: collision with other inner class name */
    class AnimationAnimationListenerC0011a implements Animation.AnimationListener {
        final /* synthetic */ View val$ctaCancelView;

        AnimationAnimationListenerC0011a(View view) {
            this.val$ctaCancelView = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Animation animationF = a.f(500, null);
            this.val$ctaCancelView.setVisibility(0);
            this.val$ctaCancelView.startAnimation(animationF);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class b implements Animation.AnimationListener {
        final /* synthetic */ View val$ctaDetailView;
        final /* synthetic */ Animation val$increaseHeightAnimation;
        final /* synthetic */ View val$parentView;

        b(View view, View view2, Animation animation) {
            this.val$ctaDetailView = view;
            this.val$parentView = view2;
            this.val$increaseHeightAnimation = animation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.val$ctaDetailView.setVisibility(8);
            this.val$parentView.startAnimation(this.val$increaseHeightAnimation);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class c implements Animation.AnimationListener {
        final /* synthetic */ View val$ctaCancelView;
        final /* synthetic */ View val$ctaDetailView;

        c(View view, View view2) {
            this.val$ctaCancelView = view;
            this.val$ctaDetailView = view2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.val$ctaCancelView.setVisibility(8);
            Animation animationF = a.f(500, null);
            this.val$ctaDetailView.setVisibility(0);
            this.val$ctaDetailView.startAnimation(animationF);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class d implements Animation.AnimationListener {
        final /* synthetic */ View val$ctaCancelView;
        final /* synthetic */ Animation val$decreaseAnimation;
        final /* synthetic */ View val$parentView;

        d(View view, View view2, Animation animation) {
            this.val$ctaCancelView = view;
            this.val$parentView = view2;
            this.val$decreaseAnimation = animation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.val$ctaCancelView.setVisibility(8);
            this.val$parentView.startAnimation(this.val$decreaseAnimation);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class e extends Animation {
        final /* synthetic */ int val$addedHeight;
        final /* synthetic */ int val$initialHeight;
        final /* synthetic */ View val$view;

        e(View view, int i, int i2) {
            this.val$view = view;
            this.val$initialHeight = i;
            this.val$addedHeight = i2;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f, Transformation transformation) {
            this.val$view.getLayoutParams().height = this.val$initialHeight + ((int) (this.val$addedHeight * f));
            this.val$view.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    class f extends Animation {
        final /* synthetic */ int val$initialHeight;
        final /* synthetic */ View val$view;

        f(View view, int i) {
            this.val$view = view;
            this.val$initialHeight = i;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f, Transformation transformation) {
            if (f == a.COMPLETED_INTERPOLATOR_TIME) {
                this.val$view.setVisibility(8);
                this.val$view.getLayoutParams().height = this.val$initialHeight;
            } else {
                ViewGroup.LayoutParams layoutParams = this.val$view.getLayoutParams();
                int i = this.val$initialHeight;
                layoutParams.height = i - ((int) (i * f));
                this.val$view.requestLayout();
            }
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    class g extends Animation {
        final /* synthetic */ int val$targetHeight;
        final /* synthetic */ View val$view;

        g(View view, int i) {
            this.val$view = view;
            this.val$targetHeight = i;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f, Transformation transformation) {
            this.val$view.getLayoutParams().height = f == ((float) this.val$view.getResources().getInteger(vk.h.interpolator_completed_time)) ? -2 : (int) (this.val$targetHeight * f);
            this.val$view.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    private static class h implements com.squareup.picasso.Transformation {
        public String key() {
            return "circle";
        }

        public Bitmap transform(Bitmap bitmap) {
            int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
            if (bitmapCreateBitmap != bitmap) {
                bitmap.recycle();
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, bitmap.getConfig());
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Paint paint = new Paint();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
            paint.setAntiAlias(true);
            float f = iMin / 2.0f;
            canvas.drawCircle(f, f, f, paint);
            bitmapCreateBitmap.recycle();
            return bitmapCreateBitmap2;
        }

        private h() {
        }
    }

    public static void a(View view, int i, Animation.AnimationListener animationListener, int i2) {
        f fVar = new f(view, i);
        fVar.setDuration(i2);
        fVar.setAnimationListener(animationListener);
        view.requestLayout();
        view.startAnimation(fVar);
    }

    public static void b(View view, int i, Animation.AnimationListener animationListener, int i2) {
        view.measure(-1, -2);
        view.setVisibility(0);
        view.getLayoutParams().height = view.getResources().getInteger(vk.h.fix_collapse_value);
        g gVar = new g(view, i);
        gVar.setDuration(i2);
        gVar.setAnimationListener(animationListener);
        view.requestLayout();
        view.startAnimation(gVar);
    }

    public static com.squareup.picasso.Transformation c() {
        return new h();
    }

    public static com.disney.wdpro.android.mdx.views.anim.h d(Resources resources) {
        com.disney.wdpro.android.mdx.views.anim.h hVar = new com.disney.wdpro.android.mdx.views.anim.h();
        long integer = resources.getInteger(vk.h.anim_speed_medium);
        hVar.setAddDuration(integer);
        hVar.setRemoveDuration(integer);
        hVar.setChangeDuration(integer);
        hVar.setMoveDuration(resources.getInteger(vk.h.anim_speed_fast));
        hVar.setRemoveMoveDifferenceDuration(integer);
        return hVar;
    }

    public static Animation e(int i, float f2, float f3, Animation.AnimationListener animationListener) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f2, f3);
        if (f2 > f3) {
            alphaAnimation.setInterpolator(new AccelerateInterpolator());
        } else {
            alphaAnimation.setInterpolator(new DecelerateInterpolator());
        }
        alphaAnimation.setDuration(i);
        if (animationListener != null) {
            alphaAnimation.setAnimationListener(animationListener);
        }
        return alphaAnimation;
    }

    public static Animation f(int i, Animation.AnimationListener animationListener) {
        return e(i, 0.0f, COMPLETED_INTERPOLATOR_TIME, animationListener);
    }

    public static Animation g(int i, Animation.AnimationListener animationListener) {
        return e(i, COMPLETED_INTERPOLATOR_TIME, 0.0f, animationListener);
    }

    private static Animation h(View view, int i, int i2, Animation.AnimationListener animationListener) {
        e eVar = new e(view, view.getMeasuredHeight(), i);
        eVar.setDuration(i2);
        if (animationListener != null) {
            eVar.setAnimationListener(animationListener);
        }
        return eVar;
    }

    public static void i(View view, View view2, View view3) {
        view2.measure(-1, -2);
        view3.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        view3.startAnimation(g(500, new d(view3, view, h(view, (view3.getMeasuredHeight() - view2.getMeasuredHeight()) * (-1), 500, new c(view3, view2)))));
    }

    public static void j(View view, View view2, View view3) {
        view2.measure(-1, -2);
        view3.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        view2.startAnimation(g(500, new b(view2, view, h(view, view3.getMeasuredHeight() - view2.getMeasuredHeight(), 500, new AnimationAnimationListenerC0011a(view3)))));
    }
}
