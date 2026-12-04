package Ta;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: n0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActionProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC1293b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f18977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f18978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0195b f18979c;

    /* JADX INFO: renamed from: n0.b$a */
    /* JADX INFO: compiled from: ActionProvider.java */
    public interface a {
    }

    /* JADX INFO: renamed from: n0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionProvider.java */
    public interface InterfaceC0195b {
        void onActionProviderVisibilityChanged(boolean z4);
    }

    public AbstractC1293b(Context context) {
        this.f18977a = context;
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

    public boolean g() {
        return false;
    }

    public void h() {
        this.f18979c = null;
        this.f18978b = null;
    }

    public void i(a aVar) {
        this.f18978b = aVar;
    }

    public void j(InterfaceC0195b interfaceC0195b) {
        if (this.f18979c != null && interfaceC0195b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f18979c = interfaceC0195b;
    }

    public void f(SubMenu subMenu) {
    }
}
