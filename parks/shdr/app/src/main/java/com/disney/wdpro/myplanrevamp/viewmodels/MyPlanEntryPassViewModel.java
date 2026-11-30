package com.disney.wdpro.myplanrevamp.viewmodels;

import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0011H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanEntryPassViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "bus", "Lcom/squareup/otto/StickyEventBus;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;Lcom/squareup/otto/StickyEventBus;)V", "_ticketList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanTicketListResponse;", "ticketList", "Landroidx/lifecycle/LiveData;", "getTicketList", "()Landroidx/lifecycle/LiveData;", "getPlanTicketList", "", "planId", "", "planDate", "onMyPlanTicketListEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanTicketListEvent;", "onCleared", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanEntryPassViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _ticketList;
    private final StickyEventBus bus;
    private final MyPlanViewAssemble myPlanViewAssemble;

    @Inject
    public MyPlanEntryPassViewModel(MyPlanViewAssemble myPlanViewAssemble, StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.myPlanViewAssemble = myPlanViewAssemble;
        this.bus = bus;
        this._ticketList = new MutableLiveData();
        bus.register(this);
    }

    public final void getPlanTicketList(String planId, String planDate) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        this.myPlanViewAssemble.getPlanTicketList(planId, planDate);
    }

    public final LiveData getTicketList() {
        return this._ticketList;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        try {
            this.bus.unregister(this);
        } catch (IllegalArgumentException e) {
            ExceptionHandler.illegalArgument(e).handleException();
        }
    }

    @Subscribe
    public final void onMyPlanTicketListEvent(MyPlanViewAssemble.MyPlanTicketListEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._ticketList.setValue(event.getPayload());
        } else {
            this._ticketList.setValue(null);
        }
    }
}
