package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
class h extends y90.i {
    b J;

    private static class c extends h {
        c(b bVar) {
            super(bVar);
        }

        @Override // y90.i
        protected void w(Canvas canvas) {
            if (this.J.x.isEmpty()) {
                super.w(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.J.x);
            super.w(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h D0(b bVar) {
        return new c(bVar);
    }

    static h E0(y90.n nVar) {
        if (nVar == null) {
            nVar = new y90.n();
        }
        return D0(new b(nVar, new RectF()));
    }

    boolean F0() {
        return !this.J.x.isEmpty();
    }

    void G0() {
        H0(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
    }

    void H0(float f, float f2, float f3, float f4) {
        if (f == this.J.x.left && f2 == this.J.x.top && f3 == this.J.x.right && f4 == this.J.x.bottom) {
            return;
        }
        this.J.x.set(f, f2, f3, f4);
        invalidateSelf();
    }

    void I0(RectF rectF) {
        H0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // y90.i, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.J = new b(this.J);
        return this;
    }

    private static final class b extends y90.i.c {
        private final RectF x;

        @Override // y90.i.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVarD0 = h.D0(this);
            hVarD0.invalidateSelf();
            return hVarD0;
        }

        private b(y90.n nVar, RectF rectF) {
            super(nVar, null);
            this.x = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.x = bVar.x;
        }
    }

    private h(b bVar) {
        super(bVar);
        this.J = bVar;
    }
}
