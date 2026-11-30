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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f1107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f1108b;

    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f1109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f1110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<f> f1111c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final l1<Menu, Menu> f1112d = new l1<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f1110b = context;
            this.f1109a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f1112d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            m mVar = new m(this.f1110b, (p4.a) menu);
            this.f1112d.put(menu, mVar);
            return mVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(b bVar, Menu menu) {
            return this.f1109a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, MenuItem menuItem) {
            return this.f1109a.onActionItemClicked(e(bVar), new MenuItemWrapperICS(this.f1110b, (p4.b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f1109a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public void d(b bVar) {
            this.f1109a.onDestroyActionMode(e(bVar));
        }

        public ActionMode e(b bVar) {
            int size = this.f1111c.size();
            for (int i6 = 0; i6 < size; i6++) {
                f fVar = this.f1111c.get(i6);
                if (fVar != null && fVar.f1108b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f1110b, bVar);
            this.f1111c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f1107a = context;
        this.f1108b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f1108b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f1108b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new m(this.f1107a, (p4.a) this.f1108b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f1108b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f1108b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f1108b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f1108b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f1108b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f1108b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f1108b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f1108b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f1108b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f1108b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f1108b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z5) {
        this.f1108b.s(z5);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i6) {
        this.f1108b.n(i6);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i6) {
        this.f1108b.q(i6);
    }
}
