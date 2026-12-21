package com.go.disney.disneycruise.cb;

import com.disney.wdpro.dash.couchbase.CouchBaseChannel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public enum DclCouchBaseChannel implements CouchBaseChannel {
    PERMISSIONS(CouchBaseChannel.BaseChannelName.PERMISSIONS, "dcl.permissions", "1_0", true);

    private final CouchBaseChannel.BaseChannelName baseName;
    private final String completeName;
    private final boolean isMultiLanguage;

    DclCouchBaseChannel(CouchBaseChannel.BaseChannelName baseChannelName, String str, String str2, boolean z) {
        this.completeName = str + "." + str2;
        this.baseName = baseChannelName;
        this.isMultiLanguage = z;
    }

    public String getCompleteName() {
        return this.completeName;
    }

    public boolean isMultiLanguage() {
        return this.isMultiLanguage;
    }

    public CouchBaseChannel.BaseChannelName getBaseName() {
        return this.baseName;
    }
}
