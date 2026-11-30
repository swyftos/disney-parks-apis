package com.disney.wdpro.support.ftue.half_stack;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.support.ftue.FtueActionHelper;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.ftue.MapDtoToModelKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HalfStackViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bJ\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/ftue/half_stack/HalfStackViewModel;", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "repository", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "ftueActionHelper", "Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "(Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/FtueActionHelper;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getFtueLob", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "halfStackContent", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/support/ftue/half_stack/HalfStackModel;", "successUrl", "", "getSuccessUrl", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "getContent", "Landroidx/lifecycle/LiveData;", "onLob", "", "lobId", "onResume", "updateContent", "isComplete", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HalfStackViewModel extends FtueViewModel {
    private HalfModel doc;
    public FlowModel ftueLob;
    private final MutableLiveData<HalfStackModel> halfStackContent;
    private String successUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public HalfStackViewModel(PermissionsRepository permissionsRepository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        super(permissionsRepository, ftueActionHelper, analyticsHelper);
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.halfStackContent = new MutableLiveData<>();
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

    public final LiveData<HalfStackModel> getContent() {
        return this.halfStackContent;
    }

    public final void onLob(String lobId, String successUrl) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        setSuccessUrl(successUrl);
        HalfModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            setFtueLob(lob);
            HalfModel halfModel = lob;
            this.doc = halfModel;
            HalfModel halfModel2 = null;
            if (halfModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("doc");
                halfModel = null;
            }
            ActionModel action = halfModel.getAction();
            Intrinsics.checkNotNullExpressionValue(action, "doc.action");
            if (isGranted(MapDtoToModelKt.mapDtoToModel(action))) {
                DLog.w("FTUE_DEBUG: Half flow finishing for " + lobId + " because permission is GRANTED", new Object[0]);
                onSuccess();
                super.finish();
            } else {
                updateContent(false);
                HalfModel halfModel3 = this.doc;
                if (halfModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("doc");
                } else {
                    halfModel2 = halfModel3;
                }
                super.trackState(halfModel2.getStateAnalytics());
            }
        }
    }

    private final void updateContent(boolean isComplete) {
        MutableLiveData<HalfStackModel> mutableLiveData = this.halfStackContent;
        HalfModel halfModel = this.doc;
        if (halfModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            halfModel = null;
        }
        mutableLiveData.setValue(MapDtoToModelKt.mapDtoToModel(halfModel, isComplete));
    }

    @Override // com.disney.wdpro.support.ftue.FtueViewModel
    public void onResume() {
        HalfModel halfModel = this.doc;
        if (halfModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doc");
            halfModel = null;
        }
        ActionModel action = halfModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "doc.action");
        updateContent(isGranted(MapDtoToModelKt.mapDtoToModel(action)));
    }
}
