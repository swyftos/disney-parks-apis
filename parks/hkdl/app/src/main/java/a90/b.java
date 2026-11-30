package a90;

import android.view.View;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public interface b {
    default boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
        return a.b(ptrBaseContainer, view, view2);
    }

    void onRefreshBegin(PtrBaseContainer ptrBaseContainer);

    default void onRefreshFinish() {
    }
}
