package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0097\b\u0018\u0000 )2\u00020\u0001:\u0001)B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0013\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010!\u001a\u00020\"H\u0016J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003JA\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001e\u0010\b\u001a\u00020\t8\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018¨\u0006*"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "", "id", "", "code", "", ResortConfigurationModel.MB_DESC_KEY, "externalReferenceValue", "isSelected", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()J", "setId", "(J)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getExternalReferenceValue", "setExternalReferenceValue", "()Z", "setSelected", "(Z)V", "isNoneField", "toString", "setNoneField", "", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "copy", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class AccommodationProfile {

    @NotNull
    public static final String NONE = "None";

    @Nullable
    private String code;

    @Nullable
    private String description;

    @Nullable
    private String externalReferenceValue;
    private long id;

    @SerializedName("selected")
    private boolean isSelected;
    public static final int $stable = 8;

    public AccommodationProfile() {
        this(0L, null, null, null, false, 31, null);
    }

    public static /* synthetic */ AccommodationProfile copy$default(AccommodationProfile accommodationProfile, long j, String str, String str2, String str3, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            j = accommodationProfile.getId();
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = accommodationProfile.getCode();
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = accommodationProfile.getDescription();
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = accommodationProfile.getExternalReferenceValue();
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            z = accommodationProfile.getIsSelected();
        }
        return accommodationProfile.copy(j2, str4, str5, str6, z);
    }

    public final long component1() {
        return getId();
    }

    @Nullable
    public final String component2() {
        return getCode();
    }

    @Nullable
    public final String component3() {
        return getDescription();
    }

    @Nullable
    public final String component4() {
        return getExternalReferenceValue();
    }

    public final boolean component5() {
        return getIsSelected();
    }

    @NotNull
    public final AccommodationProfile copy(long id, @Nullable String code, @Nullable String description, @Nullable String externalReferenceValue, boolean isSelected) {
        return new AccommodationProfile(id, code, description, externalReferenceValue, isSelected);
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof AccommodationProfile) && getId() == ((AccommodationProfile) other).getId();
    }

    @Nullable
    public String getCode() {
        return this.code;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getExternalReferenceValue() {
        return this.externalReferenceValue;
    }

    public long getId() {
        return this.id;
    }

    public int hashCode() {
        return Long.hashCode(getId());
    }

    public boolean isNoneField() {
        return Intrinsics.areEqual(NONE, getDescription());
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public boolean getIsSelected() {
        return this.isSelected;
    }

    public void setCode(@Nullable String str) {
        this.code = str;
    }

    public void setDescription(@Nullable String str) {
        this.description = str;
    }

    public void setExternalReferenceValue(@Nullable String str) {
        this.externalReferenceValue = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setNoneField() {
        setDescription(NONE);
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    @NotNull
    public String toString() {
        String description = getDescription();
        return description == null ? "" : description;
    }

    public AccommodationProfile(long j, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z) {
        this.id = j;
        this.code = str;
        this.description = str2;
        this.externalReferenceValue = str3;
        this.isSelected = z;
    }

    public /* synthetic */ AccommodationProfile(long j, String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z);
    }
}
