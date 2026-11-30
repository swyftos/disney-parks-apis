package com.disney.wdpro.reservations_linking_ui.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: classes26.dex */
public interface a extends CacheContextModifier<a> {

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.manager.a$a, reason: collision with other inner class name */
    public static class C0012a extends t<Friend> {
        private Friend myFriend;
        private Friend theirFriend;

        public Friend getMyFriend() {
            return this.myFriend;
        }

        public Friend getTheirFriend() {
            return this.theirFriend;
        }

        public void setMyFriend(Friend friend) {
            this.myFriend = friend;
        }

        public void setTheirFriend(Friend friend) {
            this.theirFriend = friend;
        }
    }

    public static class b extends t<Void> {
        private Friend myFriend;
        private Friend theirFriend;

        public b(Friend friend, Friend friend2) {
            this.myFriend = friend;
            this.theirFriend = friend2;
        }
    }

    public static class c extends t<Friend> {
    }

    public static class d extends t<FriendEntries> {
    }

    public static class e extends t<SuggestedFriendEntries> {
    }

    @UIEvent
    C0012a createManagedFriend(Friend friend);

    @UIEvent
    b inviteManagedGuest(Friend friend, Friend friend2);

    @UIEvent
    c inviteRegisteredGuest(Friend friend);

    @UIEvent
    d retrieveFriends();

    @UIEvent
    e retrieveSuggestedFriendsList(String str);
}
