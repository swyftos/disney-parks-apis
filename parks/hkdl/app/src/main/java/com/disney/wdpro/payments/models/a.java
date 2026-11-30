package com.disney.wdpro.payments.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class a implements Serializable {
    private static final long serialVersionUID = -8269529695793885072L;

    @SerializedName("line1")
    private String addressLine1;

    @SerializedName("line2")
    private String addressLine2;
    private String city;
    private String country;
    private String postalCode;

    @SerializedName("state")
    private String stateProvince;

    public a(String str, String str2, String str3, String str4, String str5, String str6) {
        this.postalCode = str;
        this.stateProvince = str2;
        this.addressLine1 = str3;
        this.addressLine2 = str4;
        this.country = str5;
        this.city = str6;
    }

    public String a() {
        return this.addressLine1;
    }

    public String b() {
        return this.addressLine2;
    }

    public String c() {
        return this.city;
    }

    public String d() {
        return this.country;
    }

    public String e() {
        return this.postalCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = (a) obj;
            if (Objects.equals(this.postalCode, aVar.postalCode) && Objects.equals(this.stateProvince, aVar.stateProvince) && Objects.equals(this.addressLine1, aVar.addressLine1) && Objects.equals(this.addressLine2, aVar.addressLine2) && Objects.equals(this.country, aVar.country) && Objects.equals(this.city, aVar.city)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.stateProvince;
    }

    public boolean g() {
        return Objects.equals(this.postalCode, "") && Objects.equals(this.stateProvince, "") && Objects.equals(this.addressLine1, "") && Objects.equals(this.country, "") && Objects.equals(this.city, "");
    }

    public void h(String str) {
        this.addressLine2 = str;
    }

    public int hashCode() {
        return Objects.hash(this.postalCode, this.stateProvince, this.addressLine1, this.addressLine2, this.country, this.city);
    }
}
