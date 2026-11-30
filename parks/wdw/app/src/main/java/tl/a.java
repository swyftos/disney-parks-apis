package tl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.android.mdx.application.di.w2;
import com.disney.wdpro.dine.mvvm.common.util.AvatarUtil;
import com.disney.wdpro.dine.mvvm.modify.party.host.DineFriendManager;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import com.disney.wdpro.service.model.Media;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u000fB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\b2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0016¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u001a"}, d2 = {"Ltl/a;", "Lcom/disney/wdpro/dine/mvvm/modify/party/host/DineFriendManager;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;", "avatarUtil", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;)V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/friendsservices/model/Friend;", "friends", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "b", "(Ljava/util/List;)Ljava/util/List;", C4Constants.LogDomain.DEFAULT, "a", "(Lcom/disney/wdpro/friendsservices/model/Friend;)Ljava/lang/String;", "Ljava/util/concurrent/Future;", "getFamilyAndFriendsAsGuests", "()Ljava/util/concurrent/Future;", "guests", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "transformGuestsIntoUIPerson", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;", "Companion", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDineFriendManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineFriendManagerImpl.kt\ncom/disney/wdpro/android/mdx/dine/DineFriendManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1586#2:95\n1661#2,3:96\n1586#2:99\n1661#2,2:100\n296#2,2:102\n1663#2:104\n*S KotlinDebug\n*F\n+ 1 DineFriendManagerImpl.kt\ncom/disney/wdpro/android/mdx/dine/DineFriendManagerImpl\n*L\n41#1:95\n41#1:96,3\n55#1:99\n55#1:100,2\n65#1:102,2\n55#1:104\n*E\n"})
public final class a implements DineFriendManager {

    @NotNull
    public static final String XID = "xid";

    @NotNull
    private final AvatarUtil avatarUtil;

    @NotNull
    private final FriendManager friendManager;

    @Inject
    public a(@Named(w2.DINE_SYNCHRONOUS_FRIEND_MANAGER_INJECT_PARAM) @NotNull FriendManager friendManager, @NotNull AvatarUtil avatarUtil) {
        Intrinsics.checkNotNullParameter(friendManager, "friendManager");
        Intrinsics.checkNotNullParameter(avatarUtil, "avatarUtil");
        this.friendManager = friendManager;
        this.avatarUtil = avatarUtil;
    }

    private final String a(Friend friend) {
        String avatarLink = friend.getAvatarLink();
        if (avatarLink == null || avatarLink.length() == 0) {
            return C4Constants.LogDomain.DEFAULT;
        }
        String avatarLink2 = friend.getAvatarLink();
        Intrinsics.checkNotNull(avatarLink2);
        return (String) CollectionsKt.last(StringsKt.split$default(avatarLink2, new char[]{'/'}, false, 0, 6, (Object) null));
    }

    private final List<Guest> b(List<? extends Friend> friends) {
        Object next;
        List<? extends Friend> list = friends;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Friend friend : list) {
            Avatar avatarRetrieveAvatar = this.avatarUtil.retrieveAvatar(a(friend));
            Guest.Builder builderAvatarId = new Guest.Builder().swid(friend.getSwid()).guid(friend.getGuid()).firstName(friend.getFirstName()).lastName(friend.getLastName()).age(friend.getAge()).roles(CollectionsKt.arrayListOf(new String[]{"PARTICIPANT"})).avatarId(a(friend));
            Iterator it = friend.getGuestIdentifiers().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((GuestIdentifier) next).getType(), XID));
            GuestIdentifier guestIdentifier = (GuestIdentifier) next;
            Guest.Builder builderXid = builderAvatarId.xid(guestIdentifier != null ? guestIdentifier.getValue() : null);
            if (avatarRetrieveAvatar != null) {
                builderXid.avatar(new com.disney.wdpro.service.model.Avatar(avatarRetrieveAvatar.getId(), avatarRetrieveAvatar.getName(), MapsKt.mapOf(TuplesKt.to(com.disney.wdpro.service.model.Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.getKey(), new Media(avatarRetrieveAvatar.getImageAvatar())))));
            }
            arrayList.add(builderXid.build());
        }
        return arrayList;
    }

    @NotNull
    public Future<List<Guest>> getFamilyAndFriendsAsGuests() throws Throwable {
        FriendManager.RetrieveFriendsEvent retrieveFriendsEventRetrieveFriends = this.friendManager.retrieveFriends();
        if (retrieveFriendsEventRetrieveFriends.isSuccess()) {
            p pVarE = i.e(b(((FriendEntries) retrieveFriendsEventRetrieveFriends.getPayload()).getEntries()));
            Intrinsics.checkNotNull(pVarE);
            return pVarE;
        }
        Throwable throwable = retrieveFriendsEventRetrieveFriends.getThrowable();
        Intrinsics.checkNotNullExpressionValue(throwable, "getThrowable(...)");
        throw throwable;
    }

    @Nullable
    public List<UIPerson> transformGuestsIntoUIPerson(@NotNull List<? extends Guest> guests) {
        UIPerson uIPersonBuild;
        Intrinsics.checkNotNullParameter(guests, "guests");
        List<? extends Guest> list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Guest guest : list) {
            if (guest != null) {
                String firstName = guest.getFirstName();
                Intrinsics.checkNotNullExpressionValue(firstName, "getFirstName(...)");
                String lastName = guest.getLastName();
                Intrinsics.checkNotNullExpressionValue(lastName, "getLastName(...)");
                UIPerson.Builder builder = new UIPerson.Builder(firstName, lastName, guest.isOwner());
                Avatar avatarRetrieveAvatar = this.avatarUtil.retrieveAvatar(guest.getAvatarId());
                if (avatarRetrieveAvatar != null) {
                    builder.withAvatarURL(avatarRetrieveAvatar.getImageAvatar());
                    builder.withAvatarId(avatarRetrieveAvatar.getId());
                }
                uIPersonBuild = builder.build();
            } else {
                uIPersonBuild = null;
            }
            arrayList.add(uIPersonBuild);
        }
        return arrayList;
    }
}
