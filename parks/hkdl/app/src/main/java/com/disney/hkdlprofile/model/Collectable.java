package com.disney.hkdlprofile.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/hkdlprofile/model/Collectable;", "", "collectableId", "", "createdDateTime", "updatedDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCollectableId", "()Ljava/lang/String;", "getCreatedDateTime", "getUpdatedDateTime", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Collectable {
    private final String collectableId;
    private final String createdDateTime;
    private final String updatedDateTime;

    public Collectable(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "collectableId");
        Intrinsics.checkNotNullParameter(str2, "createdDateTime");
        Intrinsics.checkNotNullParameter(str3, "updatedDateTime");
        this.collectableId = str;
        this.createdDateTime = str2;
        this.updatedDateTime = str3;
    }

    public final String getCollectableId() {
        return this.collectableId;
    }

    public final String getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final String getUpdatedDateTime() {
        return this.updatedDateTime;
    }
}
