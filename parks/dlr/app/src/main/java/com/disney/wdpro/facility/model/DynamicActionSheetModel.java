package com.disney.wdpro.facility.model;

import com.disney.wdpro.facility.feature.dashsecure.CtaDTO;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facility/model/DynamicActionSheetModel;", "Ljava/io/Serializable;", "items", "", "Lcom/disney/wdpro/facility/model/DynamicActionSheetItem;", "closeCta", "Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;)V", "getItems", "()Ljava/util/List;", "getCloseCta", "()Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DynamicActionSheetModel implements Serializable {

    @Nullable
    private final CtaDTO closeCta;

    @Nullable
    private final List<DynamicActionSheetItem> items;

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicActionSheetModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DynamicActionSheetModel copy$default(DynamicActionSheetModel dynamicActionSheetModel, List list, CtaDTO ctaDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dynamicActionSheetModel.items;
        }
        if ((i & 2) != 0) {
            ctaDTO = dynamicActionSheetModel.closeCta;
        }
        return dynamicActionSheetModel.copy(list, ctaDTO);
    }

    @Nullable
    public final List<DynamicActionSheetItem> component1() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CtaDTO getCloseCta() {
        return this.closeCta;
    }

    @NotNull
    public final DynamicActionSheetModel copy(@Nullable List<? extends DynamicActionSheetItem> items, @Nullable CtaDTO closeCta) {
        return new DynamicActionSheetModel(items, closeCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicActionSheetModel)) {
            return false;
        }
        DynamicActionSheetModel dynamicActionSheetModel = (DynamicActionSheetModel) other;
        return Intrinsics.areEqual(this.items, dynamicActionSheetModel.items) && Intrinsics.areEqual(this.closeCta, dynamicActionSheetModel.closeCta);
    }

    @Nullable
    public final CtaDTO getCloseCta() {
        return this.closeCta;
    }

    @Nullable
    public final List<DynamicActionSheetItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        List<DynamicActionSheetItem> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        CtaDTO ctaDTO = this.closeCta;
        return iHashCode + (ctaDTO != null ? ctaDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DynamicActionSheetModel(items=" + this.items + ", closeCta=" + this.closeCta + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicActionSheetModel(@Nullable List<? extends DynamicActionSheetItem> list, @Nullable CtaDTO ctaDTO) {
        this.items = list;
        this.closeCta = ctaDTO;
    }

    public /* synthetic */ DynamicActionSheetModel(List list, CtaDTO ctaDTO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : ctaDTO);
    }
}
