package com.disney.wdpro.myplanrevamp.viewmodels;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\tR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\tR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "isRefreshPlanListTopBanner", "Landroidx/lifecycle/MutableLiveData;", "", "()Landroidx/lifecycle/MutableLiveData;", "deletePlanSuccessShowToast", "Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "getDeletePlanSuccessShowToast", "deleteHistoryPlanSuccessShowToast", "getDeleteHistoryPlanSuccessShowToast", "showPlanEndDialog", "Lcom/disney/wdpro/myplanrevamp/constants/DialogCopyCase;", "getShowPlanEndDialog", "showLoadFailedView", "getShowLoadFailedView", "showDialogForEditName", "getShowDialogForEditName", "showDialogForDeletePlan", "getShowDialogForDeletePlan", "newPlanData", "Lcom/disney/wdpro/myplanrevamp/model/NewPlanData;", "getNewPlanData", "changePlanData", "Lcom/disney/wdpro/myplanrevamp/model/ChangePlanData;", "getChangePlanData", "showCopyTemplateToast", "", "getShowCopyTemplateToast", "showCopyTemplateDialog", "getShowCopyTemplateDialog", "editPlanListSortEvent", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanEditResponse;", "getEditPlanListSortEvent", "showLoadingDialog", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "getShowLoadingDialog", "()Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanSharedViewModel extends AndroidViewModel {
    private final MutableLiveData changePlanData;
    private final MutableLiveData deleteHistoryPlanSuccessShowToast;
    private final MutableLiveData deletePlanSuccessShowToast;
    private final MutableLiveData editPlanListSortEvent;
    private final MutableLiveData isRefreshPlanListTopBanner;
    private final MutableLiveData newPlanData;
    private final MutableLiveData showCopyTemplateDialog;
    private final MutableLiveData showCopyTemplateToast;
    private final MutableLiveData showDialogForDeletePlan;
    private final MutableLiveData showDialogForEditName;
    private final MutableLiveData showLoadFailedView;
    private final SingleLiveEvent<Boolean> showLoadingDialog;
    private final MutableLiveData showPlanEndDialog;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MyPlanSharedViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.isRefreshPlanListTopBanner = new MutableLiveData();
        this.deletePlanSuccessShowToast = new MutableLiveData();
        this.deleteHistoryPlanSuccessShowToast = new MutableLiveData();
        this.showPlanEndDialog = new MutableLiveData();
        this.showLoadFailedView = new MutableLiveData();
        this.showDialogForEditName = new MutableLiveData();
        this.showDialogForDeletePlan = new MutableLiveData();
        this.newPlanData = new MutableLiveData();
        this.changePlanData = new MutableLiveData();
        this.showCopyTemplateToast = new MutableLiveData();
        this.showCopyTemplateDialog = new MutableLiveData();
        this.editPlanListSortEvent = new MutableLiveData();
        this.showLoadingDialog = new SingleLiveEvent<>();
    }

    public final MutableLiveData getChangePlanData() {
        return this.changePlanData;
    }

    public final MutableLiveData getDeleteHistoryPlanSuccessShowToast() {
        return this.deleteHistoryPlanSuccessShowToast;
    }

    public final MutableLiveData getDeletePlanSuccessShowToast() {
        return this.deletePlanSuccessShowToast;
    }

    public final MutableLiveData getEditPlanListSortEvent() {
        return this.editPlanListSortEvent;
    }

    public final MutableLiveData getNewPlanData() {
        return this.newPlanData;
    }

    public final MutableLiveData getShowCopyTemplateDialog() {
        return this.showCopyTemplateDialog;
    }

    public final MutableLiveData getShowCopyTemplateToast() {
        return this.showCopyTemplateToast;
    }

    public final MutableLiveData getShowDialogForDeletePlan() {
        return this.showDialogForDeletePlan;
    }

    public final MutableLiveData getShowDialogForEditName() {
        return this.showDialogForEditName;
    }

    public final MutableLiveData getShowLoadFailedView() {
        return this.showLoadFailedView;
    }

    public final SingleLiveEvent<Boolean> getShowLoadingDialog() {
        return this.showLoadingDialog;
    }

    public final MutableLiveData getShowPlanEndDialog() {
        return this.showPlanEndDialog;
    }

    /* JADX INFO: renamed from: isRefreshPlanListTopBanner, reason: from getter */
    public final MutableLiveData getIsRefreshPlanListTopBanner() {
        return this.isRefreshPlanListTopBanner;
    }
}
