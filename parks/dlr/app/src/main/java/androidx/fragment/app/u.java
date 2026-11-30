package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class u {
    private final w<?> a;

    private u(w<?> wVar) {
        this.a = wVar;
    }

    public static u b(w<?> wVar) {
        return new u((w) x4.j.k(wVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        FragmentManager fragmentManager = this.a.getFragmentManager();
        w<?> wVar = this.a;
        fragmentManager.p(wVar, wVar, fragment);
    }

    public void c() {
        this.a.getFragmentManager().C();
    }

    public boolean d(MenuItem menuItem) {
        return this.a.getFragmentManager().F(menuItem);
    }

    public void e() {
        this.a.getFragmentManager().G();
    }

    public void f() {
        this.a.getFragmentManager().I();
    }

    public void g() {
        this.a.getFragmentManager().R();
    }

    public void h() {
        this.a.getFragmentManager().V();
    }

    public void i() {
        this.a.getFragmentManager().W();
    }

    public void j() {
        this.a.getFragmentManager().Y();
    }

    public boolean k() {
        return this.a.getFragmentManager().f0(true);
    }

    public FragmentManager l() {
        return this.a.getFragmentManager();
    }

    public void m() {
        this.a.getFragmentManager().e1();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.a.getFragmentManager().G0().onCreateView(view, str, context, attributeSet);
    }
}
