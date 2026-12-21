package com.wdpr.ee.ra.rahybrid.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class WebServerConfig implements Parcelable {
    public static final Parcelable.Creator<WebServerConfig> CREATOR = new Parcelable.Creator<WebServerConfig>() { // from class: com.wdpr.ee.ra.rahybrid.model.WebServerConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebServerConfig createFromParcel(Parcel parcel) {
            return new WebServerConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebServerConfig[] newArray(int i) {
            return new WebServerConfig[i];
        }
    };

    @SerializedName("enableDeepLinking")
    private Boolean enableDeepLinking;

    @SerializedName("hostName")
    private String hostName;

    @SerializedName("preloadUrl")
    private String preloadUrl;

    @SerializedName("proxy")
    private List<ProxyConfig> proxyConfigs;

    @SerializedName("scheme")
    private String scheme;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof WebServerConfig;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebServerConfig)) {
            return false;
        }
        WebServerConfig webServerConfig = (WebServerConfig) obj;
        if (!webServerConfig.canEqual(this) || getEnableDeepLinking() != webServerConfig.getEnableDeepLinking()) {
            return false;
        }
        String scheme = getScheme();
        String scheme2 = webServerConfig.getScheme();
        if (scheme != null ? !scheme.equals(scheme2) : scheme2 != null) {
            return false;
        }
        String hostName = getHostName();
        String hostName2 = webServerConfig.getHostName();
        if (hostName != null ? !hostName.equals(hostName2) : hostName2 != null) {
            return false;
        }
        String preloadUrl = getPreloadUrl();
        String preloadUrl2 = webServerConfig.getPreloadUrl();
        if (preloadUrl != null ? !preloadUrl.equals(preloadUrl2) : preloadUrl2 != null) {
            return false;
        }
        List<ProxyConfig> proxyConfigs = getProxyConfigs();
        List<ProxyConfig> proxyConfigs2 = webServerConfig.getProxyConfigs();
        return proxyConfigs != null ? proxyConfigs.equals(proxyConfigs2) : proxyConfigs2 == null;
    }

    public int hashCode() {
        int i = getEnableDeepLinking() ? 79 : 97;
        String scheme = getScheme();
        int iHashCode = ((i + 59) * 59) + (scheme == null ? 43 : scheme.hashCode());
        String hostName = getHostName();
        int iHashCode2 = (iHashCode * 59) + (hostName == null ? 43 : hostName.hashCode());
        String preloadUrl = getPreloadUrl();
        int i2 = iHashCode2 * 59;
        int iHashCode3 = preloadUrl == null ? 43 : preloadUrl.hashCode();
        List<ProxyConfig> proxyConfigs = getProxyConfigs();
        return ((i2 + iHashCode3) * 59) + (proxyConfigs != null ? proxyConfigs.hashCode() : 43);
    }

    public void setEnableDeepLinking(Boolean bool) {
        this.enableDeepLinking = bool;
    }

    public void setHostName(String str) {
        this.hostName = str;
    }

    public void setPreloadUrl(String str) {
        this.preloadUrl = str;
    }

    public void setProxyConfigs(List<ProxyConfig> list) {
        this.proxyConfigs = list;
    }

    public void setScheme(String str) {
        this.scheme = str;
    }

    public String toString() {
        return "WebServerConfig(scheme=" + getScheme() + ", hostName=" + getHostName() + ", preloadUrl=" + getPreloadUrl() + ", enableDeepLinking=" + getEnableDeepLinking() + ", proxyConfigs=" + getProxyConfigs() + ")";
    }

    public String getScheme() {
        return this.scheme;
    }

    public String getHostName() {
        return this.hostName;
    }

    public String getPreloadUrl() {
        return this.preloadUrl;
    }

    public List<ProxyConfig> getProxyConfigs() {
        return this.proxyConfigs;
    }

    public WebServerConfig() {
    }

    protected WebServerConfig(Parcel parcel) {
        Boolean boolValueOf;
        this.scheme = parcel.readString();
        this.hostName = parcel.readString();
        this.preloadUrl = parcel.readString();
        byte b = parcel.readByte();
        if (b == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(b == 1);
        }
        this.enableDeepLinking = boolValueOf;
        this.proxyConfigs = parcel.createTypedArrayList(ProxyConfig.CREATOR);
    }

    public boolean getEnableDeepLinking() {
        if (this.enableDeepLinking == null) {
            this.enableDeepLinking = Boolean.FALSE;
        }
        return this.enableDeepLinking.booleanValue();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeString(this.scheme);
        parcel.writeString(this.hostName);
        parcel.writeString(this.preloadUrl);
        Boolean bool = this.enableDeepLinking;
        if (bool == null) {
            i2 = 0;
        } else {
            i2 = bool.booleanValue() ? 1 : 2;
        }
        parcel.writeByte((byte) i2);
        parcel.writeTypedList(this.proxyConfigs);
    }
}
