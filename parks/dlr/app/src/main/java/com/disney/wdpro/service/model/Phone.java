package com.disney.wdpro.service.model;

import com.disney.wdpro.service.business.UserApiClientImpl;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Date;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 $2\u00020\u0001:\u0001$B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB%\b\u0017\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0006\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b!\u0010\rR\u0013\u0010\"\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b#\u0010\r¨\u0006%"}, d2 = {"Lcom/disney/wdpro/service/model/Phone;", "Ljava/io/Serializable;", "phoneGuid", "", "number", "type", "isPreferred", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "phoneId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPhoneGuid", "()Ljava/lang/String;", "getNumber", "getType", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPhoneId$profile_services_release", "internationalPrefix", "getInternationalPrefix", "setInternationalPrefix", "(Ljava/lang/String;)V", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "getCountryCode", "setCountryCode", "dateLastModified", "Ljava/util/Date;", "getDateLastModified", "()Ljava/util/Date;", "setDateLastModified", "(Ljava/util/Date;)V", "id", "getId", "internationalNumberWithPrefix", "getInternationalNumberWithPrefix", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Phone implements Serializable {

    @NotNull
    public static final String TYPE_HOME = "NIGHT";

    @NotNull
    public static final String TYPE_MOBILE = "MOBILE";

    @Nullable
    private String countryCode;

    @Nullable
    private Date dateLastModified;

    @Nullable
    private String internationalPrefix;

    @Nullable
    private final Boolean isPreferred;

    @Nullable
    private final String number;

    @Nullable
    private final String phoneGuid;

    @SerializedName("id")
    @Nullable
    private final String phoneId;

    @Nullable
    private final String type;

    public Phone(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool) {
        this.phoneGuid = str;
        this.number = str2;
        this.type = str3;
        this.isPreferred = bool;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    @NotNull
    public final String getId() {
        String str = this.phoneGuid;
        if (str != null) {
            return str;
        }
        String str2 = this.phoneId;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @Nullable
    public final String getInternationalNumberWithPrefix() {
        String str = this.internationalPrefix;
        if (str == null || str.length() == 0) {
            return this.number;
        }
        return this.internationalPrefix + this.number;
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
    /* JADX INFO: renamed from: getPhoneId$profile_services_release, reason: from getter */
    public final String getPhoneId() {
        return this.phoneId;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: isPreferred, reason: from getter */
    public final Boolean getIsPreferred() {
        return this.isPreferred;
    }

    public final void setCountryCode(@Nullable String str) {
        this.countryCode = str;
    }

    public final void setDateLastModified(@Nullable Date date) {
        this.dateLastModified = date;
    }

    public final void setInternationalPrefix(@Nullable String str) {
        this.internationalPrefix = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "this was added to keep backward compatibility, we should delete this constructor.")
    public Phone(@Nullable String str, @NotNull String str2, @Nullable String str3) {
        this(str, str2, str3, Boolean.TRUE);
        Intrinsics.checkNotNullParameter(str2, "number");
    }
}
