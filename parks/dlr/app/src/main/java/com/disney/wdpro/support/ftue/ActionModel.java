package com.disney.wdpro.support.ftue;

import com.disney.wdpro.support.dashboard.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.ftue.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/ftue/a;", "", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionIncomplete", "actionComplete", "<init>", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CTA;", "b", "()Lcom/disney/wdpro/support/dashboard/CTA;", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ActionModel {
    public static final int $stable = 8;

    @NotNull
    private final CTA actionComplete;

    @NotNull
    private final CTA actionIncomplete;

    public ActionModel(@NotNull CTA cta, @NotNull CTA cta2) {
        Intrinsics.checkNotNullParameter(cta, "actionIncomplete");
        Intrinsics.checkNotNullParameter(cta2, "actionComplete");
        this.actionIncomplete = cta;
        this.actionComplete = cta2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CTA getActionComplete() {
        return this.actionComplete;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final CTA getActionIncomplete() {
        return this.actionIncomplete;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "ActionModel(actionIncomplete=" + this.actionIncomplete + ", actionComplete=" + this.actionComplete + ")";
    }
}
