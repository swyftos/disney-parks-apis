package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.fragment.R$animator;
import androidx.fragment.R$id;

/* JADX INFO: renamed from: androidx.fragment.app.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAnim.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C0849v {
    private static int a(Fragment fragment, boolean z4, boolean z5) {
        if (z5) {
            return z4 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        }
        return z4 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    @SuppressLint({"ResourceType"})
    static a b(Context context, Fragment fragment, boolean z4, boolean z5) {
        Animator animatorLoadAnimator;
        int nextTransition = fragment.getNextTransition();
        int iA = a(fragment, z4, z5);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(R$id.visible_removing_fragment_view_tag) != null) {
            fragment.mContainer.setTag(R$id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z4, iA);
        if (animationOnCreateAnimation != null) {
            return new a(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z4, iA);
        if (animatorOnCreateAnimator != null) {
            return new a(animatorOnCreateAnimator);
        }
        if (iA == 0 && nextTransition != 0) {
            iA = d(context, nextTransition, z4);
        }
        if (iA != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iA));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e5) {
                    throw e5;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                        if (animatorLoadAnimator != null) {
                            return new a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e6) {
                        if (zEquals) {
                            throw e6;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iA);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                if (animatorLoadAnimator != null) {
                    return new a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i5) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i5});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i5, boolean z4) {
        if (i5 == 4097) {
            return z4 ? R$animator.fragment_open_enter : R$animator.fragment_open_exit;
        }
        if (i5 == 8194) {
            return z4 ? R$animator.fragment_close_enter : R$animator.fragment_close_exit;
        }
        if (i5 == 8197) {
            return z4 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i5 == 4099) {
            return z4 ? R$animator.fragment_fade_enter : R$animator.fragment_fade_exit;
        }
        if (i5 != 4100) {
            return -1;
        }
        return z4 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.v$a */
    /* JADX INFO: compiled from: FragmentAnim.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f9612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AnimatorSet f9613b;

        a(Animation animation) {
            this.f9612a = animation;
            this.f9613b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f9612a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f9613b = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.v$b */
    /* JADX INFO: compiled from: FragmentAnim.java */
    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f9614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f9615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f9617d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f9618e;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f9618e = true;
            this.f9614a = viewGroup;
            this.f9615b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j5, Transformation transformation) {
            this.f9618e = true;
            if (this.f9616c) {
                return !this.f9617d;
            }
            if (!super.getTransformation(j5, transformation)) {
                this.f9616c = true;
                Ta.J.a(this.f9614a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9616c || !this.f9618e) {
                this.f9614a.endViewTransition(this.f9615b);
                this.f9617d = true;
            } else {
                this.f9618e = false;
                this.f9614a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j5, Transformation transformation, float f5) {
            this.f9618e = true;
            if (this.f9616c) {
                return !this.f9617d;
            }
            if (!super.getTransformation(j5, transformation, f5)) {
                this.f9616c = true;
                Ta.J.a(this.f9614a, this);
            }
            return true;
        }
    }
}
