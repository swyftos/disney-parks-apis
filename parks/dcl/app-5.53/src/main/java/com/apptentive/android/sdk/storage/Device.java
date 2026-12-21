package com.apptentive.android.sdk.storage;

import com.apptentive.android.sdk.util.StringUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Device implements Serializable {
    private static final long serialVersionUID = 1;
    private String board;
    private String bootloaderVersion;
    private String brand;
    private String buildId;
    private String buildType;
    private String carrier;
    private String cpu;
    private String currentCarrier;
    private CustomData customData;
    private String device;
    private IntegrationConfig integrationConfig;
    private String localeCountryCode;
    private String localeLanguageCode;
    private String localeRaw;
    private String manufacturer;
    private String model;
    private String networkType;
    private int osApiLevel;
    private String osBuild;
    private String osName;
    private String osVersion;
    private String product;
    private String radioVersion;
    private String utcOffset;
    private String uuid;

    public Device() {
        this.customData = new CustomData();
        this.integrationConfig = new IntegrationConfig();
    }

    public Device(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, CustomData customData, String str19, String str20, String str21, String str22, IntegrationConfig integrationConfig) {
        this.uuid = str;
        this.osName = str2;
        this.osVersion = str3;
        this.osBuild = str4;
        this.osApiLevel = i;
        this.manufacturer = str5;
        this.model = str6;
        this.board = str7;
        this.product = str8;
        this.brand = str9;
        this.cpu = str10;
        this.device = str11;
        this.carrier = str12;
        this.currentCarrier = str13;
        this.networkType = str14;
        this.buildType = str15;
        this.buildId = str16;
        this.bootloaderVersion = str17;
        this.radioVersion = str18;
        this.customData = customData;
        this.localeCountryCode = str19;
        this.localeLanguageCode = str20;
        this.localeRaw = str21;
        this.utcOffset = str22;
        this.integrationConfig = integrationConfig;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Device m3076clone() {
        Device device = new Device();
        device.uuid = this.uuid;
        device.osName = this.osName;
        device.osVersion = this.osVersion;
        device.osBuild = this.osBuild;
        device.osApiLevel = this.osApiLevel;
        device.manufacturer = this.manufacturer;
        device.model = this.model;
        device.board = this.board;
        device.product = this.product;
        device.brand = this.brand;
        device.cpu = this.cpu;
        device.device = this.device;
        device.carrier = this.carrier;
        device.currentCarrier = this.currentCarrier;
        device.networkType = this.networkType;
        device.buildType = this.buildType;
        device.buildId = this.buildId;
        device.bootloaderVersion = this.bootloaderVersion;
        device.radioVersion = this.radioVersion;
        CustomData customData = this.customData;
        if (customData != null) {
            device.customData.putAll(customData);
        }
        device.localeCountryCode = this.localeCountryCode;
        device.localeLanguageCode = this.localeLanguageCode;
        device.localeRaw = this.localeRaw;
        device.utcOffset = this.utcOffset;
        IntegrationConfig integrationConfig = this.integrationConfig;
        if (integrationConfig != null) {
            device.integrationConfig = integrationConfig.m3077clone();
        }
        return device;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        if (StringUtils.equal(this.uuid, str)) {
            return;
        }
        this.uuid = str;
    }

    public String getOsName() {
        return this.osName;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getOsBuild() {
        return this.osBuild;
    }

    public int getOsApiLevel() {
        return this.osApiLevel;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public void setManufacturer(String str) {
        if (StringUtils.equal(this.manufacturer, str)) {
            return;
        }
        this.manufacturer = str;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String str) {
        if (StringUtils.equal(this.model, str)) {
            return;
        }
        this.model = str;
    }

    public String getBoard() {
        return this.board;
    }

    public void setBoard(String str) {
        if (StringUtils.equal(this.board, str)) {
            return;
        }
        this.board = str;
    }

    public String getProduct() {
        return this.product;
    }

    public void setProduct(String str) {
        if (StringUtils.equal(this.product, str)) {
            return;
        }
        this.product = str;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String str) {
        if (StringUtils.equal(this.brand, str)) {
            return;
        }
        this.brand = str;
    }

    public String getCpu() {
        return this.cpu;
    }

    public void setCpu(String str) {
        if (StringUtils.equal(this.cpu, str)) {
            return;
        }
        this.cpu = str;
    }

    public String getDevice() {
        return this.device;
    }

    public void setDevice(String str) {
        if (StringUtils.equal(this.device, str)) {
            return;
        }
        this.device = str;
    }

    public String getCarrier() {
        return this.carrier;
    }

    public void setCarrier(String str) {
        if (StringUtils.equal(this.carrier, str)) {
            return;
        }
        this.carrier = str;
    }

    public String getCurrentCarrier() {
        return this.currentCarrier;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public void setNetworkType(String str) {
        if (StringUtils.equal(this.networkType, str)) {
            return;
        }
        this.networkType = str;
    }

    public String getBuildType() {
        return this.buildType;
    }

    public String getBuildId() {
        return this.buildId;
    }

    public String getBootloaderVersion() {
        return this.bootloaderVersion;
    }

    public String getRadioVersion() {
        return this.radioVersion;
    }

    public CustomData getCustomData() {
        return this.customData;
    }

    public void setCustomData(CustomData customData) {
        this.customData = customData;
    }

    public String getLocaleCountryCode() {
        return this.localeCountryCode;
    }

    public String getLocaleLanguageCode() {
        return this.localeLanguageCode;
    }

    public String getLocaleRaw() {
        return this.localeRaw;
    }

    public String getUtcOffset() {
        return this.utcOffset;
    }

    public void setUtcOffset(String str) {
        if (StringUtils.equal(this.utcOffset, str)) {
            return;
        }
        this.utcOffset = str;
    }

    public IntegrationConfig getIntegrationConfig() {
        return this.integrationConfig;
    }
}
