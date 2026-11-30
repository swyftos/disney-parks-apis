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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class s {
    private static int a(Fragment fragment, boolean z6, boolean z7) {
        if (z7) {
            return z6 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        }
        return z6 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    @SuppressLint({"ResourceType"})
    static a b(Context context, Fragment fragment, boolean z6, boolean z7) {
        Animator animatorLoadAnimator;
        int nextTransition = fragment.getNextTransition();
        int iA = a(fragment, z6, z7);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(l5.b.f19766c) != null) {
            fragment.mContainer.setTag(l5.b.f19766c, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z6, iA);
        if (animationOnCreateAnimation != null) {
            return new a(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z6, iA);
        if (animatorOnCreateAnimator != null) {
            return new a(animatorOnCreateAnimator);
        }
        if (iA == 0 && nextTransition != 0) {
            iA = d(context, nextTransition, z6);
        }
        if (iA != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iA));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e7) {
                    throw e7;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                        if (animatorLoadAnimator != null) {
                            return new a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e8) {
                        if (zEquals) {
                            throw e8;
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

    private static int c(Context context, int i6) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i6});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i6, boolean z6) {
        if (i6 == 4097) {
            return z6 ? l5.a.f19762e : l5.a.f19763f;
        }
        if (i6 == 8194) {
            return z6 ? l5.a.f19758a : l5.a.f19759b;
        }
        if (i6 == 8197) {
            return z6 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i6 == 4099) {
            return z6 ? l5.a.f19760c : l5.a.f19761d;
        }
        if (i6 != 4100) {
            return -1;
        }
        return z6 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f8319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AnimatorSet f8320b;

        a(Animation animation) {
            this.f8319a = animation;
            this.f8320b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f8319a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f8320b = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f8321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f8322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8323c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8324d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8325e;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f8325e = true;
            this.f8321a = viewGroup;
            this.f8322b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j6, Transformation transformation) {
            this.f8325e = true;
            if (this.f8323c) {
                return !this.f8324d;
            }
            if (!super.getTransformation(j6, transformation)) {
                this.f8323c = true;
                androidx.core.view.f0.a(this.f8321a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8323c || !this.f8325e) {
                this.f8321a.endViewTransition(this.f8322b);
                this.f8324d = true;
            } else {
                this.f8325e = false;
                this.f8321a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j6, Transformation transformation, float f6) {
            this.f8325e = true;
            if (this.f8323c) {
                return !this.f8324d;
            }
            if (!super.getTransformation(j6, transformation, f6)) {
                this.f8323c = true;
                androidx.core.view.f0.a(this.f8321a, this);
            }
            return true;
        }
    }
}
