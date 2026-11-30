package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.utils.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J \u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0007J$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\r\u001a\u00020\u0005H\u0007J\u001d\u0010\u0012\u001a\u0004\u0018\u0001H\u0013\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0014\u001a\u0002H\u0013H\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendUtils;", StringUtils.EMPTY, "<init>", "()V", "getAvatarImageUrl", StringUtils.EMPTY, "profile", "Lcom/disney/wdpro/friendsservices/model/Profile;", "friendEntries", "Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "getFriend", "Lcom/disney/wdpro/friendsservices/model/Friend;", "getFriendByXid", GuestIdentifier.ID_TYPE_XID, Constants.FRIENDS, StringUtils.EMPTY, "getFamilyAndFriendsPlusMeIds", StringUtils.EMPTY, "clone", "T", "t", "(Ljava/lang/Object;)Ljava/lang/Object;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendUtils.kt\ncom/disney/wdpro/friendsservices/model/FriendUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1#2:89\n1#2:104\n295#3,2:90\n295#3,2:92\n1617#3,9:94\n1869#3:103\n1870#3:105\n1626#3:106\n*S KotlinDebug\n*F\n+ 1 FriendUtils.kt\ncom/disney/wdpro/friendsservices/model/FriendUtils\n*L\n54#1:104\n29#1:90,2\n47#1:92,2\n54#1:94,9\n54#1:103\n54#1:105\n54#1:106\n*E\n"})
public final class FriendUtils {

    @NotNull
    public static final FriendUtils INSTANCE = new FriendUtils();

    private FriendUtils() {
    }

    @JvmStatic
    @Nullable
    public static final <T> T clone(T t) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(t);
            objectOutputStream.close();
            ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            try {
                T t2 = (T) objectInputStream.readObject();
                objectInputStream.close();
                return t2;
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    @JvmStatic
    @NotNull
    public static final String getAvatarImageUrl(@NotNull Profile profile, @NotNull FriendEntries friendEntries) {
        Avatar avatar;
        String imageAvatar;
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(friendEntries, "friendEntries");
        Friend friend = getFriend(profile, friendEntries);
        return (friend == null || (avatar = friend.getAvatar()) == null || (imageAvatar = avatar.getImageAvatar()) == null) ? StringUtils.EMPTY : imageAvatar;
    }

    @JvmStatic
    @NotNull
    public static final List<String> getFamilyAndFriendsPlusMeIds(@NotNull List<? extends Friend> friends, @NotNull String xid) {
        Intrinsics.checkNotNullParameter(friends, Constants.FRIENDS);
        Intrinsics.checkNotNullParameter(xid, GuestIdentifier.ID_TYPE_XID);
        ArrayList arrayList = new ArrayList();
        arrayList.add(xid);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = friends.iterator();
        while (it.hasNext()) {
            String xid2 = ((Friend) it.next()).getXid();
            if (xid2 != null) {
                arrayList2.add(xid2);
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @JvmStatic
    @Nullable
    public static final Friend getFriend(@NotNull Profile profile, @NotNull FriendEntries friendEntries) {
        Object next;
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(friendEntries, "friendEntries");
        Iterator<T> it = friendEntries.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            Friend friend = (Friend) next;
            boolean z = false;
            boolean z2 = profile.getXid() != null && Intrinsics.areEqual(profile.getXid(), friend.getXid());
            boolean z3 = profile.getSwid() != null && Intrinsics.areEqual(profile.getSwid(), friend.getSwid());
            if (profile.getGuid() != null && Intrinsics.areEqual(profile.getGuid(), friend.getGuid())) {
                z = true;
            }
            if (z2 || z3 || z) {
                return (Friend) next;
            }
        }
        next = null;
        return (Friend) next;
    }

    @JvmStatic
    @Nullable
    public static final Friend getFriendByXid(@NotNull String xid, @NotNull List<? extends Friend> friends) {
        Object next;
        Intrinsics.checkNotNullParameter(xid, GuestIdentifier.ID_TYPE_XID);
        Intrinsics.checkNotNullParameter(friends, Constants.FRIENDS);
        Iterator<T> it = friends.iterator();
        while (it.hasNext()) {
            next = it.next();
            Friend friend = (Friend) next;
            if (Intrinsics.areEqual(xid, friend.getXid()) || Intrinsics.areEqual(xid, friend.getFormattedXid())) {
                return (Friend) next;
            }
        }
        next = null;
        return (Friend) next;
    }
}
