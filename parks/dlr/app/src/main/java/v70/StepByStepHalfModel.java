package v70;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepItemModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: v70.g, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lv70/g;", "", "", "close", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/Text;", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/ftue/c;", "description", "", "Lcom/disney/wdpro/support/ftue/step_by_step/c;", "stepByStep", "Lcom/disney/wdpro/support/ftue/a;", "action", "", "isComplete", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/c;Ljava/util/List;Lcom/disney/wdpro/support/ftue/a;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "d", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "f", "()Lcom/disney/wdpro/support/dashboard/Text;", "setTitle", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "Lcom/disney/wdpro/support/ftue/c;", "c", "()Lcom/disney/wdpro/support/ftue/c;", "setDescription", "(Lcom/disney/wdpro/support/ftue/c;)V", "Ljava/util/List;", "e", "()Ljava/util/List;", "setStepByStep", "(Ljava/util/List;)V", "Lcom/disney/wdpro/support/ftue/a;", "a", "()Lcom/disney/wdpro/support/ftue/a;", "setAction", "(Lcom/disney/wdpro/support/ftue/a;)V", "Z", "g", "()Z", "setComplete", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StepByStepHalfModel {
    public static final int $stable = 8;

    @NotNull
    private ActionModel action;

    @NotNull
    private final String close;

    @NotNull
    private com.disney.wdpro.support.ftue.c description;

    @NotNull
    private ImageDefinition imageDefinition;
    private boolean isComplete;

    @Nullable
    private List<StepByStepItemModel> stepByStep;

    @NotNull
    private Text title;

    public StepByStepHalfModel(@NotNull String str, @NotNull ImageDefinition imageDefinition, @NotNull Text text, @NotNull com.disney.wdpro.support.ftue.c cVar, @Nullable List<StepByStepItemModel> list, @NotNull ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(str, "close");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(cVar, "description");
        Intrinsics.checkNotNullParameter(actionModel, "action");
        this.close = str;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = cVar;
        this.stepByStep = list;
        this.action = actionModel;
        this.isComplete = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionModel getAction() {
        return this.action;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getClose() {
        return this.close;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final com.disney.wdpro.support.ftue.c getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Nullable
    public final List<StepByStepItemModel> e() {
        return this.stepByStep;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepByStepHalfModel)) {
            return false;
        }
        StepByStepHalfModel stepByStepHalfModel = (StepByStepHalfModel) other;
        return Intrinsics.areEqual(this.close, stepByStepHalfModel.close) && Intrinsics.areEqual(this.imageDefinition, stepByStepHalfModel.imageDefinition) && Intrinsics.areEqual(this.title, stepByStepHalfModel.title) && Intrinsics.areEqual(this.description, stepByStepHalfModel.description) && Intrinsics.areEqual(this.stepByStep, stepByStepHalfModel.stepByStep) && Intrinsics.areEqual(this.action, stepByStepHalfModel.action) && this.isComplete == stepByStepHalfModel.isComplete;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    public int hashCode() {
        int iHashCode = ((((((this.close.hashCode() * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
        List<StepByStepItemModel> list = this.stepByStep;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.action.hashCode()) * 31) + Boolean.hashCode(this.isComplete);
    }

    @NotNull
    public String toString() {
        return "StepByStepHalfModel(close=" + this.close + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", isComplete=" + this.isComplete + ")";
    }
}
