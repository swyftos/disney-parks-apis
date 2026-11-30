package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7116b;

    public c0(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f7116b | this.f7115a;
    }

    public void b(View view, View view2, int i6) {
        c(view, view2, i6, 0);
    }

    public void c(View view, View view2, int i6, int i7) {
        if (i7 == 1) {
            this.f7116b = i6;
        } else {
            this.f7115a = i6;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i6) {
        if (i6 == 1) {
            this.f7116b = 0;
        } else {
            this.f7115a = 0;
        }
    }
}
