package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.friendsservices.utils.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\t\u0010\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0004H\u0086\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÂ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÂ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÂ\u0003JA\u0010\u001d\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0016HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001c\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/MyRelativeFriends;", StringUtils.EMPTY, "hisFriendsMap", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/Friend;", "Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "myFriends", StringUtils.EMPTY, "myFamily", "<init>", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;)V", "getMyFriends", StringUtils.EMPTY, "getMyFamily", "addFriend", StringUtils.EMPTY, Constants.FRIEND, "theirFriends", "addFamily", "familyMember", "get", "size", StringUtils.EMPTY, "containsKey", StringUtils.EMPTY, "key", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MyRelativeFriends {

    @NotNull
    private final Map<Friend, FriendEntries> hisFriendsMap;

    @NotNull
    private final List<Friend> myFamily;

    @NotNull
    private final List<Friend> myFriends;

    public MyRelativeFriends() {
        this(null, null, null, 7, null);
    }

    private final Map<Friend, FriendEntries> component1() {
        return this.hisFriendsMap;
    }

    private final List<Friend> component2() {
        return this.myFriends;
    }

    private final List<Friend> component3() {
        return this.myFamily;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyRelativeFriends copy$default(MyRelativeFriends myRelativeFriends, Map map, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = myRelativeFriends.hisFriendsMap;
        }
        if ((i & 2) != 0) {
            list = myRelativeFriends.myFriends;
        }
        if ((i & 4) != 0) {
            list2 = myRelativeFriends.myFamily;
        }
        return myRelativeFriends.copy(map, list, list2);
    }

    public final void addFamily(@NotNull Friend familyMember, @Nullable FriendEntries theirFriends) {
        Intrinsics.checkNotNullParameter(familyMember, "familyMember");
        this.myFamily.add(familyMember);
        this.hisFriendsMap.put(familyMember, theirFriends);
    }

    public final void addFriend(@NotNull Friend friend, @Nullable FriendEntries theirFriends) {
        Intrinsics.checkNotNullParameter(friend, Constants.FRIEND);
        this.myFriends.add(friend);
        this.hisFriendsMap.put(friend, theirFriends);
    }

    public final boolean containsKey(@Nullable Object key) {
        return this.hisFriendsMap.containsKey(key);
    }

    @NotNull
    public final MyRelativeFriends copy(@NotNull Map<Friend, FriendEntries> hisFriendsMap, @NotNull List<Friend> myFriends, @NotNull List<Friend> myFamily) {
        Intrinsics.checkNotNullParameter(hisFriendsMap, "hisFriendsMap");
        Intrinsics.checkNotNullParameter(myFriends, "myFriends");
        Intrinsics.checkNotNullParameter(myFamily, "myFamily");
        return new MyRelativeFriends(hisFriendsMap, myFriends, myFamily);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyRelativeFriends)) {
            return false;
        }
        MyRelativeFriends myRelativeFriends = (MyRelativeFriends) other;
        return Intrinsics.areEqual(this.hisFriendsMap, myRelativeFriends.hisFriendsMap) && Intrinsics.areEqual(this.myFriends, myRelativeFriends.myFriends) && Intrinsics.areEqual(this.myFamily, myRelativeFriends.myFamily);
    }

    @Nullable
    public final FriendEntries get(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, Constants.FRIEND);
        return this.hisFriendsMap.get(friend);
    }

    @NotNull
    public final List<Friend> getMyFamily() {
        return CollectionsKt.toList(this.myFamily);
    }

    @NotNull
    public final List<Friend> getMyFriends() {
        return CollectionsKt.toList(this.myFriends);
    }

    public int hashCode() {
        return (((this.hisFriendsMap.hashCode() * 31) + this.myFriends.hashCode()) * 31) + this.myFamily.hashCode();
    }

    public final int size() {
        return this.hisFriendsMap.size();
    }

    @NotNull
    public String toString() {
        return "MyRelativeFriends(hisFriendsMap=" + this.hisFriendsMap + ", myFriends=" + this.myFriends + ", myFamily=" + this.myFamily + ")";
    }

    public MyRelativeFriends(@NotNull Map<Friend, FriendEntries> map, @NotNull List<Friend> list, @NotNull List<Friend> list2) {
        Intrinsics.checkNotNullParameter(map, "hisFriendsMap");
        Intrinsics.checkNotNullParameter(list, "myFriends");
        Intrinsics.checkNotNullParameter(list2, "myFamily");
        this.hisFriendsMap = map;
        this.myFriends = list;
        this.myFamily = list2;
    }

    public /* synthetic */ MyRelativeFriends(Map map, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HashMap() : map, (i & 2) != 0 ? new ArrayList() : list, (i & 4) != 0 ? new ArrayList() : list2);
    }
}
