package com.disney.wdpro.support.ftue.step_by_step;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.ftue.step_by_step.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/c;", "", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/Text;", CBSpecialEventsConstants.TITLE, "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "a", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/support/dashboard/Text;", "b", "()Lcom/disney/wdpro/support/dashboard/Text;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StepByStepItemModel {
    public static final int $stable = 8;

    @NotNull
    private final ImageDefinition imageDefinition;

    @NotNull
    private final Text title;

    public StepByStepItemModel(@NotNull ImageDefinition imageDefinition, @NotNull Text text) {
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, CBSpecialEventsConstants.TITLE);
        this.imageDefinition = imageDefinition;
        this.title = text;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepByStepItemModel)) {
            return false;
        }
        StepByStepItemModel stepByStepItemModel = (StepByStepItemModel) other;
        return Intrinsics.areEqual(this.imageDefinition, stepByStepItemModel.imageDefinition) && Intrinsics.areEqual(this.title, stepByStepItemModel.title);
    }

    public int hashCode() {
        return (this.imageDefinition.hashCode() * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "StepByStepItemModel(imageDefinition=" + this.imageDefinition + ", title=" + this.title + ")";
    }
}
