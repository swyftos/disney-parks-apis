package com.venuenext.vncoredata.data.storage.database;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class KeyValue {
    private boolean encrypted;
    private String encryptionData;
    private String key;
    private String value;

    public KeyValue(String str, String str2, boolean z, String str3) {
        this.key = str;
        this.value = str2;
        this.encrypted = z;
        this.encryptionData = str3;
    }

    public String getEncryptionData() {
        return this.encryptionData;
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public boolean isEncrypted() {
        return this.encrypted;
    }

    public void setEncrypted(boolean z) {
        this.encrypted = z;
    }

    public void setEncryptionData(String str) {
        this.encryptionData = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
