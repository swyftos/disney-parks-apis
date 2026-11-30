package com.disney.wdpro.myplanrevamp.viewmodels;

import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.guestphotolib.manager.GuestPhotoManager;
import com.disney.wdpro.guestphotolib.model.GuestImageModel;
import com.disney.wdpro.myplanrevamp.manager.MyPlanRevampApiClient;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0016\u001a\u00020\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001aJ\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020!H\u0007J\b\u0010\"\u001a\u00020\u0017H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011¨\u0006#"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanCancelDSPViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "myPlanRevampApiClient", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClient;", "guestPhotoManager", "Lcom/disney/wdpro/guestphotolib/manager/GuestPhotoManager;", "bus", "Lcom/squareup/otto/StickyEventBus;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClient;Lcom/disney/wdpro/guestphotolib/manager/GuestPhotoManager;Lcom/squareup/otto/StickyEventBus;)V", "_cancelDsp", "Landroidx/lifecycle/MutableLiveData;", "", "cancelDsp", "Landroidx/lifecycle/LiveData;", "getCancelDsp", "()Landroidx/lifecycle/LiveData;", "_guestImageDates", "Lcom/disney/wdpro/guestphotolib/model/GuestImageModel;", "guestImageDates", "getGuestImageDates", "cancelDspEntitlements", "", "entitlements", "", "", "getGuestImage", "ticketVid", "onMyPlanCancelDspEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClient$MyPlanCancelDspEvent;", "onGuestImageDatesEvent", "Lcom/disney/wdpro/guestphotolib/manager/GuestPhotoManager$GuestImageDatesEvent;", "onCleared", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanCancelDSPViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _cancelDsp;
    private final MutableLiveData _guestImageDates;
    private final StickyEventBus bus;
    private final GuestPhotoManager guestPhotoManager;
    private final MyPlanRevampApiClient myPlanRevampApiClient;

    @Inject
    public MyPlanCancelDSPViewModel(MyPlanRevampApiClient myPlanRevampApiClient, GuestPhotoManager guestPhotoManager, StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(myPlanRevampApiClient, "myPlanRevampApiClient");
        Intrinsics.checkNotNullParameter(guestPhotoManager, "guestPhotoManager");
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.myPlanRevampApiClient = myPlanRevampApiClient;
        this.guestPhotoManager = guestPhotoManager;
        this.bus = bus;
        this._cancelDsp = new MutableLiveData();
        this._guestImageDates = new MutableLiveData();
        bus.register(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void cancelDspEntitlements$default(MyPlanCancelDSPViewModel myPlanCancelDSPViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        myPlanCancelDSPViewModel.cancelDspEntitlements(list);
    }

    public final void cancelDspEntitlements(List<String> entitlements) {
        Intrinsics.checkNotNullParameter(entitlements, "entitlements");
        this.myPlanRevampApiClient.cancelDspEntitlements(entitlements);
    }

    public final LiveData getCancelDsp() {
        return this._cancelDsp;
    }

    public final void getGuestImage(String ticketVid) {
        Intrinsics.checkNotNullParameter(ticketVid, "ticketVid");
        this.guestPhotoManager.getGuestImage(ticketVid);
    }

    public final LiveData getGuestImageDates() {
        return this._guestImageDates;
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
    public final void onGuestImageDatesEvent(GuestPhotoManager.GuestImageDatesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._guestImageDates.setValue(event.getPayload());
        } else {
            this._guestImageDates.setValue(new GuestImageModel());
        }
    }

    @Subscribe
    public final void onMyPlanCancelDspEvent(MyPlanRevampApiClient.MyPlanCancelDspEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this._cancelDsp.setValue(Boolean.valueOf(event.isSuccess()));
    }
}
