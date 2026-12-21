package com.apptentive.android.sdk.storage;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class VersionHistoryItem implements Serializable {
    private static final long serialVersionUID = 1730491670319107507L;
    private double timestamp;
    private int versionCode;
    private String versionName;

    public VersionHistoryItem(double d, int i, String str) {
        this.timestamp = d;
        this.versionCode = i;
        this.versionName = str;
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

    public double getTimestamp() {
        return this.timestamp;
    }
}
