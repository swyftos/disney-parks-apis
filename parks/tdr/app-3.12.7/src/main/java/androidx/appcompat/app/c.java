package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.e0;
import androidx.fragment.app.ActivityC2321u;
import androidx.p013lifecycle.C2327P;
import androidx.p013lifecycle.View;
import androidx.view.C2240H;

/* JADX INFO: compiled from: AppCompatActivity.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c extends ActivityC2321u implements d, androidx.core.app.v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f15340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources f15341b;

    /* JADX INFO: compiled from: AppCompatActivity.java */
    class a implements androidx.savedstate.a.c {
        a() {
        }

        @Override // androidx.savedstate.a.c
        public Bundle a() {
            Bundle bundle = new Bundle();
            c.this.e1().A(bundle);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: AppCompatActivity.java */
    class b implements p014b.b {
        b() {
        }

        @Override // p014b.b
        public void a(Context context) {
            f fVarE1 = c.this.e1();
            fVarE1.s();
            fVarE1.w(c.this.getSavedStateRegistry().b("androidx:appcompat"));
        }
    }

    public c() {
        g1();
    }

    private void g1() {
        getSavedStateRegistry().h("androidx:appcompat", new a());
        addOnContextAvailableListener(new b());
    }

    private void h1() {
        View.a(getWindow().getDecorView(), this);
        C2327P.a(getWindow().getDecorView(), this);
        R1.d.a(getWindow().getDecorView(), this);
        C2240H.a(getWindow().getDecorView(), this);
    }

    private boolean o1(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void addContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        h1();
        e1().e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(e1().g(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        androidx.appcompat.app.a aVarF1 = f1();
        if (getWindow().hasFeature(0)) {
            if (aVarF1 == null || !aVarF1.g()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.e, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        androidx.appcompat.app.a aVarF1 = f1();
        if (keyCode == 82 && aVarF1 != null && aVarF1.p(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public f e1() {
        if (this.f15340a == null) {
            this.f15340a = f.h(this, this);
        }
        return this.f15340a;
    }

    public androidx.appcompat.app.a f1() {
        return e1().r();
    }

    @Override // android.app.Activity
    public <T extends android.view.View> T findViewById(int i10) {
        return (T) e1().j(i10);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return e1().p();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f15341b == null && e0.c()) {
            this.f15341b = new e0(this, super.getResources());
        }
        Resources resources = this.f15341b;
        return resources == null ? super.getResources() : resources;
    }

    public void i1(androidx.core.app.v vVar) {
        vVar.g(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        e1().t();
    }

    public boolean n1() {
        Intent intentZ = z();
        if (intentZ == null) {
            return false;
        }
        if (!r1(intentZ)) {
            q1(intentZ);
            return true;
        }
        androidx.core.app.v vVarI = androidx.core.app.v.i(this);
        i1(vVarI);
        l1(vVarI);
        vVarI.n();
        try {
            androidx.core.app.a.k(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        e1().v(configuration);
        if (this.f15341b != null) {
            this.f15341b.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        m1();
    }

    @Override // androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        e1().x();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (o1(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        androidx.appcompat.app.a aVarF1 = f1();
        if (menuItem.getItemId() != 16908332 || aVarF1 == null || (aVarF1.j() & 4) == 0) {
            return false;
        }
        return n1();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        e1().y(bundle);
    }

    @Override // androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        e1().z();
    }

    @Override // androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        e1().B();
    }

    @Override // androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        e1().C();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        e1().M(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        androidx.appcompat.app.a aVarF1 = f1();
        if (getWindow().hasFeature(0)) {
            if (aVarF1 == null || !aVarF1.q()) {
                super.openOptionsMenu();
            }
        }
    }

    public void p1(Toolbar toolbar) {
        e1().K(toolbar);
    }

    public void q1(Intent intent) {
        androidx.core.app.g.e(this, intent);
    }

    public boolean r1(Intent intent) {
        return androidx.core.app.g.f(this, intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(int i10) {
        h1();
        e1().G(i10);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        e1().L(i10);
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b y0(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // androidx.core.app.v.a
    public Intent z() {
        return androidx.core.app.g.a(this);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(android.view.View view) {
        h1();
        e1().H(view);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        h1();
        e1().I(view, layoutParams);
    }

    @Deprecated
    public void m1() {
    }

    protected void j1(p106i0.h hVar) {
    }

    protected void k1(int i10) {
    }

    public void l1(androidx.core.app.v vVar) {
    }

    @Override // androidx.appcompat.app.d
    public void m0(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public void p0(androidx.appcompat.view.b bVar) {
    }
}
