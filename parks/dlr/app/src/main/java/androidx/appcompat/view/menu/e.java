package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class e extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f f1257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1258b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f1260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayoutInflater f1261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1262f;

    public e(f fVar, LayoutInflater layoutInflater, boolean z5, int i6) {
        this.f1260d = z5;
        this.f1261e = layoutInflater;
        this.f1257a = fVar;
        this.f1262f = i6;
        a();
    }

    void a() {
        h hVarV = this.f1257a.v();
        if (hVarV != null) {
            ArrayList<h> arrayListZ = this.f1257a.z();
            int size = arrayListZ.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (arrayListZ.get(i6) == hVarV) {
                    this.f1258b = i6;
                    return;
                }
            }
        }
        this.f1258b = -1;
    }

    public f b() {
        return this.f1257a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public h getItem(int i6) {
        ArrayList<h> arrayListZ = this.f1260d ? this.f1257a.z() : this.f1257a.E();
        int i7 = this.f1258b;
        if (i7 >= 0 && i6 >= i7) {
            i6++;
        }
        return arrayListZ.get(i6);
    }

    public void d(boolean z5) {
        this.f1259c = z5;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<h> arrayListZ = this.f1260d ? this.f1257a.z() : this.f1257a.E();
        return this.f1258b < 0 ? arrayListZ.size() : arrayListZ.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f1261e.inflate(this.f1262f, viewGroup, false);
        }
        int groupId = getItem(i6).getGroupId();
        int i7 = i6 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f1257a.G() && groupId != (i7 >= 0 ? getItem(i7).getGroupId() : groupId));
        l.a aVar = (l.a) view;
        if (this.f1259c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.e(getItem(i6), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
