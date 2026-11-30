package com.disney.id.android.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003JV\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006&"}, d2 = {"Lcom/disney/id/android/model/AgeBandDetail;", "", "country", "", "minAge", "", "maxAge", "legalRequirements", "Lcom/disney/id/android/model/LegalRequirements;", "update", "Lcom/disney/id/android/model/UpdateFieldsConfig;", "create", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/id/android/model/LegalRequirements;Lcom/disney/id/android/model/UpdateFieldsConfig;Lcom/disney/id/android/model/UpdateFieldsConfig;)V", "getCountry", "()Ljava/lang/String;", "getMinAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxAge", "getLegalRequirements", "()Lcom/disney/id/android/model/LegalRequirements;", "getUpdate", "()Lcom/disney/id/android/model/UpdateFieldsConfig;", "getCreate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/id/android/model/LegalRequirements;Lcom/disney/id/android/model/UpdateFieldsConfig;Lcom/disney/id/android/model/UpdateFieldsConfig;)Lcom/disney/id/android/model/AgeBandDetail;", "equals", "", "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AgeBandDetail {
    public static final int $stable = 8;

    @SerializedName("country")
    private final String country;

    @SerializedName("CREATE")
    private final UpdateFieldsConfig create;

    @SerializedName("legalRequirements")
    private final LegalRequirements legalRequirements;

    @SerializedName("maxAge")
    private final Integer maxAge;

    @SerializedName("minAge")
    private final Integer minAge;

    @SerializedName("UPDATE")
    private final UpdateFieldsConfig update;

    public AgeBandDetail(String str, Integer num, Integer num2, LegalRequirements legalRequirements, UpdateFieldsConfig updateFieldsConfig, UpdateFieldsConfig updateFieldsConfig2) {
        this.country = str;
        this.minAge = num;
        this.maxAge = num2;
        this.legalRequirements = legalRequirements;
        this.update = updateFieldsConfig;
        this.create = updateFieldsConfig2;
    }

    public static /* synthetic */ AgeBandDetail copy$default(AgeBandDetail ageBandDetail, String str, Integer num, Integer num2, LegalRequirements legalRequirements, UpdateFieldsConfig updateFieldsConfig, UpdateFieldsConfig updateFieldsConfig2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ageBandDetail.country;
        }
        if ((i & 2) != 0) {
            num = ageBandDetail.minAge;
        }
        if ((i & 4) != 0) {
            num2 = ageBandDetail.maxAge;
        }
        if ((i & 8) != 0) {
            legalRequirements = ageBandDetail.legalRequirements;
        }
        if ((i & 16) != 0) {
            updateFieldsConfig = ageBandDetail.update;
        }
        if ((i & 32) != 0) {
            updateFieldsConfig2 = ageBandDetail.create;
        }
        UpdateFieldsConfig updateFieldsConfig3 = updateFieldsConfig;
        UpdateFieldsConfig updateFieldsConfig4 = updateFieldsConfig2;
        return ageBandDetail.copy(str, num, num2, legalRequirements, updateFieldsConfig3, updateFieldsConfig4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMinAge() {
        return this.minAge;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMaxAge() {
        return this.maxAge;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LegalRequirements getLegalRequirements() {
        return this.legalRequirements;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UpdateFieldsConfig getUpdate() {
        return this.update;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final UpdateFieldsConfig getCreate() {
        return this.create;
    }

    public final AgeBandDetail copy(String country, Integer minAge, Integer maxAge, LegalRequirements legalRequirements, UpdateFieldsConfig update, UpdateFieldsConfig create) {
        return new AgeBandDetail(country, minAge, maxAge, legalRequirements, update, create);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgeBandDetail)) {
            return false;
        }
        AgeBandDetail ageBandDetail = (AgeBandDetail) other;
        return Intrinsics.areEqual(this.country, ageBandDetail.country) && Intrinsics.areEqual(this.minAge, ageBandDetail.minAge) && Intrinsics.areEqual(this.maxAge, ageBandDetail.maxAge) && Intrinsics.areEqual(this.legalRequirements, ageBandDetail.legalRequirements) && Intrinsics.areEqual(this.update, ageBandDetail.update) && Intrinsics.areEqual(this.create, ageBandDetail.create);
    }

    public final String getCountry() {
        return this.country;
    }

    public final UpdateFieldsConfig getCreate() {
        return this.create;
    }

    public final LegalRequirements getLegalRequirements() {
        return this.legalRequirements;
    }

    public final Integer getMaxAge() {
        return this.maxAge;
    }

    public final Integer getMinAge() {
        return this.minAge;
    }

    public final UpdateFieldsConfig getUpdate() {
        return this.update;
    }

    public int hashCode() {
        String str = this.country;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.minAge;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxAge;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        LegalRequirements legalRequirements = this.legalRequirements;
        int iHashCode4 = (iHashCode3 + (legalRequirements == null ? 0 : legalRequirements.hashCode())) * 31;
        UpdateFieldsConfig updateFieldsConfig = this.update;
        int iHashCode5 = (iHashCode4 + (updateFieldsConfig == null ? 0 : updateFieldsConfig.hashCode())) * 31;
        UpdateFieldsConfig updateFieldsConfig2 = this.create;
        return iHashCode5 + (updateFieldsConfig2 != null ? updateFieldsConfig2.hashCode() : 0);
    }

    public String toString() {
        return "AgeBandDetail(country=" + this.country + ", minAge=" + this.minAge + ", maxAge=" + this.maxAge + ", legalRequirements=" + this.legalRequirements + ", update=" + this.update + ", create=" + this.create + ")";
    }
}
