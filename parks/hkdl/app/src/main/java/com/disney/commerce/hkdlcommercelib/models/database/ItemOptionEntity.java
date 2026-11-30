package com.disney.commerce.hkdlcommercelib.models.database;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionEntity;", C4Constants.LogDomain.DEFAULT, "itemOptionEntityId", C4Constants.LogDomain.DEFAULT, "itemOptionGroupEntityId", "itemOptionId", C4Constants.LogDomain.DEFAULT, "<init>", "(JJLjava/lang/String;)V", "getItemOptionEntityId", "()J", "getItemOptionGroupEntityId", "getItemOptionId", "()Ljava/lang/String;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ItemOptionEntity {
    public static final int $stable = 0;
    private final long itemOptionEntityId;
    private final long itemOptionGroupEntityId;
    private final String itemOptionId;

    public ItemOptionEntity(long j, long j2, String str) {
        Intrinsics.checkNotNullParameter(str, "itemOptionId");
        this.itemOptionEntityId = j;
        this.itemOptionGroupEntityId = j2;
        this.itemOptionId = str;
    }

    public final long getItemOptionEntityId() {
        return this.itemOptionEntityId;
    }

    public final long getItemOptionGroupEntityId() {
        return this.itemOptionGroupEntityId;
    }

    public final String getItemOptionId() {
        return this.itemOptionId;
    }

    public /* synthetic */ ItemOptionEntity(long j, long j2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, str);
    }
}
