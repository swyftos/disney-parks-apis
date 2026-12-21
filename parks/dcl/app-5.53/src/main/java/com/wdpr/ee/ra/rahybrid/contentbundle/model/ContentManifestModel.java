package com.wdpr.ee.ra.rahybrid.contentbundle.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ContentManifestModel {

    @SerializedName("contentUrl")
    private String contentUrl;

    @SerializedName("hashJwt")
    private String hashJwt;

    @SerializedName("resources")
    private List<Resource> resourceList = new ArrayList();

    @SerializedName("userAgent")
    private String userAgent;

    @SerializedName("version")
    private String version;

    public String getContentUrl() {
        return this.contentUrl;
    }

    public String getVersion() {
        return this.version;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public List<Resource> getResourceList() {
        return this.resourceList;
    }

    public String getHashJwt() {
        return this.hashJwt;
    }

    public boolean containsResource(Resource resource) {
        return this.resourceList.contains(resource);
    }

    public boolean contentUrlMatches(String str) {
        if (TextUtils.isEmpty(this.contentUrl)) {
            return TextUtils.isEmpty(str);
        }
        return this.contentUrl.equals(str);
    }

    public boolean versionMatches(String str) {
        if (TextUtils.isEmpty(this.version)) {
            return TextUtils.isEmpty(str);
        }
        return this.version.equals(str);
    }

    public boolean userAgentMatches(String str) {
        if (TextUtils.isEmpty(this.userAgent)) {
            return TextUtils.isEmpty(str);
        }
        return this.userAgent.equals(str);
    }

    public boolean resourcesMatches(Collection<Resource> collection) {
        return this.resourceList.containsAll(collection);
    }

    public String toString() {
        return "contentUrl" + this.contentUrl + "\nversion" + this.version + "\nuserAgent" + this.userAgent + "\nresourceList" + this.resourceList + "\nhashJwt" + this.hashJwt;
    }

    public int hashCode() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.resourceList);
        sb.append(this.hashJwt);
        sb.append(this.userAgent);
        sb.append(this.contentUrl);
        sb.append(this.version);
        return sb.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentManifestModel)) {
            return false;
        }
        ContentManifestModel contentManifestModel = (ContentManifestModel) obj;
        return this.resourceList.equals(contentManifestModel.resourceList) && this.hashJwt.equals(contentManifestModel.hashJwt) && this.userAgent.equals(contentManifestModel.userAgent) && this.contentUrl.equals(contentManifestModel.contentUrl) && this.version.equals(contentManifestModel.version);
    }

    public class Resource {

        @SerializedName("md5")
        private String md5;

        @SerializedName("path")
        private String path;

        public Resource() {
        }

        public void setMd5(String str) {
            this.md5 = str;
        }

        public void setPath(String str) {
            this.path = str;
        }

        public String getPath() {
            return this.path;
        }

        public String getMd5() {
            return this.md5;
        }

        public String toString() {
            return "path :" + this.path + "\nmd5 :" + this.md5;
        }

        public int hashCode() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.md5);
            sb.append(this.path);
            return sb.hashCode();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) obj;
            return this.md5.equals(resource.md5) && this.path.equals(resource.path);
        }
    }
}
