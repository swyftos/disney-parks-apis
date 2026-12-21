package com.disney.messaging.mobile.android.lib.manager;

import com.disney.messaging.mobile.android.lib.model.errors.InvalidSettingError;
import com.disney.messaging.mobile.android.lib.util.UmLog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UMListSearchFilter {
    public boolean includeBuProps;
    public int limit;
    public int offset;
    public String tag;

    private UMListSearchFilter(Builder builder) {
        this.limit = builder.limit;
        this.offset = builder.offset;
        this.tag = builder.tag;
        this.includeBuProps = builder.includeBuProps;
    }

    public static class Builder {
        private String tag = "";
        private int limit = 1000;
        private int offset = 0;
        private boolean includeBuProps = false;

        public Builder tag(String str) {
            if (str == null) {
                UmLog.error("The filter tag cannot be null", new Object[0]);
                throw new InvalidSettingError("BU List filter tag cannot be null");
            }
            this.tag = str;
            return this;
        }

        public Builder limit(int i) {
            if (i < 1) {
                UmLog.error("The page size cant be smaller than %d", 1);
                throw new InvalidSettingError("BU List page size");
            }
            this.limit = i;
            return this;
        }

        public Builder offset(int i) {
            if (i < 0) {
                UmLog.error("The offset can't be smaller than %d", 0);
                throw new InvalidSettingError("BU List offset");
            }
            this.offset = i;
            return this;
        }

        public Builder includeBuProps(boolean z) {
            this.includeBuProps = z;
            return this;
        }

        public UMListSearchFilter build() {
            return new UMListSearchFilter(this);
        }
    }
}
