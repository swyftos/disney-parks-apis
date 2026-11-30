package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionModel;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestModelWrapper;", "", "headerWithDescriptionModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionModel;", "specialRequestTypeModels", "", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeRecyclerModel;", "specialRequestContentDescription", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionModel;Ljava/util/List;Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;)V", "getHeaderWithDescriptionModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionModel;", "getSpecialRequestTypeModels", "()Ljava/util/List;", "getSpecialRequestContentDescription", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SpecialRequestModelWrapper {

    @NotNull
    private final HeaderWithDescriptionModel headerWithDescriptionModel;

    @NotNull
    private final SimpleTextRecyclerModel specialRequestContentDescription;

    @NotNull
    private final List<SpecialRequestTypeRecyclerModel> specialRequestTypeModels;

    public SpecialRequestModelWrapper(@NotNull HeaderWithDescriptionModel headerWithDescriptionModel, @NotNull List<SpecialRequestTypeRecyclerModel> list, @NotNull SimpleTextRecyclerModel simpleTextRecyclerModel) {
        Intrinsics.checkNotNullParameter(headerWithDescriptionModel, "headerWithDescriptionModel");
        Intrinsics.checkNotNullParameter(list, "specialRequestTypeModels");
        Intrinsics.checkNotNullParameter(simpleTextRecyclerModel, "specialRequestContentDescription");
        this.headerWithDescriptionModel = headerWithDescriptionModel;
        this.specialRequestTypeModels = list;
        this.specialRequestContentDescription = simpleTextRecyclerModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpecialRequestModelWrapper copy$default(SpecialRequestModelWrapper specialRequestModelWrapper, HeaderWithDescriptionModel headerWithDescriptionModel, List list, SimpleTextRecyclerModel simpleTextRecyclerModel, int i, Object obj) {
        if ((i & 1) != 0) {
            headerWithDescriptionModel = specialRequestModelWrapper.headerWithDescriptionModel;
        }
        if ((i & 2) != 0) {
            list = specialRequestModelWrapper.specialRequestTypeModels;
        }
        if ((i & 4) != 0) {
            simpleTextRecyclerModel = specialRequestModelWrapper.specialRequestContentDescription;
        }
        return specialRequestModelWrapper.copy(headerWithDescriptionModel, list, simpleTextRecyclerModel);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HeaderWithDescriptionModel getHeaderWithDescriptionModel() {
        return this.headerWithDescriptionModel;
    }

    @NotNull
    public final List<SpecialRequestTypeRecyclerModel> component2() {
        return this.specialRequestTypeModels;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SimpleTextRecyclerModel getSpecialRequestContentDescription() {
        return this.specialRequestContentDescription;
    }

    @NotNull
    public final SpecialRequestModelWrapper copy(@NotNull HeaderWithDescriptionModel headerWithDescriptionModel, @NotNull List<SpecialRequestTypeRecyclerModel> specialRequestTypeModels, @NotNull SimpleTextRecyclerModel specialRequestContentDescription) {
        Intrinsics.checkNotNullParameter(headerWithDescriptionModel, "headerWithDescriptionModel");
        Intrinsics.checkNotNullParameter(specialRequestTypeModels, "specialRequestTypeModels");
        Intrinsics.checkNotNullParameter(specialRequestContentDescription, "specialRequestContentDescription");
        return new SpecialRequestModelWrapper(headerWithDescriptionModel, specialRequestTypeModels, specialRequestContentDescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpecialRequestModelWrapper)) {
            return false;
        }
        SpecialRequestModelWrapper specialRequestModelWrapper = (SpecialRequestModelWrapper) other;
        return Intrinsics.areEqual(this.headerWithDescriptionModel, specialRequestModelWrapper.headerWithDescriptionModel) && Intrinsics.areEqual(this.specialRequestTypeModels, specialRequestModelWrapper.specialRequestTypeModels) && Intrinsics.areEqual(this.specialRequestContentDescription, specialRequestModelWrapper.specialRequestContentDescription);
    }

    @NotNull
    public final HeaderWithDescriptionModel getHeaderWithDescriptionModel() {
        return this.headerWithDescriptionModel;
    }

    @NotNull
    public final SimpleTextRecyclerModel getSpecialRequestContentDescription() {
        return this.specialRequestContentDescription;
    }

    @NotNull
    public final List<SpecialRequestTypeRecyclerModel> getSpecialRequestTypeModels() {
        return this.specialRequestTypeModels;
    }

    public int hashCode() {
        return (((this.headerWithDescriptionModel.hashCode() * 31) + this.specialRequestTypeModels.hashCode()) * 31) + this.specialRequestContentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "SpecialRequestModelWrapper(headerWithDescriptionModel=" + this.headerWithDescriptionModel + ", specialRequestTypeModels=" + this.specialRequestTypeModels + ", specialRequestContentDescription=" + this.specialRequestContentDescription + ")";
    }
}
