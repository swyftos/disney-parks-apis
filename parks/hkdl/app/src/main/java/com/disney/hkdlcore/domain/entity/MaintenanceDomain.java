package com.disney.hkdlcore.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", C4Constants.LogDomain.DEFAULT, "domainName", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDomainName", "()Ljava/lang/String;", "CORE", "PROFILE", "COMMERCE", "RESERVATION", "AR", "FULFILLMENT", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum MaintenanceDomain {
    CORE("CORE"),
    PROFILE("PROFILE"),
    COMMERCE("COMMERCE"),
    RESERVATION("RESERVATION"),
    AR("AR"),
    FULFILLMENT("FULFILLMENT");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String domainName;

    MaintenanceDomain(String str) {
        this.domainName = str;
    }

    public static EnumEntries<MaintenanceDomain> getEntries() {
        return $ENTRIES;
    }

    public final String getDomainName() {
        return this.domainName;
    }
}
