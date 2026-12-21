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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f15717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LayoutInflater f15718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    g f15719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ExpandedMenuView f15720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f15721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f15722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f15723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private m.a f15724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f15725i;

    /* JADX INFO: compiled from: ListMenuPresenter.java */
    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f15726a = -1;

        public a() {
            a();
        }

        void a() {
            i iVarV = e.this.f15719c.v();
            if (iVarV != null) {
                ArrayList<i> arrayListZ = e.this.f15719c.z();
                int size = arrayListZ.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayListZ.get(i10) == iVarV) {
                        this.f15726a = i10;
                        return;
                    }
                }
            }
            this.f15726a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i getItem(int i10) {
            ArrayList<i> arrayListZ = e.this.f15719c.z();
            int i11 = i10 + e.this.f15721e;
            int i12 = this.f15726a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return arrayListZ.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = e.this.f15719c.z().size() - e.this.f15721e;
            return this.f15726a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f15718b.inflate(eVar.f15723g, viewGroup, false);
            }
            ((n.a) view).c(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i10) {
        this(i10, 0);
        this.f15717a = context;
        this.f15718b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f15725i == null) {
            this.f15725i = new a();
        }
        return this.f15725i;
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z10) {
        m.a aVar = this.f15724h;
        if (aVar != null) {
            aVar.b(gVar, z10);
        }
    }

    public n c(ViewGroup viewGroup) {
        if (this.f15720d == null) {
            this.f15720d = (ExpandedMenuView) this.f15718b.inflate(R$layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f15725i == null) {
                this.f15725i = new a();
            }
            this.f15720d.setAdapter((ListAdapter) this.f15725i);
            this.f15720d.setOnItemClickListener(this);
        }
        return this.f15720d;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f15724h = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new h(rVar).d(null);
        m.a aVar = this.f15724h;
        if (aVar == null) {
            return true;
        }
        aVar.c(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void g(boolean z10) {
        a aVar = this.f15725i;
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
        if (this.f15722f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f15722f);
            this.f15717a = contextThemeWrapper;
            this.f15718b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f15717a != null) {
            this.f15717a = context;
            if (this.f15718b == null) {
                this.f15718b = LayoutInflater.from(context);
            }
        }
        this.f15719c = gVar;
        a aVar = this.f15725i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f15719c.M(this.f15725i.getItem(i10), this, 0);
    }

    public e(int i10, int i11) {
        this.f15723g = i10;
        this.f15722f = i11;
    }
}
