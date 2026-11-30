package com.disney.wdpro.facility.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facility/dto/PreferenceSummaryResponseDTO;", "", "preferenceId", "", "<init>", "(Ljava/lang/String;)V", "getPreferenceId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PreferenceSummaryResponseDTO {

    @NotNull
    private final String preferenceId;

    @JsonCreator
    public PreferenceSummaryResponseDTO(@JsonProperty("preferenceId") @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "preferenceId");
        this.preferenceId = str;
    }

    public static /* synthetic */ PreferenceSummaryResponseDTO copy$default(PreferenceSummaryResponseDTO preferenceSummaryResponseDTO, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preferenceSummaryResponseDTO.preferenceId;
        }
        return preferenceSummaryResponseDTO.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreferenceId() {
        return this.preferenceId;
    }

    @NotNull
    public final PreferenceSummaryResponseDTO copy(@JsonProperty("preferenceId") @NotNull String preferenceId) {
        Intrinsics.checkNotNullParameter(preferenceId, "preferenceId");
        return new PreferenceSummaryResponseDTO(preferenceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PreferenceSummaryResponseDTO) && Intrinsics.areEqual(this.preferenceId, ((PreferenceSummaryResponseDTO) other).preferenceId);
    }

    @NotNull
    public final String getPreferenceId() {
        return this.preferenceId;
    }

    public int hashCode() {
        return this.preferenceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PreferenceSummaryResponseDTO(preferenceId=" + this.preferenceId + ")";
    }
}
