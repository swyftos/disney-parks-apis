package com.disney.hkdlcore.data.datasource.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/entity/NetworkDomain;", C4Constants.LogDomain.DEFAULT, "path", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "NONE", "EMPTY", "PROFILE_IDP", "PROFILE_SVC_V3", "UDS_SVC", "WEBC_STORE", "A2S_SVC", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum NetworkDomain {
    NONE(C4Constants.LogDomain.DEFAULT),
    EMPTY(C4Constants.LogDomain.DEFAULT),
    PROFILE_IDP("/profile/idp/svc"),
    PROFILE_SVC_V3("/profile-svc-v3"),
    UDS_SVC("/uds/svc"),
    WEBC_STORE("/webc/store"),
    A2S_SVC("/a2s/svc");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String path;

    NetworkDomain(String str) {
        this.path = str;
    }

    public static EnumEntries<NetworkDomain> getEntries() {
        return $ENTRIES;
    }

    public final String getPath() {
        return this.path;
    }
}
