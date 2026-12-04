package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Barrier extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f7992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f7993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private X.a f7994l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void t(X.e eVar, int i5, boolean z4) {
        this.f7993k = i5;
        if (z4) {
            int i6 = this.f7992j;
            if (i6 == 5) {
                this.f7993k = 1;
            } else if (i6 == 6) {
                this.f7993k = 0;
            }
        } else {
            int i7 = this.f7992j;
            if (i7 == 5) {
                this.f7993k = 0;
            } else if (i7 == 6) {
                this.f7993k = 1;
            }
        }
        if (eVar instanceof X.a) {
            ((X.a) eVar).x1(this.f7993k);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f7994l.r1();
    }

    public int getMargin() {
        return this.f7994l.t1();
    }

    public int getType() {
        return this.f7992j;
    }

    @Override // androidx.constraintlayout.widget.b
    protected void m(AttributeSet attributeSet) {
        super.m(attributeSet);
        this.f7994l = new X.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == R$styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f7994l.w1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f7994l.y1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f8126d = this.f7994l;
        s();
    }

    @Override // androidx.constraintlayout.widget.b
    public void n(X.e eVar, boolean z4) {
        t(eVar, this.f7992j, z4);
    }

    public void setAllowsGoneWidget(boolean z4) {
        this.f7994l.w1(z4);
    }

    public void setDpMargin(int i5) {
        this.f7994l.y1((int) ((i5 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i5) {
        this.f7994l.y1(i5);
    }

    public void setType(int i5) {
        this.f7992j = i5;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
