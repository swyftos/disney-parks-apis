package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.m;
import androidx.collection.l1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f1104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f1105b;

    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f1106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f1107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<f> f1108c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final l1<Menu, Menu> f1109d = new l1<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f1107b = context;
            this.f1106a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f1109d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            m mVar = new m(this.f1107b, (p4.a) menu);
            this.f1109d.put(menu, mVar);
            return mVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(b bVar, Menu menu) {
            return this.f1106a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, MenuItem menuItem) {
            return this.f1106a.onActionItemClicked(e(bVar), new MenuItemWrapperICS(this.f1107b, (p4.b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f1106a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public void d(b bVar) {
            this.f1106a.onDestroyActionMode(e(bVar));
        }

        public ActionMode e(b bVar) {
            int size = this.f1108c.size();
            for (int i6 = 0; i6 < size; i6++) {
                f fVar = this.f1108c.get(i6);
                if (fVar != null && fVar.f1105b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f1107b, bVar);
            this.f1108c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f1104a = context;
        this.f1105b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f1105b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f1105b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new m(this.f1104a, (p4.a) this.f1105b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f1105b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f1105b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f1105b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f1105b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f1105b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f1105b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f1105b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f1105b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f1105b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f1105b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f1105b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z5) {
        this.f1105b.s(z5);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i6) {
        this.f1105b.n(i6);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i6) {
        this.f1105b.q(i6);
    }
}
