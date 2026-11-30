package com.disney.wdpro.support.ftue.full_stack.single;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import com.disney.wdpro.support.ftue.FtueActionHelper;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.ftue.MapDtoToModelKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001fJ\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010#\u001a\u00020!H\u0016J\u0010\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&H\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/single/SingleViewModel;", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "repository", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "ftueActionHelper", "Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/FtueActionHelper;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "content", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/support/ftue/full_stack/single/SinglePermissionModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "getDoc", "()Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "setDoc", "(Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;)V", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getFtueLob", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "successUrl", "", "getSuccessUrl", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "getContent", "Landroidx/lifecycle/LiveData;", "onLob", "", "lobId", "onResume", "updateContent", "isComplete", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SingleViewModel extends FtueViewModel {
    private final MutableLiveData<SinglePermissionModel> content;
    public SingleModel doc;
    public FlowModel ftueLob;
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleViewModel(PermissionsRepository permissionsRepository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        super(permissionsRepository, ftueActionHelper, analyticsHelper);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.content = new MutableLiveData<>();
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public FlowModel getFtueLob() {
        FlowModel flowModel = this.ftueLob;
        if (flowModel != null) {
            return flowModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueLob");
        return null;
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public void setFtueLob(FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public String getSuccessUrl() {
        return this.successUrl;
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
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
            ActionModel action = getDoc().getAction();
            Intrinsics.checkNotNullExpressionValue(action, "doc.action");
            if (isGranted(MapDtoToModelKt.mapDtoToModel(action))) {
                DLog.w("FTUE_DEBUG: Single flow finishing for " + lobId + " because permission is GRANTED", new Object[0]);
                super.onSuccess();
                super.finish();
            } else {
                updateContent(false);
                super.trackState(getDoc().getStateAnalytics());
            }
        }
    }

    private final void updateContent(boolean isComplete) {
        this.content.setValue(MapDtoToModelKt.mapDtoToModel(getDoc(), isComplete));
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public void onResume() {
        ActionModel action = getDoc().getAction();
        Intrinsics.checkNotNullExpressionValue(action, "doc.action");
        updateContent(isGranted(MapDtoToModelKt.mapDtoToModel(action)));
    }
}
