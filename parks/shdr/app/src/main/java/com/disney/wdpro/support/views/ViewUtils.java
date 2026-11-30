package com.disney.wdpro.support.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import com.disney.wdpro.support.R;
import com.squareup.picasso.Transformation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ViewUtils {
    public static final int DURATION_MULTIPLIER = 2;
    public static final float PARK_IMAGE_ROUND_RADIUS = 15.0f;

    private static class CircleTransform implements Transformation {
        private CircleTransform() {
        }

        @Override // com.squareup.picasso.Transformation
        public String key() {
            return "circle";
        }

        @Override // com.squareup.picasso.Transformation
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
    }

    public static void collapse(View view) {
        collapse(view, view.getMeasuredHeight(), null);
    }

    public static void collapse(View view, int i) {
        collapse(view, view.getMeasuredHeight(), null, i);
    }

    public static void collapse(View view, int i, Animation.AnimationListener animationListener) {
        collapse(view, i, animationListener, view.getResources().getInteger(R.integer.fp_anim_speed_medium));
    }

    public static void collapse(final View view, final int i, Animation.AnimationListener animationListener, int i2) {
        Animation animation = new Animation() { // from class: com.disney.wdpro.support.views.ViewUtils.2
            @Override // android.view.animation.Animation
            protected void applyTransformation(float f, android.view.animation.Transformation transformation) {
                if (f == view.getResources().getInteger(R.integer.fp_interpolator_completed_time)) {
                    view.setVisibility(8);
                    view.getLayoutParams().height = i;
                } else {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    int i3 = i;
                    layoutParams.height = i3 - ((int) (i3 * f));
                    view.requestLayout();
                }
            }

            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }
        };
        animation.setDuration(i2);
        animation.setAnimationListener(animationListener);
        view.requestLayout();
        view.startAnimation(animation);
    }

    public static void collapse(View view, Animation.AnimationListener animationListener) {
        collapse(view, view.getMeasuredHeight(), animationListener);
    }

    public static void expand(View view) {
        view.measure(-1, -2);
        expand(view, view.getMeasuredHeight(), null);
    }

    public static void expand(View view, int i) {
        view.measure(-1, -2);
        expand(view, view.getMeasuredHeight(), null, i);
    }

    public static void expand(View view, int i, Animation.AnimationListener animationListener) {
        expand(view, i, animationListener, view.getResources().getInteger(R.integer.fp_anim_speed_medium));
    }

    public static void expand(final View view, final int i, Animation.AnimationListener animationListener, int i2) {
        view.measure(-1, -2);
        view.setVisibility(0);
        view.getLayoutParams().height = view.getResources().getInteger(R.integer.fp_fix_collapse_value);
        Animation animation = new Animation() { // from class: com.disney.wdpro.support.views.ViewUtils.1
            @Override // android.view.animation.Animation
            protected void applyTransformation(float f, android.view.animation.Transformation transformation) {
                view.getLayoutParams().height = f == ((float) view.getResources().getInteger(R.integer.fp_interpolator_completed_time)) ? -2 : (int) (i * f);
                view.requestLayout();
            }

            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }
        };
        animation.setDuration(i2);
        animation.setAnimationListener(animationListener);
        view.requestLayout();
        view.startAnimation(animation);
    }

    public static Transformation getCropCenterCircleTransform() {
        return new CircleTransform();
    }

    public static int getSlideUpAnimationEndTimeWithDelay(Context context) {
        return context.getResources().getInteger(android.R.integer.config_longAnimTime) + context.getResources().getInteger(R.integer.slide_up_animation_time_end_delay);
    }

    public static int getViewHeight(View view) {
        if (view.getMeasuredHeight() == 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        return view.getMeasuredHeight();
    }

    public static void rotate(View view, float f, float f2, int i) {
        RotateAnimation rotateAnimation = new RotateAnimation(f, f2, view.getWidth() / 2, view.getWidth() / 2);
        rotateAnimation.setDuration(i);
        rotateAnimation.setRepeatCount(0);
        rotateAnimation.setFillAfter(true);
        view.startAnimation(rotateAnimation);
    }
}
