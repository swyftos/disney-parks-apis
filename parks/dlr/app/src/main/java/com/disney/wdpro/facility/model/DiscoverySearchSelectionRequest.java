package com.disney.wdpro.facility.model;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facility/model/DiscoverySearchSelectionRequest;", "Ljava/io/Serializable;", "swid", "", "queryId", "documentId", "title", "position", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getSwid", "()Ljava/lang/String;", "getQueryId", "getDocumentId", "getTitle", "getPosition", "()I", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiscoverySearchSelectionRequest implements Serializable {

    @Nullable
    private final String documentId;
    private final int position;

    @Nullable
    private final String queryId;

    @Nullable
    private final String swid;

    @Nullable
    private final String title;

    public DiscoverySearchSelectionRequest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i) {
        this.swid = str;
        this.queryId = str2;
        this.documentId = str3;
        this.title = str4;
        this.position = i;
    }

    @Nullable
    public final String getDocumentId() {
        return this.documentId;
    }

    public final int getPosition() {
        return this.position;
    }

    @Nullable
    public final String getQueryId() {
        return this.queryId;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }
}
