package com.wdpr.ee.ra.rahybrid.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class EntryPointsConfig implements Parcelable {
    public static final Parcelable.Creator<EntryPointsConfig> CREATOR = new Parcelable.Creator<EntryPointsConfig>() { // from class: com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EntryPointsConfig createFromParcel(Parcel parcel) {
            return new EntryPointsConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EntryPointsConfig[] newArray(int i) {
            return new EntryPointsConfig[i];
        }
    };
    private boolean allowContentAccess;
    private boolean allowFileAccess;
    private boolean allowFileAccessFromFileURLs;
    private boolean allowUniversalAccessFromFileURLs;
    private String id;
    private int readyMessageTimeoutInSec;
    private boolean reloadStartUrlOnTokenUpdate;
    private boolean requiresSSO;
    private String startUrl;
    private int webViewFinishTimeoutInSec;

    public EntryPointsConfig(Parcel parcel) {
        this.allowFileAccess = true;
        this.allowContentAccess = true;
        this.allowFileAccessFromFileURLs = true;
        this.allowUniversalAccessFromFileURLs = true;
        this.id = parcel.readString();
        this.startUrl = parcel.readString();
        this.requiresSSO = parcel.readByte() != 0;
        this.reloadStartUrlOnTokenUpdate = parcel.readByte() != 0;
        this.webViewFinishTimeoutInSec = parcel.readInt();
        this.readyMessageTimeoutInSec = parcel.readInt();
        this.allowFileAccess = parcel.readByte() != 0;
        this.allowContentAccess = parcel.readByte() != 0;
        this.allowFileAccessFromFileURLs = parcel.readByte() != 0;
        this.allowUniversalAccessFromFileURLs = parcel.readByte() != 0;
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof EntryPointsConfig;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntryPointsConfig)) {
            return false;
        }
        EntryPointsConfig entryPointsConfig = (EntryPointsConfig) obj;
        if (!entryPointsConfig.canEqual(this) || getWebViewFinishTimeoutInSec() != entryPointsConfig.getWebViewFinishTimeoutInSec() || getReadyMessageTimeoutInSec() != entryPointsConfig.getReadyMessageTimeoutInSec() || isRequiresSSO() != entryPointsConfig.isRequiresSSO() || isReloadStartUrlOnTokenUpdate() != entryPointsConfig.isReloadStartUrlOnTokenUpdate() || isAllowFileAccess() != entryPointsConfig.isAllowFileAccess() || isAllowContentAccess() != entryPointsConfig.isAllowContentAccess() || isAllowFileAccessFromFileURLs() != entryPointsConfig.isAllowFileAccessFromFileURLs() || isAllowUniversalAccessFromFileURLs() != entryPointsConfig.isAllowUniversalAccessFromFileURLs()) {
            return false;
        }
        String id = getId();
        String id2 = entryPointsConfig.getId();
        if (id != null ? !id.equals(id2) : id2 != null) {
            return false;
        }
        String startUrl = getStartUrl();
        String startUrl2 = entryPointsConfig.getStartUrl();
        return startUrl != null ? startUrl.equals(startUrl2) : startUrl2 == null;
    }

    public String getId() {
        return this.id;
    }

    public int getReadyMessageTimeoutInSec() {
        return this.readyMessageTimeoutInSec;
    }

    public String getStartUrl() {
        return this.startUrl;
    }

    public int getWebViewFinishTimeoutInSec() {
        return this.webViewFinishTimeoutInSec;
    }

    public int hashCode() {
        int webViewFinishTimeoutInSec = (((((((((((((getWebViewFinishTimeoutInSec() + 59) * 59) + getReadyMessageTimeoutInSec()) * 59) + (isRequiresSSO() ? 79 : 97)) * 59) + (isReloadStartUrlOnTokenUpdate() ? 79 : 97)) * 59) + (isAllowFileAccess() ? 79 : 97)) * 59) + (isAllowContentAccess() ? 79 : 97)) * 59) + (isAllowFileAccessFromFileURLs() ? 79 : 97)) * 59;
        int i = isAllowUniversalAccessFromFileURLs() ? 79 : 97;
        String id = getId();
        int i2 = (webViewFinishTimeoutInSec + i) * 59;
        int iHashCode = id == null ? 43 : id.hashCode();
        String startUrl = getStartUrl();
        return ((i2 + iHashCode) * 59) + (startUrl != null ? startUrl.hashCode() : 43);
    }

    public boolean isAllowContentAccess() {
        return this.allowContentAccess;
    }

    public boolean isAllowFileAccess() {
        return this.allowFileAccess;
    }

    public boolean isAllowFileAccessFromFileURLs() {
        return this.allowFileAccessFromFileURLs;
    }

    public boolean isAllowUniversalAccessFromFileURLs() {
        return this.allowUniversalAccessFromFileURLs;
    }

    public boolean isReloadStartUrlOnTokenUpdate() {
        return this.reloadStartUrlOnTokenUpdate;
    }

    public boolean isRequiresSSO() {
        return this.requiresSSO;
    }

    public void setAllowContentAccess(boolean z) {
        this.allowContentAccess = z;
    }

    public void setAllowFileAccess(boolean z) {
        this.allowFileAccess = z;
    }

    public void setAllowFileAccessFromFileURLs(boolean z) {
        this.allowFileAccessFromFileURLs = z;
    }

    public void setAllowUniversalAccessFromFileURLs(boolean z) {
        this.allowUniversalAccessFromFileURLs = z;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setReadyMessageTimeoutInSec(int i) {
        this.readyMessageTimeoutInSec = i;
    }

    public void setReloadStartUrlOnTokenUpdate(boolean z) {
        this.reloadStartUrlOnTokenUpdate = z;
    }

    public void setRequiresSSO(boolean z) {
        this.requiresSSO = z;
    }

    public void setStartUrl(String str) {
        this.startUrl = str;
    }

    public void setWebViewFinishTimeoutInSec(int i) {
        this.webViewFinishTimeoutInSec = i;
    }

    public boolean shouldReloadStartUrlOnTokenUpdate() {
        return this.reloadStartUrlOnTokenUpdate;
    }

    public boolean shouldRequireSSO() {
        return this.requiresSSO;
    }

    public String toString() {
        return "EntryPointsConfig(id=" + getId() + ", startUrl=" + getStartUrl() + ", webViewFinishTimeoutInSec=" + getWebViewFinishTimeoutInSec() + ", readyMessageTimeoutInSec=" + getReadyMessageTimeoutInSec() + ", requiresSSO=" + isRequiresSSO() + ", reloadStartUrlOnTokenUpdate=" + isReloadStartUrlOnTokenUpdate() + ", allowFileAccess=" + isAllowFileAccess() + ", allowContentAccess=" + isAllowContentAccess() + ", allowFileAccessFromFileURLs=" + isAllowFileAccessFromFileURLs() + ", allowUniversalAccessFromFileURLs=" + isAllowUniversalAccessFromFileURLs() + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.startUrl);
        parcel.writeByte(this.requiresSSO ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.reloadStartUrlOnTokenUpdate ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.webViewFinishTimeoutInSec);
        parcel.writeInt(this.readyMessageTimeoutInSec);
        parcel.writeByte(this.allowFileAccess ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowContentAccess ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowFileAccessFromFileURLs ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowUniversalAccessFromFileURLs ? (byte) 1 : (byte) 0);
    }

    public EntryPointsConfig() {
        this.allowFileAccess = true;
        this.allowContentAccess = true;
        this.allowFileAccessFromFileURLs = true;
        this.allowUniversalAccessFromFileURLs = true;
    }
}
