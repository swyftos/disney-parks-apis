package co.ujet.android.clean.entity.auth;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class AuthTokenPayload {

    @SerializedName("company_id")
    private Integer companyId;

    @SerializedName("company_name")
    private String companyName;

    @SerializedName("device_id")
    private Integer deviceId;

    @SerializedName("end_user_id")
    private Integer endUserId;

    @SerializedName("exp")
    private Integer expireTime;

    @SerializedName("subdomain")
    private String subdomain;
}
