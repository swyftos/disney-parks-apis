package com.apptentive.android.sdk.storage;

import com.apptentive.android.sdk.util.StringUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Person implements Serializable {
    private static final long serialVersionUID = 1;
    private String birthday;
    private String city;
    private String country;
    private CustomData customData;
    private String email;
    private String facebookId;
    private String id;
    private String mParticleId;
    private String name;
    private String phoneNumber;
    private String street;
    private String zip;

    public Person() {
        this.customData = new CustomData();
    }

    public Person(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, CustomData customData) {
        this.id = str;
        this.email = str2;
        this.name = str3;
        this.facebookId = str4;
        this.phoneNumber = str5;
        this.street = str6;
        this.city = str7;
        this.zip = str8;
        this.country = str9;
        this.birthday = str10;
        this.mParticleId = str11;
        this.customData = customData;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        if (StringUtils.equal(this.id, str)) {
            return;
        }
        this.id = str;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String str) {
        if (StringUtils.equal(this.email, str)) {
            return;
        }
        this.email = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        if (StringUtils.equal(this.name, str)) {
            return;
        }
        this.name = str;
    }

    public String getFacebookId() {
        return this.facebookId;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String getStreet() {
        return this.street;
    }

    public String getCity() {
        return this.city;
    }

    public String getZip() {
        return this.zip;
    }

    public String getCountry() {
        return this.country;
    }

    public String getBirthday() {
        return this.birthday;
    }

    public String getMParticleId() {
        return this.mParticleId;
    }

    public CustomData getCustomData() {
        return this.customData;
    }

    public void setCustomData(CustomData customData) {
        this.customData = customData;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Person m3079clone() {
        Person person = new Person();
        person.id = this.id;
        person.email = this.email;
        person.name = this.name;
        person.facebookId = this.facebookId;
        person.phoneNumber = this.phoneNumber;
        person.street = this.street;
        person.city = this.city;
        person.zip = this.zip;
        person.country = this.country;
        person.birthday = this.birthday;
        CustomData customData = this.customData;
        if (customData != null) {
            person.customData.putAll(customData);
        }
        return person;
    }
}
