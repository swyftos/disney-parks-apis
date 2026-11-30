package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import e4.j;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e4.a f6830l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void y(e4.e eVar, int i6, boolean z5) {
        this.f6829k = i6;
        if (z5) {
            int i7 = this.f6828j;
            if (i7 == 5) {
                this.f6829k = 1;
            } else if (i7 == 6) {
                this.f6829k = 0;
            }
        } else {
            int i8 = this.f6828j;
            if (i8 == 5) {
                this.f6829k = 0;
            } else if (i8 == 6) {
                this.f6829k = 1;
            }
        }
        if (eVar instanceof e4.a) {
            ((e4.a) eVar).E1(this.f6829k);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f6830l.y1();
    }

    public int getMargin() {
        return this.f6830l.A1();
    }

    public int getType() {
        return this.f6828j;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void p(AttributeSet attributeSet) {
        super.p(attributeSet);
        this.f6830l = new e4.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f6830l.D1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == f.ConstraintLayout_Layout_barrierMargin) {
                    this.f6830l.F1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f6834d = this.f6830l;
        x();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(c.a aVar, j jVar, ConstraintLayout.b bVar, SparseArray<e4.e> sparseArray) {
        super.q(aVar, jVar, bVar, sparseArray);
        if (jVar instanceof e4.a) {
            e4.a aVar2 = (e4.a) jVar;
            y(aVar2, aVar.f6948e.f6980h0, ((e4.f) jVar.M()).U1());
            aVar2.D1(aVar.f6948e.f6996p0);
            aVar2.F1(aVar.f6948e.f6982i0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void r(e4.e eVar, boolean z5) {
        y(eVar, this.f6828j, z5);
    }

    public void setAllowsGoneWidget(boolean z5) {
        this.f6830l.D1(z5);
    }

    public void setDpMargin(int i6) {
        this.f6830l.F1((int) ((i6 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i6) {
        this.f6830l.F1(i6);
    }

    public void setType(int i6) {
        this.f6828j = i6;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
