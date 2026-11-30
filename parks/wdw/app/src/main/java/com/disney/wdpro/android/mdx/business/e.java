package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public interface e extends CacheContextModifier<e> {

    public static class a extends ResponseEvent<Friend> {
        private List<Friend> friendsList;
        private Friend myFriend;
        private Friend theirFriend;

        public List<Friend> a() {
            return this.friendsList;
        }

        public void b(List<Friend> list) {
            this.friendsList = list;
        }

        public void c(Friend friend) {
            this.myFriend = friend;
        }

        public void d(Friend friend) {
            this.theirFriend = friend;
        }
    }

    public static class b extends ResponseEvent<Friend> {
        private Friend myFriend;
        private Friend theirFriend;

        public Friend a() {
            return this.myFriend;
        }

        public Friend b() {
            return this.theirFriend;
        }

        public void c(Friend friend) {
            this.myFriend = friend;
        }

        public void d(Friend friend) {
            this.theirFriend = friend;
        }
    }

    public static class c extends ResponseEvent<Void> {
        private Friend myFriend;
        private Friend theirFriend;

        public c(Friend friend, Friend friend2) {
            this.myFriend = friend;
            this.theirFriend = friend2;
        }
    }

    public static class d extends ResponseEvent<Friend> {
    }

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.business.e$e, reason: collision with other inner class name */
    public static class C0029e extends ResponseEvent<FriendEntries> {
    }

    public static class f extends ResponseEvent<SuggestedFriendEntries> {
    }

    @UIEvent
    b createManagedFriend(Friend friend);

    @UIEvent
    a createManagedFriendAndUpdateFriendsList(Friend friend);

    @UIEvent
    c inviteManagedGuest(Friend friend, Friend friend2);

    @UIEvent
    d inviteRegisteredGuest(Friend friend);

    @UIEvent
    C0029e retrieveFriends();

    @UIEvent
    f retrieveSuggestedFriendsList(String str);
}
