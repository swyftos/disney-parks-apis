package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class Barrier extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f17345k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private X.a f17346l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void t(X.e eVar, int i10, boolean z10) {
        this.f17345k = i10;
        if (z10) {
            int i11 = this.f17344j;
            if (i11 == 5) {
                this.f17345k = 1;
            } else if (i11 == 6) {
                this.f17345k = 0;
            }
        } else {
            int i12 = this.f17344j;
            if (i12 == 5) {
                this.f17345k = 0;
            } else if (i12 == 6) {
                this.f17345k = 1;
            }
        }
        if (eVar instanceof X.a) {
            ((X.a) eVar).x1(this.f17345k);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f17346l.r1();
    }

    public int getMargin() {
        return this.f17346l.t1();
    }

    public int getType() {
        return this.f17344j;
    }

    @Override // androidx.constraintlayout.widget.b
    protected void m(AttributeSet attributeSet) {
        super.m(attributeSet);
        this.f17346l = new X.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f17346l.w1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f17346l.y1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f17478d = this.f17346l;
        s();
    }

    @Override // androidx.constraintlayout.widget.b
    public void n(X.e eVar, boolean z10) {
        t(eVar, this.f17344j, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f17346l.w1(z10);
    }

    public void setDpMargin(int i10) {
        this.f17346l.y1((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f17346l.y1(i10);
    }

    public void setType(int i10) {
        this.f17344j = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
