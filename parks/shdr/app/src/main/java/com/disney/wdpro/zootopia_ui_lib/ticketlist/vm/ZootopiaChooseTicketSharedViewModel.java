package com.disney.wdpro.zootopia_ui_lib.ticketlist.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/vm/ZootopiaChooseTicketSharedViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_bindTicketComplete", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "", "_bindTicket", "_navigateToHomePage", "getBindTicketLiveData", "Landroidx/lifecycle/LiveData;", "getBindTicketCompleteLiveData", "getNavigateToHomePageLiveData", "onLinkTicketComplete", "navigateToHomePage", "linkTicket", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaChooseTicketSharedViewModel extends ViewModel {
    private final SingleLiveEvent<Unit> _bindTicketComplete = new SingleLiveEvent<>();
    private final SingleLiveEvent<Unit> _bindTicket = new SingleLiveEvent<>();
    private final SingleLiveEvent<Unit> _navigateToHomePage = new SingleLiveEvent<>();

    @Inject
    public ZootopiaChooseTicketSharedViewModel() {
    }

    public final LiveData getBindTicketCompleteLiveData() {
        return this._bindTicketComplete;
    }

    public final LiveData getBindTicketLiveData() {
        return this._bindTicket;
    }

    public final LiveData getNavigateToHomePageLiveData() {
        return this._navigateToHomePage;
    }

    public final void linkTicket() {
        this._bindTicket.setValue(Unit.INSTANCE);
    }

    public final void navigateToHomePage() {
        this._navigateToHomePage.setValue(Unit.INSTANCE);
    }

    public final void onLinkTicketComplete() {
        this._bindTicketComplete.setValue(Unit.INSTANCE);
    }
}
