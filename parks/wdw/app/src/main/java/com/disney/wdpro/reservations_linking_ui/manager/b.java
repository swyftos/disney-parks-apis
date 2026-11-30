package com.disney.wdpro.reservations_linking_ui.manager;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.google.common.base.s;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes26.dex */
public class b implements a {
    private final AvatarApiClient avatarApiClient;
    private final FriendApiClient friendApiClient;

    @Inject
    public b(FriendApiClient friendApiClient, AvatarApiClient avatarApiClient) {
        this.friendApiClient = friendApiClient;
        this.avatarApiClient = avatarApiClient;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.a
    public a.C0012a createManagedFriend(Friend friend) {
        s.s(friend);
        a.C0012a c0012a = new a.C0012a();
        try {
            Friend friendCreateManagedFriend = this.friendApiClient.createManagedFriend(friend);
            c0012a.setResult(friendCreateManagedFriend);
            c0012a.setMyFriend(friendCreateManagedFriend);
            c0012a.setTheirFriend(friend);
            return c0012a;
        } catch (Exception e) {
            c0012a.setException(e);
            return c0012a;
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.a
    public a.b inviteManagedGuest(Friend friend, Friend friend2) {
        s.s(friend);
        s.s(friend2);
        a.b bVar = new a.b(friend, friend2);
        try {
            this.friendApiClient.inviteManagedGuest(friend, friend2);
            bVar.setResult(true);
            return bVar;
        } catch (Exception e) {
            bVar.setException(e);
            return bVar;
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.a
    public a.c inviteRegisteredGuest(Friend friend) {
        s.s(friend);
        a.c cVar = new a.c();
        try {
            this.friendApiClient.inviteRegisteredGuest(friend);
            cVar.setResult(friend);
            return cVar;
        } catch (Exception e) {
            cVar.setException(e);
            return cVar;
        }
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a noCache() {
        return null;
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a preload() {
        return null;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.a
    public a.d retrieveFriends() {
        a.d dVar = new a.d();
        try {
            dVar.setResult(this.friendApiClient.retrieveFriends());
            return dVar;
        } catch (Exception e) {
            dVar.setException(e);
            return dVar;
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.a
    public a.e retrieveSuggestedFriendsList(String str) {
        a.e eVar = new a.e();
        try {
            SuggestedFriendEntries suggestedFriendEntriesRetrieveSuggestedFriendsList = this.friendApiClient.retrieveSuggestedFriendsList(str);
            if (suggestedFriendEntriesRetrieveSuggestedFriendsList != null) {
                for (SuggestedFriend suggestedFriend : suggestedFriendEntriesRetrieveSuggestedFriendsList.getEntries()) {
                    Avatar avatarRetrieveAvatarByIdAndMediaKeySync = this.avatarApiClient.retrieveAvatarByIdAndMediaKeySync(suggestedFriend.getAvatarId(), Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
                    if (avatarRetrieveAvatarByIdAndMediaKeySync != null) {
                        suggestedFriend.setAvatarUrl(avatarRetrieveAvatarByIdAndMediaKeySync.getImageAvatar());
                    }
                }
            }
            eVar.setResult(suggestedFriendEntriesRetrieveSuggestedFriendsList);
            return eVar;
        } catch (Exception e) {
            eVar.setException(e);
            return eVar;
        }
    }
}
