package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.R$layout;
import java.util.ArrayList;

/* JADX INFO: compiled from: ListMenuPresenter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f6365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LayoutInflater f6366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    g f6367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ExpandedMenuView f6368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f6369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f6370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f6371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private m.a f6372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f6373i;

    /* JADX INFO: compiled from: ListMenuPresenter.java */
    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6374a = -1;

        public a() {
            a();
        }

        void a() {
            i iVarV = e.this.f6367c.v();
            if (iVarV != null) {
                ArrayList<i> arrayListZ = e.this.f6367c.z();
                int size = arrayListZ.size();
                for (int i5 = 0; i5 < size; i5++) {
                    if (arrayListZ.get(i5) == iVarV) {
                        this.f6374a = i5;
                        return;
                    }
                }
            }
            this.f6374a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i getItem(int i5) {
            ArrayList<i> arrayListZ = e.this.f6367c.z();
            int i6 = i5 + e.this.f6369e;
            int i7 = this.f6374a;
            if (i7 >= 0 && i6 >= i7) {
                i6++;
            }
            return arrayListZ.get(i6);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = e.this.f6367c.z().size() - e.this.f6369e;
            return this.f6374a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i5) {
            return i5;
        }

        @Override // android.widget.Adapter
        public View getView(int i5, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f6366b.inflate(eVar.f6371g, viewGroup, false);
            }
            ((n.a) view).c(getItem(i5), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i5) {
        this(i5, 0);
        this.f6365a = context;
        this.f6366b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f6373i == null) {
            this.f6373i = new a();
        }
        return this.f6373i;
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z4) {
        m.a aVar = this.f6372h;
        if (aVar != null) {
            aVar.b(gVar, z4);
        }
    }

    public n c(ViewGroup viewGroup) {
        if (this.f6368d == null) {
            this.f6368d = (ExpandedMenuView) this.f6366b.inflate(R$layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f6373i == null) {
                this.f6373i = new a();
            }
            this.f6368d.setAdapter((ListAdapter) this.f6373i);
            this.f6368d.setOnItemClickListener(this);
        }
        return this.f6368d;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f6372h = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new h(rVar).d(null);
        m.a aVar = this.f6372h;
        if (aVar == null) {
            return true;
        }
        aVar.c(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void g(boolean z4) {
        a aVar = this.f6373i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean i(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void j(Context context, g gVar) {
        if (this.f6370f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f6370f);
            this.f6365a = contextThemeWrapper;
            this.f6366b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f6365a != null) {
            this.f6365a = context;
            if (this.f6366b == null) {
                this.f6366b = LayoutInflater.from(context);
            }
        }
        this.f6367c = gVar;
        a aVar = this.f6373i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
        this.f6367c.M(this.f6373i.getItem(i5), this, 0);
    }

    public e(int i5, int i6) {
        this.f6371g = i5;
        this.f6370f = i6;
    }
}
