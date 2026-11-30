package com.disney.wdpro.support.ftue.full_stack.single;

import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.DescriptionModel;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleModel;
import com.disney.wdpro.support.util.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SinglePermissionModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003JQ\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u00102\u001a\u00020\u000f2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u000207HÖ\u0001R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00068"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/single/SinglePermissionModel;", "", "gradient", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "Lcom/disney/wdpro/support/dashboard/Text;", "description", "Lcom/disney/wdpro/support/ftue/DescriptionModel;", "stepByStep", "Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/ftue/ActionModel;", "isComplete", "", "(Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/DescriptionModel;Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;Lcom/disney/wdpro/support/ftue/ActionModel;Z)V", "getAction", "()Lcom/disney/wdpro/support/ftue/ActionModel;", "setAction", "(Lcom/disney/wdpro/support/ftue/ActionModel;)V", "getDescription", "()Lcom/disney/wdpro/support/ftue/DescriptionModel;", "setDescription", "(Lcom/disney/wdpro/support/ftue/DescriptionModel;)V", "getGradient", "()Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "()Z", "setComplete", "(Z)V", "getStepByStep", "()Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", "setStepByStep", "(Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;)V", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "setTitle", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SinglePermissionModel {
    private ActionModel action;
    private DescriptionModel description;
    private final GradientModel gradient;
    private ImageDefinition imageDefinition;
    private boolean isComplete;
    private StepByStepSingleModel stepByStep;
    private Text title;

    public static /* synthetic */ SinglePermissionModel copy$default(SinglePermissionModel singlePermissionModel, GradientModel gradientModel, ImageDefinition imageDefinition, Text text, DescriptionModel descriptionModel, StepByStepSingleModel stepByStepSingleModel, ActionModel actionModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            gradientModel = singlePermissionModel.gradient;
        }
        if ((i & 2) != 0) {
            imageDefinition = singlePermissionModel.imageDefinition;
        }
        if ((i & 4) != 0) {
            text = singlePermissionModel.title;
        }
        if ((i & 8) != 0) {
            descriptionModel = singlePermissionModel.description;
        }
        if ((i & 16) != 0) {
            stepByStepSingleModel = singlePermissionModel.stepByStep;
        }
        if ((i & 32) != 0) {
            actionModel = singlePermissionModel.action;
        }
        if ((i & 64) != 0) {
            z = singlePermissionModel.isComplete;
        }
        ActionModel actionModel2 = actionModel;
        boolean z2 = z;
        StepByStepSingleModel stepByStepSingleModel2 = stepByStepSingleModel;
        Text text2 = text;
        return singlePermissionModel.copy(gradientModel, imageDefinition, text2, descriptionModel, stepByStepSingleModel2, actionModel2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GradientModel getGradient() {
        return this.gradient;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DescriptionModel getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final StepByStepSingleModel getStepByStep() {
        return this.stepByStep;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ActionModel getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    public final SinglePermissionModel copy(GradientModel gradient, ImageDefinition imageDefinition, Text title, DescriptionModel description, StepByStepSingleModel stepByStep, ActionModel action, boolean isComplete) {
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
        return new SinglePermissionModel(gradient, imageDefinition, title, description, stepByStep, action, isComplete);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SinglePermissionModel)) {
            return false;
        }
        SinglePermissionModel singlePermissionModel = (SinglePermissionModel) other;
        return Intrinsics.areEqual(this.gradient, singlePermissionModel.gradient) && Intrinsics.areEqual(this.imageDefinition, singlePermissionModel.imageDefinition) && Intrinsics.areEqual(this.title, singlePermissionModel.title) && Intrinsics.areEqual(this.description, singlePermissionModel.description) && Intrinsics.areEqual(this.stepByStep, singlePermissionModel.stepByStep) && Intrinsics.areEqual(this.action, singlePermissionModel.action) && this.isComplete == singlePermissionModel.isComplete;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((((((this.gradient.hashCode() * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
        StepByStepSingleModel stepByStepSingleModel = this.stepByStep;
        int iHashCode2 = (((iHashCode + (stepByStepSingleModel == null ? 0 : stepByStepSingleModel.hashCode())) * 31) + this.action.hashCode()) * 31;
        boolean z = this.isComplete;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode2 + r2;
    }

    public String toString() {
        return "SinglePermissionModel(gradient=" + this.gradient + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", isComplete=" + this.isComplete + ')';
    }

    public SinglePermissionModel(GradientModel gradientModel, ImageDefinition imageDefinition, Text text, DescriptionModel descriptionModel, StepByStepSingleModel stepByStepSingleModel, ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(gradientModel, "gradient");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(descriptionModel, "description");
        Intrinsics.checkNotNullParameter(actionModel, AnalyticsConstants.ACTION);
        this.gradient = gradientModel;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = descriptionModel;
        this.stepByStep = stepByStepSingleModel;
        this.action = actionModel;
        this.isComplete = z;
    }

    public final GradientModel getGradient() {
        return this.gradient;
    }

    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public final void setImageDefinition(ImageDefinition imageDefinition) {
        Intrinsics.checkNotNullParameter(imageDefinition, "<set-?>");
        this.imageDefinition = imageDefinition;
    }

    public final Text getTitle() {
        return this.title;
    }

    public final void setTitle(Text text) {
        Intrinsics.checkNotNullParameter(text, "<set-?>");
        this.title = text;
    }

    public final DescriptionModel getDescription() {
        return this.description;
    }

    public final void setDescription(DescriptionModel descriptionModel) {
        Intrinsics.checkNotNullParameter(descriptionModel, "<set-?>");
        this.description = descriptionModel;
    }

    public final StepByStepSingleModel getStepByStep() {
        return this.stepByStep;
    }

    public final void setStepByStep(StepByStepSingleModel stepByStepSingleModel) {
        this.stepByStep = stepByStepSingleModel;
    }

    public final ActionModel getAction() {
        return this.action;
    }

    public final void setAction(ActionModel actionModel) {
        Intrinsics.checkNotNullParameter(actionModel, "<set-?>");
        this.action = actionModel;
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public final void setComplete(boolean z) {
        this.isComplete = z;
    }
}
