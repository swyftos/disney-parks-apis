package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7299b;

    public c0(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f7299b | this.f7298a;
    }

    public void b(View view, View view2, int i6) {
        c(view, view2, i6, 0);
    }

    public void c(View view, View view2, int i6, int i7) {
        if (i7 == 1) {
            this.f7299b = i6;
        } else {
            this.f7298a = i6;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i6) {
        if (i6 == 1) {
            this.f7299b = 0;
        } else {
            this.f7298a = 0;
        }
    }
}
