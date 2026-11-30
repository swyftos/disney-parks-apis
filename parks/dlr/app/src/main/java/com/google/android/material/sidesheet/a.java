package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class a extends d {
    final SideSheetBehavior<? extends View> a;

    a(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.d
    int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.d
    float b(int i) {
        float fE = e();
        return (i - fE) / (d() - fE);
    }

    @Override // com.google.android.material.sidesheet.d
    int c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.d
    int d() {
        return Math.max(0, this.a.z() + this.a.x());
    }

    @Override // com.google.android.material.sidesheet.d
    int e() {
        return (-this.a.s()) - this.a.x();
    }

    @Override // com.google.android.material.sidesheet.d
    int f() {
        return this.a.x();
    }

    @Override // com.google.android.material.sidesheet.d
    int g() {
        return -this.a.s();
    }

    @Override // com.google.android.material.sidesheet.d
    <V extends View> int h(V v) {
        return v.getRight() + this.a.x();
    }

    @Override // com.google.android.material.sidesheet.d
    public int i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.google.android.material.sidesheet.d
    int j() {
        return 1;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean k(float f) {
        return f > BitmapDescriptorFactory.HUE_RED;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean l(View view) {
        return view.getRight() < (d() - e()) / 2;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean m(float f, float f2) {
        return e.a(f, f2) && Math.abs(f) > ((float) this.a.getSignificantVelocityThreshold());
    }

    @Override // com.google.android.material.sidesheet.d
    boolean n(View view, float f) {
        return Math.abs(((float) view.getLeft()) + (f * this.a.getHideFriction())) > this.a.w();
    }

    @Override // com.google.android.material.sidesheet.d
    void o(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.leftMargin = i;
    }

    @Override // com.google.android.material.sidesheet.d
    void p(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        if (i <= this.a.A()) {
            marginLayoutParams.leftMargin = i2;
        }
    }
}
