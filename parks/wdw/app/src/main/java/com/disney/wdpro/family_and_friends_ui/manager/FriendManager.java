package com.disney.wdpro.family_and_friends_ui.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsByPlans;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsLanding;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIReceivedInvitation;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.friendsservices.business.FriendApiClientImpl;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.friendsservices.model.Invite;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.service.model.AgeBand;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\bf\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0001:\u0019NOPQRSTUVWXYZ[\\]^_`abcdefJ\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'J\u0010\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH'J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H'J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010H'J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H'J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0019H'J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH'J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001fH'J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H'J\u0010\u0010&\u001a\u00020'2\u0006\u0010$\u001a\u00020\u001fH'J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0015H'J\u0010\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0015H'J\u0010\u0010,\u001a\u00020-2\u0006\u0010*\u001a\u00020.H'J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u001fH'J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\fH'J\b\u00105\u001a\u000206H'J\u0010\u00107\u001a\u0002082\u0006\u00104\u001a\u00020\fH'J\u0010\u00109\u001a\u00020:2\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\bH'J\b\u0010>\u001a\u00020?H'J\u0018\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020CH'J\u0010\u0010E\u001a\u00020F2\u0006\u0010*\u001a\u00020CH'J\u0010\u0010\u001c\u001a\u00020G2\u0006\u0010H\u001a\u00020CH'J\u0010\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020CH'J\u0010\u0010L\u001a\u00020M2\u0006\u0010\u000b\u001a\u00020\fH'¨\u0006gÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "fetchFriendsByPlans", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansEvent;", FriendApiClientImpl.AGE_BAND_PARAM, "Lcom/disney/wdpro/service/model/AgeBand;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansAndInvitationsEvent;", "refresh", "", "fetchSuggestedFriends", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SuggestedFriendsEvent;", "swid", "", "fetchFriendsAndUser", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsAndUserEvent;", "groupClassificationTypes", "", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "addSuggestedFriends", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AddSuggestedFriendsEvent;", "newAddFriends", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "acceptInvitation", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AcceptInvitationEvent;", "invitation", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "declineInvitation", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DeclineInvitationEvent;", "createManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedEvent;", "newManagedGuest", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "createManagedFriendAndInvite", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedAndInvitedEvent;", "disconnectUnmanagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectUnmanagedFriendEvent;", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "disconnectManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectManagedFriendEvent;", "updateManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateManagedFriendEvent;", "friend", "updateManagedFriendAvatar", "updateUnManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateUnManagedFriendEvent;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "sendInvitation", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SendInvitationEvent;", "existingManagedGuest", "resendInvitation", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ResendInvitationEvent;", "invitationId", "retrievePendingSentInvites", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrievePendingSentInvitesEvent;", "revokeInvite", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RevokeInviteEvent;", "retrieveGlobalSharePermission", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$GlobalSharePermissionEvent;", "updateGlobalSharePermission", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateGlobalSharePermissionEvent;", "shareFriends", "retrieveFriends", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrieveFriendsEvent;", "inviteManagedGuest", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteManagedGuestEvent;", "myManagedFriend", "Lcom/disney/wdpro/friendsservices/model/Friend;", "theirManagedFriend", "inviteRegisteredGuest", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteRegisteredGuestEvent;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$CreateManagedFriendEvent;", "newFriend", "createManagedFriendAndUpdateFriendsList", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$CreateFriendAndUpdateFriendsListEvent;", "friendToCreate", "retrieveSuggestedFriendsList", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrieveSuggestedFriendsListEvent;", "FriendsByPlansEvent", "FriendsByPlansAndInvitationsEvent", "SuggestedFriendsEvent", "FriendsAndUserEvent", "AddSuggestedFriendsEvent", "AcceptInvitationEvent", "DeclineInvitationEvent", "ManagedFriendCreatedEvent", "ManagedFriendCreatedAndInvitedEvent", "DisconnectUnmanagedFriendEvent", "DisconnectManagedFriendEvent", "UpdateManagedFriendEvent", "UpdateUnManagedFriendEvent", "SendInvitationEvent", "ResendInvitationEvent", "RetrievePendingSentInvitesEvent", "RevokeInviteEvent", "GlobalSharePermissionEvent", "UpdateGlobalSharePermissionEvent", "RetrieveFriendsEvent", "InviteManagedGuestEvent", "InviteRegisteredGuestEvent", "CreateManagedFriendEvent", "CreateFriendAndUpdateFriendsListEvent", "RetrieveSuggestedFriendsListEvent", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FriendManager extends CacheContextModifier<FriendManager> {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AcceptInvitationEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "invitation", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "getInvitation", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AcceptInvitationEvent extends t<Void> {

        @NotNull
        private final UIReceivedInvitation invitation;

        public AcceptInvitationEvent(@NotNull UIReceivedInvitation uIReceivedInvitation) {
            Intrinsics.checkNotNullParameter(uIReceivedInvitation, "invitation");
            this.invitation = uIReceivedInvitation;
        }

        @NotNull
        public final UIReceivedInvitation getInvitation() {
            return this.invitation;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AddSuggestedFriendsEvent;", "Lcom/disney/wdpro/commons/t;", "", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "addedFriends", "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "getAddedFriends", "()Ljava/util/List;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AddSuggestedFriendsEvent extends t<Boolean> {

        @NotNull
        private final List<UIPerson> addedFriends;

        /* JADX WARN: Multi-variable type inference failed */
        public AddSuggestedFriendsEvent(@NotNull List<? extends UIPerson> list) {
            Intrinsics.checkNotNullParameter(list, "addedFriends");
            this.addedFriends = list;
        }

        @NotNull
        public final List<UIPerson> getAddedFriends() {
            return this.addedFriends;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$CreateFriendAndUpdateFriendsListEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "<init>", "()V", "", "friendsList", "Ljava/util/List;", "getFriendsList", "()Ljava/util/List;", "setFriendsList", "(Ljava/util/List;)V", "myFriend", "Lcom/disney/wdpro/friendsservices/model/Friend;", "getMyFriend", "()Lcom/disney/wdpro/friendsservices/model/Friend;", "setMyFriend", "(Lcom/disney/wdpro/friendsservices/model/Friend;)V", "theirFriend", "getTheirFriend", "setTheirFriend", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateFriendAndUpdateFriendsListEvent extends t<Friend> {

        @Nullable
        private List<? extends Friend> friendsList;

        @Nullable
        private Friend myFriend;

        @Nullable
        private Friend theirFriend;

        @Nullable
        public final List<Friend> getFriendsList() {
            return this.friendsList;
        }

        @Nullable
        public final Friend getMyFriend() {
            return this.myFriend;
        }

        @Nullable
        public final Friend getTheirFriend() {
            return this.theirFriend;
        }

        public final void setFriendsList(@Nullable List<? extends Friend> list) {
            this.friendsList = list;
        }

        public final void setMyFriend(@Nullable Friend friend) {
            this.myFriend = friend;
        }

        public final void setTheirFriend(@Nullable Friend friend) {
            this.theirFriend = friend;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$CreateManagedFriendEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "<init>", "()V", "myFriend", "Lcom/disney/wdpro/friendsservices/model/Friend;", "getMyFriend", "()Lcom/disney/wdpro/friendsservices/model/Friend;", "setMyFriend", "(Lcom/disney/wdpro/friendsservices/model/Friend;)V", "theirFriend", "getTheirFriend", "setTheirFriend", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CreateManagedFriendEvent extends t<Friend> {

        @Nullable
        private Friend myFriend;

        @Nullable
        private Friend theirFriend;

        @Nullable
        public final Friend getMyFriend() {
            return this.myFriend;
        }

        @Nullable
        public final Friend getTheirFriend() {
            return this.theirFriend;
        }

        public final void setMyFriend(@Nullable Friend friend) {
            this.myFriend = friend;
        }

        public final void setTheirFriend(@Nullable Friend friend) {
            this.theirFriend = friend;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DeclineInvitationEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "invitation", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "getInvitation", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeclineInvitationEvent extends t<Void> {

        @NotNull
        private final UIReceivedInvitation invitation;

        public DeclineInvitationEvent(@NotNull UIReceivedInvitation uIReceivedInvitation) {
            Intrinsics.checkNotNullParameter(uIReceivedInvitation, "invitation");
            this.invitation = uIReceivedInvitation;
        }

        @NotNull
        public final UIReceivedInvitation getInvitation() {
            return this.invitation;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectManagedFriendEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisconnectManagedFriendEvent extends t<UIFriend> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectUnmanagedFriendEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisconnectUnmanagedFriendEvent extends t<UIFriend> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsAndUserEvent;", "Lcom/disney/wdpro/commons/t;", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FriendsAndUserEvent extends t<List<? extends UIFriend>> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansAndInvitationsEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsLanding;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FriendsByPlansAndInvitationsEvent extends t<UIFriendsLanding> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsByPlans;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FriendsByPlansEvent extends t<UIFriendsByPlans> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\u0004\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$GlobalSharePermissionEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "", "isSharingFriends", "<init>", "(Z)V", "Z", "()Z", "setSharingFriends", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GlobalSharePermissionEvent extends t<Void> {
        private boolean isSharingFriends;

        public GlobalSharePermissionEvent() {
            this(false, 1, null);
        }

        /* JADX INFO: renamed from: isSharingFriends, reason: from getter */
        public final boolean getIsSharingFriends() {
            return this.isSharingFriends;
        }

        public final void setSharingFriends(boolean z) {
            this.isSharingFriends = z;
        }

        public GlobalSharePermissionEvent(boolean z) {
            this.isSharingFriends = z;
        }

        public /* synthetic */ GlobalSharePermissionEvent(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteManagedGuestEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "myFriend", "theirFriend", "<init>", "(Lcom/disney/wdpro/friendsservices/model/Friend;Lcom/disney/wdpro/friendsservices/model/Friend;)V", "Lcom/disney/wdpro/friendsservices/model/Friend;", "getMyFriend", "()Lcom/disney/wdpro/friendsservices/model/Friend;", "getTheirFriend", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InviteManagedGuestEvent extends t<Void> {

        @NotNull
        private final Friend myFriend;

        @NotNull
        private final Friend theirFriend;

        public InviteManagedGuestEvent(@NotNull Friend friend, @NotNull Friend friend2) {
            Intrinsics.checkNotNullParameter(friend, "myFriend");
            Intrinsics.checkNotNullParameter(friend2, "theirFriend");
            this.myFriend = friend;
            this.theirFriend = friend2;
        }

        @NotNull
        public final Friend getMyFriend() {
            return this.myFriend;
        }

        @NotNull
        public final Friend getTheirFriend() {
            return this.theirFriend;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteRegisteredGuestEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InviteRegisteredGuestEvent extends t<Friend> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedAndInvitedEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ManagedFriendCreatedAndInvitedEvent extends t<UIManagedFriend> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ManagedFriendCreatedEvent extends t<UIManagedFriend> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ResendInvitationEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResendInvitationEvent extends t<Void> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrieveFriendsEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RetrieveFriendsEvent extends t<FriendEntries> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrievePendingSentInvitesEvent;", "Lcom/disney/wdpro/commons/t;", "", "Lcom/disney/wdpro/friendsservices/model/Invite;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RetrievePendingSentInvitesEvent extends t<List<? extends Invite>> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrieveSuggestedFriendsListEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/friendsservices/model/SuggestedFriendEntries;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RetrieveSuggestedFriendsListEvent extends t<SuggestedFriendEntries> {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RevokeInviteEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "", "isFailDueToConflict", "Z", "()Z", "setFailDueToConflict", "(Z)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RevokeInviteEvent extends t<Void> {
        private boolean isFailDueToConflict;

        /* JADX INFO: renamed from: isFailDueToConflict, reason: from getter */
        public final boolean getIsFailDueToConflict() {
            return this.isFailDueToConflict;
        }

        public final void setFailDueToConflict(boolean z) {
            this.isFailDueToConflict = z;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SendInvitationEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SendInvitationEvent extends t<Void> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SuggestedFriendsEvent;", "Lcom/disney/wdpro/commons/t;", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SuggestedFriendsEvent extends t<List<? extends UIPerson>> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\u0004\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateGlobalSharePermissionEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "", "isSharingFriends", "<init>", "(Z)V", "Z", "()Z", "setSharingFriends", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateGlobalSharePermissionEvent extends t<Void> {
        private boolean isSharingFriends;

        public UpdateGlobalSharePermissionEvent(boolean z) {
            this.isSharingFriends = z;
        }

        /* JADX INFO: renamed from: isSharingFriends, reason: from getter */
        public final boolean getIsSharingFriends() {
            return this.isSharingFriends;
        }

        public final void setSharingFriends(boolean z) {
            this.isSharingFriends = z;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateManagedFriendEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateManagedFriendEvent extends t<UIManagedFriend> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateUnManagedFriendEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateUnManagedFriendEvent extends t<UIRegisterFriend> {
    }

    @UIEvent
    @NotNull
    AcceptInvitationEvent acceptInvitation(@NotNull UIReceivedInvitation invitation);

    @UIEvent
    @NotNull
    AddSuggestedFriendsEvent addSuggestedFriends(@NotNull List<? extends UIPerson> newAddFriends);

    @UIEvent
    @NotNull
    CreateManagedFriendEvent createManagedFriend(@NotNull Friend newFriend);

    @UIEvent
    @NotNull
    ManagedFriendCreatedEvent createManagedFriend(@NotNull UIManagedFriend newManagedGuest);

    @UIEvent
    @NotNull
    ManagedFriendCreatedAndInvitedEvent createManagedFriendAndInvite(@NotNull UIManagedFriend newManagedGuest);

    @UIEvent
    @NotNull
    CreateFriendAndUpdateFriendsListEvent createManagedFriendAndUpdateFriendsList(@NotNull Friend friendToCreate);

    @UIEvent
    @NotNull
    DeclineInvitationEvent declineInvitation(@NotNull UIReceivedInvitation invitation);

    @UIEvent
    @NotNull
    DisconnectManagedFriendEvent disconnectManagedFriend(@NotNull UIManagedFriend uiFriend);

    @UIEvent
    @NotNull
    DisconnectUnmanagedFriendEvent disconnectUnmanagedFriend(@NotNull UIFriend uiFriend);

    @UIEvent
    @NotNull
    FriendsAndUserEvent fetchFriendsAndUser(@NotNull String swid, @NotNull List<? extends GroupClassificationType> groupClassificationTypes);

    @UIEvent
    @NotNull
    FriendsByPlansAndInvitationsEvent fetchFriendsByPlans(boolean refresh);

    @UIEvent
    @NotNull
    FriendsByPlansEvent fetchFriendsByPlans(@Nullable AgeBand ageBand);

    @UIEvent
    @NotNull
    SuggestedFriendsEvent fetchSuggestedFriends(@NotNull String swid);

    @UIEvent
    @NotNull
    InviteManagedGuestEvent inviteManagedGuest(@NotNull Friend myManagedFriend, @NotNull Friend theirManagedFriend);

    @UIEvent
    @NotNull
    InviteRegisteredGuestEvent inviteRegisteredGuest(@NotNull Friend friend);

    @UIEvent
    @NotNull
    ResendInvitationEvent resendInvitation(@NotNull String invitationId);

    @UIEvent
    @NotNull
    RetrieveFriendsEvent retrieveFriends();

    @UIEvent
    @NotNull
    GlobalSharePermissionEvent retrieveGlobalSharePermission(boolean refresh);

    @UIEvent
    @NotNull
    RetrievePendingSentInvitesEvent retrievePendingSentInvites();

    @UIEvent
    @NotNull
    RetrieveSuggestedFriendsListEvent retrieveSuggestedFriendsList(@NotNull String swid);

    @UIEvent
    @NotNull
    RevokeInviteEvent revokeInvite(@NotNull String invitationId);

    @UIEvent
    @NotNull
    SendInvitationEvent sendInvitation(@NotNull UIManagedFriend existingManagedGuest);

    @UIEvent
    @NotNull
    UpdateGlobalSharePermissionEvent updateGlobalSharePermission(boolean shareFriends);

    @UIEvent
    @NotNull
    UpdateManagedFriendEvent updateManagedFriend(@NotNull UIPerson friend);

    @UIEvent
    @NotNull
    UpdateManagedFriendEvent updateManagedFriendAvatar(@NotNull UIPerson friend);

    @UIEvent
    @NotNull
    UpdateUnManagedFriendEvent updateUnManagedFriend(@NotNull UIRegisterFriend friend);
}
