package com.disney.wdpro.support.ftue.full_stack.single;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.ftue.MapDtoToModelKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 22\u00020\u0001:\u00012J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u000bJ\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u000bJ\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\r0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/single/SingleViewModel;", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "", "isComplete", "", "updateContent", "(Z)V", "Lcom/disney/wdpro/support/ftue/ActionModel;", "actionModel", "()Lcom/disney/wdpro/support/ftue/ActionModel;", "saveTimeWhenMapPermissionWasShown", "()V", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/ftue/full_stack/single/SinglePermissionModel;", "getContent", "()Landroidx/lifecycle/LiveData;", "", "lobId", "successUrl", "onLob", "(Ljava/lang/String;Ljava/lang/String;)V", "onResume", "onActionClicked", "onAction2Clicked", "onBackPressed", "Landroid/content/Context;", "applicationContext", "Landroid/content/Context;", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getFtueLob", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "getSuccessUrl", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "getDoc", "()Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "setDoc", "(Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;)V", "Landroidx/lifecycle/MutableLiveData;", "content", "Landroidx/lifecycle/MutableLiveData;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class SingleViewModel extends FtueViewModel {
    private final Context applicationContext;
    private final MutableLiveData<SinglePermissionModel> content;
    public SingleModel doc;
    public FlowModel ftueLob;
    private String successUrl;

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public FlowModel getFtueLob() {
        FlowModel flowModel = this.ftueLob;
        if (flowModel != null) {
            return flowModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueLob");
        return null;
    }

    public void setFtueLob(FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public String getSuccessUrl() {
        return this.successUrl;
    }

    public void setSuccessUrl(String str) {
        this.successUrl = str;
    }

    public SingleModel getDoc() {
        SingleModel singleModel = this.doc;
        if (singleModel != null) {
            return singleModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doc");
        return null;
    }

    public void setDoc(SingleModel singleModel) {
        Intrinsics.checkNotNullParameter(singleModel, "<set-?>");
        this.doc = singleModel;
    }

    public final LiveData<SinglePermissionModel> getContent() {
        return this.content;
    }

    public void onLob(String lobId, String successUrl) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        setSuccessUrl(successUrl);
        FlowModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            setFtueLob(lob);
            setDoc((SingleModel) lob);
            if (isGranted(actionModel())) {
                DLog.w("FTUE_DEBUG: Single flow finishing for " + lobId + " because permission is GRANTED", new Object[0]);
                super.onSuccess();
                super.finish();
                return;
            }
            updateContent(false);
            super.trackState(getDoc().getStateAnalytics());
        }
    }

    private final void updateContent(boolean isComplete) {
        this.content.setValue(MapDtoToModelKt.mapDtoToModel(getDoc(), isComplete));
    }

    private final ActionModel actionModel() {
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action = getDoc().getAction();
        Intrinsics.checkNotNullExpressionValue(action, "doc.action");
        return MapDtoToModelKt.mapDtoToModel(action);
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public void onResume() {
        updateContent(isGranted(actionModel()));
    }

    public final void onActionClicked() {
        if (Intrinsics.areEqual(getDoc().getAction().getUrl(), "override")) {
            saveTimeWhenMapPermissionWasShown();
            onSuccess();
            finish();
        }
    }

    public final void onAction2Clicked() {
        if (Intrinsics.areEqual(getDoc().getAction().getUrl(), "override")) {
            saveTimeWhenMapPermissionWasShown();
            finish();
        }
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public void onBackPressed() {
        super.onBackPressed();
        if (Intrinsics.areEqual(getDoc().getAction().getUrl(), "override")) {
            saveTimeWhenMapPermissionWasShown();
            m1208getResult().setValue(99);
        }
    }

    private final void saveTimeWhenMapPermissionWasShown() {
        SharedPreferenceUtility.putLong(this.applicationContext, "MAP_PERMISSION_LAST_SHOWN_AT", Time.getNow().getTime());
    }
}
