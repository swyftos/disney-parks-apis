package p159m0;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: NestedScrollingParentHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f47672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f47673b;

    public F(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f47673b | this.f47672a;
    }

    public void b(View view, View view2, int i10) {
        c(view, view2, i10, 0);
    }

    public void c(View view, View view2, int i10, int i11) {
        if (i11 == 1) {
            this.f47673b = i10;
        } else {
            this.f47672a = i10;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i10) {
        if (i10 == 1) {
            this.f47673b = 0;
        } else {
            this.f47672a = 0;
        }
    }
}
