package com.google.android.material.appbar;

import android.view.View;
import p159m0.Q;

/* JADX INFO: compiled from: ViewOffsetHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f30517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f30522f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f30523g = true;

    public d(View view) {
        this.f30517a = view;
    }

    void a() {
        View view = this.f30517a;
        Q.V(view, this.f30520d - (view.getTop() - this.f30518b));
        View view2 = this.f30517a;
        Q.U(view2, this.f30521e - (view2.getLeft() - this.f30519c));
    }

    public int b() {
        return this.f30520d;
    }

    void c() {
        this.f30518b = this.f30517a.getTop();
        this.f30519c = this.f30517a.getLeft();
    }

    public boolean d(int i10) {
        if (!this.f30523g || this.f30521e == i10) {
            return false;
        }
        this.f30521e = i10;
        a();
        return true;
    }

    public boolean e(int i10) {
        if (!this.f30522f || this.f30520d == i10) {
            return false;
        }
        this.f30520d = i10;
        a();
        return true;
    }
}
