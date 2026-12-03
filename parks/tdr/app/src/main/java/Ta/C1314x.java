package Ta;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0865k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: n0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MenuHostHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1314x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f19030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<InterfaceC1316z> f19031b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<InterfaceC1316z, a> f19032c = new HashMap();

    /* JADX INFO: renamed from: n0.x$a */
    /* JADX INFO: compiled from: MenuHostHelper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractC0862h f19033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC0865k f19034b;

        void a() {
            this.f19033a.c(this.f19034b);
            this.f19034b = null;
        }
    }

    public C1314x(Runnable runnable) {
        this.f19030a = runnable;
    }

    public void a(InterfaceC1316z interfaceC1316z) {
        this.f19031b.add(interfaceC1316z);
        this.f19030a.run();
    }

    public void b(Menu menu, MenuInflater menuInflater) {
        Iterator<InterfaceC1316z> it = this.f19031b.iterator();
        while (it.hasNext()) {
            it.next().d(menu, menuInflater);
        }
    }

    public void c(Menu menu) {
        Iterator<InterfaceC1316z> it = this.f19031b.iterator();
        while (it.hasNext()) {
            it.next().a(menu);
        }
    }

    public boolean d(MenuItem menuItem) {
        Iterator<InterfaceC1316z> it = this.f19031b.iterator();
        while (it.hasNext()) {
            if (it.next().c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void e(Menu menu) {
        Iterator<InterfaceC1316z> it = this.f19031b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public void f(InterfaceC1316z interfaceC1316z) {
        this.f19031b.remove(interfaceC1316z);
        a aVarRemove = this.f19032c.remove(interfaceC1316z);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f19030a.run();
    }
}
