package com.disney.wdpro.friendsservices.business;

import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.FriendIdentifierContainer;
import com.disney.wdpro.friendsservices.model.FriendsByPlans;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import com.disney.wdpro.friendsservices.model.Invite;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.service.model.AgeBand;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00013J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH'J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH'J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH'J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH'J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005H'J\b\u0010\u0016\u001a\u00020\u0017H'J\u0018\u0010\u0016\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H'J\b\u0010\u001b\u001a\u00020\u0005H'J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000bH'J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH'J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005H'J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0019H'J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0019H'J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005H'J\u0016\u0010)\u001a\u00020\u000b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\u0019H'J\b\u0010+\u001a\u00020,H'J\u0012\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H'J\u0010\u0010/\u001a\u0002002\u0006\u0010(\u001a\u00020\u0005H'J\n\u00101\u001a\u0004\u0018\u000102H'¨\u00064À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/FriendApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "acceptInvite", StringUtils.EMPTY, "issuedByXid", StringUtils.EMPTY, "invitationId", "accessClassificationCode", "groupClassificationCode", "rejectInvite", "inviteManagedGuest", StringUtils.EMPTY, "myManagedFriend", "Lcom/disney/wdpro/friendsservices/model/Friend;", "theirManagedFriend", "inviteRegisteredGuest", Constants.FRIEND, "createManagedFriend", "newFriend", "updateManagedFriend", "deleteManagedFriend", GuestIdentifier.ID_TYPE_GUID, "retrieveFriends", "Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "groupClassificationTypes", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "retrieveShareSetting", "updateShareSetting", "shareFriendsWithOthers", "updateUnmanagedFriend", "deleteUnmanagedFriend", GuestIdentifier.ID_TYPE_XID, "retrievePendingReceivedInvites", "Lcom/disney/wdpro/friendsservices/model/Invite;", "retrievePendingSentInvites", "resendInvite", "revokeInvite", "retrieveSuggestedFriendsList", "Lcom/disney/wdpro/friendsservices/model/SuggestedFriendEntries;", "swid", "createBulkInviteRequest", "friendsToBeInvited", "retrieveFriendsByPlans", "Lcom/disney/wdpro/friendsservices/model/FriendsByPlans;", FriendApiClientImpl.AGE_BAND_PARAM, "Lcom/disney/wdpro/service/model/AgeBand;", "retrieveFriendsIdentifiers", "Lcom/disney/wdpro/friendsservices/model/FriendIdentifierContainer;", "getProfile", "Lcom/disney/wdpro/friendsservices/model/Profile;", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FriendApiClient extends CacheContextModifier<FriendApiClient> {

    @NotNull
    public static final String BLOCK_ALL = "BLOCK_ALL";

    @NotNull
    public static final String BLOCK_NONE = "BLOCK_NONE";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String FRIEND_REGION = "FriendApiClient";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/FriendApiClient$Companion;", StringUtils.EMPTY, "<init>", "()V", "BLOCK_ALL", StringUtils.EMPTY, "BLOCK_NONE", "FRIEND_REGION", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String BLOCK_ALL = "BLOCK_ALL";

        @NotNull
        public static final String BLOCK_NONE = "BLOCK_NONE";

        @NotNull
        public static final String FRIEND_REGION = "FriendApiClient";

        private Companion() {
        }
    }

    @CacheEvict
    void acceptInvite(@NotNull String issuedByXid, @NotNull String invitationId, @NotNull String accessClassificationCode, @NotNull String groupClassificationCode) throws IOException;

    @CacheEvict
    boolean createBulkInviteRequest(@NotNull List<? extends Friend> friendsToBeInvited) throws IOException;

    @CacheEvict(regions = {"fastpass", "FriendApiClient"})
    @NotNull
    Friend createManagedFriend(@NotNull Friend newFriend) throws IOException, CloneNotSupportedException;

    @CacheEvict
    void deleteManagedFriend(@NotNull String guid) throws IOException;

    @CacheEvict
    void deleteUnmanagedFriend(@NotNull String xid) throws IOException;

    @Cacheable
    @Nullable
    Profile getProfile() throws IOException;

    @CacheEvict
    boolean inviteManagedGuest(@NotNull Friend myManagedFriend, @NotNull Friend theirManagedFriend) throws IOException;

    @CacheEvict
    @NotNull
    Friend inviteRegisteredGuest(@NotNull Friend friend) throws IOException;

    @CacheEvict
    void rejectInvite(@NotNull String invitationId) throws IOException;

    @CacheEvict
    void resendInvite(@NotNull String invitationId) throws IOException;

    @Cacheable
    @NotNull
    FriendEntries retrieveFriends() throws IOException;

    @Cacheable
    @NotNull
    FriendEntries retrieveFriends(@Nullable List<? extends GroupClassificationType> groupClassificationTypes) throws IOException;

    @Cacheable
    @NotNull
    FriendsByPlans retrieveFriendsByPlans() throws IOException;

    @Cacheable
    @NotNull
    FriendsByPlans retrieveFriendsByPlans(@Nullable AgeBand ageBand) throws IOException;

    @Cacheable
    @NotNull
    FriendIdentifierContainer retrieveFriendsIdentifiers(@NotNull String swid) throws IOException;

    @Cacheable
    @NotNull
    List<Invite> retrievePendingReceivedInvites() throws IOException;

    @Cacheable
    @NotNull
    List<Invite> retrievePendingSentInvites() throws IOException;

    @Cacheable
    @NotNull
    String retrieveShareSetting() throws IOException;

    @Cacheable
    @NotNull
    SuggestedFriendEntries retrieveSuggestedFriendsList(@NotNull String swid) throws Exception;

    @CacheEvict
    void revokeInvite(@NotNull String invitationId) throws IOException;

    @CacheEvict
    @NotNull
    Friend updateManagedFriend(@NotNull Friend friend) throws IOException;

    @CacheEvict
    @NotNull
    String updateShareSetting(boolean shareFriendsWithOthers) throws IOException;

    @CacheEvict
    @NotNull
    Friend updateUnmanagedFriend(@NotNull Friend friend) throws IOException;
}
