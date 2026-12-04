package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: ActionMode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f6191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6192b;

    /* JADX INFO: compiled from: ActionMode.java */
    public interface a {
        void a(b bVar);

        boolean b(b bVar, Menu menu);

        boolean c(b bVar, MenuItem menuItem);

        boolean d(b bVar, Menu menu);
    }

    public abstract void c();

    public abstract View d();

    public abstract Menu e();

    public abstract MenuInflater f();

    public abstract CharSequence g();

    public Object h() {
        return this.f6191a;
    }

    public abstract CharSequence i();

    public boolean j() {
        return this.f6192b;
    }

    public abstract void k();

    public abstract boolean l();

    public abstract void m(View view);

    public abstract void n(int i5);

    public abstract void o(CharSequence charSequence);

    public void p(Object obj) {
        this.f6191a = obj;
    }

    public abstract void q(int i5);

    public abstract void r(CharSequence charSequence);

    public void s(boolean z4) {
        this.f6192b = z4;
    }
}
