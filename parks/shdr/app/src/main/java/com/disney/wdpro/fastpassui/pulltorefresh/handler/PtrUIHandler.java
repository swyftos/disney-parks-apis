package com.disney.wdpro.fastpassui.pulltorefresh.handler;

import com.disney.wdpro.fastpassui.pulltorefresh.indicator.PtrIndicator;
import com.disney.wdpro.fastpassui.pulltorefresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface PtrUIHandler {
    void onUIPositionChange(PtrBaseContainer ptrBaseContainer, boolean z, byte b, PtrIndicator ptrIndicator);

    void onUIRefreshBegin(PtrBaseContainer ptrBaseContainer);

    void onUIRefreshComplete(PtrBaseContainer ptrBaseContainer);

    void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer);

    void onUIReset(PtrBaseContainer ptrBaseContainer);
}
