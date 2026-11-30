package com.apptentive.android.sdk.storage;

import com.apptentive.android.sdk.util.StringUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class Person implements Serializable {
    private static final long serialVersionUID = 1;
    private String birthday;
    private String city;
    private String country;
    private CustomData customData;
    private String email;
    private String facebookId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f27id;
    private String mParticleId;
    private String name;
    private String phoneNumber;
    private String street;
    private String zip;

    public Person() {
        this.customData = new CustomData();
    }

    public String getBirthday() {
        return this.birthday;
    }

    public String getCity() {
        return this.city;
    }

    public String getCountry() {
        return this.country;
    }

    public CustomData getCustomData() {
        return this.customData;
    }

    public String getEmail() {
        return this.email;
    }

    public String getFacebookId() {
        return this.facebookId;
    }

    public String getId() {
        return this.f27id;
    }

    public String getMParticleId() {
        return this.mParticleId;
    }

    public String getName() {
        return this.name;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String getStreet() {
        return this.street;
    }

    public String getZip() {
        return this.zip;
    }

    public void setCustomData(CustomData customData) {
        this.customData = customData;
    }

    public void setEmail(String str) {
        if (StringUtils.equal(this.email, str)) {
            return;
        }
        this.email = str;
    }

    public void setId(String str) {
        if (StringUtils.equal(this.f27id, str)) {
            return;
        }
        this.f27id = str;
    }

    public void setName(String str) {
        if (StringUtils.equal(this.name, str)) {
            return;
        }
        this.name = str;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Person m211clone() {
        Person person = new Person();
        person.f27id = this.f27id;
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

    public Person(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, CustomData customData) {
        this.f27id = str;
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
}
