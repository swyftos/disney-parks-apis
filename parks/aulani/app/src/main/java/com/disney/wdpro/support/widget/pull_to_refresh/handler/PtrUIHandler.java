package com.disney.wdpro.support.widget.pull_to_refresh.handler;

import com.disney.wdpro.support.widget.pull_to_refresh.indicator.PtrIndicator;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface PtrUIHandler {
    void onUIPositionChange(PtrBaseContainer frame, boolean isUnderTouch, byte status, PtrIndicator ptrIndicator);

    void onUIRefreshBegin(PtrBaseContainer frame);

    void onUIRefreshComplete(PtrBaseContainer frame);

    void onUIRefreshPrepare(PtrBaseContainer frame);

    void onUIReset(PtrBaseContainer frame);
}
