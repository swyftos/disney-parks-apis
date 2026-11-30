package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class b extends d {
    final SideSheetBehavior<? extends View> a;

    b(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.d
    int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.d
    float b(int i) {
        float fE = e();
        return (fE - i) / (fE - d());
    }

    @Override // com.google.android.material.sidesheet.d
    int c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.d
    int d() {
        return Math.max(0, (e() - this.a.s()) - this.a.x());
    }

    @Override // com.google.android.material.sidesheet.d
    int e() {
        return this.a.A();
    }

    @Override // com.google.android.material.sidesheet.d
    int f() {
        return this.a.A();
    }

    @Override // com.google.android.material.sidesheet.d
    int g() {
        return d();
    }

    @Override // com.google.android.material.sidesheet.d
    <V extends View> int h(V v) {
        return v.getLeft() - this.a.x();
    }

    @Override // com.google.android.material.sidesheet.d
    public int i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // com.google.android.material.sidesheet.d
    int j() {
        return 0;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean k(float f) {
        return f < BitmapDescriptorFactory.HUE_RED;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean l(View view) {
        return view.getLeft() > (e() + d()) / 2;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean m(float f, float f2) {
        return e.a(f, f2) && Math.abs(f) > ((float) this.a.getSignificantVelocityThreshold());
    }

    @Override // com.google.android.material.sidesheet.d
    boolean n(View view, float f) {
        return Math.abs(((float) view.getRight()) + (f * this.a.getHideFriction())) > this.a.w();
    }

    @Override // com.google.android.material.sidesheet.d
    void o(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.rightMargin = i;
    }

    @Override // com.google.android.material.sidesheet.d
    void p(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        int iA = this.a.A();
        if (i <= iA) {
            marginLayoutParams.rightMargin = iA - i;
        }
    }
}
