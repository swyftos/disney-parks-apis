package com.disney.wdpro.support.ftue.full_stack.multi;

import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.DescriptionModel;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleModel;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiPermissionItemModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003JG\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010-\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00062"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiPermissionItemModel;", "", TtmlNode.ATTR_ID, "", "title", "Lcom/disney/wdpro/support/ftue/DescriptionModel;", "description", "Lcom/disney/wdpro/support/dashboard/Text;", "stepByStep", "Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/ftue/ActionModel;", "isComplete", "", "(Ljava/lang/String;Lcom/disney/wdpro/support/ftue/DescriptionModel;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;Lcom/disney/wdpro/support/ftue/ActionModel;Z)V", "getAction", "()Lcom/disney/wdpro/support/ftue/ActionModel;", "setAction", "(Lcom/disney/wdpro/support/ftue/ActionModel;)V", "getDescription", "()Lcom/disney/wdpro/support/dashboard/Text;", "setDescription", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "()Z", "setComplete", "(Z)V", "getStepByStep", "()Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", "setStepByStep", "(Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;)V", "getTitle", "()Lcom/disney/wdpro/support/ftue/DescriptionModel;", "setTitle", "(Lcom/disney/wdpro/support/ftue/DescriptionModel;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MultiPermissionItemModel {
    private ActionModel action;
    private Text description;
    private String id;
    private boolean isComplete;
    private StepByStepSingleModel stepByStep;
    private DescriptionModel title;

    public static /* synthetic */ MultiPermissionItemModel copy$default(MultiPermissionItemModel multiPermissionItemModel, String str, DescriptionModel descriptionModel, Text text, StepByStepSingleModel stepByStepSingleModel, ActionModel actionModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = multiPermissionItemModel.id;
        }
        if ((i & 2) != 0) {
            descriptionModel = multiPermissionItemModel.title;
        }
        if ((i & 4) != 0) {
            text = multiPermissionItemModel.description;
        }
        if ((i & 8) != 0) {
            stepByStepSingleModel = multiPermissionItemModel.stepByStep;
        }
        if ((i & 16) != 0) {
            actionModel = multiPermissionItemModel.action;
        }
        if ((i & 32) != 0) {
            z = multiPermissionItemModel.isComplete;
        }
        ActionModel actionModel2 = actionModel;
        boolean z2 = z;
        return multiPermissionItemModel.copy(str, descriptionModel, text, stepByStepSingleModel, actionModel2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DescriptionModel getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Text getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StepByStepSingleModel getStepByStep() {
        return this.stepByStep;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ActionModel getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    public final MultiPermissionItemModel copy(String id, DescriptionModel title, Text description, StepByStepSingleModel stepByStep, ActionModel action, boolean isComplete) {
        Intrinsics.checkNotNullParameter(id, TtmlNode.ATTR_ID);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
        return new MultiPermissionItemModel(id, title, description, stepByStep, action, isComplete);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPermissionItemModel)) {
            return false;
        }
        MultiPermissionItemModel multiPermissionItemModel = (MultiPermissionItemModel) other;
        return Intrinsics.areEqual(this.id, multiPermissionItemModel.id) && Intrinsics.areEqual(this.title, multiPermissionItemModel.title) && Intrinsics.areEqual(this.description, multiPermissionItemModel.description) && Intrinsics.areEqual(this.stepByStep, multiPermissionItemModel.stepByStep) && Intrinsics.areEqual(this.action, multiPermissionItemModel.action) && this.isComplete == multiPermissionItemModel.isComplete;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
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
        return "MultiPermissionItemModel(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", isComplete=" + this.isComplete + ')';
    }

    public MultiPermissionItemModel(String str, DescriptionModel descriptionModel, Text text, StepByStepSingleModel stepByStepSingleModel, ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(str, TtmlNode.ATTR_ID);
        Intrinsics.checkNotNullParameter(descriptionModel, "title");
        Intrinsics.checkNotNullParameter(text, "description");
        Intrinsics.checkNotNullParameter(actionModel, AnalyticsConstants.ACTION);
        this.id = str;
        this.title = descriptionModel;
        this.description = text;
        this.stepByStep = stepByStepSingleModel;
        this.action = actionModel;
        this.isComplete = z;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final DescriptionModel getTitle() {
        return this.title;
    }

    public final void setTitle(DescriptionModel descriptionModel) {
        Intrinsics.checkNotNullParameter(descriptionModel, "<set-?>");
        this.title = descriptionModel;
    }

    public final Text getDescription() {
        return this.description;
    }

    public final void setDescription(Text text) {
        Intrinsics.checkNotNullParameter(text, "<set-?>");
        this.description = text;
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
