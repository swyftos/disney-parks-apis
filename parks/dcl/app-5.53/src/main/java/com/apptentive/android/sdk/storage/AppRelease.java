package com.apptentive.android.sdk.storage;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class AppRelease implements Serializable {
    private static final long serialVersionUID = 8789914596082013978L;
    private String appStore;
    private boolean debug;
    private String identifier;
    private boolean inheritStyle;
    private boolean overrideStyle;
    private String targetSdkVersion;
    private String type;
    private int versionCode;
    private String versionName;

    public AppRelease() {
    }

    public AppRelease(String str, boolean z, String str2, boolean z2, boolean z3, String str3, String str4, int i, String str5) {
        this.appStore = str;
        this.debug = z;
        this.identifier = str2;
        this.inheritStyle = z2;
        this.overrideStyle = z3;
        this.targetSdkVersion = str3;
        this.type = str4;
        this.versionCode = i;
        this.versionName = str5;
    }

    public String getAppStore() {
        return this.appStore;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public void setDebug(boolean z) {
        this.debug = z;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public boolean isInheritStyle() {
        return this.inheritStyle;
    }

    public boolean isOverrideStyle() {
        return this.overrideStyle;
    }

    public String getTargetSdkVersion() {
        return this.targetSdkVersion;
    }

    public void setTargetSdkVersion(String str) {
        this.targetSdkVersion = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public void setVersionCode(int i) {
        this.versionCode = i;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }
}
