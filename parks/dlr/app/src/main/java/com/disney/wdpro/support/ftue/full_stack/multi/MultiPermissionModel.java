package com.disney.wdpro.support.ftue.full_stack.multi;

import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.ftue.full_stack.multi.h, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b2\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/h;", "", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "gradient", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/Text;", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/ftue/c;", "description", "", "Lcom/disney/wdpro/support/ftue/full_stack/multi/g;", "multiPermission", "Lcom/disney/wdpro/support/dashboard/CTA;", "action", "", "isComplete", "areRequiredCompleted", "<init>", "(Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/ftue/c;Ljava/util/List;Lcom/disney/wdpro/support/dashboard/CTA;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "d", "()Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "e", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/support/dashboard/Text;", "g", "()Lcom/disney/wdpro/support/dashboard/Text;", "Lcom/disney/wdpro/support/ftue/c;", "c", "()Lcom/disney/wdpro/support/ftue/c;", "Ljava/util/List;", "f", "()Ljava/util/List;", "Lcom/disney/wdpro/support/dashboard/CTA;", "a", "()Lcom/disney/wdpro/support/dashboard/CTA;", "Z", "h", "()Z", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MultiPermissionModel {
    public static final int $stable = 8;

    @NotNull
    private final CTA action;
    private final boolean areRequiredCompleted;

    @NotNull
    private final com.disney.wdpro.support.ftue.c description;

    @NotNull
    private final GradientModel gradient;

    @NotNull
    private final ImageDefinition imageDefinition;
    private final boolean isComplete;

    @NotNull
    private final List<MultiPermissionItemModel> multiPermission;

    @NotNull
    private final Text title;

    public MultiPermissionModel(@NotNull GradientModel gradientModel, @NotNull ImageDefinition imageDefinition, @NotNull Text text, @NotNull com.disney.wdpro.support.ftue.c cVar, @NotNull List<MultiPermissionItemModel> list, @NotNull CTA cta, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(gradientModel, "gradient");
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(cVar, "description");
        Intrinsics.checkNotNullParameter(list, "multiPermission");
        Intrinsics.checkNotNullParameter(cta, "action");
        this.gradient = gradientModel;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.description = cVar;
        this.multiPermission = list;
        this.action = cta;
        this.isComplete = z;
        this.areRequiredCompleted = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CTA getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getAreRequiredCompleted() {
        return this.areRequiredCompleted;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final com.disney.wdpro.support.ftue.c getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final GradientModel getGradient() {
        return this.gradient;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPermissionModel)) {
            return false;
        }
        MultiPermissionModel multiPermissionModel = (MultiPermissionModel) other;
        return Intrinsics.areEqual(this.gradient, multiPermissionModel.gradient) && Intrinsics.areEqual(this.imageDefinition, multiPermissionModel.imageDefinition) && Intrinsics.areEqual(this.title, multiPermissionModel.title) && Intrinsics.areEqual(this.description, multiPermissionModel.description) && Intrinsics.areEqual(this.multiPermission, multiPermissionModel.multiPermission) && Intrinsics.areEqual(this.action, multiPermissionModel.action) && this.isComplete == multiPermissionModel.isComplete && this.areRequiredCompleted == multiPermissionModel.areRequiredCompleted;
    }

    @NotNull
    public final List<MultiPermissionItemModel> f() {
        return this.multiPermission;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    public int hashCode() {
        return (((((((((((((this.gradient.hashCode() * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.multiPermission.hashCode()) * 31) + this.action.hashCode()) * 31) + Boolean.hashCode(this.isComplete)) * 31) + Boolean.hashCode(this.areRequiredCompleted);
    }

    @NotNull
    public String toString() {
        return "MultiPermissionModel(gradient=" + this.gradient + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", description=" + this.description + ", multiPermission=" + this.multiPermission + ", action=" + this.action + ", isComplete=" + this.isComplete + ", areRequiredCompleted=" + this.areRequiredCompleted + ")";
    }
}
