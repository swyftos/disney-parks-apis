package com.go.disney.disneycruise.cb;

import com.disney.wdpro.dash.couchbase.CouchBaseChannel;

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
    public String getCompleteName() {
        return this.completeName;
    }

    @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
    public boolean isMultiLanguage() {
        return this.isMultiLanguage;
    }

    @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
    public CouchBaseChannel.BaseChannelName getBaseName() {
        return this.baseName;
    }
}
