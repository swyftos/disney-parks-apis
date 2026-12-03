package X1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.transition.R$id;

/* JADX INFO: compiled from: TranslationAnimationCreator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class u {
    static Animator a(View view, s sVar, int i5, int i6, float f5, float f6, float f7, float f8, TimeInterpolator timeInterpolator, m mVar) {
        float f9;
        float f10;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) sVar.f5103b.getTag(R$id.transition_position);
        if (iArr != null) {
            f9 = (iArr[0] - i5) + translationX;
            f10 = (iArr[1] - i6) + translationY;
        } else {
            f9 = f5;
            f10 = f6;
        }
        int iRound = i5 + Math.round(f9 - translationX);
        int iRound2 = Math.round(f10 - translationY) + i6;
        view.setTranslationX(f9);
        view.setTranslationY(f10);
        if (f9 == f7 && f10 == f8) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f9, f7), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f10, f8));
        a aVar = new a(view, sVar.f5103b, iRound, iRound2, translationX, translationY);
        mVar.b(aVar);
        objectAnimatorOfPropertyValuesHolder.addListener(aVar);
        C0723a.a(objectAnimatorOfPropertyValuesHolder, aVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: compiled from: TranslationAnimationCreator.java */
    private static class a extends AnimatorListenerAdapter implements m.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f5109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f5110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f5111c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f5112d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f5113e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f5114f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f5115g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f5116h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f5117i;

        a(View view, View view2, int i5, int i6, float f5, float f6) {
            this.f5110b = view;
            this.f5109a = view2;
            this.f5111c = i5 - Math.round(view.getTranslationX());
            this.f5112d = i6 - Math.round(view.getTranslationY());
            this.f5116h = f5;
            this.f5117i = f6;
            int[] iArr = (int[]) view2.getTag(R$id.transition_position);
            this.f5113e = iArr;
            if (iArr != null) {
                view2.setTag(R$id.transition_position, null);
            }
        }

        @Override // X1.m.f
        public void c(m mVar) {
            this.f5110b.setTranslationX(this.f5116h);
            this.f5110b.setTranslationY(this.f5117i);
            mVar.b0(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f5113e == null) {
                this.f5113e = new int[2];
            }
            this.f5113e[0] = Math.round(this.f5111c + this.f5110b.getTranslationX());
            this.f5113e[1] = Math.round(this.f5112d + this.f5110b.getTranslationY());
            this.f5109a.setTag(R$id.transition_position, this.f5113e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f5114f = this.f5110b.getTranslationX();
            this.f5115g = this.f5110b.getTranslationY();
            this.f5110b.setTranslationX(this.f5116h);
            this.f5110b.setTranslationY(this.f5117i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f5110b.setTranslationX(this.f5114f);
            this.f5110b.setTranslationY(this.f5115g);
        }

        @Override // X1.m.f
        public void a(m mVar) {
        }

        @Override // X1.m.f
        public void b(m mVar) {
        }

        @Override // X1.m.f
        public void d(m mVar) {
        }

        @Override // X1.m.f
        public void e(m mVar) {
        }
    }
}
