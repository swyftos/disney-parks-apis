package androidx.constraintlayout.helper.widget;

import a4.e;
import a4.g;
import a4.j;
import a4.m;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.f;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private g f6336l;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        this.f6336l = new g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.f7044n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.f7051o1) {
                    this.f6336l.H2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.f7058p1) {
                    this.f6336l.M1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.f7128z1) {
                    this.f6336l.R1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.A1) {
                    this.f6336l.O1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.f7065q1) {
                    this.f6336l.P1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.f7072r1) {
                    this.f6336l.S1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.f7079s1) {
                    this.f6336l.Q1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.f7086t1) {
                    this.f6336l.N1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.Z1) {
                    this.f6336l.M2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.P1) {
                    this.f6336l.B2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.Y1) {
                    this.f6336l.L2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.J1) {
                    this.f6336l.v2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.R1) {
                    this.f6336l.D2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.L1) {
                    this.f6336l.x2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.T1) {
                    this.f6336l.F2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.N1) {
                    this.f6336l.z2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.I1) {
                    this.f6336l.u2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.Q1) {
                    this.f6336l.C2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.K1) {
                    this.f6336l.w2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.S1) {
                    this.f6336l.E2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.W1) {
                    this.f6336l.J2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.M1) {
                    this.f6336l.y2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == f.V1) {
                    this.f6336l.I2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == f.O1) {
                    this.f6336l.A2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.X1) {
                    this.f6336l.K2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.U1) {
                    this.f6336l.G2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f6735d = this.f6336l;
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i6, int i7) {
        x(this.f6336l, i6, i7);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void p(c.a aVar, j jVar, ConstraintLayout.b bVar, SparseArray<e> sparseArray) {
        super.p(aVar, jVar, bVar, sparseArray);
        if (jVar instanceof g) {
            g gVar = (g) jVar;
            int i6 = bVar.Z;
            if (i6 != -1) {
                gVar.H2(i6);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(e eVar, boolean z6) {
        this.f6336l.x1(z6);
    }

    public void setFirstHorizontalBias(float f6) {
        this.f6336l.u2(f6);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i6) {
        this.f6336l.v2(i6);
        requestLayout();
    }

    public void setFirstVerticalBias(float f6) {
        this.f6336l.w2(f6);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i6) {
        this.f6336l.x2(i6);
        requestLayout();
    }

    public void setHorizontalAlign(int i6) {
        this.f6336l.y2(i6);
        requestLayout();
    }

    public void setHorizontalBias(float f6) {
        this.f6336l.z2(f6);
        requestLayout();
    }

    public void setHorizontalGap(int i6) {
        this.f6336l.A2(i6);
        requestLayout();
    }

    public void setHorizontalStyle(int i6) {
        this.f6336l.B2(i6);
        requestLayout();
    }

    public void setLastHorizontalBias(float f6) {
        this.f6336l.C2(f6);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i6) {
        this.f6336l.D2(i6);
        requestLayout();
    }

    public void setLastVerticalBias(float f6) {
        this.f6336l.E2(f6);
        requestLayout();
    }

    public void setLastVerticalStyle(int i6) {
        this.f6336l.F2(i6);
        requestLayout();
    }

    public void setMaxElementsWrap(int i6) {
        this.f6336l.G2(i6);
        requestLayout();
    }

    public void setOrientation(int i6) {
        this.f6336l.H2(i6);
        requestLayout();
    }

    public void setPadding(int i6) {
        this.f6336l.M1(i6);
        requestLayout();
    }

    public void setPaddingBottom(int i6) {
        this.f6336l.N1(i6);
        requestLayout();
    }

    public void setPaddingLeft(int i6) {
        this.f6336l.P1(i6);
        requestLayout();
    }

    public void setPaddingRight(int i6) {
        this.f6336l.Q1(i6);
        requestLayout();
    }

    public void setPaddingTop(int i6) {
        this.f6336l.S1(i6);
        requestLayout();
    }

    public void setVerticalAlign(int i6) {
        this.f6336l.I2(i6);
        requestLayout();
    }

    public void setVerticalBias(float f6) {
        this.f6336l.J2(f6);
        requestLayout();
    }

    public void setVerticalGap(int i6) {
        this.f6336l.K2(i6);
        requestLayout();
    }

    public void setVerticalStyle(int i6) {
        this.f6336l.L2(i6);
        requestLayout();
    }

    public void setWrapMode(int i6) {
        this.f6336l.M2(i6);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void x(m mVar, int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            mVar.G1(mode, size, mode2, size2);
            setMeasuredDimension(mVar.B1(), mVar.A1());
        }
    }
}
