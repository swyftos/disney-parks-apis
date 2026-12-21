package p159m0;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2338k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: m0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MenuHostHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C4528x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f47775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<InterfaceC4530z> f47776b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<InterfaceC4530z, a> f47777c = new HashMap();

    /* JADX INFO: renamed from: m0.x$a */
    /* JADX INFO: compiled from: MenuHostHelper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractC2335h f47778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC2338k f47779b;

        void a() {
            this.f47778a.c(this.f47779b);
            this.f47779b = null;
        }
    }

    public C4528x(Runnable runnable) {
        this.f47775a = runnable;
    }

    public void a(InterfaceC4530z interfaceC4530z) {
        this.f47776b.add(interfaceC4530z);
        this.f47775a.run();
    }

    public void b(Menu menu, MenuInflater menuInflater) {
        Iterator<InterfaceC4530z> it = this.f47776b.iterator();
        while (it.hasNext()) {
            it.next().d(menu, menuInflater);
        }
    }

    public void c(Menu menu) {
        Iterator<InterfaceC4530z> it = this.f47776b.iterator();
        while (it.hasNext()) {
            it.next().a(menu);
        }
    }

    public boolean d(MenuItem menuItem) {
        Iterator<InterfaceC4530z> it = this.f47776b.iterator();
        while (it.hasNext()) {
            if (it.next().c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void e(Menu menu) {
        Iterator<InterfaceC4530z> it = this.f47776b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public void f(InterfaceC4530z interfaceC4530z) {
        this.f47776b.remove(interfaceC4530z);
        a aVarRemove = this.f47777c.remove(interfaceC4530z);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f47775a.run();
    }
}
