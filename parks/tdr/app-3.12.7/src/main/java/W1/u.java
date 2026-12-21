package W1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.transition.R$id;

/* JADX INFO: compiled from: TranslationAnimationCreator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class u {
    static Animator a(View view, s sVar, int i10, int i11, float f10, float f11, float f12, float f13, TimeInterpolator timeInterpolator, m mVar) {
        float f14;
        float f15;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) sVar.f12598b.getTag(R$id.transition_position);
        if (iArr != null) {
            f14 = (iArr[0] - i10) + translationX;
            f15 = (iArr[1] - i11) + translationY;
        } else {
            f14 = f10;
            f15 = f11;
        }
        int iRound = i10 + Math.round(f14 - translationX);
        int iRound2 = Math.round(f15 - translationY) + i11;
        view.setTranslationX(f14);
        view.setTranslationY(f15);
        if (f14 == f12 && f15 == f13) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f14, f12), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f15, f13));
        a aVar = new a(view, sVar.f12598b, iRound, iRound2, translationX, translationY);
        mVar.b(aVar);
        objectAnimatorOfPropertyValuesHolder.addListener(aVar);
        C1961a.a(objectAnimatorOfPropertyValuesHolder, aVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: compiled from: TranslationAnimationCreator.java */
    private static class a extends AnimatorListenerAdapter implements m.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f12604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f12605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f12606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f12607d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f12608e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f12609f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f12610g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f12611h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f12612i;

        a(View view, View view2, int i10, int i11, float f10, float f11) {
            this.f12605b = view;
            this.f12604a = view2;
            this.f12606c = i10 - Math.round(view.getTranslationX());
            this.f12607d = i11 - Math.round(view.getTranslationY());
            this.f12611h = f10;
            this.f12612i = f11;
            int[] iArr = (int[]) view2.getTag(R$id.transition_position);
            this.f12608e = iArr;
            if (iArr != null) {
                view2.setTag(R$id.transition_position, null);
            }
        }

        @Override // W1.m.f
        public void b(m mVar) {
            this.f12605b.setTranslationX(this.f12611h);
            this.f12605b.setTranslationY(this.f12612i);
            mVar.b0(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f12608e == null) {
                this.f12608e = new int[2];
            }
            this.f12608e[0] = Math.round(this.f12606c + this.f12605b.getTranslationX());
            this.f12608e[1] = Math.round(this.f12607d + this.f12605b.getTranslationY());
            this.f12604a.setTag(R$id.transition_position, this.f12608e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f12609f = this.f12605b.getTranslationX();
            this.f12610g = this.f12605b.getTranslationY();
            this.f12605b.setTranslationX(this.f12611h);
            this.f12605b.setTranslationY(this.f12612i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f12605b.setTranslationX(this.f12609f);
            this.f12605b.setTranslationY(this.f12610g);
        }

        @Override // W1.m.f
        public void a(m mVar) {
        }

        @Override // W1.m.f
        public void c(m mVar) {
        }

        @Override // W1.m.f
        public void d(m mVar) {
        }

        @Override // W1.m.f
        public void e(m mVar) {
        }
    }
}
