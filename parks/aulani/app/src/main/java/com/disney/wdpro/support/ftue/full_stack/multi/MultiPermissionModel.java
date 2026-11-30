package com.disney.wdpro.support.ftue.full_stack.multi;

import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.DescriptionModel;
import com.disney.wdpro.support.util.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiPermissionModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0002\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003J\t\u0010'\u001a\u00020\u0010HÆ\u0003J\t\u0010(\u001a\u00020\u0010HÆ\u0003J_\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020\u00102\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiPermissionModel;", "", "gradient", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "Lcom/disney/wdpro/support/dashboard/Text;", "description", "Lcom/disney/wdpro/support/ftue/DescriptionModel;", "multiPermission", "", "Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiPermissionItemModel;", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/dashboard/CTA;", "isComplete", "", "areRequiredCompleted", "(Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/DescriptionModel;Ljava/util/List;Lcom/disney/wdpro/support/dashboard/CTA;ZZ)V", "getAction", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getAreRequiredCompleted", "()Z", "getDescription", "()Lcom/disney/wdpro/support/ftue/DescriptionModel;", "getGradient", "()Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getMultiPermission", "()Ljava/util/List;", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MultiPermissionModel {
    private final CTA action;
    private final boolean areRequiredCompleted;
    private final DescriptionModel description;
    private final GradientModel gradient;
    private final ImageDefinition imageDefinition;
    private final boolean isComplete;
    private final List<MultiPermissionItemModel> multiPermission;
    private final Text title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiPermissionModel copy$default(MultiPermissionModel multiPermissionModel, GradientModel gradientModel, ImageDefinition imageDefinition, Text text, DescriptionModel descriptionModel, List list, CTA cta, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            gradientModel = multiPermissionModel.gradient;
        }
        if ((i & 2) != 0) {
            imageDefinition = multiPermissionModel.imageDefinition;
        }
        if ((i & 4) != 0) {
            text = multiPermissionModel.title;
        }
        if ((i & 8) != 0) {
            descriptionModel = multiPermissionModel.description;
        }
        if ((i & 16) != 0) {
            list = multiPermissionModel.multiPermission;
        }
        if ((i & 32) != 0) {
            cta = multiPermissionModel.action;
        }
        if ((i & 64) != 0) {
            z = multiPermissionModel.isComplete;
        }
        if ((i & 128) != 0) {
            z2 = multiPermissionModel.areRequiredCompleted;
        }
        boolean z3 = z;
        boolean z4 = z2;
        List list2 = list;
        CTA cta2 = cta;
        return multiPermissionModel.copy(gradientModel, imageDefinition, text, descriptionModel, list2, cta2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GradientModel getGradient() {
        return this.gradient;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DescriptionModel getDescription() {
        return this.description;
    }

    public final List<MultiPermissionItemModel> component5() {
        return this.multiPermission;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CTA getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAreRequiredCompleted() {
        return this.areRequiredCompleted;
    }

    public final MultiPermissionModel copy(GradientModel gradient, ImageDefinition imageDefinition, Text title, DescriptionModel description, List<MultiPermissionItemModel> multiPermission, CTA action, boolean isComplete, boolean areRequiredCompleted) {
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(multiPermission, "multiPermission");
        Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
        return new MultiPermissionModel(gradient, imageDefinition, title, description, multiPermission, action, isComplete, areRequiredCompleted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPermissionModel)) {
            return false;
        }
        MultiPermissionModel multiPermissionModel = (MultiPermissionModel) other;
        return Intrinsics.areEqual(this.gradient, multiPermissionModel.gradient) && Intrinsics.areEqual(this.imageDefinition, multiPermissionModel.imageDefinition) && Intrinsics.areEqual(this.title, multiPermissionModel.title) && Intrinsics.areEqual(this.description, multiPermissionModel.description) && Intrinsics.areEqual(this.multiPermission, multiPermissionModel.multiPermission) && Intrinsics.areEqual(this.action, multiPermissionModel.action) && this.isComplete == multiPermissionModel.isComplete && this.areRequiredCompleted == multiPermissionModel.areRequiredCompleted;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((((((this.gradient.hashCode() * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.multiPermission.hashCode()) * 31) + this.action.hashCode()) * 31;
        boolean z = this.isComplete;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.areRequiredCompleted;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        return "MultiPermissionModel(gradient=" + this.gradient + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", description=" + this.description + ", multiPermission=" + this.multiPermission + ", action=" + this.action + ", isComplete=" + this.isComplete + ", areRequiredCompleted=" + this.areRequiredCompleted + ')';
    }

    public MultiPermissionModel(GradientModel gradientModel, ImageDefinition imageDefinition, Text text, DescriptionModel descriptionModel, List<MultiPermissionItemModel> list, CTA cta, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(gradientModel, "gradient");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(descriptionModel, "description");
        Intrinsics.checkNotNullParameter(list, "multiPermission");
        Intrinsics.checkNotNullParameter(cta, AnalyticsConstants.ACTION);
        this.gradient = gradientModel;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = descriptionModel;
        this.multiPermission = list;
        this.action = cta;
        this.isComplete = z;
        this.areRequiredCompleted = z2;
    }

    public final GradientModel getGradient() {
        return this.gradient;
    }

    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public final Text getTitle() {
        return this.title;
    }

    public final DescriptionModel getDescription() {
        return this.description;
    }

    public final List<MultiPermissionItemModel> getMultiPermission() {
        return this.multiPermission;
    }

    public final CTA getAction() {
        return this.action;
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public final boolean getAreRequiredCompleted() {
        return this.areRequiredCompleted;
    }
}
