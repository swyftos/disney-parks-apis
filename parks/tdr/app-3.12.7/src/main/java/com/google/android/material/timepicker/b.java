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
import p159m0.Q;
import p189o5.g;
import p189o5.i;

/* JADX INFO: compiled from: RadialViewGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class b extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private g f31680A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Runnable f31681y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f31682z;

    /* JADX INFO: compiled from: RadialViewGroup.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.L();
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Drawable H() {
        g gVar = new g();
        this.f31680A = gVar;
        gVar.X(new i(0.5f));
        this.f31680A.Z(ColorStateList.valueOf(-1));
        return this.f31680A;
    }

    private static boolean K(View view) {
        return "skip".equals(view.getTag());
    }

    private void M() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f31681y);
            handler.post(this.f31681y);
        }
    }

    public int I() {
        return this.f31682z;
    }

    public void J(int i10) {
        this.f31682z = i10;
        L();
    }

    protected void L() {
        int childCount = getChildCount();
        int i10 = 1;
        for (int i11 = 0; i11 < childCount; i11++) {
            if (K(getChildAt(i11))) {
                i10++;
            }
        }
        d dVar = new d();
        dVar.g(this);
        float f10 = 0.0f;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getId() != R$id.circle_center && !K(childAt)) {
                dVar.k(childAt.getId(), R$id.circle_center, this.f31682z, f10);
                f10 += 360.0f / (childCount - i10);
            }
        }
        dVar.c(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(Q.j());
        }
        M();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        L();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        M();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f31680A.Z(ColorStateList.valueOf(i10));
    }

    public b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R$layout.material_radial_view_group, this);
        Q.o0(this, H());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RadialViewGroup, i10, 0);
        this.f31682z = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RadialViewGroup_materialCircleRadius, 0);
        this.f31681y = new a();
        typedArrayObtainStyledAttributes.recycle();
    }
}
