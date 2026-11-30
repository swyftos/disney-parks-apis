package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class e extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f f1337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1338b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f1340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayoutInflater f1341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f1342f;

    public e(f fVar, LayoutInflater layoutInflater, boolean z6, int i6) {
        this.f1340d = z6;
        this.f1341e = layoutInflater;
        this.f1337a = fVar;
        this.f1342f = i6;
        a();
    }

    void a() {
        h hVarV = this.f1337a.v();
        if (hVarV != null) {
            ArrayList<h> arrayListZ = this.f1337a.z();
            int size = arrayListZ.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (arrayListZ.get(i6) == hVarV) {
                    this.f1338b = i6;
                    return;
                }
            }
        }
        this.f1338b = -1;
    }

    public f b() {
        return this.f1337a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public h getItem(int i6) {
        ArrayList<h> arrayListZ = this.f1340d ? this.f1337a.z() : this.f1337a.E();
        int i7 = this.f1338b;
        if (i7 >= 0 && i6 >= i7) {
            i6++;
        }
        return arrayListZ.get(i6);
    }

    public void d(boolean z6) {
        this.f1339c = z6;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<h> arrayListZ = this.f1340d ? this.f1337a.z() : this.f1337a.E();
        return this.f1338b < 0 ? arrayListZ.size() : arrayListZ.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f1341e.inflate(this.f1342f, viewGroup, false);
        }
        int groupId = getItem(i6).getGroupId();
        int i7 = i6 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f1337a.G() && groupId != (i7 >= 0 ? getItem(i7).getGroupId() : groupId));
        l.a aVar = (l.a) view;
        if (this.f1339c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i6), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
