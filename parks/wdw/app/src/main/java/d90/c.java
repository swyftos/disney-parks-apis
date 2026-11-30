package d90;

import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: classes12.dex */
public interface c {
    void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, com.disney.wdpro.support.widget.pull_to_refresh.indicator.a aVar);

    void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer);

    void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer);

    void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer);

    void onUIReset(PtrBaseContainer ptrBaseContainer);
}
