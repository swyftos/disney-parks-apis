package com.disney.wdpro.profile_ui.identity.model;

import com.disney.wdpro.service.model.Phone;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u001f\u001a\u00020 J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0086\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d¨\u00062"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityPhone;", "", "phoneGuid", "", "type", "number", "internationalPrefix", "extension", "preferred", "", "countryCode", "verified", "dateCreated", "Ljava/util/Date;", "dateLastModified", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)V", "getPhoneGuid", "()Ljava/lang/String;", "getType", "getNumber", "getInternationalPrefix", "getExtension", "getPreferred", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCountryCode", "getVerified", "getDateCreated", "()Ljava/util/Date;", "getDateLastModified", "toPhone", "Lcom/disney/wdpro/service/model/Phone;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityPhone;", "equals", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityPhone {

    @Nullable
    private final String countryCode;

    @Nullable
    private final Date dateCreated;

    @Nullable
    private final Date dateLastModified;

    @Nullable
    private final String extension;

    @Nullable
    private final String internationalPrefix;

    @Nullable
    private final String number;

    @Nullable
    private final String phoneGuid;

    @Nullable
    private final Boolean preferred;

    @Nullable
    private final String type;

    @Nullable
    private final Boolean verified;

    public IdentityPhone(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable String str6, @Nullable Boolean bool2, @Nullable Date date, @Nullable Date date2) {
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

    public static /* synthetic */ IdentityPhone copy$default(IdentityPhone identityPhone, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Boolean bool2, Date date, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identityPhone.phoneGuid;
        }
        if ((i & 2) != 0) {
            str2 = identityPhone.type;
        }
        if ((i & 4) != 0) {
            str3 = identityPhone.number;
        }
        if ((i & 8) != 0) {
            str4 = identityPhone.internationalPrefix;
        }
        if ((i & 16) != 0) {
            str5 = identityPhone.extension;
        }
        if ((i & 32) != 0) {
            bool = identityPhone.preferred;
        }
        if ((i & 64) != 0) {
            str6 = identityPhone.countryCode;
        }
        if ((i & 128) != 0) {
            bool2 = identityPhone.verified;
        }
        if ((i & 256) != 0) {
            date = identityPhone.dateCreated;
        }
        if ((i & 512) != 0) {
            date2 = identityPhone.dateLastModified;
        }
        Date date3 = date;
        Date date4 = date2;
        String str7 = str6;
        Boolean bool3 = bool2;
        String str8 = str5;
        Boolean bool4 = bool;
        return identityPhone.copy(str, str2, str3, str4, str8, bool4, str7, bool3, date3, date4);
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
    public final IdentityPhone copy(@Nullable String phoneGuid, @Nullable String type, @Nullable String number, @Nullable String internationalPrefix, @Nullable String extension, @Nullable Boolean preferred, @Nullable String countryCode, @Nullable Boolean verified, @Nullable Date dateCreated, @Nullable Date dateLastModified) {
        return new IdentityPhone(phoneGuid, type, number, internationalPrefix, extension, preferred, countryCode, verified, dateCreated, dateLastModified);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityPhone)) {
            return false;
        }
        IdentityPhone identityPhone = (IdentityPhone) other;
        return Intrinsics.areEqual(this.phoneGuid, identityPhone.phoneGuid) && Intrinsics.areEqual(this.type, identityPhone.type) && Intrinsics.areEqual(this.number, identityPhone.number) && Intrinsics.areEqual(this.internationalPrefix, identityPhone.internationalPrefix) && Intrinsics.areEqual(this.extension, identityPhone.extension) && Intrinsics.areEqual(this.preferred, identityPhone.preferred) && Intrinsics.areEqual(this.countryCode, identityPhone.countryCode) && Intrinsics.areEqual(this.verified, identityPhone.verified) && Intrinsics.areEqual(this.dateCreated, identityPhone.dateCreated) && Intrinsics.areEqual(this.dateLastModified, identityPhone.dateLastModified);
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
    public final Phone toPhone() {
        Phone phone = new Phone(this.phoneGuid, this.number, this.type, this.preferred);
        phone.setInternationalPrefix(this.internationalPrefix);
        phone.setDateLastModified(this.dateLastModified);
        return phone;
    }

    @NotNull
    public String toString() {
        return "IdentityPhone(phoneGuid=" + this.phoneGuid + ", type=" + this.type + ", number=" + this.number + ", internationalPrefix=" + this.internationalPrefix + ", extension=" + this.extension + ", preferred=" + this.preferred + ", countryCode=" + this.countryCode + ", verified=" + this.verified + ", dateCreated=" + this.dateCreated + ", dateLastModified=" + this.dateLastModified + ")";
    }
}
