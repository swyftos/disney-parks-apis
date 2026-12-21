package co.ujet.android.clean.entity.auth;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class AuthTokenRequestPayload {

    @SerializedName("email")
    private String email;

    @SerializedName("identifier")
    private String identifier;

    @SerializedName("name")
    private String name;

    @SerializedName("phone")
    private String phoneNumber;

    @Keep
    public AuthTokenRequestPayload() {
    }

    public final String a() {
        return this.email;
    }

    public final String b() {
        return this.identifier;
    }

    public final String c() {
        return this.name;
    }

    public final String d() {
        return this.phoneNumber;
    }

    public AuthTokenRequestPayload(String str, String str2, String str3) {
        this.identifier = str;
        this.name = str2;
        this.email = str3;
    }
}
