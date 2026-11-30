package androidx.viewpager2.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements ViewPager2.k {
    private final List<ViewPager2.k> a = new ArrayList();

    public void a(ViewPager2.k kVar) {
        this.a.add(kVar);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.k
    public void transformPage(View view, float f) {
        Iterator<ViewPager2.k> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().transformPage(view, f);
        }
    }
}
