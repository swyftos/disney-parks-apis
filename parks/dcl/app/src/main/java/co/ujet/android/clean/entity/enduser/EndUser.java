package co.ujet.android.clean.entity.enduser;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.google.android.gms.common.Scopes;

/* JADX INFO: loaded from: classes2.dex */
public class EndUser {

    @SerializedName(Scopes.EMAIL)
    private String email;

    @SerializedName("id")
    private int id;

    @SerializedName("identifier")
    private String identifier;

    @SerializedName("name")
    private String name;

    @SerializedName("phone")
    private String phoneNumber;

    @Keep
    public EndUser() {
    }

    public final String a() {
        String str = this.identifier;
        if (str != null && str.length() != 0) {
            if (this.name.length() > 0) {
                return this.name;
            }
            String str2 = this.email;
            if (str2 != null && str2.length() > 0) {
                return this.email;
            }
        }
        return "Customer";
    }

    public final String b() {
        return this.email;
    }

    public final String c() {
        return this.identifier;
    }

    public final String d() {
        return this.name;
    }

    public final String e() {
        return this.phoneNumber;
    }

    public EndUser(int i, String str, String str2, String str3, String str4) {
        this.id = i;
        this.identifier = str == null ? "" : str;
        this.name = str2;
        this.email = str3 == null ? "" : str3;
        this.phoneNumber = str4;
    }

    public EndUser(String str, String str2, String str3, String str4) {
        this(0, str, str2, str3, str4);
    }
}
