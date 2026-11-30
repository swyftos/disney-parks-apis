package bb0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: classes30.dex */
public class g extends bb0.a<View> {
    private final float g;
    private final float h;
    private final float i;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;

        a(boolean z, int i) {
            this.a = z;
            this.b = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g.this.b.setTranslationX(BitmapDescriptorFactory.HUE_RED);
            g.this.k(BitmapDescriptorFactory.HUE_RED, this.a, this.b);
        }
    }

    public g(View view) {
        super(view);
        Resources resources = view.getResources();
        this.g = resources.getDimension(qa0.e.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.h = resources.getDimension(qa0.e.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.i = resources.getDimension(qa0.e.m3_back_progress_side_container_max_scale_y_distance);
    }

    private boolean g(int i, int i2) {
        return (Gravity.getAbsoluteGravity(i, this.b.getLayoutDirection()) & i2) == i2;
    }

    private int i(boolean z) {
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    public void f() {
        if (super.b() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.b, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<V, Float>) View.SCALE_Y, 1.0f));
        V v = this.b;
        if (v instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.e);
        animatorSet.start();
    }

    public void h(androidx.activity.e eVar, int i, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z = eVar.b() == 0;
        boolean zG = g(i, 3);
        float width = (this.b.getWidth() * this.b.getScaleX()) + i(zG);
        V v = this.b;
        Property property = View.TRANSLATION_X;
        if (zG) {
            width = -width;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, (Property<V, Float>) property, width);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new u5.b());
        objectAnimatorOfFloat.setDuration(ra0.a.c(this.c, this.d, eVar.a()));
        objectAnimatorOfFloat.addListener(new a(z, i));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    public void j(androidx.activity.e eVar) {
        super.d(eVar);
    }

    public void k(float f, boolean z, int i) {
        float fA = a(f);
        boolean zG = g(i, 3);
        boolean z2 = z == zG;
        int width = this.b.getWidth();
        int height = this.b.getHeight();
        float f2 = width;
        if (f2 > BitmapDescriptorFactory.HUE_RED) {
            float f3 = height;
            if (f3 <= BitmapDescriptorFactory.HUE_RED) {
                return;
            }
            float f4 = this.g / f2;
            float f5 = this.h / f2;
            float f6 = this.i / f3;
            V v = this.b;
            if (zG) {
                f2 = 0.0f;
            }
            v.setPivotX(f2);
            if (!z2) {
                f5 = -f4;
            }
            float fA2 = ra0.a.a(BitmapDescriptorFactory.HUE_RED, f5, fA);
            float f7 = fA2 + 1.0f;
            float fA3 = 1.0f - ra0.a.a(BitmapDescriptorFactory.HUE_RED, f6, fA);
            if (Float.isNaN(f7) || Float.isNaN(fA3)) {
                return;
            }
            this.b.setScaleX(f7);
            this.b.setScaleY(fA3);
            V v2 = this.b;
            if (v2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v2;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    childAt.setPivotX(zG ? (width - childAt.getRight()) + childAt.getWidth() : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f8 = z2 ? 1.0f - fA2 : 1.0f;
                    float f9 = fA3 != BitmapDescriptorFactory.HUE_RED ? (f7 / fA3) * f8 : 1.0f;
                    if (!Float.isNaN(f8) && !Float.isNaN(f9)) {
                        childAt.setScaleX(f8);
                        childAt.setScaleY(f9);
                    }
                }
            }
        }
    }

    public void l(androidx.activity.e eVar, int i) {
        if (super.e(eVar) == null) {
            return;
        }
        k(eVar.a(), eVar.b() == 0, i);
    }
}
