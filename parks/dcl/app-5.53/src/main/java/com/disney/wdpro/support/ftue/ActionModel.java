package com.disney.wdpro.support.ftue;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.dashboard.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/ftue/ActionModel;", "", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionIncomplete", "actionComplete", "<init>", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CTA;", "getActionIncomplete", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getActionComplete", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ActionModel {
    private final CTA actionComplete;
    private final CTA actionIncomplete;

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
        return "ActionModel(actionIncomplete=" + this.actionIncomplete + ", actionComplete=" + this.actionComplete + ")";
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
