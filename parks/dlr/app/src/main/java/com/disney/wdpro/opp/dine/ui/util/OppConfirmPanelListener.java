package com.disney.wdpro.opp.dine.ui.util;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/util/OppConfirmPanelListener;", "Lj70/b;", "<init>", "()V", OppStringUtils.EMPTY_STRING, "onPanelOpened", "onPanelClosed", "onYesCancel", "onNoReturn", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OppConfirmPanelListener implements j70.b {
    public static final int $stable = 0;

    public abstract void onNoReturn();

    public void onPanelClosed() {
    }

    public void onPanelOpened() {
    }

    public abstract void onYesCancel();
}
