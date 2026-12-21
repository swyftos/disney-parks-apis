package com.disney.wdpro.support.ftue.step_by_step.half;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepModel;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.ftue.MapDtoToModelKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: StepByStepHalfViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfViewModel;", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "", "isComplete", "", "updateContent", "(Z)V", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfModel;", "getContent", "()Landroidx/lifecycle/LiveData;", "", "lobId", "successUrl", "onLob", "(Ljava/lang/String;Ljava/lang/String;)V", "onResume", "()V", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getFtueLob", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "getSuccessUrl", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "getDoc", "()Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "setDoc", "(Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;)V", "Landroidx/lifecycle/MutableLiveData;", "content", "Landroidx/lifecycle/MutableLiveData;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class StepByStepHalfViewModel extends FtueViewModel {
    private final MutableLiveData<StepByStepHalfModel> content;
    public com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel doc;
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

    public final com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel getDoc() {
        com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel stepByStepHalfModel = this.doc;
        if (stepByStepHalfModel != null) {
            return stepByStepHalfModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doc");
        return null;
    }

    public final void setDoc(com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel stepByStepHalfModel) {
        Intrinsics.checkNotNullParameter(stepByStepHalfModel, "<set-?>");
        this.doc = stepByStepHalfModel;
    }

    public final LiveData<StepByStepHalfModel> getContent() {
        return this.content;
    }

    public final void onLob(String lobId, String successUrl) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        setSuccessUrl(successUrl);
        FlowModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            setFtueLob(lob);
            if (lob instanceof HalfModel) {
                StepByStepModel stepByStep = ((HalfModel) lob).getStepByStep();
                com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel stepByStepHalfModel = stepByStep instanceof com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel ? (com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel) stepByStep : null;
                if (stepByStepHalfModel != null) {
                    setDoc(stepByStepHalfModel);
                    ActionModel action = getDoc().getAction();
                    Intrinsics.checkNotNullExpressionValue(action, "doc.action");
                    updateContent(isGranted(MapDtoToModelKt.mapDtoToModel(action)));
                    super.trackState(getDoc().getStateAnalytics());
                    return;
                }
                throw new IllegalStateException("Must define Step by Step");
            }
            throw new IllegalStateException("Unknown document type " + Reflection.getOrCreateKotlinClass(lob.getClass()).getSimpleName());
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
