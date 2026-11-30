package com.disney.wdpro.payments.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class h implements Serializable {
    private static final long serialVersionUID = -5253795881722963761L;

    @SerializedName("billingAddress")
    private a address;

    @SerializedName("billingAddresses")
    private List<a> addressList;

    @SerializedName("tokensOnFile")
    private List<d> cardsOnFile;

    @SerializedName("phoneCountryCode")
    private String countryCode;
    private String firstName;
    private String lastName;

    @SerializedName("mi")
    private String middleInitial;
    private String phone;
    private String swid;
    private LinkedHashMap<String, Integer> walletCardCount;

    public a a() {
        return this.address;
    }

    public List<d> b() {
        return this.cardsOnFile;
    }

    public String c() {
        return this.countryCode;
    }

    public String d() {
        return this.firstName;
    }

    public String e() {
        return this.lastName;
    }

    public String f() {
        return this.middleInitial;
    }

    public String g() {
        return this.phone;
    }

    public String h() {
        return this.swid;
    }

    public LinkedHashMap<String, Integer> i() {
        return this.walletCardCount;
    }
}
