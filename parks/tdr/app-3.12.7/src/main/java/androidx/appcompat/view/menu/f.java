package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: MenuAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    g f15728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15729b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f15731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayoutInflater f15732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15733f;

    public f(g gVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f15731d = z10;
        this.f15732e = layoutInflater;
        this.f15728a = gVar;
        this.f15733f = i10;
        a();
    }

    void a() {
        i iVarV = this.f15728a.v();
        if (iVarV != null) {
            ArrayList<i> arrayListZ = this.f15728a.z();
            int size = arrayListZ.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayListZ.get(i10) == iVarV) {
                    this.f15729b = i10;
                    return;
                }
            }
        }
        this.f15729b = -1;
    }

    public g b() {
        return this.f15728a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public i getItem(int i10) {
        ArrayList<i> arrayListZ = this.f15731d ? this.f15728a.z() : this.f15728a.E();
        int i11 = this.f15729b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListZ.get(i10);
    }

    public void d(boolean z10) {
        this.f15730c = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> arrayListZ = this.f15731d ? this.f15728a.z() : this.f15728a.E();
        return this.f15729b < 0 ? arrayListZ.size() : arrayListZ.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f15732e.inflate(this.f15733f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f15728a.F() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.f15730c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
