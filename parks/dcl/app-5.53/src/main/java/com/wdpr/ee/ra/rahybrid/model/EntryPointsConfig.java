package com.wdpr.ee.ra.rahybrid.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
    private String id;
    private int readyMessageTimeoutInSec;
    private boolean reloadStartUrlOnTokenUpdate;
    private boolean requiresSSO;
    private String startUrl;
    private int webViewFinishTimeoutInSec;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof EntryPointsConfig;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntryPointsConfig)) {
            return false;
        }
        EntryPointsConfig entryPointsConfig = (EntryPointsConfig) obj;
        if (!entryPointsConfig.canEqual(this) || getWebViewFinishTimeoutInSec() != entryPointsConfig.getWebViewFinishTimeoutInSec() || getReadyMessageTimeoutInSec() != entryPointsConfig.getReadyMessageTimeoutInSec() || isRequiresSSO() != entryPointsConfig.isRequiresSSO() || isReloadStartUrlOnTokenUpdate() != entryPointsConfig.isReloadStartUrlOnTokenUpdate()) {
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

    public int hashCode() {
        int webViewFinishTimeoutInSec = (((((getWebViewFinishTimeoutInSec() + 59) * 59) + getReadyMessageTimeoutInSec()) * 59) + (isRequiresSSO() ? 79 : 97)) * 59;
        int i = isReloadStartUrlOnTokenUpdate() ? 79 : 97;
        String id = getId();
        int i2 = (webViewFinishTimeoutInSec + i) * 59;
        int iHashCode = id == null ? 43 : id.hashCode();
        String startUrl = getStartUrl();
        return ((i2 + iHashCode) * 59) + (startUrl != null ? startUrl.hashCode() : 43);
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

    public String toString() {
        return "EntryPointsConfig(id=" + getId() + ", startUrl=" + getStartUrl() + ", webViewFinishTimeoutInSec=" + getWebViewFinishTimeoutInSec() + ", readyMessageTimeoutInSec=" + getReadyMessageTimeoutInSec() + ", requiresSSO=" + isRequiresSSO() + ", reloadStartUrlOnTokenUpdate=" + isReloadStartUrlOnTokenUpdate() + ")";
    }

    public int getWebViewFinishTimeoutInSec() {
        return this.webViewFinishTimeoutInSec;
    }

    public int getReadyMessageTimeoutInSec() {
        return this.readyMessageTimeoutInSec;
    }

    public boolean isRequiresSSO() {
        return this.requiresSSO;
    }

    public boolean isReloadStartUrlOnTokenUpdate() {
        return this.reloadStartUrlOnTokenUpdate;
    }

    public EntryPointsConfig(Parcel parcel) {
        this.id = parcel.readString();
        this.startUrl = parcel.readString();
        this.requiresSSO = parcel.readByte() != 0;
        this.reloadStartUrlOnTokenUpdate = parcel.readByte() != 0;
        this.webViewFinishTimeoutInSec = parcel.readInt();
        this.readyMessageTimeoutInSec = parcel.readInt();
    }

    public EntryPointsConfig() {
    }

    public String getId() {
        return this.id;
    }

    public String getStartUrl() {
        return this.startUrl;
    }

    public boolean shouldRequireSSO() {
        return this.requiresSSO;
    }

    public boolean shouldReloadStartUrlOnTokenUpdate() {
        return this.reloadStartUrlOnTokenUpdate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.startUrl);
        parcel.writeByte(this.requiresSSO ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.reloadStartUrlOnTokenUpdate ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.webViewFinishTimeoutInSec);
        parcel.writeInt(this.readyMessageTimeoutInSec);
    }
}
