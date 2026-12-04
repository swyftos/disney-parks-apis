package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import n0.Q;
import p043p5.g;
import p043p5.i;

/* JADX INFO: compiled from: RadialViewGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class b extends ConstraintLayout {
    private g A;
    private final Runnable y;
    private int z;

    /* JADX INFO: compiled from: RadialViewGroup.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.K();
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Drawable G() {
        g gVar = new g();
        this.A = gVar;
        gVar.X(new i(0.5f));
        this.A.Z(ColorStateList.valueOf(-1));
        return this.A;
    }

    private static boolean J(View view) {
        return "skip".equals(view.getTag());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.y);
            handler.post(this.y);
        }
    }

    public int H() {
        return this.z;
    }

    public void I(int i) {
        this.z = i;
        K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void K() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (J(getChildAt(i2))) {
                i++;
            }
        }
        d dVar = new d();
        dVar.g(this);
        float f = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() != R$id.circle_center && !J(childAt)) {
                dVar.k(childAt.getId(), R$id.circle_center, this.z, f);
                f += 360.0f / (childCount - i);
            }
        }
        dVar.c(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super/*android.view.ViewGroup*/.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(Q.j());
        }
        L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onFinishInflate() {
        super/*android.view.View*/.onFinishInflate();
        K();
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        L();
    }

    public void setBackgroundColor(int i) {
        this.A.Z(ColorStateList.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R$layout.material_radial_view_group, (ViewGroup) this);
        Q.o0(this, G());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RadialViewGroup, i, 0);
        this.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RadialViewGroup_materialCircleRadius, 0);
        this.y = new a();
        typedArrayObtainStyledAttributes.recycle();
    }
}
