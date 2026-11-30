package com.salesforce.android.smi.remote.internal.dto.request;

import ii0.a;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B=\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fB7\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/QueryConversationEntriesRequest;", "", "", "limit", "", "", "entryTypeFilter", "", "startTimestamp", "endTimestamp", "direction", "<init>", "(ILjava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "timestamp", "Lii0/a;", "comparison", "(ILjava/util/List;Ljava/lang/Long;Lii0/a;)V", "toString", "()Ljava/lang/String;", "I", "getLimit", "()I", "Ljava/util/List;", "getEntryTypeFilter", "()Ljava/util/List;", "Ljava/lang/Long;", "getStartTimestamp", "()Ljava/lang/Long;", "getEndTimestamp", "Ljava/lang/String;", "getDirection", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QueryConversationEntriesRequest {

    @NotNull
    private final String direction;

    @Nullable
    private final Long endTimestamp;

    @Nullable
    private final List<String> entryTypeFilter;
    private final int limit;

    @Nullable
    private final Long startTimestamp;

    private QueryConversationEntriesRequest(int i, List<String> list, Long l, Long l2, String str) {
        this.limit = i;
        this.entryTypeFilter = list;
        this.startTimestamp = l;
        this.endTimestamp = l2;
        this.direction = str;
    }

    @NotNull
    public final String getDirection() {
        return this.direction;
    }

    @Nullable
    public final Long getEndTimestamp() {
        return this.endTimestamp;
    }

    @Nullable
    public final List<String> getEntryTypeFilter() {
        return this.entryTypeFilter;
    }

    public final int getLimit() {
        return this.limit;
    }

    @Nullable
    public final Long getStartTimestamp() {
        return this.startTimestamp;
    }

    @NotNull
    public String toString() {
        return "QueryConversationEntries - limit: " + this.limit + ", start: " + this.startTimestamp + ", end: " + this.endTimestamp + ", direction: " + this.direction;
    }

    public /* synthetic */ QueryConversationEntriesRequest(int i, List list, Long l, a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 100 : i, (i2 & 2) != 0 ? null : list, l, aVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public QueryConversationEntriesRequest(int i, @Nullable List<String> list, @Nullable Long l, @NotNull a aVar) {
        Long lValueOf;
        long time;
        Intrinsics.checkNotNullParameter(aVar, "comparison");
        Long lValueOf2 = null;
        if (aVar == a.Ascending) {
            lValueOf = Long.valueOf(l != null ? l.longValue() + 1 : new Date().getTime());
        } else {
            lValueOf = null;
        }
        if (aVar == a.Descending) {
            time = l != null ? l.longValue() - 1 : time;
            this(i, list, lValueOf, lValueOf2, aVar.getValue());
        }
        time = new Date().getTime();
        lValueOf2 = Long.valueOf(time);
        this(i, list, lValueOf, lValueOf2, aVar.getValue());
    }
}
