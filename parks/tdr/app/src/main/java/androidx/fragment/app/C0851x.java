package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0851x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0853z<?> f9619a;

    private C0851x(AbstractC0853z<?> abstractC0853z) {
        this.f9619a = abstractC0853z;
    }

    public static C0851x b(AbstractC0853z<?> abstractC0853z) {
        return new C0851x((AbstractC0853z) p062m0.h.h(abstractC0853z, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        FragmentManager fragmentManager = this.f9619a.getFragmentManager();
        AbstractC0853z<?> abstractC0853z = this.f9619a;
        fragmentManager.p(abstractC0853z, abstractC0853z, fragment);
    }

    public void c() {
        this.f9619a.getFragmentManager().C();
    }

    public boolean d(MenuItem menuItem) {
        return this.f9619a.getFragmentManager().F(menuItem);
    }

    public void e() {
        this.f9619a.getFragmentManager().G();
    }

    public void f() {
        this.f9619a.getFragmentManager().I();
    }

    public void g() {
        this.f9619a.getFragmentManager().R();
    }

    public void h() {
        this.f9619a.getFragmentManager().V();
    }

    public void i() {
        this.f9619a.getFragmentManager().W();
    }

    public void j() {
        this.f9619a.getFragmentManager().Y();
    }

    public boolean k() {
        return this.f9619a.getFragmentManager().f0(true);
    }

    public FragmentManager l() {
        return this.f9619a.getFragmentManager();
    }

    public void m() {
        this.f9619a.getFragmentManager().Z0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f9619a.getFragmentManager().D0().onCreateView(view, str, context, attributeSet);
    }
}
