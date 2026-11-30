package com.disney.wdpro.facility.dto.request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facility/dto/request/PreferenceRequestSelection;", "", "preferenceId", "", "preferenceDate", "preferenceOptionId", "healthPolicyExpirationDateTime", "preferenceBooleanValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getPreferenceId", "()Ljava/lang/String;", "getPreferenceDate", "getPreferenceOptionId", "getHealthPolicyExpirationDateTime", "getPreferenceBooleanValue", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PreferenceRequestSelection {

    @Nullable
    private final String healthPolicyExpirationDateTime;
    private final boolean preferenceBooleanValue;

    @Nullable
    private final String preferenceDate;

    @NotNull
    private final String preferenceId;

    @Nullable
    private final String preferenceOptionId;

    @JsonCreator
    public PreferenceRequestSelection(@JsonProperty("preferenceId") @NotNull String str, @JsonProperty("preferenceDate") @Nullable String str2, @JsonProperty("preferenceOptionId") @Nullable String str3, @JsonProperty("healthPolicyExpirationDateTime") @Nullable String str4, @JsonProperty("preferenceBooleanValue") boolean z) {
        Intrinsics.checkNotNullParameter(str, "preferenceId");
        this.preferenceId = str;
        this.preferenceDate = str2;
        this.preferenceOptionId = str3;
        this.healthPolicyExpirationDateTime = str4;
        this.preferenceBooleanValue = z;
    }

    public static /* synthetic */ PreferenceRequestSelection copy$default(PreferenceRequestSelection preferenceRequestSelection, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preferenceRequestSelection.preferenceId;
        }
        if ((i & 2) != 0) {
            str2 = preferenceRequestSelection.preferenceDate;
        }
        if ((i & 4) != 0) {
            str3 = preferenceRequestSelection.preferenceOptionId;
        }
        if ((i & 8) != 0) {
            str4 = preferenceRequestSelection.healthPolicyExpirationDateTime;
        }
        if ((i & 16) != 0) {
            z = preferenceRequestSelection.preferenceBooleanValue;
        }
        boolean z2 = z;
        String str5 = str3;
        return preferenceRequestSelection.copy(str, str2, str5, str4, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreferenceId() {
        return this.preferenceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreferenceDate() {
        return this.preferenceDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreferenceOptionId() {
        return this.preferenceOptionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHealthPolicyExpirationDateTime() {
        return this.healthPolicyExpirationDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPreferenceBooleanValue() {
        return this.preferenceBooleanValue;
    }

    @NotNull
    public final PreferenceRequestSelection copy(@JsonProperty("preferenceId") @NotNull String preferenceId, @JsonProperty("preferenceDate") @Nullable String preferenceDate, @JsonProperty("preferenceOptionId") @Nullable String preferenceOptionId, @JsonProperty("healthPolicyExpirationDateTime") @Nullable String healthPolicyExpirationDateTime, @JsonProperty("preferenceBooleanValue") boolean preferenceBooleanValue) {
        Intrinsics.checkNotNullParameter(preferenceId, "preferenceId");
        return new PreferenceRequestSelection(preferenceId, preferenceDate, preferenceOptionId, healthPolicyExpirationDateTime, preferenceBooleanValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceRequestSelection)) {
            return false;
        }
        PreferenceRequestSelection preferenceRequestSelection = (PreferenceRequestSelection) other;
        return Intrinsics.areEqual(this.preferenceId, preferenceRequestSelection.preferenceId) && Intrinsics.areEqual(this.preferenceDate, preferenceRequestSelection.preferenceDate) && Intrinsics.areEqual(this.preferenceOptionId, preferenceRequestSelection.preferenceOptionId) && Intrinsics.areEqual(this.healthPolicyExpirationDateTime, preferenceRequestSelection.healthPolicyExpirationDateTime) && this.preferenceBooleanValue == preferenceRequestSelection.preferenceBooleanValue;
    }

    @Nullable
    public final String getHealthPolicyExpirationDateTime() {
        return this.healthPolicyExpirationDateTime;
    }

    public final boolean getPreferenceBooleanValue() {
        return this.preferenceBooleanValue;
    }

    @Nullable
    public final String getPreferenceDate() {
        return this.preferenceDate;
    }

    @NotNull
    public final String getPreferenceId() {
        return this.preferenceId;
    }

    @Nullable
    public final String getPreferenceOptionId() {
        return this.preferenceOptionId;
    }

    public int hashCode() {
        int iHashCode = this.preferenceId.hashCode() * 31;
        String str = this.preferenceDate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.preferenceOptionId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.healthPolicyExpirationDateTime;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.preferenceBooleanValue);
    }

    @NotNull
    public String toString() {
        return "PreferenceRequestSelection(preferenceId=" + this.preferenceId + ", preferenceDate=" + this.preferenceDate + ", preferenceOptionId=" + this.preferenceOptionId + ", healthPolicyExpirationDateTime=" + this.healthPolicyExpirationDateTime + ", preferenceBooleanValue=" + this.preferenceBooleanValue + ")";
    }

    public /* synthetic */ PreferenceRequestSelection(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? false : z);
    }
}
