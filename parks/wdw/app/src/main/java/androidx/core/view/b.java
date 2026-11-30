package androidx.core.view;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f7109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0090b f7110c;

    public interface a {
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0090b {
        void onActionProviderVisibilityChanged(boolean z5);
    }

    public b(Context context) {
        this.f7108a = context;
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
        this.f7110c = null;
        this.f7109b = null;
    }

    public void i(a aVar) {
        this.f7109b = aVar;
    }

    public void j(InterfaceC0090b interfaceC0090b) {
        this.f7110c = interfaceC0090b;
    }
}
