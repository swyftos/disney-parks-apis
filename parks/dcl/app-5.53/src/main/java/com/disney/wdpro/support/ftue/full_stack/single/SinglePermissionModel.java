package com.disney.wdpro.support.ftue.full_stack.single;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.DescriptionModel;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SinglePermissionModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00103\u001a\u0004\b8\u00105\"\u0004\b9\u00107R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010:\u001a\u0004\b\u0010\u0010;\"\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/single/SinglePermissionModel;", "", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "gradient", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/Text;", "title", "Lcom/disney/wdpro/support/ftue/DescriptionModel;", "description", "Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", "stepByStep", "Lcom/disney/wdpro/support/ftue/ActionModel;", "action", "action2", "", "isComplete", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/DescriptionModel;Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;Lcom/disney/wdpro/support/ftue/ActionModel;Lcom/disney/wdpro/support/ftue/ActionModel;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "getGradient", "()Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "setTitle", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "Lcom/disney/wdpro/support/ftue/DescriptionModel;", "getDescription", "()Lcom/disney/wdpro/support/ftue/DescriptionModel;", "setDescription", "(Lcom/disney/wdpro/support/ftue/DescriptionModel;)V", "Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", "getStepByStep", "()Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", "setStepByStep", "(Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;)V", "Lcom/disney/wdpro/support/ftue/ActionModel;", "getAction", "()Lcom/disney/wdpro/support/ftue/ActionModel;", "setAction", "(Lcom/disney/wdpro/support/ftue/ActionModel;)V", "getAction2", "setAction2", "Z", "()Z", "setComplete", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SinglePermissionModel {
    private ActionModel action;
    private ActionModel action2;
    private DescriptionModel description;
    private final GradientModel gradient;
    private ImageDefinition imageDefinition;
    private boolean isComplete;
    private StepByStepSingleModel stepByStep;
    private Text title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SinglePermissionModel)) {
            return false;
        }
        SinglePermissionModel singlePermissionModel = (SinglePermissionModel) other;
        return Intrinsics.areEqual(this.gradient, singlePermissionModel.gradient) && Intrinsics.areEqual(this.imageDefinition, singlePermissionModel.imageDefinition) && Intrinsics.areEqual(this.title, singlePermissionModel.title) && Intrinsics.areEqual(this.description, singlePermissionModel.description) && Intrinsics.areEqual(this.stepByStep, singlePermissionModel.stepByStep) && Intrinsics.areEqual(this.action, singlePermissionModel.action) && Intrinsics.areEqual(this.action2, singlePermissionModel.action2) && this.isComplete == singlePermissionModel.isComplete;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        int iHashCode = ((((((this.gradient.hashCode() * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
        StepByStepSingleModel stepByStepSingleModel = this.stepByStep;
        int iHashCode2 = (((iHashCode + (stepByStepSingleModel == null ? 0 : stepByStepSingleModel.hashCode())) * 31) + this.action.hashCode()) * 31;
        ActionModel actionModel = this.action2;
        int iHashCode3 = (iHashCode2 + (actionModel != null ? actionModel.hashCode() : 0)) * 31;
        boolean z = this.isComplete;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iHashCode3 + r3;
    }

    public String toString() {
        return "SinglePermissionModel(gradient=" + this.gradient + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", action2=" + this.action2 + ", isComplete=" + this.isComplete + ")";
    }

    public SinglePermissionModel(GradientModel gradientModel, ImageDefinition imageDefinition, Text text, DescriptionModel descriptionModel, StepByStepSingleModel stepByStepSingleModel, ActionModel actionModel, ActionModel actionModel2, boolean z) {
        Intrinsics.checkNotNullParameter(gradientModel, "gradient");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(descriptionModel, "description");
        Intrinsics.checkNotNullParameter(actionModel, "action");
        this.gradient = gradientModel;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = descriptionModel;
        this.stepByStep = stepByStepSingleModel;
        this.action = actionModel;
        this.action2 = actionModel2;
        this.isComplete = z;
    }

    public final GradientModel getGradient() {
        return this.gradient;
    }

    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public final Text getTitle() {
        return this.title;
    }

    public final DescriptionModel getDescription() {
        return this.description;
    }

    public final ActionModel getAction() {
        return this.action;
    }

    public final ActionModel getAction2() {
        return this.action2;
    }

    /* JADX INFO: renamed from: isComplete, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }
}
