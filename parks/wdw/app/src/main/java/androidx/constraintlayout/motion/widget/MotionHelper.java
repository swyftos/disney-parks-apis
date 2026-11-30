package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected View[] f6413m;

    public boolean A() {
        return this.f6410j;
    }

    public void B(MotionLayout motionLayout) {
    }

    public void C(Canvas canvas) {
    }

    public void D(Canvas canvas) {
    }

    public void E(MotionLayout motionLayout, HashMap<View, m> map) {
    }

    public void F(View view, float f6) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.k
    public void a(MotionLayout motionLayout, int i6, int i7, float f6) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.k
    public void b(MotionLayout motionLayout, int i6) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.k
    public void c(MotionLayout motionLayout, int i6, int i7) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.k
    public void d(MotionLayout motionLayout, int i6, boolean z5, float f6) {
    }

    public float getProgress() {
        return this.f6412l;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void p(AttributeSet attributeSet) {
        super.p(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.MotionHelper);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == androidx.constraintlayout.widget.f.MotionHelper_onShow) {
                    this.f6410j = typedArrayObtainStyledAttributes.getBoolean(index, this.f6410j);
                } else if (index == androidx.constraintlayout.widget.f.MotionHelper_onHide) {
                    this.f6411k = typedArrayObtainStyledAttributes.getBoolean(index, this.f6411k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f6) {
        this.f6412l = f6;
        int i6 = 0;
        if (this.f6832b > 0) {
            this.f6413m = o((ConstraintLayout) getParent());
            while (i6 < this.f6832b) {
                F(this.f6413m[i6], f6);
                i6++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i6 < childCount) {
            View childAt = viewGroup.getChildAt(i6);
            if (!(childAt instanceof MotionHelper)) {
                F(childAt, f6);
            }
            i6++;
        }
    }

    public boolean y() {
        return false;
    }

    public boolean z() {
        return this.f6411k;
    }
}
