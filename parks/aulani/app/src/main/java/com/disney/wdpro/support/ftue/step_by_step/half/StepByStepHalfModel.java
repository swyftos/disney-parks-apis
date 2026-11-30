package com.disney.wdpro.support.ftue.step_by_step.half;

import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.DescriptionModel;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepItemModel;
import com.disney.wdpro.support.util.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepByStepHalfModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\t\u00101\u001a\u00020\u0010HÆ\u0003JW\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u00103\u001a\u00020\u00102\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010 \"\u0004\b!\u0010\"R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00068"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfModel;", "", "close", "", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "Lcom/disney/wdpro/support/dashboard/Text;", "description", "Lcom/disney/wdpro/support/ftue/DescriptionModel;", "stepByStep", "", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepItemModel;", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/ftue/ActionModel;", "isComplete", "", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/DescriptionModel;Ljava/util/List;Lcom/disney/wdpro/support/ftue/ActionModel;Z)V", "getAction", "()Lcom/disney/wdpro/support/ftue/ActionModel;", "setAction", "(Lcom/disney/wdpro/support/ftue/ActionModel;)V", "getClose", "()Ljava/lang/String;", "getDescription", "()Lcom/disney/wdpro/support/ftue/DescriptionModel;", "setDescription", "(Lcom/disney/wdpro/support/ftue/DescriptionModel;)V", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "()Z", "setComplete", "(Z)V", "getStepByStep", "()Ljava/util/List;", "setStepByStep", "(Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "setTitle", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class StepByStepHalfModel {
    private ActionModel action;
    private final String close;
    private DescriptionModel description;
    private ImageDefinition imageDefinition;
    private boolean isComplete;
    private List<StepByStepItemModel> stepByStep;
    private Text title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StepByStepHalfModel copy$default(StepByStepHalfModel stepByStepHalfModel, String str, ImageDefinition imageDefinition, Text text, DescriptionModel descriptionModel, List list, ActionModel actionModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stepByStepHalfModel.close;
        }
        if ((i & 2) != 0) {
            imageDefinition = stepByStepHalfModel.imageDefinition;
        }
        if ((i & 4) != 0) {
            text = stepByStepHalfModel.title;
        }
        if ((i & 8) != 0) {
            descriptionModel = stepByStepHalfModel.description;
        }
        if ((i & 16) != 0) {
            list = stepByStepHalfModel.stepByStep;
        }
        if ((i & 32) != 0) {
            actionModel = stepByStepHalfModel.action;
        }
        if ((i & 64) != 0) {
            z = stepByStepHalfModel.isComplete;
        }
        ActionModel actionModel2 = actionModel;
        boolean z2 = z;
        List list2 = list;
        Text text2 = text;
        return stepByStepHalfModel.copy(str, imageDefinition, text2, descriptionModel, list2, actionModel2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClose() {
        return this.close;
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

    public final List<StepByStepItemModel> component5() {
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

    public final StepByStepHalfModel copy(String close, ImageDefinition imageDefinition, Text title, DescriptionModel description, List<StepByStepItemModel> stepByStep, ActionModel action, boolean isComplete) {
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
        return new StepByStepHalfModel(close, imageDefinition, title, description, stepByStep, action, isComplete);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepByStepHalfModel)) {
            return false;
        }
        StepByStepHalfModel stepByStepHalfModel = (StepByStepHalfModel) other;
        return Intrinsics.areEqual(this.close, stepByStepHalfModel.close) && Intrinsics.areEqual(this.imageDefinition, stepByStepHalfModel.imageDefinition) && Intrinsics.areEqual(this.title, stepByStepHalfModel.title) && Intrinsics.areEqual(this.description, stepByStepHalfModel.description) && Intrinsics.areEqual(this.stepByStep, stepByStepHalfModel.stepByStep) && Intrinsics.areEqual(this.action, stepByStepHalfModel.action) && this.isComplete == stepByStepHalfModel.isComplete;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((((((this.close.hashCode() * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
        List<StepByStepItemModel> list = this.stepByStep;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.action.hashCode()) * 31;
        boolean z = this.isComplete;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode2 + r2;
    }

    public String toString() {
        return "StepByStepHalfModel(close=" + this.close + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", isComplete=" + this.isComplete + ')';
    }

    public StepByStepHalfModel(String str, ImageDefinition imageDefinition, Text text, DescriptionModel descriptionModel, List<StepByStepItemModel> list, ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(str, "close");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(descriptionModel, "description");
        Intrinsics.checkNotNullParameter(actionModel, AnalyticsConstants.ACTION);
        this.close = str;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = descriptionModel;
        this.stepByStep = list;
        this.action = actionModel;
        this.isComplete = z;
    }

    public final String getClose() {
        return this.close;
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

    public final List<StepByStepItemModel> getStepByStep() {
        return this.stepByStep;
    }

    public final void setStepByStep(List<StepByStepItemModel> list) {
        this.stepByStep = list;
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
