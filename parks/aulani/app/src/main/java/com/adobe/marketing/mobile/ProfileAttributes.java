package com.adobe.marketing.mobile;

import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ProfileAttributes {
    private final TimeZone timeZone;

    private ProfileAttributes(Builder builder) {
        this.timeZone = builder.timeZone;
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public static final class Builder {
        private TimeZone timeZone;

        public Builder setTimeZone(TimeZone timeZone) {
            this.timeZone = timeZone;
            return this;
        }

        public ProfileAttributes build() {
            return new ProfileAttributes(this);
        }
    }
}
