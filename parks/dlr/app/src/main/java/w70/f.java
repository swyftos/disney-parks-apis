package w70;

import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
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

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00064"}, d2 = {"Lw70/f;", "", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "gradient", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/Text;", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/ftue/c;", "description", "", "Lcom/disney/wdpro/support/ftue/step_by_step/c;", "steps", "Lcom/disney/wdpro/support/ftue/a;", "action", "", "isComplete", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/c;Ljava/util/List;Lcom/disney/wdpro/support/ftue/a;Z)V", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "c", "()Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "d", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "f", "()Lcom/disney/wdpro/support/dashboard/Text;", "setTitle", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "Lcom/disney/wdpro/support/ftue/c;", "b", "()Lcom/disney/wdpro/support/ftue/c;", "setDescription", "(Lcom/disney/wdpro/support/ftue/c;)V", "Ljava/util/List;", "e", "()Ljava/util/List;", "setSteps", "(Ljava/util/List;)V", "Lcom/disney/wdpro/support/ftue/a;", "a", "()Lcom/disney/wdpro/support/ftue/a;", "setAction", "(Lcom/disney/wdpro/support/ftue/a;)V", "Z", "g", "()Z", "setComplete", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {
    public static final int $stable = 8;

    @NotNull
    private ActionModel action;

    @NotNull
    private com.disney.wdpro.support.ftue.c description;

    @NotNull
    private final GradientModel gradient;

    @NotNull
    private ImageDefinition imageDefinition;
    private boolean isComplete;

    @Nullable
    private List<StepByStepItemModel> steps;

    @NotNull
    private Text title;

    public f(@NotNull GradientModel gradientModel, @NotNull ImageDefinition imageDefinition, @NotNull Text text, @NotNull com.disney.wdpro.support.ftue.c cVar, @Nullable List<StepByStepItemModel> list, @NotNull ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(gradientModel, "gradient");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(cVar, "description");
        Intrinsics.checkNotNullParameter(actionModel, "action");
        this.gradient = gradientModel;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = cVar;
        this.steps = list;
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
    public final com.disney.wdpro.support.ftue.c getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final GradientModel getGradient() {
        return this.gradient;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Nullable
    public final List<StepByStepItemModel> e() {
        return this.steps;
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
}
