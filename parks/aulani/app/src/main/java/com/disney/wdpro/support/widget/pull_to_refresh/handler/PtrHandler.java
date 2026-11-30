package com.disney.wdpro.support.widget.pull_to_refresh.handler;

import android.view.View;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface PtrHandler {
    void onRefreshBegin(final PtrBaseContainer frame);

    default void onRefreshFinish() {
    }

    default boolean checkCanDoRefresh(final PtrBaseContainer frame, final View content, final View header) {
        return PtrDefaultHandlerImpl.checkContentCanBePulledDown(frame, content, header);
    }
}
