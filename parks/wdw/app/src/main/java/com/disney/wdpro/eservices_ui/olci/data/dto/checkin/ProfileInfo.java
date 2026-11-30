package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0097\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u00105\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010'J°\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00122\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0006HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b#\u0010 R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0016X\u0097\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b\u0011\u0010'R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016X\u0097\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b\u0013\u0010'¨\u0006<"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ProfileInfo;", "", "code", "", ResortConfigurationModel.MB_DESC_KEY, "externalReferenceValue", "", "profileId", "profileType", "lastUpdateBy", "lastUpdateOn", "", "createdBy", "createdOn", "profileServiceDetail", "routing", "", "isActive", "", "isPriority", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCode", "()Ljava/lang/String;", "getDescription", "getExternalReferenceValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getProfileId", "getProfileType", "getLastUpdateBy", "getLastUpdateOn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCreatedBy", "getCreatedOn", "getProfileServiceDetail", "getRouting", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ProfileInfo;", "equals", "other", "hashCode", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ProfileInfo {
    public static final int $stable = 8;

    @Nullable
    private final String code;

    @Nullable
    private final String createdBy;

    @Nullable
    private final Long createdOn;

    @Nullable
    private final String description;

    @Nullable
    private final Integer externalReferenceValue;

    @SerializedName("active")
    @Nullable
    private final Boolean isActive;

    @SerializedName("priority")
    @Nullable
    private final Boolean isPriority;

    @Nullable
    private final String lastUpdateBy;

    @Nullable
    private final Long lastUpdateOn;

    @Nullable
    private final Integer profileId;

    @Nullable
    private final String profileServiceDetail;

    @Nullable
    private final String profileType;

    @Nullable
    private final List<String> routing;

    public ProfileInfo(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable String str3, @Nullable String str4, @Nullable Long l, @Nullable String str5, @Nullable Long l2, @Nullable String str6, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this.code = str;
        this.description = str2;
        this.externalReferenceValue = num;
        this.profileId = num2;
        this.profileType = str3;
        this.lastUpdateBy = str4;
        this.lastUpdateOn = l;
        this.createdBy = str5;
        this.createdOn = l2;
        this.profileServiceDetail = str6;
        this.routing = list;
        this.isActive = bool;
        this.isPriority = bool2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileInfo copy$default(ProfileInfo profileInfo, String str, String str2, Integer num, Integer num2, String str3, String str4, Long l, String str5, Long l2, String str6, List list, Boolean bool, Boolean bool2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = profileInfo.getCode();
        }
        if ((i & 2) != 0) {
            str2 = profileInfo.getDescription();
        }
        return profileInfo.copy(str, str2, (i & 4) != 0 ? profileInfo.getExternalReferenceValue() : num, (i & 8) != 0 ? profileInfo.getProfileId() : num2, (i & 16) != 0 ? profileInfo.getProfileType() : str3, (i & 32) != 0 ? profileInfo.getLastUpdateBy() : str4, (i & 64) != 0 ? profileInfo.getLastUpdateOn() : l, (i & Gestures.TYPE_LONG_PRESS) != 0 ? profileInfo.getCreatedBy() : str5, (i & 256) != 0 ? profileInfo.getCreatedOn() : l2, (i & 512) != 0 ? profileInfo.getProfileServiceDetail() : str6, (i & 1024) != 0 ? profileInfo.getRouting() : list, (i & 2048) != 0 ? profileInfo.getIsActive() : bool, (i & 4096) != 0 ? profileInfo.getIsPriority() : bool2);
    }

    @Nullable
    public final String component1() {
        return getCode();
    }

    @Nullable
    public final String component10() {
        return getProfileServiceDetail();
    }

    @Nullable
    public final List<String> component11() {
        return getRouting();
    }

    @Nullable
    public final Boolean component12() {
        return getIsActive();
    }

    @Nullable
    public final Boolean component13() {
        return getIsPriority();
    }

    @Nullable
    public final String component2() {
        return getDescription();
    }

    @Nullable
    public final Integer component3() {
        return getExternalReferenceValue();
    }

    @Nullable
    public final Integer component4() {
        return getProfileId();
    }

    @Nullable
    public final String component5() {
        return getProfileType();
    }

    @Nullable
    public final String component6() {
        return getLastUpdateBy();
    }

    @Nullable
    public final Long component7() {
        return getLastUpdateOn();
    }

    @Nullable
    public final String component8() {
        return getCreatedBy();
    }

    @Nullable
    public final Long component9() {
        return getCreatedOn();
    }

    @NotNull
    public final ProfileInfo copy(@Nullable String code, @Nullable String description, @Nullable Integer externalReferenceValue, @Nullable Integer profileId, @Nullable String profileType, @Nullable String lastUpdateBy, @Nullable Long lastUpdateOn, @Nullable String createdBy, @Nullable Long createdOn, @Nullable String profileServiceDetail, @Nullable List<String> routing, @Nullable Boolean isActive, @Nullable Boolean isPriority) {
        return new ProfileInfo(code, description, externalReferenceValue, profileId, profileType, lastUpdateBy, lastUpdateOn, createdBy, createdOn, profileServiceDetail, routing, isActive, isPriority);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileInfo)) {
            return false;
        }
        ProfileInfo profileInfo = (ProfileInfo) other;
        return Intrinsics.areEqual(getCode(), profileInfo.getCode()) && Intrinsics.areEqual(getDescription(), profileInfo.getDescription()) && Intrinsics.areEqual(getExternalReferenceValue(), profileInfo.getExternalReferenceValue()) && Intrinsics.areEqual(getProfileId(), profileInfo.getProfileId()) && Intrinsics.areEqual(getProfileType(), profileInfo.getProfileType()) && Intrinsics.areEqual(getLastUpdateBy(), profileInfo.getLastUpdateBy()) && Intrinsics.areEqual(getLastUpdateOn(), profileInfo.getLastUpdateOn()) && Intrinsics.areEqual(getCreatedBy(), profileInfo.getCreatedBy()) && Intrinsics.areEqual(getCreatedOn(), profileInfo.getCreatedOn()) && Intrinsics.areEqual(getProfileServiceDetail(), profileInfo.getProfileServiceDetail()) && Intrinsics.areEqual(getRouting(), profileInfo.getRouting()) && Intrinsics.areEqual(getIsActive(), profileInfo.getIsActive()) && Intrinsics.areEqual(getIsPriority(), profileInfo.getIsPriority());
    }

    @Nullable
    public String getCode() {
        return this.code;
    }

    @Nullable
    public String getCreatedBy() {
        return this.createdBy;
    }

    @Nullable
    public Long getCreatedOn() {
        return this.createdOn;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public Integer getExternalReferenceValue() {
        return this.externalReferenceValue;
    }

    @Nullable
    public String getLastUpdateBy() {
        return this.lastUpdateBy;
    }

    @Nullable
    public Long getLastUpdateOn() {
        return this.lastUpdateOn;
    }

    @Nullable
    public Integer getProfileId() {
        return this.profileId;
    }

    @Nullable
    public String getProfileServiceDetail() {
        return this.profileServiceDetail;
    }

    @Nullable
    public String getProfileType() {
        return this.profileType;
    }

    @Nullable
    public List<String> getRouting() {
        return this.routing;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((getCode() == null ? 0 : getCode().hashCode()) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getExternalReferenceValue() == null ? 0 : getExternalReferenceValue().hashCode())) * 31) + (getProfileId() == null ? 0 : getProfileId().hashCode())) * 31) + (getProfileType() == null ? 0 : getProfileType().hashCode())) * 31) + (getLastUpdateBy() == null ? 0 : getLastUpdateBy().hashCode())) * 31) + (getLastUpdateOn() == null ? 0 : getLastUpdateOn().hashCode())) * 31) + (getCreatedBy() == null ? 0 : getCreatedBy().hashCode())) * 31) + (getCreatedOn() == null ? 0 : getCreatedOn().hashCode())) * 31) + (getProfileServiceDetail() == null ? 0 : getProfileServiceDetail().hashCode())) * 31) + (getRouting() == null ? 0 : getRouting().hashCode())) * 31) + (getIsActive() == null ? 0 : getIsActive().hashCode())) * 31) + (getIsPriority() != null ? getIsPriority().hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: isActive, reason: from getter */
    public Boolean getIsActive() {
        return this.isActive;
    }

    @Nullable
    /* JADX INFO: renamed from: isPriority, reason: from getter */
    public Boolean getIsPriority() {
        return this.isPriority;
    }

    @NotNull
    public String toString() {
        return "ProfileInfo(code=" + getCode() + ", description=" + getDescription() + ", externalReferenceValue=" + getExternalReferenceValue() + ", profileId=" + getProfileId() + ", profileType=" + getProfileType() + ", lastUpdateBy=" + getLastUpdateBy() + ", lastUpdateOn=" + getLastUpdateOn() + ", createdBy=" + getCreatedBy() + ", createdOn=" + getCreatedOn() + ", profileServiceDetail=" + getProfileServiceDetail() + ", routing=" + getRouting() + ", isActive=" + getIsActive() + ", isPriority=" + getIsPriority() + ")";
    }
}
