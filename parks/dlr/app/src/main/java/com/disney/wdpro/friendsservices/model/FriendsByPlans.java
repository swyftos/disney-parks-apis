package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.friendsservices.utils.Constants;
import com.google.common.collect.n1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0015\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendsByPlans;", "Ljava/io/Serializable;", Constants.FRIENDS, "Lcom/disney/wdpro/friendsservices/model/FriendsByPlans$FriendsList;", "<init>", "(Lcom/disney/wdpro/friendsservices/model/FriendsByPlans$FriendsList;)V", "friendsWithPlans", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/ConnectedFriend;", "getFriendsWithPlans", "()Ljava/util/List;", "friendsWithoutPlans", "getFriendsWithoutPlans", "allFriends", "getAllFriends", "component1", "copy", "equals", StringUtils.EMPTY, "other", StringUtils.EMPTY, "hashCode", StringUtils.EMPTY, "toString", StringUtils.EMPTY, "FriendsList", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FriendsByPlans implements Serializable {

    @Nullable
    private final FriendsList friends;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendsByPlans$FriendsList;", "Ljava/io/Serializable;", "withoutPlans", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/ConnectedFriend;", "withPlans", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getWithoutPlans", "()Ljava/util/List;", "getWithPlans", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FriendsList implements Serializable {

        @NotNull
        private final List<ConnectedFriend> withPlans;

        @NotNull
        private final List<ConnectedFriend> withoutPlans;

        public FriendsList(@NotNull List<ConnectedFriend> list, @NotNull List<ConnectedFriend> list2) {
            Intrinsics.checkNotNullParameter(list, "withoutPlans");
            Intrinsics.checkNotNullParameter(list2, "withPlans");
            this.withoutPlans = list;
            this.withPlans = list2;
        }

        @NotNull
        public final List<ConnectedFriend> getWithPlans() {
            return this.withPlans;
        }

        @NotNull
        public final List<ConnectedFriend> getWithoutPlans() {
            return this.withoutPlans;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FriendsByPlans() {
        FriendsList friendsList = null;
        this(friendsList, 1, friendsList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final FriendsList getFriends() {
        return this.friends;
    }

    public static /* synthetic */ FriendsByPlans copy$default(FriendsByPlans friendsByPlans, FriendsList friendsList, int i, Object obj) {
        if ((i & 1) != 0) {
            friendsList = friendsByPlans.friends;
        }
        return friendsByPlans.copy(friendsList);
    }

    @NotNull
    public final FriendsByPlans copy(@Nullable FriendsList friends) {
        return new FriendsByPlans(friends);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FriendsByPlans) && Intrinsics.areEqual(this.friends, ((FriendsByPlans) other).friends);
    }

    @NotNull
    public final List<ConnectedFriend> getAllFriends() {
        ArrayList arrayList = new ArrayList(getFriendsWithPlans());
        arrayList.addAll(getFriendsWithoutPlans());
        return arrayList;
    }

    @NotNull
    public final List<ConnectedFriend> getFriendsWithPlans() {
        List<ConnectedFriend> withPlans;
        FriendsList friendsList = this.friends;
        if (friendsList != null && (withPlans = friendsList.getWithPlans()) != null) {
            return withPlans;
        }
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        return arrayListI;
    }

    @NotNull
    public final List<ConnectedFriend> getFriendsWithoutPlans() {
        List<ConnectedFriend> withoutPlans;
        FriendsList friendsList = this.friends;
        if (friendsList != null && (withoutPlans = friendsList.getWithoutPlans()) != null) {
            return withoutPlans;
        }
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        return arrayListI;
    }

    public int hashCode() {
        FriendsList friendsList = this.friends;
        if (friendsList == null) {
            return 0;
        }
        return friendsList.hashCode();
    }

    @NotNull
    public String toString() {
        return "FriendsByPlans(friends=" + this.friends + ")";
    }

    public FriendsByPlans(@Nullable FriendsList friendsList) {
        this.friends = friendsList;
    }

    public /* synthetic */ FriendsByPlans(FriendsList friendsList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : friendsList);
    }
}
