package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class l extends i<ObjectAnimator> {
    private static final Property<l, Float> i = new b(Float.class, "animationFraction");
    private ObjectAnimator c;
    private u5.b d;
    private final com.google.android.material.progressindicator.a e;
    private int f;
    private boolean g;
    private float h;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            l lVar = l.this;
            lVar.f = (lVar.f + 1) % l.this.e.e.length;
            l.this.g = true;
        }
    }

    class b extends Property<l, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(l lVar) {
            return Float.valueOf(lVar.n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(l lVar, Float f) {
            lVar.r(f.floatValue());
        }
    }

    public l(n nVar) {
        super(3);
        this.f = 1;
        this.e = nVar;
        this.d = new u5.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.h;
    }

    private void o() {
        if (this.c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, i, BitmapDescriptorFactory.HUE_RED, 1.0f);
            this.c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.e.n * 333.0f));
            this.c.setInterpolator(null);
            this.c.setRepeatCount(-1);
            this.c.addListener(new a());
        }
    }

    private void p() {
        if (!this.g || this.b.get(1).b >= 1.0f) {
            return;
        }
        this.b.get(2).c = this.b.get(1).c;
        this.b.get(1).c = this.b.get(0).c;
        this.b.get(0).c = this.e.e[this.f];
        this.g = false;
    }

    private void s() {
        o();
        this.c.setDuration((long) (this.e.n * 333.0f));
    }

    private void t(int i2) {
        this.b.get(0).a = BitmapDescriptorFactory.HUE_RED;
        float fB = b(i2, 0, 667);
        h.a aVar = this.b.get(0);
        h.a aVar2 = this.b.get(1);
        float interpolation = this.d.getInterpolation(fB);
        aVar2.a = interpolation;
        aVar.b = interpolation;
        h.a aVar3 = this.b.get(1);
        h.a aVar4 = this.b.get(2);
        float interpolation2 = this.d.getInterpolation(fB + 0.49925038f);
        aVar4.a = interpolation2;
        aVar3.b = interpolation2;
        this.b.get(2).b = 1.0f;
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
    }

    @Override // com.google.android.material.progressindicator.i
    public void f() {
    }

    @Override // com.google.android.material.progressindicator.i
    public void g() {
        o();
        q();
        this.c.start();
    }

    @Override // com.google.android.material.progressindicator.i
    public void h() {
    }

    void q() {
        this.g = true;
        this.f = 1;
        for (h.a aVar : this.b) {
            com.google.android.material.progressindicator.a aVar2 = this.e;
            aVar.c = aVar2.e[0];
            aVar.d = aVar2.i / 2;
        }
    }

    void r(float f) {
        this.h = f;
        t((int) (f * 333.0f));
        p();
        this.a.invalidateSelf();
    }
}
