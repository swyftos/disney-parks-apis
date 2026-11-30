package androidx.core.view;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f7408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0096b f7409c;

    public interface a {
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0096b {
        void onActionProviderVisibilityChanged(boolean z6);
    }

    public b(Context context) {
        this.f7407a = context;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    public abstract View c();

    public View d(MenuItem menuItem) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public void f(SubMenu subMenu) {
    }

    public boolean g() {
        return false;
    }

    public void h() {
        this.f7409c = null;
        this.f7408b = null;
    }

    public void i(a aVar) {
        this.f7408b = aVar;
    }

    public void j(InterfaceC0096b interfaceC0096b) {
        this.f7409c = interfaceC0096b;
    }
}
