package androidx.constraintlayout.widget;

import a4.j;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a4.a f6731l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void x(a4.e eVar, int i6, boolean z6) {
        this.f6730k = i6;
        if (z6) {
            int i7 = this.f6729j;
            if (i7 == 5) {
                this.f6730k = 1;
            } else if (i7 == 6) {
                this.f6730k = 0;
            }
        } else {
            int i8 = this.f6729j;
            if (i8 == 5) {
                this.f6730k = 0;
            } else if (i8 == 6) {
                this.f6730k = 1;
            }
        }
        if (eVar instanceof a4.a) {
            ((a4.a) eVar).E1(this.f6730k);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f6731l.y1();
    }

    public int getMargin() {
        return this.f6731l.A1();
    }

    public int getType() {
        return this.f6729j;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        this.f6731l = new a4.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.f7044n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.D1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.C1) {
                    this.f6731l.D1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == f.E1) {
                    this.f6731l.F1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f6735d = this.f6731l;
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void p(c.a aVar, j jVar, ConstraintLayout.b bVar, SparseArray<a4.e> sparseArray) {
        super.p(aVar, jVar, bVar, sparseArray);
        if (jVar instanceof a4.a) {
            a4.a aVar2 = (a4.a) jVar;
            x(aVar2, aVar.f6849e.f6881h0, ((a4.f) jVar.M()).U1());
            aVar2.D1(aVar.f6849e.f6897p0);
            aVar2.F1(aVar.f6849e.f6883i0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(a4.e eVar, boolean z6) {
        x(eVar, this.f6729j, z6);
    }

    public void setAllowsGoneWidget(boolean z6) {
        this.f6731l.D1(z6);
    }

    public void setDpMargin(int i6) {
        this.f6731l.F1((int) ((i6 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i6) {
        this.f6731l.F1(i6);
    }

    public void setType(int i6) {
        this.f6729j = i6;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
