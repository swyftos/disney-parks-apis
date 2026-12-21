package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2324x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC2326z<?> f18971a;

    private C2324x(AbstractC2326z<?> abstractC2326z) {
        this.f18971a = abstractC2326z;
    }

    public static C2324x b(AbstractC2326z<?> abstractC2326z) {
        return new C2324x((AbstractC2326z) p146l0.h.h(abstractC2326z, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        FragmentManager fragmentManager = this.f18971a.getFragmentManager();
        AbstractC2326z<?> abstractC2326z = this.f18971a;
        fragmentManager.p(abstractC2326z, abstractC2326z, fragment);
    }

    public void c() {
        this.f18971a.getFragmentManager().C();
    }

    public boolean d(MenuItem menuItem) {
        return this.f18971a.getFragmentManager().F(menuItem);
    }

    public void e() {
        this.f18971a.getFragmentManager().G();
    }

    public void f() {
        this.f18971a.getFragmentManager().I();
    }

    public void g() {
        this.f18971a.getFragmentManager().R();
    }

    public void h() {
        this.f18971a.getFragmentManager().V();
    }

    public void i() {
        this.f18971a.getFragmentManager().W();
    }

    public void j() {
        this.f18971a.getFragmentManager().Y();
    }

    public boolean k() {
        return this.f18971a.getFragmentManager().f0(true);
    }

    public FragmentManager l() {
        return this.f18971a.getFragmentManager();
    }

    public void m() {
        this.f18971a.getFragmentManager().Z0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f18971a.getFragmentManager().D0().onCreateView(view, str, context, attributeSet);
    }
}
