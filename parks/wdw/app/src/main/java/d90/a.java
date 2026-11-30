package d90;

import android.view.View;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: classes12.dex */
public abstract class a implements b {
    private boolean pullToRefreshEnabled;

    public static boolean a(View view) {
        return view.canScrollVertically(-1);
    }

    public static boolean b(PtrBaseContainer ptrBaseContainer, View view, View view2) {
        return !a(view);
    }

    @Override // d90.b
    public boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
        return b(ptrBaseContainer, view, view2) && this.pullToRefreshEnabled;
    }
}
