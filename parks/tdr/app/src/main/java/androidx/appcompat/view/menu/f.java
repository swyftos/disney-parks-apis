package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: MenuAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    g f6376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6377b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f6379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayoutInflater f6380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6381f;

    public f(g gVar, LayoutInflater layoutInflater, boolean z4, int i5) {
        this.f6379d = z4;
        this.f6380e = layoutInflater;
        this.f6376a = gVar;
        this.f6381f = i5;
        a();
    }

    void a() {
        i iVarV = this.f6376a.v();
        if (iVarV != null) {
            ArrayList<i> arrayListZ = this.f6376a.z();
            int size = arrayListZ.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (arrayListZ.get(i5) == iVarV) {
                    this.f6377b = i5;
                    return;
                }
            }
        }
        this.f6377b = -1;
    }

    public g b() {
        return this.f6376a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public i getItem(int i5) {
        ArrayList<i> arrayListZ = this.f6379d ? this.f6376a.z() : this.f6376a.E();
        int i6 = this.f6377b;
        if (i6 >= 0 && i5 >= i6) {
            i5++;
        }
        return arrayListZ.get(i5);
    }

    public void d(boolean z4) {
        this.f6378c = z4;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> arrayListZ = this.f6379d ? this.f6376a.z() : this.f6376a.E();
        return this.f6377b < 0 ? arrayListZ.size() : arrayListZ.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return i5;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f6380e.inflate(this.f6381f, viewGroup, false);
        }
        int groupId = getItem(i5).getGroupId();
        int i6 = i5 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f6376a.F() && groupId != (i6 >= 0 ? getItem(i6).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.f6378c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i5), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
