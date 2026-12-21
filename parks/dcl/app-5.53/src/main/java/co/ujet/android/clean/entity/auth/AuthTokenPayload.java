package co.ujet.android.clean.entity.auth;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
