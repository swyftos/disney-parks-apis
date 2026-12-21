package com.disney.wdpro.service.model;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Date;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Phone.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 #2\u00020\u0001:\u0001#B#\b\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006B-\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\rR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\b\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\rR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\r¨\u0006$"}, d2 = {"Lcom/disney/wdpro/service/model/Phone;", "Ljava/io/Serializable;", "phoneId", "", FeatureFlag.PROPERTIES_TYPE_NUMBER, "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "phoneGuid", "isPreferred", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "countryCode", "getCountryCode", "()Ljava/lang/String;", "setCountryCode", "(Ljava/lang/String;)V", "dateLastModified", "Ljava/util/Date;", "getDateLastModified", "()Ljava/util/Date;", "setDateLastModified", "(Ljava/util/Date;)V", FeatureFlag.ID, "getId", "internationalNumberWithPrefix", "getInternationalNumberWithPrefix", "internationalPrefix", "getInternationalPrefix", "setInternationalPrefix", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNumber", "getPhoneGuid", "getPhoneId$profile_services_release", "getType", "Companion", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Phone implements Serializable {
    public static final String TYPE_HOME = "NIGHT";
    public static final String TYPE_MOBILE = "MOBILE";
    private String countryCode;
    private Date dateLastModified;
    private String internationalPrefix;
    private final Boolean isPreferred;
    private final String number;
    private final String phoneGuid;

    @SerializedName(FeatureFlag.ID)
    private final String phoneId;
    private final String type;

    public Phone(String str, String str2, String str3, Boolean bool) {
        this.phoneGuid = str;
        this.number = str2;
        this.type = str3;
        this.isPreferred = bool;
    }

    public final String getNumber() {
        return this.number;
    }

    public final String getPhoneGuid() {
        return this.phoneGuid;
    }

    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: isPreferred, reason: from getter */
    public final Boolean getIsPreferred() {
        return this.isPreferred;
    }

    /* JADX INFO: renamed from: getPhoneId$profile_services_release, reason: from getter */
    public final String getPhoneId() {
        return this.phoneId;
    }

    public final String getInternationalPrefix() {
        return this.internationalPrefix;
    }

    public final void setInternationalPrefix(String str) {
        this.internationalPrefix = str;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    public final void setDateLastModified(Date date) {
        this.dateLastModified = date;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "this was added to keep backward compatibility, we should delete this constructor.")
    public Phone(String str, String str2, String str3) {
        this(str, str2, str3, Boolean.TRUE);
        Intrinsics.checkNotNullParameter(str2, FeatureFlag.PROPERTIES_TYPE_NUMBER);
    }

    public final String getId() {
        String str = this.phoneGuid;
        if (str != null) {
            return str;
        }
        String str2 = this.phoneId;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public final String getInternationalNumberWithPrefix() {
        String str = this.internationalPrefix;
        if (str == null || str.length() == 0) {
            return this.number;
        }
        return this.internationalPrefix + this.number;
    }
}
