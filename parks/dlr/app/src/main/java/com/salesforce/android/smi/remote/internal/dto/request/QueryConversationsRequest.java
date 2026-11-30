package com.salesforce.android.smi.remote.internal.dto.request;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001BW\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB)\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/QueryConversationsRequest;", "", "limit", "", "conversationId", "Ljava/util/UUID;", "startTimestamp", "", "endTimestamp", "channelAddressIdentifier", "", "includeClosedConversations", "", "useChannelAddressIdFromJWT", "<init>", "(ILjava/util/UUID;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZZ)V", "timestamp", "(ILjava/util/UUID;Ljava/lang/Long;)V", "getLimit", "()I", "getConversationId", "()Ljava/util/UUID;", "getStartTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndTimestamp", "getChannelAddressIdentifier", "()Ljava/lang/String;", "getIncludeClosedConversations", "()Z", "getUseChannelAddressIdFromJWT", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QueryConversationsRequest {

    @Nullable
    private final String channelAddressIdentifier;

    @Nullable
    private final UUID conversationId;

    @Nullable
    private final Long endTimestamp;
    private final boolean includeClosedConversations;
    private final int limit;

    @Nullable
    private final Long startTimestamp;
    private final boolean useChannelAddressIdFromJWT;

    private QueryConversationsRequest(int i, UUID uuid, Long l, Long l2, String str, boolean z, boolean z2) {
        this.limit = i;
        this.conversationId = uuid;
        this.startTimestamp = l;
        this.endTimestamp = l2;
        this.channelAddressIdentifier = str;
        this.includeClosedConversations = z;
        this.useChannelAddressIdFromJWT = z2;
    }

    @Nullable
    public final String getChannelAddressIdentifier() {
        return this.channelAddressIdentifier;
    }

    @Nullable
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @Nullable
    public final Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final boolean getIncludeClosedConversations() {
        return this.includeClosedConversations;
    }

    public final int getLimit() {
        return this.limit;
    }

    @Nullable
    public final Long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final boolean getUseChannelAddressIdFromJWT() {
        return this.useChannelAddressIdFromJWT;
    }

    /* synthetic */ QueryConversationsRequest(int i, UUID uuid, Long l, Long l2, String str, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 100 : i, (i2 & 2) != 0 ? null : uuid, (i2 & 4) != 0 ? null : l, (i2 & 8) != 0 ? null : l2, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? true : z, (i2 & 64) != 0 ? true : z2);
    }

    public /* synthetic */ QueryConversationsRequest(int i, UUID uuid, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 100 : i, (i2 & 2) != 0 ? null : uuid, l);
    }

    public QueryConversationsRequest(int i, @Nullable UUID uuid, @Nullable Long l) {
        this(i, uuid, null, l != null ? Long.valueOf(RangesKt.coerceAtLeast(l.longValue() - 1, 0L)) : null, null, false, false, 116, null);
    }
}
