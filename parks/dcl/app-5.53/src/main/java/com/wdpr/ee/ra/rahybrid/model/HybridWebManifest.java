package com.wdpr.ee.ra.rahybrid.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HybridWebManifest {
    private String contentUrl;
    private String hashJwt;
    private String minNativeAppVersion;

    @SerializedName("resources")
    private HashSet<HybridWebManifestResource> resources;
    private String userAgent;
    private String version;

    protected boolean canEqual(Object obj) {
        return obj instanceof HybridWebManifest;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HybridWebManifest)) {
            return false;
        }
        HybridWebManifest hybridWebManifest = (HybridWebManifest) obj;
        if (!hybridWebManifest.canEqual(this)) {
            return false;
        }
        String contentUrl = getContentUrl();
        String contentUrl2 = hybridWebManifest.getContentUrl();
        if (contentUrl != null ? !contentUrl.equals(contentUrl2) : contentUrl2 != null) {
            return false;
        }
        String version = getVersion();
        String version2 = hybridWebManifest.getVersion();
        if (version != null ? !version.equals(version2) : version2 != null) {
            return false;
        }
        String userAgent = getUserAgent();
        String userAgent2 = hybridWebManifest.getUserAgent();
        if (userAgent != null ? !userAgent.equals(userAgent2) : userAgent2 != null) {
            return false;
        }
        String minNativeAppVersion = getMinNativeAppVersion();
        String minNativeAppVersion2 = hybridWebManifest.getMinNativeAppVersion();
        if (minNativeAppVersion != null ? !minNativeAppVersion.equals(minNativeAppVersion2) : minNativeAppVersion2 != null) {
            return false;
        }
        String hashJwt = getHashJwt();
        String hashJwt2 = hybridWebManifest.getHashJwt();
        if (hashJwt != null ? !hashJwt.equals(hashJwt2) : hashJwt2 != null) {
            return false;
        }
        HashSet<HybridWebManifestResource> resources = getResources();
        HashSet<HybridWebManifestResource> resources2 = hybridWebManifest.getResources();
        return resources != null ? resources.equals(resources2) : resources2 == null;
    }

    public int hashCode() {
        String contentUrl = getContentUrl();
        int iHashCode = contentUrl == null ? 43 : contentUrl.hashCode();
        String version = getVersion();
        int iHashCode2 = ((iHashCode + 59) * 59) + (version == null ? 43 : version.hashCode());
        String userAgent = getUserAgent();
        int iHashCode3 = (iHashCode2 * 59) + (userAgent == null ? 43 : userAgent.hashCode());
        String minNativeAppVersion = getMinNativeAppVersion();
        int iHashCode4 = (iHashCode3 * 59) + (minNativeAppVersion == null ? 43 : minNativeAppVersion.hashCode());
        String hashJwt = getHashJwt();
        int i = iHashCode4 * 59;
        int iHashCode5 = hashJwt == null ? 43 : hashJwt.hashCode();
        HashSet<HybridWebManifestResource> resources = getResources();
        return ((i + iHashCode5) * 59) + (resources != null ? resources.hashCode() : 43);
    }

    public void setContentUrl(String str) {
        this.contentUrl = str;
    }

    public void setHashJwt(String str) {
        this.hashJwt = str;
    }

    public void setMinNativeAppVersion(String str) {
        this.minNativeAppVersion = str;
    }

    public void setResources(HashSet<HybridWebManifestResource> hashSet) {
        this.resources = hashSet;
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "HybridWebManifest(contentUrl=" + getContentUrl() + ", version=" + getVersion() + ", userAgent=" + getUserAgent() + ", minNativeAppVersion=" + getMinNativeAppVersion() + ", hashJwt=" + getHashJwt() + ", resources=" + getResources() + ")";
    }

    public String getContentUrl() {
        return this.contentUrl;
    }

    public String getVersion() {
        return this.version;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public String getMinNativeAppVersion() {
        return this.minNativeAppVersion;
    }

    public String getHashJwt() {
        return this.hashJwt;
    }

    public HashSet<HybridWebManifestResource> getResources() {
        return this.resources;
    }

    public HybridWebManifestResource getResource(String str, String str2) {
        for (HybridWebManifestResource hybridWebManifestResource : this.resources) {
            if (str.equals(hybridWebManifestResource.getPath()) && str2.equals(hybridWebManifestResource.getMd5())) {
                return hybridWebManifestResource;
            }
        }
        return null;
    }

    public boolean contentUrlMatches(String str) {
        if (TextUtils.isEmpty(getContentUrl())) {
            return TextUtils.isEmpty(str);
        }
        return getContentUrl().equals(str);
    }

    public boolean versionMatches(String str) {
        if (TextUtils.isEmpty(getVersion())) {
            return TextUtils.isEmpty(str);
        }
        return getVersion().equals(str);
    }

    public boolean userAgentMatches(String str) {
        if (TextUtils.isEmpty(getUserAgent())) {
            return TextUtils.isEmpty(str);
        }
        return getUserAgent().equals(str);
    }

    public boolean resourcesMatches(Collection<HybridWebManifestResource> collection) {
        if (collection == null || collection.isEmpty()) {
            return getResources() == null || getResources().isEmpty();
        }
        return getResources().equals(new HashSet(collection));
    }
}
