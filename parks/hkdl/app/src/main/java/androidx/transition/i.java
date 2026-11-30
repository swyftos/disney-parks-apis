package androidx.transition;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class i implements TypeEvaluator<Rect> {
    private Rect a;

    i() {
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f, Rect rect, Rect rect2) {
        int i = rect.left;
        int i2 = i + ((int) ((rect2.left - i) * f));
        int i3 = rect.top;
        int i4 = i3 + ((int) ((rect2.top - i3) * f));
        int i5 = rect.right;
        int i10 = i5 + ((int) ((rect2.right - i5) * f));
        int i11 = rect.bottom;
        int i12 = i11 + ((int) ((rect2.bottom - i11) * f));
        Rect rect3 = this.a;
        if (rect3 == null) {
            return new Rect(i2, i4, i10, i12);
        }
        rect3.set(i2, i4, i10, i12);
        return this.a;
    }
}
