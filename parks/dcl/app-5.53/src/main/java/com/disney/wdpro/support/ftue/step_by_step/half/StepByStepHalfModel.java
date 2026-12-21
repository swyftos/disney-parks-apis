package com.disney.wdpro.support.ftue.step_by_step.half;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.DescriptionModel;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepItemModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepByStepHalfModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00106\u001a\u0004\b\u0010\u00107\"\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfModel;", "", "", "close", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/Text;", "title", "Lcom/disney/wdpro/support/ftue/DescriptionModel;", "description", "", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepItemModel;", "stepByStep", "Lcom/disney/wdpro/support/ftue/ActionModel;", "action", "", "isComplete", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/DescriptionModel;Ljava/util/List;Lcom/disney/wdpro/support/ftue/ActionModel;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getClose", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "setTitle", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "Lcom/disney/wdpro/support/ftue/DescriptionModel;", "getDescription", "()Lcom/disney/wdpro/support/ftue/DescriptionModel;", "setDescription", "(Lcom/disney/wdpro/support/ftue/DescriptionModel;)V", "Ljava/util/List;", "getStepByStep", "()Ljava/util/List;", "setStepByStep", "(Ljava/util/List;)V", "Lcom/disney/wdpro/support/ftue/ActionModel;", "getAction", "()Lcom/disney/wdpro/support/ftue/ActionModel;", "setAction", "(Lcom/disney/wdpro/support/ftue/ActionModel;)V", "Z", "()Z", "setComplete", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class StepByStepHalfModel {
    private ActionModel action;
    private final String close;
    private DescriptionModel description;
    private ImageDefinition imageDefinition;
    private boolean isComplete;
    private List<StepByStepItemModel> stepByStep;
    private Text title;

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
        return "StepByStepHalfModel(close=" + this.close + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", isComplete=" + this.isComplete + ")";
    }

    public StepByStepHalfModel(String str, ImageDefinition imageDefinition, Text text, DescriptionModel descriptionModel, List<StepByStepItemModel> list, ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(str, "close");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(descriptionModel, "description");
        Intrinsics.checkNotNullParameter(actionModel, "action");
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

    public final Text getTitle() {
        return this.title;
    }

    public final DescriptionModel getDescription() {
        return this.description;
    }

    public final List<StepByStepItemModel> getStepByStep() {
        return this.stepByStep;
    }

    public final ActionModel getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: isComplete, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }
}
