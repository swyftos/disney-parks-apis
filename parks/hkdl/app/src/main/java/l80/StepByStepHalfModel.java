package l80;

import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import g80.ActionModel;
import java.util.List;
import k80.StepByStepItemModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l80.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Ll80/g;", "", "", WalletWebAnalytics.STATUS_CLOSE, "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/Text;", "title", "Lg80/c;", APIConstants.JsonKeys.DESCRIPTION, "", "Lk80/c;", "stepByStep", "Lg80/a;", "action", "", "isComplete", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lg80/c;Ljava/util/List;Lg80/a;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "d", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setImageDefinition", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "f", "()Lcom/disney/wdpro/support/dashboard/Text;", "setTitle", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "Lg80/c;", "c", "()Lg80/c;", "setDescription", "(Lg80/c;)V", "Ljava/util/List;", "e", "()Ljava/util/List;", "setStepByStep", "(Ljava/util/List;)V", "Lg80/a;", "a", "()Lg80/a;", "setAction", "(Lg80/a;)V", "Z", "g", "()Z", "setComplete", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StepByStepHalfModel {
    private ActionModel action;
    private final String close;
    private g80.c description;
    private ImageDefinition imageDefinition;
    private boolean isComplete;
    private List<StepByStepItemModel> stepByStep;
    private Text title;

    public StepByStepHalfModel(String str, ImageDefinition imageDefinition, Text text, g80.c cVar, List<StepByStepItemModel> list, ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(str, WalletWebAnalytics.STATUS_CLOSE);
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(cVar, APIConstants.JsonKeys.DESCRIPTION);
        Intrinsics.checkNotNullParameter(actionModel, "action");
        this.close = str;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = cVar;
        this.stepByStep = list;
        this.action = actionModel;
        this.isComplete = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionModel getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getClose() {
        return this.close;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final g80.c getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public final List<StepByStepItemModel> e() {
        return this.stepByStep;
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

    public String toString() {
        return "StepByStepHalfModel(close=" + this.close + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", isComplete=" + this.isComplete + ")";
    }
}
