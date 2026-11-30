package h80;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.support.dashboard.Text;
import g80.ActionModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h80.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00065"}, d2 = {"Lh80/g;", "", "", "id", "Lg80/c;", "title", "Lcom/disney/wdpro/support/dashboard/Text;", APIConstants.JsonKeys.DESCRIPTION, "Lm80/f;", "stepByStep", "Lg80/a;", "action", "", "isComplete", "<init>", "(Ljava/lang/String;Lg80/c;Lcom/disney/wdpro/support/dashboard/Text;Lm80/f;Lg80/a;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "setId", "(Ljava/lang/String;)V", "Lg80/c;", "d", "()Lg80/c;", "setTitle", "(Lg80/c;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "b", "()Lcom/disney/wdpro/support/dashboard/Text;", "setDescription", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "Lm80/f;", "getStepByStep", "()Lm80/f;", "setStepByStep", "(Lm80/f;)V", "Lg80/a;", "a", "()Lg80/a;", "setAction", "(Lg80/a;)V", "Z", "e", "()Z", "setComplete", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MultiPermissionItemModel {
    private ActionModel action;
    private Text description;
    private String id;
    private boolean isComplete;
    private m80.f stepByStep;
    private g80.c title;

    public MultiPermissionItemModel(String str, g80.c cVar, Text text, m80.f fVar, ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(cVar, "title");
        Intrinsics.checkNotNullParameter(text, APIConstants.JsonKeys.DESCRIPTION);
        Intrinsics.checkNotNullParameter(actionModel, "action");
        this.id = str;
        this.title = cVar;
        this.description = text;
        this.stepByStep = fVar;
        this.action = actionModel;
        this.isComplete = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionModel getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Text getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final g80.c getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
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

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
        m80.f fVar = this.stepByStep;
        return ((((iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31) + this.action.hashCode()) * 31) + Boolean.hashCode(this.isComplete);
    }

    public String toString() {
        return "MultiPermissionItemModel(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", isComplete=" + this.isComplete + ")";
    }
}
