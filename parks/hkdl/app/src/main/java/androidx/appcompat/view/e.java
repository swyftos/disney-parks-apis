package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class e extends b implements androidx.appcompat.view.menu.f.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f1180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionBarContextView f1181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f1182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference<View> f1183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.f f1186i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z6) {
        this.f1180c = context;
        this.f1181d = actionBarContextView;
        this.f1182e = aVar;
        androidx.appcompat.view.menu.f fVarT = new androidx.appcompat.view.menu.f(actionBarContextView.getContext()).T(1);
        this.f1186i = fVarT;
        fVarT.S(this);
        this.f1185h = z6;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        return this.f1182e.b(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public void b(androidx.appcompat.view.menu.f fVar) {
        k();
        this.f1181d.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f1184g) {
            return;
        }
        this.f1184g = true;
        this.f1182e.d(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference<View> weakReference = this.f1183f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f1186i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f1181d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f1181d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f1181d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f1182e.c(this, this.f1186i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f1181d.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f1181d.setCustomView(view);
        this.f1183f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i6) {
        o(this.f1180c.getString(i6));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f1181d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i6) {
        r(this.f1180c.getString(i6));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f1181d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z6) {
        super.s(z6);
        this.f1181d.setTitleOptional(z6);
    }
}
