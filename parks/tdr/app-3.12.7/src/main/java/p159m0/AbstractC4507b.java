package p159m0;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: m0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActionProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC4507b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f47722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f47723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0447b f47724c;

    /* JADX INFO: renamed from: m0.b$a */
    /* JADX INFO: compiled from: ActionProvider.java */
    public interface a {
    }

    /* JADX INFO: renamed from: m0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionProvider.java */
    public interface InterfaceC0447b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public AbstractC4507b(Context context) {
        this.f47722a = context;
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
        this.f47724c = null;
        this.f47723b = null;
    }

    public void i(a aVar) {
        this.f47723b = aVar;
    }

    public void j(InterfaceC0447b interfaceC0447b) {
        if (this.f47724c != null && interfaceC0447b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f47724c = interfaceC0447b;
    }

    public void f(SubMenu subMenu) {
    }
}
