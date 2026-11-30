package com.disney.wdpro.facility.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facility/dto/PreferenceGuestSelectionResponseDTO;", "", "preferenceSummaryList", "", "Lcom/disney/wdpro/facility/dto/PreferenceSummaryResponseDTO;", "<init>", "(Ljava/util/List;)V", "getPreferenceSummaryList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PreferenceGuestSelectionResponseDTO {

    @NotNull
    private final List<PreferenceSummaryResponseDTO> preferenceSummaryList;

    @JsonCreator
    public PreferenceGuestSelectionResponseDTO(@JsonProperty("preferenceSummaryList") @NotNull List<PreferenceSummaryResponseDTO> list) {
        Intrinsics.checkNotNullParameter(list, "preferenceSummaryList");
        this.preferenceSummaryList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceGuestSelectionResponseDTO copy$default(PreferenceGuestSelectionResponseDTO preferenceGuestSelectionResponseDTO, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = preferenceGuestSelectionResponseDTO.preferenceSummaryList;
        }
        return preferenceGuestSelectionResponseDTO.copy(list);
    }

    @NotNull
    public final List<PreferenceSummaryResponseDTO> component1() {
        return this.preferenceSummaryList;
    }

    @NotNull
    public final PreferenceGuestSelectionResponseDTO copy(@JsonProperty("preferenceSummaryList") @NotNull List<PreferenceSummaryResponseDTO> preferenceSummaryList) {
        Intrinsics.checkNotNullParameter(preferenceSummaryList, "preferenceSummaryList");
        return new PreferenceGuestSelectionResponseDTO(preferenceSummaryList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PreferenceGuestSelectionResponseDTO) && Intrinsics.areEqual(this.preferenceSummaryList, ((PreferenceGuestSelectionResponseDTO) other).preferenceSummaryList);
    }

    @NotNull
    public final List<PreferenceSummaryResponseDTO> getPreferenceSummaryList() {
        return this.preferenceSummaryList;
    }

    public int hashCode() {
        return this.preferenceSummaryList.hashCode();
    }

    @NotNull
    public String toString() {
        return "PreferenceGuestSelectionResponseDTO(preferenceSummaryList=" + this.preferenceSummaryList + ")";
    }
}
