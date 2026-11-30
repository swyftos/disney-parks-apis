package com.disney.wdpro.support.widget.pull_to_refresh.handler;

import android.view.View;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class PtrDefaultHandlerImpl implements PtrHandler {
    private boolean pullToRefreshEnabled = true;

    public static boolean canChildScrollUp(View view) {
        return view.canScrollVertically(-1);
    }

    public static boolean checkContentCanBePulledDown(PtrBaseContainer frame, View content, View header) {
        return !canChildScrollUp(content);
    }

    @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
    public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
        return checkContentCanBePulledDown(frame, content, header) && this.pullToRefreshEnabled;
    }

    public boolean isPullToRefreshEnabled() {
        return this.pullToRefreshEnabled;
    }

    public void setPullToRefreshEnabled(boolean pullToRefreshEnabled) {
        this.pullToRefreshEnabled = pullToRefreshEnabled;
    }
}
