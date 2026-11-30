package com.disney.wdpro.support.ftue.step_by_step;

import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepByStepItemModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepItemModel;", "", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "Lcom/disney/wdpro/support/dashboard/Text;", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;)V", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class StepByStepItemModel {
    private final ImageDefinition imageDefinition;
    private final Text title;

    public static /* synthetic */ StepByStepItemModel copy$default(StepByStepItemModel stepByStepItemModel, ImageDefinition imageDefinition, Text text, int i, Object obj) {
        if ((i & 1) != 0) {
            imageDefinition = stepByStepItemModel.imageDefinition;
        }
        if ((i & 2) != 0) {
            text = stepByStepItemModel.title;
        }
        return stepByStepItemModel.copy(imageDefinition, text);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    public final StepByStepItemModel copy(ImageDefinition imageDefinition, Text title) {
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(title, "title");
        return new StepByStepItemModel(imageDefinition, title);
    }

    public boolean equals(Object other) {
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

    public String toString() {
        return "StepByStepItemModel(imageDefinition=" + this.imageDefinition + ", title=" + this.title + ')';
    }

    public StepByStepItemModel(ImageDefinition imageDefinition, Text text) {
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        this.imageDefinition = imageDefinition;
        this.title = text;
    }

    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public final Text getTitle() {
        return this.title;
    }
}
