package com.wdpr.ee.ra.rahybrid.contentbundle.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class ContentManifestModel {
    private static final String TAG = "ContentManifestModel";

    @SerializedName(Constants.contentURLKey)
    private String contentUrl;

    @SerializedName("hashJwt")
    private String hashJwt;

    @SerializedName(Constants.resourcesKey)
    private List<Resource> resourceList = new ArrayList();

    @SerializedName(Constants.userAgentKey)
    private String userAgent;

    @SerializedName(Constants.versionKey)
    private String version;

    public class Resource {

        @SerializedName(Constants.resourceMD5Key)
        private String md5;

        @SerializedName(Constants.resourcePathKey)
        private String path;

        public Resource() {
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

        public String getMd5() {
            return this.md5;
        }

        public String getPath() {
            return this.path;
        }

        public int hashCode() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.md5);
            sb.append(this.path);
            return sb.hashCode();
        }

        public void setMd5(String str) {
            this.md5 = str;
        }

        public void setPath(String str) {
            this.path = str;
        }

        public String toString() {
            return "path :" + this.path + "\nmd5 :" + this.md5;
        }
    }

    public boolean containsResource(Resource resource) {
        return this.resourceList.contains(resource);
    }

    public boolean contentUrlMatches(String str) {
        return TextUtils.isEmpty(this.contentUrl) ? TextUtils.isEmpty(str) : this.contentUrl.equals(str);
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

    public String getContentUrl() {
        return this.contentUrl;
    }

    public String getHashJwt() {
        return this.hashJwt;
    }

    public List<Resource> getResourceList() {
        return this.resourceList;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public String getVersion() {
        return this.version;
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

    public boolean resourcesMatches(Collection<Resource> collection) {
        return this.resourceList.containsAll(collection);
    }

    public void setContentUrl(String str) {
        this.contentUrl = str;
    }

    public void setHashJwt(String str) {
        this.hashJwt = str;
    }

    public void setResourceList(List<Resource> list) {
        this.resourceList = list;
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return Constants.contentURLKey + this.contentUrl + "\nversion" + this.version + "\nuserAgent" + this.userAgent + "\nresourceList" + this.resourceList + "\nhashJwt" + this.hashJwt;
    }

    public boolean userAgentMatches(String str) {
        return TextUtils.isEmpty(this.userAgent) ? TextUtils.isEmpty(str) : this.userAgent.equals(str);
    }

    public boolean versionMatches(String str) {
        return TextUtils.isEmpty(this.version) ? TextUtils.isEmpty(str) : this.version.equals(str);
    }
}
