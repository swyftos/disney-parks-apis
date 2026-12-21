package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.F;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.c0;
import java.util.ArrayList;
import p159m0.Q;

/* JADX INFO: compiled from: ToolbarActionBar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class w extends androidx.appcompat.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final F f15477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Window.Callback f15478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g.f f15479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f15480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f15481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f15483g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f15484h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Toolbar.h f15485i;

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w.this.z();
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return w.this.f15478b.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class c implements androidx.appcompat.view.menu.m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15488a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (this.f15488a) {
                return;
            }
            this.f15488a = true;
            w.this.f15477a.q();
            w.this.f15478b.onPanelClosed(108, gVar);
            this.f15488a = false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            w.this.f15478b.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class d implements androidx.appcompat.view.menu.g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (w.this.f15477a.e()) {
                w.this.f15478b.onPanelClosed(108, gVar);
            } else if (w.this.f15478b.onPreparePanel(0, null, gVar)) {
                w.this.f15478b.onMenuOpened(108, gVar);
            }
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private class e implements g.f {
        e() {
        }

        @Override // androidx.appcompat.app.g.f
        public boolean a(int i10) {
            if (i10 != 0) {
                return false;
            }
            w wVar = w.this;
            if (wVar.f15480d) {
                return false;
            }
            wVar.f15477a.f();
            w.this.f15480d = true;
            return false;
        }

        @Override // androidx.appcompat.app.g.f
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(w.this.f15477a.getContext());
            }
            return null;
        }
    }

    w(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f15485i = bVar;
        p146l0.h.g(toolbar);
        c0 c0Var = new c0(toolbar, false);
        this.f15477a = c0Var;
        this.f15478b = (Window.Callback) p146l0.h.g(callback);
        c0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        c0Var.setWindowTitle(charSequence);
        this.f15479c = new e();
    }

    private Menu y() {
        if (!this.f15481e) {
            this.f15477a.t(new c(), new d());
            this.f15481e = true;
        }
        return this.f15477a.j();
    }

    public void A(int i10, int i11) {
        this.f15477a.i((i10 & i11) | ((~i11) & this.f15477a.v()));
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        return this.f15477a.b();
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        if (!this.f15477a.h()) {
            return false;
        }
        this.f15477a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z10) {
        if (z10 == this.f15482f) {
            return;
        }
        this.f15482f = z10;
        int size = this.f15483g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f15483g.get(i10).a(z10);
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f15477a.v();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        return this.f15477a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public boolean l() {
        this.f15477a.m().removeCallbacks(this.f15484h);
        Q.c0(this.f15477a.m(), this.f15484h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    @Override // androidx.appcompat.app.a
    void n() {
        this.f15477a.m().removeCallbacks(this.f15484h);
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i10, KeyEvent keyEvent) {
        Menu menuY = y();
        if (menuY == null) {
            return false;
        }
        menuY.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuY.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean q() {
        return this.f15477a.c();
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z10) {
        A(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z10) {
        A(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void v(CharSequence charSequence) {
        this.f15477a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f15477a.setWindowTitle(charSequence);
    }

    void z() {
        Menu menuY = y();
        androidx.appcompat.view.menu.g gVar = menuY instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menuY : null;
        if (gVar != null) {
            gVar.d0();
        }
        try {
            menuY.clear();
            if (!this.f15478b.onCreatePanelMenu(0, menuY) || !this.f15478b.onPreparePanel(0, null, menuY)) {
                menuY.clear();
            }
        } finally {
            if (gVar != null) {
                gVar.c0();
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z10) {
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z10) {
    }
}
