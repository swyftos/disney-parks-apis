package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Constraints.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f17633a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public d getConstraintSet() {
        if (this.f17633a == null) {
            this.f17633a = new d();
        }
        this.f17633a.h(this);
        return this.f17633a;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    /* JADX INFO: compiled from: Constraints.java */
    public static class a extends ConstraintLayout.b {

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public float f17634A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        public float f17635B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        public float f17636C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        public float f17637D0;

        /* JADX INFO: renamed from: E0, reason: collision with root package name */
        public float f17638E0;

        /* JADX INFO: renamed from: F0, reason: collision with root package name */
        public float f17639F0;

        /* JADX INFO: renamed from: G0, reason: collision with root package name */
        public float f17640G0;

        /* JADX INFO: renamed from: H0, reason: collision with root package name */
        public float f17641H0;

        /* JADX INFO: renamed from: I0, reason: collision with root package name */
        public float f17642I0;

        /* JADX INFO: renamed from: J0, reason: collision with root package name */
        public float f17643J0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public float f17644x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public boolean f17645y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public float f17646z0;

        public a(int i10, int i11) {
            super(i10, i11);
            this.f17644x0 = 1.0f;
            this.f17645y0 = false;
            this.f17646z0 = 0.0f;
            this.f17634A0 = 0.0f;
            this.f17635B0 = 0.0f;
            this.f17636C0 = 0.0f;
            this.f17637D0 = 1.0f;
            this.f17638E0 = 1.0f;
            this.f17639F0 = 0.0f;
            this.f17640G0 = 0.0f;
            this.f17641H0 = 0.0f;
            this.f17642I0 = 0.0f;
            this.f17643J0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17644x0 = 1.0f;
            this.f17645y0 = false;
            this.f17646z0 = 0.0f;
            this.f17634A0 = 0.0f;
            this.f17635B0 = 0.0f;
            this.f17636C0 = 0.0f;
            this.f17637D0 = 1.0f;
            this.f17638E0 = 1.0f;
            this.f17639F0 = 0.0f;
            this.f17640G0 = 0.0f;
            this.f17641H0 = 0.0f;
            this.f17642I0 = 0.0f;
            this.f17643J0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintSet);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintSet_android_alpha) {
                    this.f17644x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17644x0);
                } else if (index == R$styleable.ConstraintSet_android_elevation) {
                    this.f17646z0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17646z0);
                    this.f17645y0 = true;
                } else if (index == R$styleable.ConstraintSet_android_rotationX) {
                    this.f17635B0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17635B0);
                } else if (index == R$styleable.ConstraintSet_android_rotationY) {
                    this.f17636C0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17636C0);
                } else if (index == R$styleable.ConstraintSet_android_rotation) {
                    this.f17634A0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17634A0);
                } else if (index == R$styleable.ConstraintSet_android_scaleX) {
                    this.f17637D0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17637D0);
                } else if (index == R$styleable.ConstraintSet_android_scaleY) {
                    this.f17638E0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17638E0);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotX) {
                    this.f17639F0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17639F0);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotY) {
                    this.f17640G0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17640G0);
                } else if (index == R$styleable.ConstraintSet_android_translationX) {
                    this.f17641H0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17641H0);
                } else if (index == R$styleable.ConstraintSet_android_translationY) {
                    this.f17642I0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17642I0);
                } else if (index == R$styleable.ConstraintSet_android_translationZ) {
                    this.f17643J0 = typedArrayObtainStyledAttributes.getFloat(index, this.f17643J0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
