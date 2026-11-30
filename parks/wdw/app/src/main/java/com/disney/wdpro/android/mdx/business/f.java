package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.google.common.base.s;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes32.dex */
public class f implements e {
    private AvatarApiClient avatarApiClient;
    private FriendApiClient friendApiClient;

    @Inject
    public f(FriendApiClient friendApiClient, AvatarApiClient avatarApiClient) {
        this.friendApiClient = friendApiClient;
        this.avatarApiClient = avatarApiClient;
    }

    @Override // com.disney.wdpro.android.mdx.business.e
    public e.b createManagedFriend(Friend friend) {
        s.s(friend);
        e.b bVar = new e.b();
        try {
            Friend friendCreateManagedFriend = this.friendApiClient.createManagedFriend(friend);
            bVar.setResult(friendCreateManagedFriend);
            bVar.c(friendCreateManagedFriend);
            bVar.d(friend);
            return bVar;
        } catch (Exception e) {
            bVar.setException(e);
            return bVar;
        }
    }

    @Override // com.disney.wdpro.android.mdx.business.e
    public e.a createManagedFriendAndUpdateFriendsList(Friend friend) {
        s.s(friend);
        e.a aVar = new e.a();
        try {
            Friend friendCreateManagedFriend = this.friendApiClient.createManagedFriend(friend);
            List<Friend> entries = this.friendApiClient.retrieveFriends().getEntries();
            aVar.c(friendCreateManagedFriend);
            aVar.d(friend);
            aVar.setResult(friendCreateManagedFriend);
            aVar.b(entries);
            return aVar;
        } catch (Exception e) {
            aVar.setException(e);
            return aVar;
        }
    }

    @Override // com.disney.wdpro.android.mdx.business.e
    public e.c inviteManagedGuest(Friend friend, Friend friend2) {
        s.s(friend);
        s.s(friend2);
        e.c cVar = new e.c(friend, friend2);
        try {
            this.friendApiClient.inviteManagedGuest(friend, friend2);
            cVar.setResult(true);
            return cVar;
        } catch (Exception e) {
            cVar.setException(e);
            return cVar;
        }
    }

    @Override // com.disney.wdpro.android.mdx.business.e
    public e.d inviteRegisteredGuest(Friend friend) {
        s.s(friend);
        e.d dVar = new e.d();
        try {
            this.friendApiClient.inviteRegisteredGuest(friend);
            dVar.setResult(friend);
            return dVar;
        } catch (Exception e) {
            dVar.setException(e);
            return dVar;
        }
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public e noCache() {
        return null;
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public e preload() {
        return null;
    }

    @Override // com.disney.wdpro.android.mdx.business.e
    public e.C0029e retrieveFriends() {
        e.C0029e c0029e = new e.C0029e();
        try {
            c0029e.setResult(this.friendApiClient.retrieveFriends());
            return c0029e;
        } catch (Exception e) {
            c0029e.setException(e);
            return c0029e;
        }
    }

    @Override // com.disney.wdpro.android.mdx.business.e
    public e.f retrieveSuggestedFriendsList(String str) {
        e.f fVar = new e.f();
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
            fVar.setResult(suggestedFriendEntriesRetrieveSuggestedFriendsList);
            return fVar;
        } catch (Exception e) {
            fVar.setException(e);
            return fVar;
        }
    }
}
