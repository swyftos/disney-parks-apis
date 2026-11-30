package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.myplanrevamp.constants.DialogCopyCase;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.page_param.EditPlanPageParam;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.DeletePlanConfig;
import com.disney.wdpro.support.acp.model.EditPage;
import com.disney.wdpro.support.acp.model.EditPlanDateConfig;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010.\u001a\u00020!H\u0014J\u0010\u0010/\u001a\u00020!2\b\u00100\u001a\u0004\u0018\u000101J\u0010\u00102\u001a\u00020!2\b\u00103\u001a\u0004\u0018\u00010\u0012J\u0006\u00104\u001a\u00020!J\u0006\u00105\u001a\u00020!J\u0006\u00106\u001a\u00020!J\u0010\u00107\u001a\u00020!2\u0006\u00108\u001a\u000209H\u0007J\u0010\u0010:\u001a\u00020!2\u0006\u00108\u001a\u00020;H\u0007J\u0012\u0010<\u001a\u00020!2\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\u0012\u0010?\u001a\u00020!2\b\u0010=\u001a\u0004\u0018\u00010@H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00110\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0015¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\"\u0010$\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010%\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00110\u0015¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0015¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u0010\u0010*\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010+\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010,R\u0012\u0010-\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010,¨\u0006A"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/EditPlanInfoViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "_showToast", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "showToast", "Landroidx/lifecycle/LiveData;", "getShowToast", "()Landroidx/lifecycle/LiveData;", "_showHintDialog", "", "Lcom/disney/wdpro/myplanrevamp/constants/DialogCopyCase;", "showHintDialog", "getShowHintDialog", "_changeEditErrorText", "changeEditErrorText", "getChangeEditErrorText", "_needFinish", "", "needFinish", "getNeedFinish", "_deletePlanStatus", "deletePlanStatus", "getDeletePlanStatus", "_showPlanEndDialog", "showPlanEndDialog", "getShowPlanEndDialog", "planId", "canDeletePlan", "Ljava/lang/Boolean;", "canChangeDate", "onCleared", "initData", "pageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/EditPlanPageParam;", "callEditPlanNameService", "newPlanName", "callDeletePlanService", "showCannotChangeDateDialog", "handelDeletePlanTask", "onEditPlanNameEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$EditPlanNameEvent;", "onDeletePlanEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$DeletePlanEvent;", "handleDeletePlanEvent", "response", "Lcom/disney/wdpro/myplanrevamp/model/BaseResponse;", "handleEditNameEvent", "Lcom/disney/wdpro/myplanrevamp/model/EditPlanNameResponse;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditPlanInfoViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _changeEditErrorText;
    private final MutableLiveData _deletePlanStatus;
    private final MutableLiveData _needFinish;
    private final MutableLiveData _showHintDialog;
    private final MutableLiveData _showPlanEndDialog;
    private final MutableLiveData _showToast;
    private final ACPUtils acpUtils;
    private Boolean canChangeDate;
    private Boolean canDeletePlan;
    private final LiveData changeEditErrorText;
    private final Context context;
    private final LiveData deletePlanStatus;
    private final StickyEventBus eventBus;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private final LiveData needFinish;
    private String planId;
    private final MyPlanSharedViewModel sharedViewModel;
    private final LiveData showHintDialog;
    private final LiveData showPlanEndDialog;
    private final LiveData showToast;

    @Inject
    public EditPlanInfoViewModel(Context context, ACPUtils acpUtils, StickyEventBus eventBus, MyPlanViewAssemble myPlanViewAssemble, MyPlanSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.context = context;
        this.acpUtils = acpUtils;
        this.eventBus = eventBus;
        this.myPlanViewAssemble = myPlanViewAssemble;
        this.sharedViewModel = sharedViewModel;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._showToast = mutableLiveData;
        this.showToast = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._showHintDialog = mutableLiveData2;
        this.showHintDialog = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._changeEditErrorText = mutableLiveData3;
        this.changeEditErrorText = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._needFinish = mutableLiveData4;
        this.needFinish = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this._deletePlanStatus = mutableLiveData5;
        this.deletePlanStatus = mutableLiveData5;
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        this._showPlanEndDialog = mutableLiveData6;
        this.showPlanEndDialog = mutableLiveData6;
        eventBus.register(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d2, code lost:
    
        if (r11.equals("0602B0003") == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00dc, code lost:
    
        if (r11.equals(com.disney.wdpro.myplanrevamp.utlis.ErrorCodeMessageUtils.PLAN_DATE_CANNOT_BEFORE_CURRENT_DAY_CODE) == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00df, code lost:
    
        r10.sharedViewModel.getShowDialogForDeletePlan().setValue(java.lang.Boolean.TRUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ea, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleDeletePlanEvent(com.disney.wdpro.myplanrevamp.model.BaseResponse r11) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.viewmodels.EditPlanInfoViewModel.handleDeletePlanEvent(com.disney.wdpro.myplanrevamp.model.BaseResponse):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ee, code lost:
    
        if (r2.equals("0602B0003") == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f8, code lost:
    
        if (r2.equals(com.disney.wdpro.myplanrevamp.utlis.ErrorCodeMessageUtils.PLAN_DATE_CANNOT_BEFORE_CURRENT_DAY_CODE) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fb, code lost:
    
        r11.sharedViewModel.getShowDialogForEditName().setValue(java.lang.Boolean.TRUE);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleEditNameEvent(com.disney.wdpro.myplanrevamp.model.EditPlanNameResponse r12) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.viewmodels.EditPlanInfoViewModel.handleEditNameEvent(com.disney.wdpro.myplanrevamp.model.EditPlanNameResponse):void");
    }

    public final void callDeletePlanService() {
        String str = this.planId;
        if (str != null) {
            this.myPlanViewAssemble.callDeletePlan(str);
        }
    }

    public final void callEditPlanNameService(String newPlanName) {
        String str = this.planId;
        if (str == null || str.length() == 0 || newPlanName == null || newPlanName.length() == 0) {
            return;
        }
        MyPlanViewAssemble myPlanViewAssemble = this.myPlanViewAssemble;
        String str2 = this.planId;
        Intrinsics.checkNotNull(str2);
        myPlanViewAssemble.callEditPlanName(str2, newPlanName);
    }

    public final LiveData getChangeEditErrorText() {
        return this.changeEditErrorText;
    }

    public final LiveData getDeletePlanStatus() {
        return this.deletePlanStatus;
    }

    public final LiveData getNeedFinish() {
        return this.needFinish;
    }

    public final LiveData getShowHintDialog() {
        return this.showHintDialog;
    }

    public final LiveData getShowPlanEndDialog() {
        return this.showPlanEndDialog;
    }

    public final LiveData getShowToast() {
        return this.showToast;
    }

    public final void handelDeletePlanTask() {
        DeletePlanConfig deletePlanConfig;
        DeletePlanConfig deletePlanConfig2;
        DeletePlanConfig deletePlanConfig3;
        DeletePlanConfig deletePlanConfig4;
        Boolean bool = this.canDeletePlan;
        Boolean bool2 = Boolean.TRUE;
        String deletePlanDialogWarmTipsDescription = null;
        if (Intrinsics.areEqual(bool, bool2)) {
            MutableLiveData mutableLiveData = this._showHintDialog;
            EditPage editPage = this.acpUtils.getEditPage();
            String deletePlanDialogTitle = (editPage == null || (deletePlanConfig4 = editPage.getDeletePlanConfig()) == null) ? null : deletePlanConfig4.getDeletePlanDialogTitle();
            EditPage editPage2 = this.acpUtils.getEditPage();
            if (editPage2 != null && (deletePlanConfig3 = editPage2.getDeletePlanConfig()) != null) {
                deletePlanDialogWarmTipsDescription = deletePlanConfig3.getDeletePlanDialogDescription();
            }
            mutableLiveData.setValue(new Pair(bool2, new DialogCopyCase(deletePlanDialogTitle, deletePlanDialogWarmTipsDescription, this.context.getString(R.string.confirm), this.context.getString(R.string.setting_notification_dialog_cancel_btn))));
            return;
        }
        MutableLiveData mutableLiveData2 = this._showHintDialog;
        Boolean bool3 = Boolean.FALSE;
        EditPage editPage3 = this.acpUtils.getEditPage();
        String deletePlanDialogWarmTipsTitle = (editPage3 == null || (deletePlanConfig2 = editPage3.getDeletePlanConfig()) == null) ? null : deletePlanConfig2.getDeletePlanDialogWarmTipsTitle();
        EditPage editPage4 = this.acpUtils.getEditPage();
        if (editPage4 != null && (deletePlanConfig = editPage4.getDeletePlanConfig()) != null) {
            deletePlanDialogWarmTipsDescription = deletePlanConfig.getDeletePlanDialogWarmTipsDescription();
        }
        mutableLiveData2.setValue(new Pair(bool3, new DialogCopyCase(deletePlanDialogWarmTipsTitle, deletePlanDialogWarmTipsDescription, this.context.getString(R.string.confirm), null, 8, null)));
    }

    public final void initData(EditPlanPageParam pageParam) {
        this.planId = pageParam != null ? pageParam.getPlanId() : null;
        this.canDeletePlan = pageParam != null ? pageParam.getCanDeletePlan() : null;
        this.canChangeDate = pageParam != null ? pageParam.getCanChangeDate() : null;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @Subscribe
    public final void onDeletePlanEvent(MyPlanViewAssemble.DeletePlanEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        handleDeletePlanEvent(event.getPayload());
    }

    @Subscribe
    public final void onEditPlanNameEvent(MyPlanViewAssemble.EditPlanNameEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        handleEditNameEvent(event.getPayload());
    }

    public final void showCannotChangeDateDialog() {
        EditPlanDateConfig editPlanDateConfig;
        EditPlanDateConfig editPlanDateConfig2;
        MutableLiveData mutableLiveData = this._showHintDialog;
        Boolean bool = Boolean.FALSE;
        EditPage editPage = this.acpUtils.getEditPage();
        String cannotEditDialogWarmTipsContent = null;
        String cannotEditDialogWarmTipsTitle = (editPage == null || (editPlanDateConfig2 = editPage.getEditPlanDateConfig()) == null) ? null : editPlanDateConfig2.getCannotEditDialogWarmTipsTitle();
        EditPage editPage2 = this.acpUtils.getEditPage();
        if (editPage2 != null && (editPlanDateConfig = editPage2.getEditPlanDateConfig()) != null) {
            cannotEditDialogWarmTipsContent = editPlanDateConfig.getCannotEditDialogWarmTipsContent();
        }
        mutableLiveData.setValue(new Pair(bool, new DialogCopyCase(cannotEditDialogWarmTipsTitle, cannotEditDialogWarmTipsContent, this.context.getString(R.string.confirm), null, 8, null)));
    }
}
