package a90;

import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public interface c {
    void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, b90.a aVar);

    void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer);

    void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer);

    void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer);

    void onUIReset(PtrBaseContainer ptrBaseContainer);
}
