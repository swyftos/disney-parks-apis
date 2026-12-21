package com.disney.wdpro.httpclient.authentication.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Deprecated
public class UserBaseProfile implements Serializable {
    private static final long serialVersionUID = -4354145722084044556L;
    private boolean adult;
    private String characterVal;
    private String firstName;
    private String lastName;
    private String middleName;
    private String suffix;
    private String swid;
    private String title;

    protected UserBaseProfile(Builder builder) {
        this.swid = builder.swid;
        this.title = builder.title;
        this.firstName = builder.firstName;
        this.middleName = builder.middleName;
        this.lastName = builder.lastName;
        this.suffix = builder.suffix;
        this.adult = builder.adult;
        this.characterVal = builder.characterVal;
    }

    public String getSwid() {
        return this.swid;
    }

    public String getTitle() {
        return this.title;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getMiddleName() {
        return this.middleName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public boolean isAdult() {
        return this.adult;
    }

    public String getCharacterVal() {
        return this.characterVal;
    }

    public static class Builder<B extends Builder> {
        private boolean adult;
        private String characterVal;
        private String firstName;
        private String lastName;
        private String middleName;
        private String suffix;
        private String swid;
        private String title;

        public B swid(String str) {
            this.swid = str;
            return this;
        }

        public B title(String str) {
            this.title = str;
            return this;
        }

        public B firstName(String str) {
            this.firstName = str;
            return this;
        }

        public B middleName(String str) {
            this.middleName = str;
            return this;
        }

        public B lastName(String str) {
            this.lastName = str;
            return this;
        }

        public B suffix(String str) {
            this.suffix = str;
            return this;
        }

        public B adult(boolean z) {
            this.adult = z;
            return this;
        }

        public B characterVal(String str) {
            this.characterVal = str;
            return this;
        }

        public UserBaseProfile build() {
            return new UserBaseProfile(this);
        }
    }
}
