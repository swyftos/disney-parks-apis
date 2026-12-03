package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Constraints.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f8281a;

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
        if (this.f8281a == null) {
            this.f8281a = new d();
        }
        this.f8281a.h(this);
        return this.f8281a;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    /* JADX INFO: compiled from: Constraints.java */
    public static class a extends ConstraintLayout.b {

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public float f8282A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        public float f8283B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        public float f8284C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        public float f8285D0;

        /* JADX INFO: renamed from: E0, reason: collision with root package name */
        public float f8286E0;

        /* JADX INFO: renamed from: F0, reason: collision with root package name */
        public float f8287F0;

        /* JADX INFO: renamed from: G0, reason: collision with root package name */
        public float f8288G0;

        /* JADX INFO: renamed from: H0, reason: collision with root package name */
        public float f8289H0;

        /* JADX INFO: renamed from: I0, reason: collision with root package name */
        public float f8290I0;

        /* JADX INFO: renamed from: J0, reason: collision with root package name */
        public float f8291J0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public float f8292x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public boolean f8293y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public float f8294z0;

        public a(int i5, int i6) {
            super(i5, i6);
            this.f8292x0 = 1.0f;
            this.f8293y0 = false;
            this.f8294z0 = 0.0f;
            this.f8282A0 = 0.0f;
            this.f8283B0 = 0.0f;
            this.f8284C0 = 0.0f;
            this.f8285D0 = 1.0f;
            this.f8286E0 = 1.0f;
            this.f8287F0 = 0.0f;
            this.f8288G0 = 0.0f;
            this.f8289H0 = 0.0f;
            this.f8290I0 = 0.0f;
            this.f8291J0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8292x0 = 1.0f;
            this.f8293y0 = false;
            this.f8294z0 = 0.0f;
            this.f8282A0 = 0.0f;
            this.f8283B0 = 0.0f;
            this.f8284C0 = 0.0f;
            this.f8285D0 = 1.0f;
            this.f8286E0 = 1.0f;
            this.f8287F0 = 0.0f;
            this.f8288G0 = 0.0f;
            this.f8289H0 = 0.0f;
            this.f8290I0 = 0.0f;
            this.f8291J0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintSet);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == R$styleable.ConstraintSet_android_alpha) {
                    this.f8292x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8292x0);
                } else if (index == R$styleable.ConstraintSet_android_elevation) {
                    this.f8294z0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8294z0);
                    this.f8293y0 = true;
                } else if (index == R$styleable.ConstraintSet_android_rotationX) {
                    this.f8283B0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8283B0);
                } else if (index == R$styleable.ConstraintSet_android_rotationY) {
                    this.f8284C0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8284C0);
                } else if (index == R$styleable.ConstraintSet_android_rotation) {
                    this.f8282A0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8282A0);
                } else if (index == R$styleable.ConstraintSet_android_scaleX) {
                    this.f8285D0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8285D0);
                } else if (index == R$styleable.ConstraintSet_android_scaleY) {
                    this.f8286E0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8286E0);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotX) {
                    this.f8287F0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8287F0);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotY) {
                    this.f8288G0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8288G0);
                } else if (index == R$styleable.ConstraintSet_android_translationX) {
                    this.f8289H0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8289H0);
                } else if (index == R$styleable.ConstraintSet_android_translationY) {
                    this.f8290I0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8290I0);
                } else if (index == R$styleable.ConstraintSet_android_translationZ) {
                    this.f8291J0 = typedArrayObtainStyledAttributes.getFloat(index, this.f8291J0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
    }
}
