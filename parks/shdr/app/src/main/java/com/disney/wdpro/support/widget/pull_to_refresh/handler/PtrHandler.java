package com.disney.wdpro.support.widget.pull_to_refresh.handler;

import android.view.View;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface PtrHandler {
    boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2);

    void onRefreshBegin(PtrBaseContainer ptrBaseContainer);
}
