package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<?> f8330a;

    private u(w<?> wVar) {
        this.f8330a = wVar;
    }

    public static u b(w<?> wVar) {
        return new u((w) t4.j.k(wVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        FragmentManager fragmentManager = this.f8330a.getFragmentManager();
        w<?> wVar = this.f8330a;
        fragmentManager.p(wVar, wVar, fragment);
    }

    public void c() {
        this.f8330a.getFragmentManager().D();
    }

    public boolean d(MenuItem menuItem) {
        return this.f8330a.getFragmentManager().G(menuItem);
    }

    public void e() {
        this.f8330a.getFragmentManager().H();
    }

    public void f() {
        this.f8330a.getFragmentManager().J();
    }

    public void g() {
        this.f8330a.getFragmentManager().S();
    }

    public void h() {
        this.f8330a.getFragmentManager().W();
    }

    public void i() {
        this.f8330a.getFragmentManager().X();
    }

    public void j() {
        this.f8330a.getFragmentManager().Z();
    }

    public boolean k() {
        return this.f8330a.getFragmentManager().g0(true);
    }

    public FragmentManager l() {
        return this.f8330a.getFragmentManager();
    }

    public void m() {
        this.f8330a.getFragmentManager().e1();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f8330a.getFragmentManager().G0().onCreateView(view, str, context, attributeSet);
    }
}
