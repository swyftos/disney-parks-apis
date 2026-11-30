package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d implements k, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f1326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LayoutInflater f1327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    f f1328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ExpandedMenuView f1329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f1330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k.a f1333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f1334i;

    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1335a = -1;

        public a() {
            a();
        }

        void a() {
            h hVarV = d.this.f1328c.v();
            if (hVarV != null) {
                ArrayList<h> arrayListZ = d.this.f1328c.z();
                int size = arrayListZ.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (arrayListZ.get(i6) == hVarV) {
                        this.f1335a = i6;
                        return;
                    }
                }
            }
            this.f1335a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h getItem(int i6) {
            ArrayList<h> arrayListZ = d.this.f1328c.z();
            int i7 = i6 + d.this.f1330e;
            int i8 = this.f1335a;
            if (i8 >= 0 && i7 >= i8) {
                i7++;
            }
            return arrayListZ.get(i7);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = d.this.f1328c.z().size() - d.this.f1330e;
            return this.f1335a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            if (view == null) {
                d dVar = d.this;
                view = dVar.f1327b.inflate(dVar.f1332g, viewGroup, false);
            }
            ((l.a) view).d(getItem(i6), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public d(Context context, int i6) {
        this(i6, 0);
        this.f1326a = context;
        this.f1327b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f1334i == null) {
            this.f1334i = new a();
        }
        return this.f1334i;
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(f fVar, boolean z6) {
        k.a aVar = this.f1333h;
        if (aVar != null) {
            aVar.b(fVar, z6);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean c(f fVar, h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void d(boolean z6) {
        a aVar = this.f1334i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean f(f fVar, h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void g(Context context, f fVar) {
        if (this.f1331f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f1331f);
            this.f1326a = contextThemeWrapper;
            this.f1327b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f1326a != null) {
            this.f1326a = context;
            if (this.f1327b == null) {
                this.f1327b = LayoutInflater.from(context);
            }
        }
        this.f1328c = fVar;
        a aVar = this.f1334i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void h(k.a aVar) {
        this.f1333h = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean i(o oVar) {
        if (!oVar.hasVisibleItems()) {
            return false;
        }
        new g(oVar).d(null);
        k.a aVar = this.f1333h;
        if (aVar == null) {
            return true;
        }
        aVar.c(oVar);
        return true;
    }

    public l j(ViewGroup viewGroup) {
        if (this.f1329d == null) {
            this.f1329d = (ExpandedMenuView) this.f1327b.inflate(i.g.f16866g, viewGroup, false);
            if (this.f1334i == null) {
                this.f1334i = new a();
            }
            this.f1329d.setAdapter((ListAdapter) this.f1334i);
            this.f1329d.setOnItemClickListener(this);
        }
        return this.f1329d;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
        this.f1328c.N(this.f1334i.getItem(i6), this, 0);
    }

    public d(int i6, int i7) {
        this.f1332g = i6;
        this.f1331f = i7;
    }
}
