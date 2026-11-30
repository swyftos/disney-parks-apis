package com.disney.wdpro.support.ftue;

import com.disney.wdpro.support.dashboard.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/ftue/ActionModel;", "", "actionIncomplete", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionComplete", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;)V", "getActionComplete", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getActionIncomplete", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ActionModel {
    private final CTA actionComplete;
    private final CTA actionIncomplete;

    public static /* synthetic */ ActionModel copy$default(ActionModel actionModel, CTA cta, CTA cta2, int i, Object obj) {
        if ((i & 1) != 0) {
            cta = actionModel.actionIncomplete;
        }
        if ((i & 2) != 0) {
            cta2 = actionModel.actionComplete;
        }
        return actionModel.copy(cta, cta2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CTA getActionIncomplete() {
        return this.actionIncomplete;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getActionComplete() {
        return this.actionComplete;
    }

    public final ActionModel copy(CTA actionIncomplete, CTA actionComplete) {
        Intrinsics.checkNotNullParameter(actionIncomplete, "actionIncomplete");
        Intrinsics.checkNotNullParameter(actionComplete, "actionComplete");
        return new ActionModel(actionIncomplete, actionComplete);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionModel)) {
            return false;
        }
        ActionModel actionModel = (ActionModel) other;
        return Intrinsics.areEqual(this.actionIncomplete, actionModel.actionIncomplete) && Intrinsics.areEqual(this.actionComplete, actionModel.actionComplete);
    }

    public int hashCode() {
        return (this.actionIncomplete.hashCode() * 31) + this.actionComplete.hashCode();
    }

    public String toString() {
        return "ActionModel(actionIncomplete=" + this.actionIncomplete + ", actionComplete=" + this.actionComplete + ')';
    }

    public ActionModel(CTA cta, CTA cta2) {
        Intrinsics.checkNotNullParameter(cta, "actionIncomplete");
        Intrinsics.checkNotNullParameter(cta2, "actionComplete");
        this.actionIncomplete = cta;
        this.actionComplete = cta2;
    }

    public final CTA getActionIncomplete() {
        return this.actionIncomplete;
    }

    public final CTA getActionComplete() {
        return this.actionComplete;
    }
}
