package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.friendsservices.utils.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\nJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012J\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\u0006\u0010#\u001a\u00020\"J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\u0006\u0010#\u001a\u00020\"J\u000e\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"J$\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040)2\u0006\u0010#\u001a\u00020\"H\u0002J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010+\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\rHÖ\u0001J\t\u00100\u001a\u00020\"HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000b¨\u00061"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "Ljava/io/Serializable;", "entries", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/Friend;", "<init>", "(Ljava/util/List;)V", "getEntries", "()Ljava/util/List;", "isEmpty", StringUtils.EMPTY, "()Z", "size", StringUtils.EMPTY, "remove", Constants.FRIEND, "removeArchivedEntries", "filterFamily", StringUtils.EMPTY, "filterFriend", "filterRegisteredAll", "filterManagedAll", "filterMyPlans", "filterTertiary", "filterFamilyAndFriends", "filterSelected", "filterOutInvitationPending", "invites", "Lcom/disney/wdpro/friendsservices/model/Invite;", "filterInvitePendingStatus", "renameTertiaries", "removeAlreadyConnectedFriends", "friendsOfFriend", "getXidsForManagedFriendsAndI", StringUtils.EMPTY, "myXid", "getXidsForHomeMyPlans", "getXidsForManagedFriends", GuestIdentifier.ID_TYPE_XID, "getXidsList", "filteredFriendsList", StringUtils.EMPTY, "component1", "copy", "equals", "other", StringUtils.EMPTY, "hashCode", "toString", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendEntries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendEntries.kt\ncom/disney/wdpro/friendsservices/model/FriendEntries\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n774#2:155\n865#2,2:156\n774#2:158\n865#2,2:159\n774#2:161\n865#2,2:162\n774#2:164\n865#2,2:165\n774#2:167\n865#2,2:168\n774#2:170\n865#2,2:171\n774#2:173\n865#2,2:174\n774#2:176\n865#2,2:177\n774#2:179\n865#2,2:180\n774#2:182\n865#2,2:183\n2756#2:185\n774#2:187\n865#2,2:188\n1617#2,9:190\n1869#2:199\n1870#2:201\n1626#2:202\n1#3:186\n1#3:200\n1#3:203\n*S KotlinDebug\n*F\n+ 1 FriendEntries.kt\ncom/disney/wdpro/friendsservices/model/FriendEntries\n*L\n33#1:155\n33#1:156,2\n40#1:158\n40#1:159,2\n47#1:161\n47#1:162,2\n54#1:164\n54#1:165,2\n61#1:167\n61#1:168,2\n68#1:170\n68#1:171,2\n75#1:173\n75#1:174,2\n81#1:176\n81#1:177,2\n87#1:179\n87#1:180,2\n93#1:182\n93#1:183,2\n100#1:185\n127#1:187\n127#1:188,2\n151#1:190,9\n151#1:199\n151#1:201\n151#1:202\n100#1:186\n151#1:200\n*E\n"})
public final /* data */ class FriendEntries implements Serializable {

    @NotNull
    private final List<Friend> entries;
    private final boolean isEmpty;

    /* JADX WARN: Illegal instructions before constructor call */
    public FriendEntries() {
        List list = null;
        this(list, 1, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FriendEntries copy$default(FriendEntries friendEntries, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = friendEntries.entries;
        }
        return friendEntries.copy(list);
    }

    private final List<String> getXidsList(Iterable<? extends Friend> filteredFriendsList, String myXid) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Friend> it = filteredFriendsList.iterator();
        while (it.hasNext()) {
            String xid = it.next().getXid();
            if (xid != null) {
                arrayList.add(xid);
            }
        }
        List<String> mutableList = CollectionsKt.toMutableList(arrayList);
        mutableList.add(myXid);
        return mutableList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeAlreadyConnectedFriends$lambda$0(FriendEntries friendEntries, Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "it");
        return friendEntries.entries.contains(friend);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeAlreadyConnectedFriends$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeArchivedEntries$lambda$0(Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "it");
        return friend.isArchived();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeArchivedEntries$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @NotNull
    public final List<Friend> component1() {
        return this.entries;
    }

    @NotNull
    public final FriendEntries copy(@NotNull List<Friend> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new FriendEntries(entries);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FriendEntries) && Intrinsics.areEqual(this.entries, ((FriendEntries) other).entries);
    }

    @NotNull
    public final List<Friend> filterFamily() {
        List<Friend> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Friend friend = (Friend) obj;
            if (friend.isFamily() && !friend.isTertiary()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Friend> filterFamilyAndFriends() {
        List<Friend> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((Friend) obj).isTertiary()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Friend> filterFriend() {
        List<Friend> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Friend friend = (Friend) obj;
            if (!friend.isFamily() && !friend.isTertiary()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Invite> filterInvitePendingStatus(@NotNull List<? extends Invite> invites) {
        Intrinsics.checkNotNullParameter(invites, "invites");
        ArrayList arrayList = new ArrayList();
        for (Object obj : invites) {
            if (Intrinsics.areEqual(((Invite) obj).getStatus(), Invite.STATUS_PENDING)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Friend> filterManagedAll() {
        List<Friend> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((Friend) obj).isRegistered()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Friend> filterMyPlans() {
        List<Friend> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Friend) obj).isManaged()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Friend> filterOutInvitationPending(@NotNull List<? extends Invite> invites) {
        Intrinsics.checkNotNullParameter(invites, "invites");
        List<Friend> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Friend.INSTANCE.isPendingInvite((Friend) obj, invites)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Friend> filterRegisteredAll() {
        List<Friend> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Friend) obj).isRegistered()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Friend> filterSelected() {
        List<Friend> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Friend) obj).getIsSelected()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Friend> filterTertiary() {
        List<Friend> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Friend) obj).isTertiary()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Friend> getEntries() {
        return this.entries;
    }

    @NotNull
    public final List<String> getXidsForHomeMyPlans(@NotNull String myXid) {
        Intrinsics.checkNotNullParameter(myXid, "myXid");
        return getXidsList(filterManagedAll(), myXid);
    }

    @NotNull
    public final String getXidsForManagedFriends(@NotNull String xid) {
        Intrinsics.checkNotNullParameter(xid, GuestIdentifier.ID_TYPE_XID);
        return CollectionsKt.joinToString$default(getXidsForManagedFriendsAndI(xid), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final List<String> getXidsForManagedFriendsAndI(@NotNull String myXid) {
        Intrinsics.checkNotNullParameter(myXid, "myXid");
        List<Friend> listFilterManagedAll = filterManagedAll();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterManagedAll) {
            if (!((Friend) obj).hasViewShared()) {
                arrayList.add(obj);
            }
        }
        return getXidsList(arrayList, myXid);
    }

    public int hashCode() {
        return this.entries.hashCode();
    }

    /* JADX INFO: renamed from: isEmpty, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    public final boolean remove(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, Constants.FRIEND);
        return this.entries.remove(friend);
    }

    @NotNull
    public final List<Friend> removeAlreadyConnectedFriends(@NotNull List<Friend> friendsOfFriend) {
        Intrinsics.checkNotNullParameter(friendsOfFriend, "friendsOfFriend");
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.friendsservices.model.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FriendEntries.removeAlreadyConnectedFriends$lambda$0(this.a, (Friend) obj));
            }
        };
        friendsOfFriend.removeIf(new Predicate() { // from class: com.disney.wdpro.friendsservices.model.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return FriendEntries.removeAlreadyConnectedFriends$lambda$1(function1, obj);
            }
        });
        return friendsOfFriend;
    }

    public final boolean removeArchivedEntries() {
        List<Friend> list = this.entries;
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.friendsservices.model.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FriendEntries.removeArchivedEntries$lambda$0((Friend) obj));
            }
        };
        return list.removeIf(new Predicate() { // from class: com.disney.wdpro.friendsservices.model.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return FriendEntries.removeArchivedEntries$lambda$1(function1, obj);
            }
        });
    }

    @NotNull
    public final List<Friend> renameTertiaries() {
        List<Friend> listFilterTertiary = filterTertiary();
        for (Friend friend : listFilterTertiary) {
            friend.setFirstName(Profile.FIRST_NAME);
            friend.setLastName(friend.getMepSerialNumber() != null ? "Pass " + friend.getMepSerialNumber() : Profile.LAST_NAME);
        }
        return listFilterTertiary;
    }

    public final int size() {
        return this.entries.size();
    }

    @NotNull
    public String toString() {
        return "FriendEntries(entries=" + this.entries + ")";
    }

    public FriendEntries(@NotNull List<Friend> list) {
        Intrinsics.checkNotNullParameter(list, "entries");
        this.entries = list;
        this.isEmpty = list.isEmpty();
    }

    public /* synthetic */ FriendEntries(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list);
    }
}
