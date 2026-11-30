package com.disney.hkdlprofile.model;

import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import com.google.common.base.d;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class UserMinimumProfile extends UserBaseProfile implements Serializable {
    private static final int MODEL_VERSION = 1;
    private static final long serialVersionUID = -4244212511206581916L;
    private Avatar avatar;
    private String countryCodeDetected;
    private int modelVersion;
    private String region;
    private String xid;

    public static class Builder extends UserBaseProfile.Builder<Builder> {
        private Avatar avatar;
        private String countryCodeDetected;
        private String region;
        private String xid;

        public Builder avatar(Avatar avatar) {
            this.avatar = avatar;
            return this;
        }

        public Builder countryCodeDetected(String str) {
            this.countryCodeDetected = str;
            return this;
        }

        public Builder region(String str) {
            this.region = str;
            return this;
        }

        public Builder xid(String str) {
            this.xid = str;
            return this;
        }

        @Override // com.disney.wdpro.httpclient.authentication.model.UserBaseProfile.Builder
        public UserMinimumProfile build() {
            return new UserMinimumProfile(this);
        }
    }

    public Avatar getAvatar() {
        return this.avatar;
    }

    public String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    public String getFormattedXid() {
        String str = this.xid;
        return str != null ? d.k('-').t(this.xid) : str;
    }

    public String getRegion() {
        return this.region;
    }

    public String getXid() {
        return this.xid;
    }

    public boolean isCurrentVersion() {
        return 1 == this.modelVersion;
    }

    public void setAvatar(Avatar avatar) {
        this.avatar = avatar;
    }

    private UserMinimumProfile(Builder builder) {
        super(builder);
        this.modelVersion = 1;
        this.xid = builder.xid;
        this.avatar = builder.avatar;
        this.countryCodeDetected = builder.countryCodeDetected;
        this.region = builder.region;
    }
}
