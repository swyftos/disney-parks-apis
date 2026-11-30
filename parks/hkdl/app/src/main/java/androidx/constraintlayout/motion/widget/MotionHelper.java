package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6338k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6339l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected View[] f6340m;

    public void A(MotionLayout motionLayout) {
    }

    public void B(Canvas canvas) {
    }

    public void C(Canvas canvas) {
    }

    public void D(MotionLayout motionLayout, HashMap<View, m> map) {
    }

    public void E(View view, float f6) {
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
    public void d(MotionLayout motionLayout, int i6, boolean z6, float f6) {
    }

    public float getProgress() {
        return this.f6339l;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.f.F8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == androidx.constraintlayout.widget.f.H8) {
                    this.f6337j = typedArrayObtainStyledAttributes.getBoolean(index, this.f6337j);
                } else if (index == androidx.constraintlayout.widget.f.G8) {
                    this.f6338k = typedArrayObtainStyledAttributes.getBoolean(index, this.f6338k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f6) {
        this.f6339l = f6;
        int i6 = 0;
        if (this.f6733b > 0) {
            this.f6340m = n((ConstraintLayout) getParent());
            while (i6 < this.f6733b) {
                E(this.f6340m[i6], f6);
                i6++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i6 < childCount) {
            View childAt = viewGroup.getChildAt(i6);
            if (!(childAt instanceof MotionHelper)) {
                E(childAt, f6);
            }
            i6++;
        }
    }

    public boolean x() {
        return false;
    }

    public boolean y() {
        return this.f6338k;
    }

    public boolean z() {
        return this.f6337j;
    }
}
