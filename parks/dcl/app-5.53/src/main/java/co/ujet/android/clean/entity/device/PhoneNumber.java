package co.ujet.android.clean.entity.device;

import android.text.TextUtils;
import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class PhoneNumber {

    @SerializedName("country_code")
    private String countryCode;

    @SerializedName("phone_number")
    private String phoneNumber;

    @SerializedName("region_code")
    private String regionCode;

    @Keep
    public PhoneNumber() {
    }

    public final String a() {
        String str = this.countryCode;
        if (str == null || this.phoneNumber == null || str.length() <= 0 || this.phoneNumber.length() <= 0) {
            String str2 = this.phoneNumber;
            return (str2 == null || str2.length() <= 0) ? "" : this.phoneNumber;
        }
        return "+" + this.countryCode + " " + this.phoneNumber;
    }

    public final String b() {
        return this.phoneNumber;
    }

    public final String c() {
        return this.regionCode;
    }

    public final boolean d() {
        return (TextUtils.isEmpty(this.countryCode) || TextUtils.isEmpty(this.phoneNumber) || TextUtils.isEmpty(this.regionCode)) ? false : true;
    }

    public PhoneNumber(String str, String str2, String str3) {
        this.countryCode = str;
        this.phoneNumber = str2;
        this.regionCode = str3;
    }
}
