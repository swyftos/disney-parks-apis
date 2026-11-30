package com.disney.wdpro.friendsservices.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/SuggestedFriendEntries;", "Ljava/io/Serializable;", "entries", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/SuggestedFriend;", "<init>", "(Ljava/util/List;)V", "getEntries", "()Ljava/util/List;", "setEntries", "isEmpty", StringUtils.EMPTY, "()Z", "component1", "copy", "equals", "other", StringUtils.EMPTY, "hashCode", StringUtils.EMPTY, "toString", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SuggestedFriendEntries implements Serializable {

    @Nullable
    private List<SuggestedFriend> entries;

    /* JADX WARN: Illegal instructions before constructor call */
    public SuggestedFriendEntries() {
        List list = null;
        this(list, 1, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuggestedFriendEntries copy$default(SuggestedFriendEntries suggestedFriendEntries, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = suggestedFriendEntries.entries;
        }
        return suggestedFriendEntries.copy(list);
    }

    @Nullable
    public final List<SuggestedFriend> component1() {
        return this.entries;
    }

    @NotNull
    public final SuggestedFriendEntries copy(@Nullable List<SuggestedFriend> entries) {
        return new SuggestedFriendEntries(entries);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SuggestedFriendEntries) && Intrinsics.areEqual(this.entries, ((SuggestedFriendEntries) other).entries);
    }

    @Nullable
    public final List<SuggestedFriend> getEntries() {
        return this.entries;
    }

    public int hashCode() {
        List<SuggestedFriend> list = this.entries;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final boolean isEmpty() {
        List<SuggestedFriend> list = this.entries;
        return list == null || list.isEmpty();
    }

    public final void setEntries(@Nullable List<SuggestedFriend> list) {
        this.entries = list;
    }

    @NotNull
    public String toString() {
        return "SuggestedFriendEntries(entries=" + this.entries + ")";
    }

    public SuggestedFriendEntries(@Nullable List<SuggestedFriend> list) {
        this.entries = list;
    }

    public /* synthetic */ SuggestedFriendEntries(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
