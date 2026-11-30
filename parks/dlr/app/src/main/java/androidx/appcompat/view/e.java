package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class e extends b implements androidx.appcompat.view.menu.f.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f1100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionBarContextView f1101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f1102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference<View> f1103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.f f1106i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z5) {
        this.f1100c = context;
        this.f1101d = actionBarContextView;
        this.f1102e = aVar;
        androidx.appcompat.view.menu.f fVarT = new androidx.appcompat.view.menu.f(actionBarContextView.getContext()).T(1);
        this.f1106i = fVarT;
        fVarT.S(this);
        this.f1105h = z5;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        return this.f1102e.b(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public void b(androidx.appcompat.view.menu.f fVar) {
        k();
        this.f1101d.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f1104g) {
            return;
        }
        this.f1104g = true;
        this.f1102e.d(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference<View> weakReference = this.f1103f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f1106i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f1101d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f1101d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f1101d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f1102e.c(this, this.f1106i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f1101d.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f1101d.setCustomView(view);
        this.f1103f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i6) {
        o(this.f1100c.getString(i6));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f1101d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i6) {
        r(this.f1100c.getString(i6));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f1101d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z5) {
        super.s(z5);
        this.f1101d.setTitleOptional(z5);
    }
}
