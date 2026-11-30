package co.ujet.android.clean.data.call;

import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class IceToken {

    @SerializedName("token")
    private String token;

    @SerializedName("voip_provider")
    private String voipProvider;

    public final String a() {
        return this.token;
    }
}
