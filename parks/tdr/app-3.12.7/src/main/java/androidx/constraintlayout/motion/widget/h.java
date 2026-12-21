package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: compiled from: MotionHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h extends androidx.constraintlayout.widget.b implements j.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f17259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f17260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f17261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected View[] f17262m;

    public float getProgress() {
        return this.f17261l;
    }

    @Override // androidx.constraintlayout.widget.b
    protected void m(AttributeSet attributeSet) {
        super.m(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionHelper);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.MotionHelper_onShow) {
                    this.f17259j = typedArrayObtainStyledAttributes.getBoolean(index, this.f17259j);
                } else if (index == R$styleable.MotionHelper_onHide) {
                    this.f17260k = typedArrayObtainStyledAttributes.getBoolean(index, this.f17260k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f10) {
        this.f17261l = f10;
        int i10 = 0;
        if (this.f17476b > 0) {
            this.f17262m = l((ConstraintLayout) getParent());
            while (i10 < this.f17476b) {
                x(this.f17262m[i10], f10);
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            View childAt = viewGroup.getChildAt(i10);
            if (!(childAt instanceof h)) {
                x(childAt, f10);
            }
            i10++;
        }
    }

    public boolean t() {
        return false;
    }

    public boolean u() {
        return this.f17260k;
    }

    public boolean v() {
        return this.f17259j;
    }

    public void w(Canvas canvas) {
    }

    @Override // androidx.constraintlayout.motion.widget.j.d
    public void b(j jVar, int i10) {
    }

    public void x(View view, float f10) {
    }

    @Override // androidx.constraintlayout.motion.widget.j.d
    public void c(j jVar, int i10, int i11) {
    }

    @Override // androidx.constraintlayout.motion.widget.j.d
    public void a(j jVar, int i10, int i11, float f10) {
    }
}
