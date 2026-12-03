package X1;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: renamed from: X1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RectEvaluator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C0731i implements TypeEvaluator<Rect> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rect f5026a;

    C0731i() {
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f5, Rect rect, Rect rect2) {
        int i5 = rect.left;
        int i6 = i5 + ((int) ((rect2.left - i5) * f5));
        int i7 = rect.top;
        int i8 = i7 + ((int) ((rect2.top - i7) * f5));
        int i9 = rect.right;
        int i10 = i9 + ((int) ((rect2.right - i9) * f5));
        int i11 = rect.bottom;
        int i12 = i11 + ((int) ((rect2.bottom - i11) * f5));
        Rect rect3 = this.f5026a;
        if (rect3 == null) {
            return new Rect(i6, i8, i10, i12);
        }
        rect3.set(i6, i8, i10, i12);
        return this.f5026a;
    }
}
