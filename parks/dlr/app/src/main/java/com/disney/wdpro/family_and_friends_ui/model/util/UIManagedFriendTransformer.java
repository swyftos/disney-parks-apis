package com.disney.wdpro.family_and_friends_ui.model.util;

import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.friendsservices.model.Friend;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/util/UIManagedFriendTransformer;", "", "<init>", "()V", "getUIManagedFriendFromFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "friend", "Lcom/disney/wdpro/friendsservices/model/Friend;", "getFriendFromUIManagedFriend", "uiManagedFriend", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UIManagedFriendTransformer {

    @NotNull
    public static final UIManagedFriendTransformer INSTANCE = new UIManagedFriendTransformer();

    private UIManagedFriendTransformer() {
    }

    @JvmStatic
    @NotNull
    public static final Friend getFriendFromUIManagedFriend(@NotNull UIManagedFriend uiManagedFriend) {
        Intrinsics.checkNotNullParameter(uiManagedFriend, "uiManagedFriend");
        return UIFriendTransformer.getFriendFromUIPerson(uiManagedFriend);
    }

    @JvmStatic
    @NotNull
    public static final UIManagedFriend getUIManagedFriendFromFriend(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        return new UIManagedFriend.Builder(UIFriendTransformer.INSTANCE.getUIFriendBuilder$family_and_friends_ui_release(friend), friend.getGuid()).withEmail(friend.getEmail()).withManagedBy(friend.getParentSwid()).withManagedByMe(true).build();
    }
}
