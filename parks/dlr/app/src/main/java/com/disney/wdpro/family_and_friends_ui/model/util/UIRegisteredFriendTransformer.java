package com.disney.wdpro.family_and_friends_ui.model.util;

import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.friendsservices.model.Friend;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/util/UIRegisteredFriendTransformer;", "", "<init>", "()V", "getFriendFromUIRegisteredGuest", "Lcom/disney/wdpro/friendsservices/model/Friend;", "friend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "getUIRegisteredFriendFromFriend", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UIRegisteredFriendTransformer {

    @NotNull
    public static final UIRegisteredFriendTransformer INSTANCE = new UIRegisteredFriendTransformer();

    private UIRegisteredFriendTransformer() {
    }

    @JvmStatic
    @NotNull
    public static final Friend getFriendFromUIRegisteredGuest(@NotNull UIRegisterFriend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        Friend friendFromUIPerson = UIFriendTransformer.getFriendFromUIPerson(friend);
        friendFromUIPerson.setAccessClassification(friend.getAccessClassification());
        friendFromUIPerson.setGroupClassification(friend.getGroupClassification());
        return friendFromUIPerson;
    }

    @JvmStatic
    @NotNull
    public static final UIRegisterFriend getUIRegisteredFriendFromFriend(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        UIFriend.Builder uIFriendBuilder$family_and_friends_ui_release = UIFriendTransformer.INSTANCE.getUIFriendBuilder$family_and_friends_ui_release(friend);
        String swid = friend.getSwid();
        Intrinsics.checkNotNull(swid);
        return new UIRegisterFriend.Builder(uIFriendBuilder$family_and_friends_ui_release, swid).withAccessClassification(friend.getAccessClassification()).withGroupClassification(friend.getGroupClassification()).build();
    }
}
