package co.ujet.android.api.lib;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, d2 = {"Lco/ujet/android/api/lib/AuthTokenPayload;", "", "<init>", "()V", "", "endUserId", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "deviceId", "a", "companyId", "getCompanyId", "", "companyName", "Ljava/lang/String;", "getCompanyName", "()Ljava/lang/String;", "subdomain", AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, "expireTime", "getExpireTime", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class AuthTokenPayload {

    @SerializedName("company_id")
    private final Integer companyId;

    @SerializedName("company_name")
    private final String companyName;

    @SerializedName("device_id")
    private final Integer deviceId;

    @SerializedName("end_user_id")
    private final Integer endUserId;

    @SerializedName("exp")
    private final Integer expireTime;

    @SerializedName("subdomain")
    private final String subdomain;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getEndUserId() {
        return this.endUserId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubdomain() {
        return this.subdomain;
    }
}
