package androidx.core.widget;

import android.widget.ListView;

/* JADX INFO: compiled from: ListViewAutoScrollHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f extends a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ListView f8624s;

    public f(ListView listView) {
        super(listView);
        this.f8624s = listView;
    }

    @Override // androidx.core.widget.a
    public boolean a(int i5) {
        return false;
    }

    @Override // androidx.core.widget.a
    public boolean b(int i5) {
        ListView listView = this.f8624s;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i6 = firstVisiblePosition + childCount;
        if (i5 > 0) {
            if (i6 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i5 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.a
    public void j(int i5, int i6) {
        this.f8624s.scrollListBy(i6);
    }
}
