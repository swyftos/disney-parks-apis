package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.model.BaseResponse;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.AllPlanPage;
import com.disney.wdpro.support.acp.model.DeletePopup;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010!\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$H\u0007J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020&H\u0007J\u0012\u0010'\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\b\u0010*\u001a\u00020\u001eH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\"\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006+"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/HistoryPlanDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;)V", "_historyPlanDetailData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/myplanrevamp/model/HistoryPlanDetailDataResponse;", "historyPlanDetailData", "Landroidx/lifecycle/LiveData;", "getHistoryPlanDetailData", "()Landroidx/lifecycle/LiveData;", "_showLoadFailedView", "", "showLoadFailedView", "getShowLoadFailedView", "_deleteHistoryPlanStatus", "Lkotlin/Pair;", "Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "deleteHistoryPlanStatus", "getDeleteHistoryPlanStatus", "getHistoryPlanDetail", "", "planId", "", "deleteHistoryPlan", "onHistoryPlanDetailEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$HistoryPlanDetailEvent;", "onDeleteHistoryPlanEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$DeleteHistoryPlanEvent;", "handleDeletePlanEvent", "response", "Lcom/disney/wdpro/myplanrevamp/model/BaseResponse;", "onCleared", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HistoryPlanDetailViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _deleteHistoryPlanStatus;
    private final MutableLiveData _historyPlanDetailData;
    private final MutableLiveData _showLoadFailedView;
    private final ACPUtils acpUtils;
    private final Context context;
    private final LiveData deleteHistoryPlanStatus;
    private final StickyEventBus eventBus;
    private final LiveData historyPlanDetailData;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private final LiveData showLoadFailedView;

    @Inject
    public HistoryPlanDetailViewModel(Context context, ACPUtils acpUtils, StickyEventBus eventBus, MyPlanViewAssemble myPlanViewAssemble) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        this.context = context;
        this.acpUtils = acpUtils;
        this.eventBus = eventBus;
        this.myPlanViewAssemble = myPlanViewAssemble;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._historyPlanDetailData = mutableLiveData;
        this.historyPlanDetailData = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._showLoadFailedView = mutableLiveData2;
        this.showLoadFailedView = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._deleteHistoryPlanStatus = mutableLiveData3;
        this.deleteHistoryPlanStatus = mutableLiveData3;
        eventBus.register(this);
    }

    private final void handleDeletePlanEvent(BaseResponse response) {
        DeletePopup deletePopup;
        String deleteFailedToast;
        DeletePopup deletePopup2;
        String deleteSuccessToast;
        if (Intrinsics.areEqual(response != null ? response.getCode() : null, "0")) {
            MutableLiveData mutableLiveData = this._deleteHistoryPlanStatus;
            Boolean bool = Boolean.TRUE;
            AllPlanPage allPlanPage = this.acpUtils.getAllPlanPage();
            mutableLiveData.setValue(new Pair(bool, new ToastCopyCase((allPlanPage == null || (deletePopup2 = allPlanPage.getDeletePopup()) == null || (deleteSuccessToast = deletePopup2.getDeleteSuccessToast()) == null) ? "" : deleteSuccessToast, MulanBanner.BannerType.SUCCESS, false, false, 12, null)));
            return;
        }
        MutableLiveData mutableLiveData2 = this._deleteHistoryPlanStatus;
        Boolean bool2 = Boolean.FALSE;
        AllPlanPage allPlanPage2 = this.acpUtils.getAllPlanPage();
        mutableLiveData2.setValue(new Pair(bool2, new ToastCopyCase((allPlanPage2 == null || (deletePopup = allPlanPage2.getDeletePopup()) == null || (deleteFailedToast = deletePopup.getDeleteFailedToast()) == null) ? "" : deleteFailedToast, MulanBanner.BannerType.ERROR, false, false, 12, null)));
    }

    public final void deleteHistoryPlan(String planId) {
        MyPlanViewAssemble myPlanViewAssemble = this.myPlanViewAssemble;
        if (planId == null) {
            planId = "";
        }
        myPlanViewAssemble.deleteHistoryPlan(planId);
    }

    public final LiveData getDeleteHistoryPlanStatus() {
        return this.deleteHistoryPlanStatus;
    }

    public final void getHistoryPlanDetail(String planId) {
        if (ViewUtils.INSTANCE.isNotConnectNetwork(this.context)) {
            this._showLoadFailedView.setValue(Boolean.TRUE);
            return;
        }
        MyPlanViewAssemble myPlanViewAssemble = this.myPlanViewAssemble;
        if (planId == null) {
            planId = "";
        }
        myPlanViewAssemble.getHistoryPlanDetail(planId);
    }

    public final LiveData getHistoryPlanDetailData() {
        return this.historyPlanDetailData;
    }

    public final LiveData getShowLoadFailedView() {
        return this.showLoadFailedView;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @Subscribe
    public final void onDeleteHistoryPlanEvent(MyPlanViewAssemble.DeleteHistoryPlanEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        handleDeletePlanEvent(event.getPayload());
    }

    @Subscribe
    public final void onHistoryPlanDetailEvent(MyPlanViewAssemble.HistoryPlanDetailEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess() || event.getPayload().getData() == null) {
            this._showLoadFailedView.setValue(Boolean.TRUE);
        } else {
            this._historyPlanDetailData.setValue(event.getPayload().getData());
            this._showLoadFailedView.setValue(Boolean.FALSE);
        }
    }
}
