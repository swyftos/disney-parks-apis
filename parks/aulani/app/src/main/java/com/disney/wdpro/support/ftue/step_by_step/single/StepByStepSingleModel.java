package com.disney.wdpro.support.ftue.step_by_step.single;

import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.DescriptionModel;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepItemModel;
import com.disney.wdpro.support.util.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepByStepSingleModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010 \"\u0004\b!\u0010\"R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", "", "gradient", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "Lcom/disney/wdpro/support/dashboard/Text;", "description", "Lcom/disney/wdpro/support/ftue/DescriptionModel;", "steps", "", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepItemModel;", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/ftue/ActionModel;", "isComplete", "", "(Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/DescriptionModel;Ljava/util/List;Lcom/disney/wdpro/support/ftue/ActionModel;Z)V", "getAction", "()Lcom/disney/wdpro/support/ftue/ActionModel;", "setAction", "(Lcom/disney/wdpro/support/ftue/ActionModel;)V", "getDescription", "()Lcom/disney/wdpro/support/ftue/DescriptionModel;", "setDescription", "(Lcom/disney/wdpro/support/ftue/DescriptionModel;)V", "getGradient", "()Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "()Z", "setComplete", "(Z)V", "getSteps", "()Ljava/util/List;", "setSteps", "(Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "setTitle", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StepByStepSingleModel {
    private ActionModel action;
    private DescriptionModel description;
    private final GradientModel gradient;
    private ImageDefinition imageDefinition;
    private boolean isComplete;
    private List<StepByStepItemModel> steps;
    private Text title;

    public StepByStepSingleModel(GradientModel gradientModel, ImageDefinition imageDefinition, Text text, DescriptionModel descriptionModel, List<StepByStepItemModel> list, ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(gradientModel, "gradient");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(descriptionModel, "description");
        Intrinsics.checkNotNullParameter(actionModel, AnalyticsConstants.ACTION);
        this.gradient = gradientModel;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = descriptionModel;
        this.steps = list;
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

    public final List<StepByStepItemModel> getSteps() {
        return this.steps;
    }

    public final void setSteps(List<StepByStepItemModel> list) {
        this.steps = list;
    }

    public final ActionModel getAction() {
        return this.action;
    }

    public final void setAction(ActionModel actionModel) {
        Intrinsics.checkNotNullParameter(actionModel, "<set-?>");
        this.action = actionModel;
    }

    /* JADX INFO: renamed from: isComplete, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    public final void setComplete(boolean z) {
        this.isComplete = z;
    }
}
