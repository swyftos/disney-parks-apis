package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Iterator;

/* JADX INFO: loaded from: classes30.dex */
final class m extends i<ObjectAnimator> {
    private static final int[] k = {533, 567, 850, 750};
    private static final int[] l = {1267, 1000, 333, 0};
    private static final Property<m, Float> m = new c(Float.class, "animationFraction");
    private ObjectAnimator c;
    private ObjectAnimator d;
    private final Interpolator[] e;
    private final com.google.android.material.progressindicator.a f;
    private int g;
    private boolean h;
    private float i;
    androidx.vectordrawable.graphics.drawable.b j;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            m mVar = m.this;
            mVar.g = (mVar.g + 1) % m.this.f.e.length;
            m.this.h = true;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            m.this.a();
            m mVar = m.this;
            androidx.vectordrawable.graphics.drawable.b bVar = mVar.j;
            if (bVar != null) {
                bVar.onAnimationEnd(mVar.a);
            }
        }
    }

    class c extends Property<m, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(m mVar) {
            return Float.valueOf(mVar.n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(m mVar, Float f) {
            mVar.r(f.floatValue());
        }
    }

    public m(Context context, n nVar) {
        super(2);
        this.g = 0;
        this.j = null;
        this.f = nVar;
        this.e = new Interpolator[]{androidx.vectordrawable.graphics.drawable.d.a(context, qa0.a.linear_indeterminate_line1_head_interpolator), androidx.vectordrawable.graphics.drawable.d.a(context, qa0.a.linear_indeterminate_line1_tail_interpolator), androidx.vectordrawable.graphics.drawable.d.a(context, qa0.a.linear_indeterminate_line2_head_interpolator), androidx.vectordrawable.graphics.drawable.d.a(context, qa0.a.linear_indeterminate_line2_tail_interpolator)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.i;
    }

    private void o() {
        if (this.c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, m, BitmapDescriptorFactory.HUE_RED, 1.0f);
            this.c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f.n * 1800.0f));
            this.c.setInterpolator(null);
            this.c.setRepeatCount(-1);
            this.c.addListener(new a());
        }
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, m, 1.0f);
            this.d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f.n * 1800.0f));
            this.d.setInterpolator(null);
            this.d.addListener(new b());
        }
    }

    private void p() {
        if (this.h) {
            Iterator<h.a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().c = this.f.e[this.g];
            }
            this.h = false;
        }
    }

    private void s() {
        o();
        this.c.setDuration((long) (this.f.n * 1800.0f));
        this.d.setDuration((long) (this.f.n * 1800.0f));
    }

    private void t(int i) {
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            h.a aVar = this.b.get(i2);
            int[] iArr = l;
            int i3 = i2 * 2;
            int i4 = iArr[i3];
            int[] iArr2 = k;
            aVar.a = r4.a.b(this.e[i3].getInterpolation(b(i, i4, iArr2[i3])), BitmapDescriptorFactory.HUE_RED, 1.0f);
            int i5 = i3 + 1;
            aVar.b = r4.a.b(this.e[i5].getInterpolation(b(i, iArr[i5], iArr2[i5])), BitmapDescriptorFactory.HUE_RED, 1.0f);
        }
    }

    @Override // com.google.android.material.progressindicator.i
    public void a() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.i
    public void c() {
        s();
        q();
    }

    @Override // com.google.android.material.progressindicator.i
    public void d(androidx.vectordrawable.graphics.drawable.b bVar) {
        this.j = bVar;
    }

    @Override // com.google.android.material.progressindicator.i
    public void f() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        a();
        if (this.a.isVisible()) {
            this.d.setFloatValues(this.i, 1.0f);
            this.d.setDuration((long) ((1.0f - this.i) * 1800.0f));
            this.d.start();
        }
    }

    @Override // com.google.android.material.progressindicator.i
    public void g() {
        o();
        q();
        this.c.start();
    }

    @Override // com.google.android.material.progressindicator.i
    public void h() {
        this.j = null;
    }

    void q() {
        this.g = 0;
        Iterator<h.a> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().c = this.f.e[0];
        }
    }

    void r(float f) {
        this.i = f;
        t((int) (f * 1800.0f));
        p();
        this.a.invalidateSelf();
    }
}
