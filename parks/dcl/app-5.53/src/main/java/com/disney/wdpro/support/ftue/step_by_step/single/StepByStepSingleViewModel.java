package com.disney.wdpro.support.ftue.step_by_step.single;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionItemModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepModel;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.ftue.MapDtoToModelKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StepByStepSingleViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleViewModel;", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "", "isComplete", "", "updateContent", "(Z)V", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", "getContent", "()Landroidx/lifecycle/LiveData;", "", "lobId", "successUrl", "permissionId", "onLob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onResume", "()V", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getFtueLob", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "setFtueLob", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "getSuccessUrl", "()Ljava/lang/String;", "setSuccessUrl", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;", "getDoc", "()Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;", "setDoc", "(Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;)V", "Landroidx/lifecycle/MutableLiveData;", "content", "Landroidx/lifecycle/MutableLiveData;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nStepByStepSingleViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepByStepSingleViewModel.kt\ncom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n288#2,2:68\n*S KotlinDebug\n*F\n+ 1 StepByStepSingleViewModel.kt\ncom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleViewModel\n*L\n46#1:68,2\n*E\n"})
public final class StepByStepSingleViewModel extends FtueViewModel {
    private final MutableLiveData<StepByStepSingleModel> content;
    public com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel doc;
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

    public final com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel getDoc() {
        com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel stepByStepSingleModel = this.doc;
        if (stepByStepSingleModel != null) {
            return stepByStepSingleModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doc");
        return null;
    }

    public final void setDoc(com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel stepByStepSingleModel) {
        Intrinsics.checkNotNullParameter(stepByStepSingleModel, "<set-?>");
        this.doc = stepByStepSingleModel;
    }

    public final LiveData<StepByStepSingleModel> getContent() {
        return this.content;
    }

    public final void onLob(String lobId, String successUrl, String permissionId) {
        com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel stepByStep;
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        setSuccessUrl(successUrl);
        FlowModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            setFtueLob(lob);
            Object obj = null;
            if (lob instanceof SingleModel) {
                StepByStepModel stepByStep2 = ((SingleModel) lob).getStepByStep();
                stepByStep = stepByStep2 instanceof com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel ? (com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel) stepByStep2 : null;
                if (stepByStep == null) {
                    throw new IllegalStateException("Single StepByStep not defined");
                }
            } else if (lob instanceof MultiModel) {
                List<PermissionItemModel> permissions = ((MultiModel) lob).getPermissions();
                Intrinsics.checkNotNullExpressionValue(permissions, "model.permissions");
                for (Object obj2 : permissions) {
                    if (Intrinsics.areEqual(((PermissionItemModel) obj2).getId(), permissionId)) {
                        obj = obj2;
                        break;
                    }
                }
                PermissionItemModel permissionItemModel = (PermissionItemModel) obj;
                if (permissionItemModel == null) {
                    throw new IllegalArgumentException("No match for permissionId=" + permissionId);
                }
                stepByStep = permissionItemModel.getStepByStep();
                if (stepByStep != null) {
                    Intrinsics.checkNotNullExpressionValue(stepByStep, "{\n                    //…fined\")\n                }");
                } else {
                    throw new IllegalStateException("Multi item StepByStep not defined");
                }
            } else {
                throw new IllegalStateException("Unknown document type " + Reflection.getOrCreateKotlinClass(lob.getClass()).getSimpleName());
            }
            setDoc(stepByStep);
            ActionModel action = getDoc().getAction();
            Intrinsics.checkNotNullExpressionValue(action, "doc.action");
            updateContent(isGranted(MapDtoToModelKt.mapDtoToModel(action)));
            super.trackState(getDoc().getStateAnalytics());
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
