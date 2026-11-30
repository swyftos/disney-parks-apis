package u70;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.ActionModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v70.StepByStepHalfModel;

/* JADX INFO: renamed from: u70.h, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006:"}, d2 = {"Lu70/h;", "", "", "close", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/Text;", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/ftue/c;", "description", "Lv70/g;", "stepByStep", "Lcom/disney/wdpro/support/ftue/a;", "action", "", "isComplete", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/c;Lv70/g;Lcom/disney/wdpro/support/ftue/a;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "d", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "e", "()Lcom/disney/wdpro/support/dashboard/Text;", "setTitle", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "Lcom/disney/wdpro/support/ftue/c;", "c", "()Lcom/disney/wdpro/support/ftue/c;", "setDescription", "(Lcom/disney/wdpro/support/ftue/c;)V", "Lv70/g;", "getStepByStep", "()Lv70/g;", "setStepByStep", "(Lv70/g;)V", "Lcom/disney/wdpro/support/ftue/a;", "a", "()Lcom/disney/wdpro/support/ftue/a;", "setAction", "(Lcom/disney/wdpro/support/ftue/a;)V", "Z", "f", "()Z", "setComplete", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HalfStackModel {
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
    private StepByStepHalfModel stepByStep;

    @NotNull
    private Text title;

    public HalfStackModel(@NotNull String str, @NotNull ImageDefinition imageDefinition, @NotNull Text text, @NotNull com.disney.wdpro.support.ftue.c cVar, @Nullable StepByStepHalfModel stepByStepHalfModel, @NotNull ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(str, "close");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(cVar, "description");
        Intrinsics.checkNotNullParameter(actionModel, "action");
        this.close = str;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = cVar;
        this.stepByStep = stepByStepHalfModel;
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

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HalfStackModel)) {
            return false;
        }
        HalfStackModel halfStackModel = (HalfStackModel) other;
        return Intrinsics.areEqual(this.close, halfStackModel.close) && Intrinsics.areEqual(this.imageDefinition, halfStackModel.imageDefinition) && Intrinsics.areEqual(this.title, halfStackModel.title) && Intrinsics.areEqual(this.description, halfStackModel.description) && Intrinsics.areEqual(this.stepByStep, halfStackModel.stepByStep) && Intrinsics.areEqual(this.action, halfStackModel.action) && this.isComplete == halfStackModel.isComplete;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    public int hashCode() {
        int iHashCode = ((((((this.close.hashCode() * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
        StepByStepHalfModel stepByStepHalfModel = this.stepByStep;
        return ((((iHashCode + (stepByStepHalfModel == null ? 0 : stepByStepHalfModel.hashCode())) * 31) + this.action.hashCode()) * 31) + Boolean.hashCode(this.isComplete);
    }

    @NotNull
    public String toString() {
        return "HalfStackModel(close=" + this.close + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", isComplete=" + this.isComplete + ")";
    }
}
