package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: compiled from: MotionHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h extends androidx.constraintlayout.widget.b implements j.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f7907j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f7908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f7909l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected View[] f7910m;

    public float getProgress() {
        return this.f7909l;
    }

    @Override // androidx.constraintlayout.widget.b
    protected void m(AttributeSet attributeSet) {
        super.m(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionHelper);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == R$styleable.MotionHelper_onShow) {
                    this.f7907j = typedArrayObtainStyledAttributes.getBoolean(index, this.f7907j);
                } else if (index == R$styleable.MotionHelper_onHide) {
                    this.f7908k = typedArrayObtainStyledAttributes.getBoolean(index, this.f7908k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f5) {
        this.f7909l = f5;
        int i5 = 0;
        if (this.f8124b > 0) {
            this.f7910m = l((ConstraintLayout) getParent());
            while (i5 < this.f8124b) {
                x(this.f7910m[i5], f5);
                i5++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i5 < childCount) {
            View childAt = viewGroup.getChildAt(i5);
            if (!(childAt instanceof h)) {
                x(childAt, f5);
            }
            i5++;
        }
    }

    public boolean t() {
        return false;
    }

    public boolean u() {
        return this.f7908k;
    }

    public boolean v() {
        return this.f7907j;
    }

    public void w(Canvas canvas) {
    }

    @Override // androidx.constraintlayout.motion.widget.j.d
    public void b(j jVar, int i5) {
    }

    public void x(View view, float f5) {
    }

    @Override // androidx.constraintlayout.motion.widget.j.d
    public void c(j jVar, int i5, int i6) {
    }

    @Override // androidx.constraintlayout.motion.widget.j.d
    public void a(j jVar, int i5, int i6, float f5) {
    }
}
