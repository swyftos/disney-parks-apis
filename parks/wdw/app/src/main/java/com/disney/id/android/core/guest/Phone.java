package com.disney.id.android.core.guest;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u001f\u001a\u00020\u0000H\u0000¢\u0006\u0002\b J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0086\u0001\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d¨\u00061"}, d2 = {"Lcom/disney/id/android/core/guest/Phone;", C4Constants.LogDomain.DEFAULT, "phoneGuid", C4Constants.LogDomain.DEFAULT, "type", "number", "internationalPrefix", "extension", "preferred", C4Constants.LogDomain.DEFAULT, "countryCode", "verified", "dateCreated", "Ljava/util/Date;", "dateLastModified", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)V", "getPhoneGuid", "()Ljava/lang/String;", "getType", "getNumber", "getInternationalPrefix", "getExtension", "getPreferred", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCountryCode", "getVerified", "getDateCreated", "()Ljava/util/Date;", "getDateLastModified", "copy", "copy$IdentitySDK_release", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)Lcom/disney/id/android/core/guest/Phone;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Phone {
    public static final int $stable = 8;

    @SerializedName("countryCode")
    @Nullable
    private final String countryCode;

    @SerializedName("dateCreated")
    @Nullable
    private final Date dateCreated;

    @SerializedName("dateLastModified")
    @Nullable
    private final Date dateLastModified;

    @SerializedName("extension")
    @Nullable
    private final String extension;

    @SerializedName("internationalPrefix")
    @Nullable
    private final String internationalPrefix;

    @SerializedName("number")
    @Nullable
    private final String number;

    @SerializedName("phoneGuid")
    @Nullable
    private final String phoneGuid;

    @SerializedName("preferred")
    @Nullable
    private final Boolean preferred;

    @SerializedName("type")
    @Nullable
    private final String type;

    @SerializedName("verified")
    @Nullable
    private final Boolean verified;

    public Phone(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable String str6, @Nullable Boolean bool2, @Nullable Date date, @Nullable Date date2) {
        this.phoneGuid = str;
        this.type = str2;
        this.number = str3;
        this.internationalPrefix = str4;
        this.extension = str5;
        this.preferred = bool;
        this.countryCode = str6;
        this.verified = bool2;
        this.dateCreated = date;
        this.dateLastModified = date2;
    }

    public static /* synthetic */ Phone copy$default(Phone phone, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Boolean bool2, Date date, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = phone.phoneGuid;
        }
        if ((i & 2) != 0) {
            str2 = phone.type;
        }
        if ((i & 4) != 0) {
            str3 = phone.number;
        }
        if ((i & 8) != 0) {
            str4 = phone.internationalPrefix;
        }
        if ((i & 16) != 0) {
            str5 = phone.extension;
        }
        if ((i & 32) != 0) {
            bool = phone.preferred;
        }
        if ((i & 64) != 0) {
            str6 = phone.countryCode;
        }
        if ((i & 128) != 0) {
            bool2 = phone.verified;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            date = phone.dateCreated;
        }
        if ((i & 512) != 0) {
            date2 = phone.dateLastModified;
        }
        Date date3 = date;
        Date date4 = date2;
        String str7 = str6;
        Boolean bool3 = bool2;
        String str8 = str5;
        Boolean bool4 = bool;
        return phone.copy(str, str2, str3, str4, str8, bool4, str7, bool3, date3, date4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhoneGuid() {
        return this.phoneGuid;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getPreferred() {
        return this.preferred;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getVerified() {
        return this.verified;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Date getDateCreated() {
        return this.dateCreated;
    }

    @NotNull
    public final Phone copy(@Nullable String phoneGuid, @Nullable String type, @Nullable String number, @Nullable String internationalPrefix, @Nullable String extension, @Nullable Boolean preferred, @Nullable String countryCode, @Nullable Boolean verified, @Nullable Date dateCreated, @Nullable Date dateLastModified) {
        return new Phone(phoneGuid, type, number, internationalPrefix, extension, preferred, countryCode, verified, dateCreated, dateLastModified);
    }

    @NotNull
    public final Phone copy$IdentitySDK_release() {
        String str = this.phoneGuid;
        String str2 = this.type;
        String str3 = this.number;
        String str4 = this.internationalPrefix;
        String str5 = this.extension;
        Boolean bool = this.preferred;
        String str6 = this.countryCode;
        Boolean bool2 = this.verified;
        Date date = this.dateCreated;
        Date date2 = (Date) (date != null ? date.clone() : null);
        Date date3 = this.dateLastModified;
        return new Phone(str, str2, str3, str4, str5, bool, str6, bool2, date2, (Date) (date3 != null ? date3.clone() : null));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Phone)) {
            return false;
        }
        Phone phone = (Phone) other;
        return Intrinsics.areEqual(this.phoneGuid, phone.phoneGuid) && Intrinsics.areEqual(this.type, phone.type) && Intrinsics.areEqual(this.number, phone.number) && Intrinsics.areEqual(this.internationalPrefix, phone.internationalPrefix) && Intrinsics.areEqual(this.extension, phone.extension) && Intrinsics.areEqual(this.preferred, phone.preferred) && Intrinsics.areEqual(this.countryCode, phone.countryCode) && Intrinsics.areEqual(this.verified, phone.verified) && Intrinsics.areEqual(this.dateCreated, phone.dateCreated) && Intrinsics.areEqual(this.dateLastModified, phone.dateLastModified);
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final Date getDateCreated() {
        return this.dateCreated;
    }

    @Nullable
    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    @Nullable
    public final String getExtension() {
        return this.extension;
    }

    @Nullable
    public final String getInternationalPrefix() {
        return this.internationalPrefix;
    }

    @Nullable
    public final String getNumber() {
        return this.number;
    }

    @Nullable
    public final String getPhoneGuid() {
        return this.phoneGuid;
    }

    @Nullable
    public final Boolean getPreferred() {
        return this.preferred;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final Boolean getVerified() {
        return this.verified;
    }

    public int hashCode() {
        String str = this.phoneGuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.number;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.internationalPrefix;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.extension;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.preferred;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.countryCode;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.verified;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Date date = this.dateCreated;
        int iHashCode9 = (iHashCode8 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.dateLastModified;
        return iHashCode9 + (date2 != null ? date2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Phone(phoneGuid=" + this.phoneGuid + ", type=" + this.type + ", number=" + this.number + ", internationalPrefix=" + this.internationalPrefix + ", extension=" + this.extension + ", preferred=" + this.preferred + ", countryCode=" + this.countryCode + ", verified=" + this.verified + ", dateCreated=" + this.dateCreated + ", dateLastModified=" + this.dateLastModified + ")";
    }
}
