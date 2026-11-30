package e80;

import android.view.View;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: classes26.dex */
public abstract class a implements b {
    private boolean pullToRefreshEnabled;

    public static boolean a(View view) {
        return view.canScrollVertically(-1);
    }

    public static boolean b(PtrBaseContainer ptrBaseContainer, View view, View view2) {
        return !a(view);
    }

    @Override // e80.b
    public boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
        return b(ptrBaseContainer, view, view2) && this.pullToRefreshEnabled;
    }
}
