package androidx.constraintlayout.helper.widget;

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
import e4.e;
import e4.g;
import e4.j;
import e4.m;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private g f6409l;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i6, int i7) {
        y(this.f6409l, i6, i7);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void p(AttributeSet attributeSet) {
        super.p(attributeSet);
        this.f6409l = new g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.ConstraintLayout_Layout_android_orientation) {
                    this.f6409l.H2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.ConstraintLayout_Layout_android_padding) {
                    this.f6409l.M1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.ConstraintLayout_Layout_android_paddingStart) {
                    this.f6409l.R1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f6409l.O1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f6409l.P1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.ConstraintLayout_Layout_android_paddingTop) {
                    this.f6409l.S1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.ConstraintLayout_Layout_android_paddingRight) {
                    this.f6409l.Q1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f6409l.N1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f6409l.M2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f6409l.B2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f6409l.L2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f6409l.v2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f6409l.D2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f6409l.x2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f6409l.F2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f6409l.z2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f6409l.u2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f6409l.C2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f6409l.w2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f6409l.E2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f6409l.J2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == f.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f6409l.y2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == f.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f6409l.I2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == f.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f6409l.A2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f6409l.K2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == f.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f6409l.G2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f6834d = this.f6409l;
        x();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void q(c.a aVar, j jVar, ConstraintLayout.b bVar, SparseArray<e> sparseArray) {
        super.q(aVar, jVar, bVar, sparseArray);
        if (jVar instanceof g) {
            g gVar = (g) jVar;
            int i6 = bVar.Z;
            if (i6 != -1) {
                gVar.H2(i6);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void r(e eVar, boolean z5) {
        this.f6409l.x1(z5);
    }

    public void setFirstHorizontalBias(float f6) {
        this.f6409l.u2(f6);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i6) {
        this.f6409l.v2(i6);
        requestLayout();
    }

    public void setFirstVerticalBias(float f6) {
        this.f6409l.w2(f6);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i6) {
        this.f6409l.x2(i6);
        requestLayout();
    }

    public void setHorizontalAlign(int i6) {
        this.f6409l.y2(i6);
        requestLayout();
    }

    public void setHorizontalBias(float f6) {
        this.f6409l.z2(f6);
        requestLayout();
    }

    public void setHorizontalGap(int i6) {
        this.f6409l.A2(i6);
        requestLayout();
    }

    public void setHorizontalStyle(int i6) {
        this.f6409l.B2(i6);
        requestLayout();
    }

    public void setLastHorizontalBias(float f6) {
        this.f6409l.C2(f6);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i6) {
        this.f6409l.D2(i6);
        requestLayout();
    }

    public void setLastVerticalBias(float f6) {
        this.f6409l.E2(f6);
        requestLayout();
    }

    public void setLastVerticalStyle(int i6) {
        this.f6409l.F2(i6);
        requestLayout();
    }

    public void setMaxElementsWrap(int i6) {
        this.f6409l.G2(i6);
        requestLayout();
    }

    public void setOrientation(int i6) {
        this.f6409l.H2(i6);
        requestLayout();
    }

    public void setPadding(int i6) {
        this.f6409l.M1(i6);
        requestLayout();
    }

    public void setPaddingBottom(int i6) {
        this.f6409l.N1(i6);
        requestLayout();
    }

    public void setPaddingLeft(int i6) {
        this.f6409l.P1(i6);
        requestLayout();
    }

    public void setPaddingRight(int i6) {
        this.f6409l.Q1(i6);
        requestLayout();
    }

    public void setPaddingTop(int i6) {
        this.f6409l.S1(i6);
        requestLayout();
    }

    public void setVerticalAlign(int i6) {
        this.f6409l.I2(i6);
        requestLayout();
    }

    public void setVerticalBias(float f6) {
        this.f6409l.J2(f6);
        requestLayout();
    }

    public void setVerticalGap(int i6) {
        this.f6409l.K2(i6);
        requestLayout();
    }

    public void setVerticalStyle(int i6) {
        this.f6409l.L2(i6);
        requestLayout();
    }

    public void setWrapMode(int i6) {
        this.f6409l.M2(i6);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void y(m mVar, int i6, int i7) {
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
