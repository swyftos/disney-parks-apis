package com.disney.wdpro.eservices_ui.folio.data.dto;

import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetailsData;", "", "folioDetails", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "<init>", "(Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "getFolioDetails", "()Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class FolioDetailsData {

    @NotNull
    private final FolioDetails folioDetails;

    @NotNull
    private final ResortItem resortItem;

    public FolioDetailsData(@NotNull FolioDetails folioDetails, @NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(folioDetails, "folioDetails");
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        this.folioDetails = folioDetails;
        this.resortItem = resortItem;
    }

    public static /* synthetic */ FolioDetailsData copy$default(FolioDetailsData folioDetailsData, FolioDetails folioDetails, ResortItem resortItem, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            folioDetails = folioDetailsData.getFolioDetails();
        }
        if ((i & 2) != 0) {
            resortItem = folioDetailsData.getResortItem();
        }
        return folioDetailsData.copy(folioDetails, resortItem);
    }

    @NotNull
    public final FolioDetails component1() {
        return getFolioDetails();
    }

    @NotNull
    public final ResortItem component2() {
        return getResortItem();
    }

    @NotNull
    public final FolioDetailsData copy(@NotNull FolioDetails folioDetails, @NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(folioDetails, "folioDetails");
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        return new FolioDetailsData(folioDetails, resortItem);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolioDetailsData)) {
            return false;
        }
        FolioDetailsData folioDetailsData = (FolioDetailsData) other;
        return Intrinsics.areEqual(getFolioDetails(), folioDetailsData.getFolioDetails()) && Intrinsics.areEqual(getResortItem(), folioDetailsData.getResortItem());
    }

    @NotNull
    public FolioDetails getFolioDetails() {
        return this.folioDetails;
    }

    @NotNull
    public ResortItem getResortItem() {
        return this.resortItem;
    }

    public int hashCode() {
        return (getFolioDetails().hashCode() * 31) + getResortItem().hashCode();
    }

    @NotNull
    public String toString() {
        return "FolioDetailsData(folioDetails=" + getFolioDetails() + ", resortItem=" + getResortItem() + ")";
    }
}
