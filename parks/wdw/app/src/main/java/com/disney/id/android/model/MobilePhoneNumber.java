package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jn\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006*"}, d2 = {"Lcom/disney/id/android/model/MobilePhoneNumber;", C4Constants.LogDomain.DEFAULT, "internationalPrefix", C4Constants.LogDomain.DEFAULT, "countryCode", C4Constants.LogDomain.DEFAULT, "number", "verified", C4Constants.LogDomain.DEFAULT, "created", "lastModified", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "formattedAsE164", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInternationalPrefix", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCountryCode", "()Ljava/lang/String;", "getNumber", "getVerified", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCreated", "getLastModified", "getSource", "getFormattedAsE164", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/model/MobilePhoneNumber;", "equals", "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MobilePhoneNumber {
    public static final int $stable = 0;

    @SerializedName("countryCode")
    @Nullable
    private final String countryCode;

    @SerializedName("created")
    @Nullable
    private final String created;

    @SerializedName("formattedAsE164")
    @Nullable
    private final String formattedAsE164;

    @SerializedName("internationalPrefix")
    @Nullable
    private final Integer internationalPrefix;

    @SerializedName("lastModified")
    @Nullable
    private final String lastModified;

    @SerializedName("number")
    @Nullable
    private final String number;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE)
    @Nullable
    private final String source;

    @SerializedName("verified")
    @Nullable
    private final Boolean verified;

    public MobilePhoneNumber(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.internationalPrefix = num;
        this.countryCode = str;
        this.number = str2;
        this.verified = bool;
        this.created = str3;
        this.lastModified = str4;
        this.source = str5;
        this.formattedAsE164 = str6;
    }

    public static /* synthetic */ MobilePhoneNumber copy$default(MobilePhoneNumber mobilePhoneNumber, Integer num, String str, String str2, Boolean bool, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            num = mobilePhoneNumber.internationalPrefix;
        }
        if ((i & 2) != 0) {
            str = mobilePhoneNumber.countryCode;
        }
        if ((i & 4) != 0) {
            str2 = mobilePhoneNumber.number;
        }
        if ((i & 8) != 0) {
            bool = mobilePhoneNumber.verified;
        }
        if ((i & 16) != 0) {
            str3 = mobilePhoneNumber.created;
        }
        if ((i & 32) != 0) {
            str4 = mobilePhoneNumber.lastModified;
        }
        if ((i & 64) != 0) {
            str5 = mobilePhoneNumber.source;
        }
        if ((i & 128) != 0) {
            str6 = mobilePhoneNumber.formattedAsE164;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return mobilePhoneNumber.copy(num, str, str2, bool, str9, str10, str7, str8);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getVerified() {
        return this.verified;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLastModified() {
        return this.lastModified;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFormattedAsE164() {
        return this.formattedAsE164;
    }

    @NotNull
    public final MobilePhoneNumber copy(@Nullable Integer internationalPrefix, @Nullable String countryCode, @Nullable String number, @Nullable Boolean verified, @Nullable String created, @Nullable String lastModified, @Nullable String source, @Nullable String formattedAsE164) {
        return new MobilePhoneNumber(internationalPrefix, countryCode, number, verified, created, lastModified, source, formattedAsE164);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobilePhoneNumber)) {
            return false;
        }
        MobilePhoneNumber mobilePhoneNumber = (MobilePhoneNumber) other;
        return Intrinsics.areEqual(this.internationalPrefix, mobilePhoneNumber.internationalPrefix) && Intrinsics.areEqual(this.countryCode, mobilePhoneNumber.countryCode) && Intrinsics.areEqual(this.number, mobilePhoneNumber.number) && Intrinsics.areEqual(this.verified, mobilePhoneNumber.verified) && Intrinsics.areEqual(this.created, mobilePhoneNumber.created) && Intrinsics.areEqual(this.lastModified, mobilePhoneNumber.lastModified) && Intrinsics.areEqual(this.source, mobilePhoneNumber.source) && Intrinsics.areEqual(this.formattedAsE164, mobilePhoneNumber.formattedAsE164);
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    public final String getFormattedAsE164() {
        return this.formattedAsE164;
    }

    @Nullable
    public final Integer getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @Nullable
    public final String getLastModified() {
        return this.lastModified;
    }

    @Nullable
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    public final String getSource() {
        return this.source;
    }

    @Nullable
    public final Boolean getVerified() {
        return this.verified;
    }

    public int hashCode() {
        Integer num = this.internationalPrefix;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.countryCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.number;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.verified;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.created;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastModified;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.source;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.formattedAsE164;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MobilePhoneNumber(internationalPrefix=" + this.internationalPrefix + ", countryCode=" + this.countryCode + ", number=" + this.number + ", verified=" + this.verified + ", created=" + this.created + ", lastModified=" + this.lastModified + ", source=" + this.source + ", formattedAsE164=" + this.formattedAsE164 + ")";
    }
}
