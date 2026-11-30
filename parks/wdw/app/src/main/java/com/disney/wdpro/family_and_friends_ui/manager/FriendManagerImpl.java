package com.disney.wdpro.family_and_friends_ui.manager;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsByPlans;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsLanding;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIReceiveInvitationContainer;
import com.disney.wdpro.family_and_friends_ui.model.UIReceivedInvitation;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.model.util.UIFriendTransformer;
import com.disney.wdpro.family_and_friends_ui.model.util.UIManagedFriendTransformer;
import com.disney.wdpro.family_and_friends_ui.model.util.UIRegisteredFriendTransformer;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.SentInvitationMatcher;
import com.disney.wdpro.friendsservices.XIdProvider;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClientImpl;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.ConnectedFriend;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendConnectionStatus;
import com.disney.wdpro.friendsservices.model.FriendsByPlans;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.friendsservices.model.Invite;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.disney.wdpro.friendsservices.model.dto.FriendDTO;
import com.disney.wdpro.friendsservices.model.dto.LinksDTO;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.common.base.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ä\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u0099\u00012\u00020\u0001:\u0002\u0099\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001e\u001a\u00020\u00102\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001b0\u00192\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J%\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00132\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*J%\u0010+\u001a\b\u0012\u0004\u0012\u00020(0\u00132\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010*J#\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b-\u0010\u0018J\u0019\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00101\u001a\u0002042\u0006\u00103\u001a\u00020 H\u0016¢\u0006\u0004\b1\u00105J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u00020\u001aH\u0016¢\u0006\u0004\b8\u00109J%\u0010=\u001a\u00020<2\u0006\u00106\u001a\u00020\u001a2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u0013H\u0016¢\u0006\u0004\b=\u0010>J\u001d\u0010A\u001a\u00020@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020(0\u0013H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020H2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010N\u001a\u00020M2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020P2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010V\u001a\u00020U2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020X2\u0006\u0010T\u001a\u00020KH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\\2\u0006\u0010[\u001a\u00020(H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\\2\u0006\u0010[\u001a\u00020(H\u0016¢\u0006\u0004\b_\u0010^J\u0017\u0010c\u001a\u00020b2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010g\u001a\u00020f2\u0006\u0010e\u001a\u00020KH\u0016¢\u0006\u0004\bg\u0010hJ\u0017\u0010k\u001a\u00020j2\u0006\u0010i\u001a\u00020\u001aH\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bn\u0010oJ\u0017\u0010q\u001a\u00020p2\u0006\u0010i\u001a\u00020\u001aH\u0016¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020s2\u0006\u00103\u001a\u00020 H\u0016¢\u0006\u0004\bt\u0010uJ\u0017\u0010x\u001a\u00020w2\u0006\u0010v\u001a\u00020 H\u0016¢\u0006\u0004\bx\u0010yJ\u000f\u0010{\u001a\u00020zH\u0016¢\u0006\u0004\b{\u0010|J#\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0006\u0010~\u001a\u00020}2\u0006\u0010\u007f\u001a\u00020}H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u0083\u0001\u001a\u00020}H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001a\u0010N\u001a\u00030\u0088\u00012\u0007\u0010\u0087\u0001\u001a\u00020}H\u0016¢\u0006\u0005\bN\u0010\u0089\u0001J\u001c\u0010\u008c\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008a\u0001\u001a\u00020}H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001b\u0010\u008f\u0001\u001a\u00030\u008e\u00012\u0006\u00106\u001a\u00020\u001aH\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0014\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0014\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0092\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0094\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0095\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0096\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0097\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManagerImpl;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "Lcom/disney/wdpro/friendsservices/business/FriendApiClient;", "friendApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/friendsservices/XIdProvider;", "xidProvider", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "avatarApiClient", "<init>", "(Lcom/disney/wdpro/friendsservices/business/FriendApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/friendsservices/XIdProvider;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;)V", "Lcom/disney/wdpro/friendsservices/model/SuggestedFriendEntries;", "suggestedFriendEntries", "", "populateSuggestedFriendsWithAvatars", "(Lcom/disney/wdpro/friendsservices/model/SuggestedFriendEntries;)V", "", "Lcom/disney/wdpro/friendsservices/model/Invite;", "receivedInvites", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceiveInvitationContainer;", "extractReceiveInvitations", "(Ljava/util/List;)Ljava/util/List;", "", "", "", "invites", "invite", "fillInvitationForUser", "(Ljava/util/Map;Lcom/disney/wdpro/friendsservices/model/Invite;)V", "", "isInvitationForLoggedUser", "(Lcom/disney/wdpro/friendsservices/model/Invite;)Z", "getIssuedToFriendProfileHref", "(Lcom/disney/wdpro/friendsservices/model/Invite;)Ljava/lang/String;", "Lcom/disney/wdpro/friendsservices/model/FriendsByPlans;", "friendsByPlan", "loggedUserSwid", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "extractFriendsWithPlans", "(Lcom/disney/wdpro/friendsservices/model/FriendsByPlans;Ljava/lang/String;)Ljava/util/List;", "extractFriendsWithoutPlans", "listWithDuplicates", "removeOlderInvitationDuplicates", "Lcom/disney/wdpro/service/model/AgeBand;", FriendApiClientImpl.AGE_BAND_PARAM, "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansEvent;", "fetchFriendsByPlans", "(Lcom/disney/wdpro/service/model/AgeBand;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansEvent;", "refresh", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansAndInvitationsEvent;", "(Z)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansAndInvitationsEvent;", "swid", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SuggestedFriendsEvent;", "fetchSuggestedFriends", "(Ljava/lang/String;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SuggestedFriendsEvent;", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "groupClassificationTypes", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsAndUserEvent;", "fetchFriendsAndUser", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsAndUserEvent;", "newAddFriends", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AddSuggestedFriendsEvent;", "addSuggestedFriends", "(Ljava/util/List;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AddSuggestedFriendsEvent;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "invitation", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AcceptInvitationEvent;", "acceptInvitation", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AcceptInvitationEvent;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DeclineInvitationEvent;", "declineInvitation", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DeclineInvitationEvent;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "newManagedGuest", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedEvent;", "createManagedFriend", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedEvent;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedAndInvitedEvent;", "createManagedFriendAndInvite", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ManagedFriendCreatedAndInvitedEvent;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "uiFriend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectUnmanagedFriendEvent;", "disconnectUnmanagedFriend", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectUnmanagedFriendEvent;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectManagedFriendEvent;", "disconnectManagedFriend", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DisconnectManagedFriendEvent;", "uiPerson", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateManagedFriendEvent;", "updateManagedFriend", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateManagedFriendEvent;", "updateManagedFriendAvatar", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "uiRegisteredFriend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateUnManagedFriendEvent;", "updateUnManagedFriend", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateUnManagedFriendEvent;", "existingManagedGuest", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SendInvitationEvent;", "sendInvitation", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$SendInvitationEvent;", "invitationId", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ResendInvitationEvent;", "resendInvitation", "(Ljava/lang/String;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$ResendInvitationEvent;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrievePendingSentInvitesEvent;", "retrievePendingSentInvites", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrievePendingSentInvitesEvent;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RevokeInviteEvent;", "revokeInvite", "(Ljava/lang/String;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RevokeInviteEvent;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$GlobalSharePermissionEvent;", "retrieveGlobalSharePermission", "(Z)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$GlobalSharePermissionEvent;", "shareFriends", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateGlobalSharePermissionEvent;", "updateGlobalSharePermission", "(Z)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateGlobalSharePermissionEvent;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrieveFriendsEvent;", "retrieveFriends", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrieveFriendsEvent;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "myManagedFriend", "theirManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteManagedGuestEvent;", "inviteManagedGuest", "(Lcom/disney/wdpro/friendsservices/model/Friend;Lcom/disney/wdpro/friendsservices/model/Friend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteManagedGuestEvent;", "friend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteRegisteredGuestEvent;", "inviteRegisteredGuest", "(Lcom/disney/wdpro/friendsservices/model/Friend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$InviteRegisteredGuestEvent;", "theirFriend", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$CreateManagedFriendEvent;", "(Lcom/disney/wdpro/friendsservices/model/Friend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$CreateManagedFriendEvent;", "friendToCreate", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$CreateFriendAndUpdateFriendsListEvent;", "createManagedFriendAndUpdateFriendsList", "(Lcom/disney/wdpro/friendsservices/model/Friend;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$CreateFriendAndUpdateFriendsListEvent;", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrieveSuggestedFriendsListEvent;", "retrieveSuggestedFriendsList", "(Ljava/lang/String;)Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$RetrieveSuggestedFriendsListEvent;", "noCache", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "preload", "Lcom/disney/wdpro/friendsservices/business/FriendApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/friendsservices/XIdProvider;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendManagerImpl.kt\ncom/disney/wdpro/family_and_friends_ui/manager/FriendManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1563#2:646\n1634#2,3:647\n1563#2:650\n1634#2,3:651\n808#2,11:654\n1761#2,3:665\n774#2:668\n865#2,2:669\n1869#2,2:671\n774#2:673\n865#2,2:674\n1563#2:676\n1634#2,3:677\n1563#2:680\n1634#2,3:681\n1563#2:684\n1634#2,3:685\n1869#2,2:688\n1869#2,2:690\n1563#2:692\n1634#2,3:693\n1563#2:696\n1634#2,3:697\n1563#2:700\n1634#2,3:701\n1056#2:704\n1669#2,4:705\n1673#2,4:710\n1#3:709\n*S KotlinDebug\n*F\n+ 1 FriendManagerImpl.kt\ncom/disney/wdpro/family_and_friends_ui/manager/FriendManagerImpl\n*L\n87#1:646\n87#1:647,3\n88#1:650\n88#1:651,3\n125#1:654,11\n126#1:665,3\n129#1:668\n129#1:669,2\n129#1:671,2\n153#1:673\n153#1:674,2\n154#1:676\n154#1:677,3\n172#1:680\n172#1:681,3\n189#1:684\n189#1:685,3\n513#1:688,2\n527#1:690,2\n535#1:692\n535#1:693,3\n595#1:696\n595#1:697,3\n605#1:700\n605#1:701,3\n618#1:704\n619#1:705,4\n619#1:710,4\n*E\n"})
public final class FriendManagerImpl implements FriendManager {

    @NotNull
    public static final String ERROR_RETRIEVE_PENDING_INVITATION = "Error while retrieving pending sent invitations";

    @NotNull
    public static final String ERROR_WHILE_RESENDING_INVITATION = "Error while re-sending an Invitation";

    @NotNull
    public static final String EVENT_ERROR_MSG_FRIENDS_LIST_EMPTY = "Friends list cannot be empty";

    @NotNull
    public static final String EVENT_ERROR_MSG_FRIEND_GUID_EMPTY = "Friend GUID cannot be empty";

    @NotNull
    public static final String EVENT_ERROR_MSG_FRIEND_GUID_NULL = "Friend GUID cannot be null";

    @NotNull
    public static final String EVENT_ERROR_MSG_INVITATION_ID_EMPTY = "Invitation ID cannot be empty";

    @NotNull
    public static final String EVENT_ERROR_MSG_SWID_EMPTY = "SWID cannot be empty";

    @NotNull
    private static final String GUEST_PART_OF_PROFILE_URI = "guest/";

    @NotNull
    private static final String LOGGED_USER_KEY = "loggedUser";

    @NotNull
    private static final String PROFILE_PART_OF_PROFILE_URI = "/profile";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final AvatarApiClient avatarApiClient;

    @NotNull
    private final FriendApiClient friendApiClient;

    @NotNull
    private final x time;

    @NotNull
    private final XIdProvider xidProvider;

    @Inject
    public FriendManagerImpl(@NotNull FriendApiClient friendApiClient, @NotNull AuthenticationManager authenticationManager, @NotNull XIdProvider xIdProvider, @NotNull x xVar, @NotNull AvatarApiClient avatarApiClient) {
        Intrinsics.checkNotNullParameter(friendApiClient, "friendApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(xIdProvider, "xidProvider");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        this.friendApiClient = friendApiClient;
        this.authenticationManager = authenticationManager;
        this.xidProvider = xIdProvider;
        this.time = xVar;
        this.avatarApiClient = avatarApiClient;
    }

    private final List<UIPerson> extractFriendsWithPlans(FriendsByPlans friendsByPlan, String loggedUserSwid) {
        List<ConnectedFriend> friendsWithPlans = friendsByPlan.getFriendsWithPlans();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(friendsWithPlans, 10));
        Iterator<T> it = friendsWithPlans.iterator();
        while (it.hasNext()) {
            arrayList.add(UIFriendTransformer.getUIPersonFromConnectedFriend((ConnectedFriend) it.next(), this.time, loggedUserSwid));
        }
        return arrayList;
    }

    private final List<UIPerson> extractFriendsWithoutPlans(FriendsByPlans friendsByPlan, String loggedUserSwid) {
        List<ConnectedFriend> friendsWithoutPlans = friendsByPlan.getFriendsWithoutPlans();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(friendsWithoutPlans, 10));
        Iterator<T> it = friendsWithoutPlans.iterator();
        while (it.hasNext()) {
            arrayList.add(UIFriendTransformer.getUIPersonFromConnectedFriend((ConnectedFriend) it.next(), this.time, loggedUserSwid));
        }
        return arrayList;
    }

    private final List<UIReceiveInvitationContainer> extractReceiveInvitations(List<? extends Invite> receivedInvites) {
        String avatarId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = removeOlderInvitationDuplicates(receivedInvites).iterator();
        while (it.hasNext()) {
            fillInvitationForUser(linkedHashMap, (Invite) it.next());
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<Invite>> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            List<Invite> value = entry.getValue();
            boolean zAreEqual = Intrinsics.areEqual(key, LOGGED_USER_KEY);
            String userFullName = FriendUtils.getUserFullName(((Invite) CollectionsKt.first(value)).getIssuedTo());
            List<Invite> list = value;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                UIReceivedInvitation uIReceivedInvitationFromInvite = UIFriendTransformer.getUIReceivedInvitationFromInvite((Invite) it2.next(), zAreEqual);
                UIPerson managedFriend = uIReceivedInvitationFromInvite.getManagedFriend();
                if (managedFriend != null && (avatarId = managedFriend.getAvatarId()) != null) {
                    UIPerson managedFriend2 = uIReceivedInvitationFromInvite.getManagedFriend();
                    Avatar avatarRetrieveAvatarByIdAndMediaKeySync = this.avatarApiClient.retrieveAvatarByIdAndMediaKeySync(avatarId, Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
                    managedFriend2.setAvatarURL(avatarRetrieveAvatarByIdAndMediaKeySync != null ? avatarRetrieveAvatarByIdAndMediaKeySync.getImageAvatar() : null);
                }
                arrayList2.add(uIReceivedInvitationFromInvite);
            }
            arrayList.add(new UIReceiveInvitationContainer(zAreEqual, userFullName, arrayList2));
        }
        return arrayList;
    }

    private final void fillInvitationForUser(Map<String, List<Invite>> invites, Invite invite) {
        String issuedToFriendProfileHref = isInvitationForLoggedUser(invite) ? LOGGED_USER_KEY : getIssuedToFriendProfileHref(invite);
        if (issuedToFriendProfileHref == null || issuedToFriendProfileHref.length() == 0) {
            return;
        }
        if (!invites.containsKey(issuedToFriendProfileHref)) {
            invites.put(issuedToFriendProfileHref, CollectionsKt.mutableListOf(new Invite[]{invite}));
            return;
        }
        List<Invite> list = invites.get(issuedToFriendProfileHref);
        Intrinsics.checkNotNull(list);
        list.add(invite);
    }

    private final String getIssuedToFriendProfileHref(Invite invite) {
        LinksDTO links;
        FriendDTO issuedTo = invite.getIssuedTo();
        if (issuedTo == null || (links = issuedTo.getLinks()) == null) {
            return null;
        }
        return links.getSelfLinkHref();
    }

    private final boolean isInvitationForLoggedUser(Invite invite) {
        String issuedToFriendProfileHref = getIssuedToFriendProfileHref(invite);
        if (issuedToFriendProfileHref == null || issuedToFriendProfileHref.length() == 0) {
            return false;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) issuedToFriendProfileHref, GUEST_PART_OF_PROFILE_URI, 0, false, 6, (Object) null) + 6;
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) issuedToFriendProfileHref, PROFILE_PART_OF_PROFILE_URI, 0, false, 6, (Object) null);
        String xid = this.xidProvider.getXid();
        String strSubstring = issuedToFriendProfileHref.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return Intrinsics.areEqual(xid, strSubstring);
    }

    private final void populateSuggestedFriendsWithAvatars(SuggestedFriendEntries suggestedFriendEntries) {
        List<SuggestedFriend> entries = suggestedFriendEntries.getEntries();
        if (entries != null) {
            for (SuggestedFriend suggestedFriend : entries) {
                AvatarApiClient avatarApiClient = this.avatarApiClient;
                String avatarId = suggestedFriend.getAvatarId();
                Intrinsics.checkNotNull(avatarId);
                Avatar avatarRetrieveAvatarByIdAndMediaKeySync = avatarApiClient.retrieveAvatarByIdAndMediaKeySync(avatarId, Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
                if (avatarRetrieveAvatarByIdAndMediaKeySync != null) {
                    suggestedFriend.setAvatarUrl(avatarRetrieveAvatarByIdAndMediaKeySync.getImageAvatar());
                }
            }
        }
    }

    private final List<Invite> removeOlderInvitationDuplicates(List<? extends Invite> listWithDuplicates) {
        String guestIdValue;
        List listSortedWith = CollectionsKt.sortedWith(listWithDuplicates, new Comparator() { // from class: com.disney.wdpro.family_and_friends_ui.manager.FriendManagerImpl$removeOlderInvitationDuplicates$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((Invite) t).getIssuedTimestamp(), ((Invite) t2).getIssuedTimestamp());
            }
        });
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            Invite invite = (Invite) obj;
            FriendDTO issuedBy = invite.getIssuedBy();
            Intrinsics.checkNotNull(issuedBy);
            String xid = issuedBy.getXid();
            if (xid == null) {
                LinksDTO links = issuedBy.getLinks();
                Intrinsics.checkNotNull(links);
                xid = FriendUtils.getXidFromSelfLink(links.getSelfLinkHref());
            }
            FriendDTO fromManagedGuest = invite.getFromManagedGuest();
            if (fromManagedGuest != null && (guestIdValue = fromManagedGuest.getGuestIdValue()) != null) {
                xid = guestIdValue;
            }
            FriendDTO issuedTo = invite.getIssuedTo();
            Intrinsics.checkNotNull(issuedTo);
            LinksDTO links2 = issuedTo.getLinks();
            Intrinsics.checkNotNull(links2);
            if (hashSet.add(TuplesKt.to(xid, links2.getSelfLink()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.AcceptInvitationEvent acceptInvitation(@NotNull UIReceivedInvitation invitation) {
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        FriendManager.AcceptInvitationEvent acceptInvitationEvent = new FriendManager.AcceptInvitationEvent(invitation);
        try {
            UIRegisterFriend registerFriend = invitation.getRegisterFriend();
            FriendApiClient friendApiClient = this.friendApiClient;
            String xid = registerFriend.getXid();
            Intrinsics.checkNotNull(xid);
            String invitationId = invitation.getInvitationId();
            AccessClassificationType accessClassification = registerFriend.getAccessClassification();
            Intrinsics.checkNotNull(accessClassification);
            String strName = accessClassification.name();
            GroupClassificationType groupClassification = registerFriend.getGroupClassification();
            Intrinsics.checkNotNull(groupClassification);
            friendApiClient.acceptInvite(xid, invitationId, strName, groupClassification.name());
            acceptInvitationEvent.setResult(true);
            return acceptInvitationEvent;
        } catch (Exception e) {
            acceptInvitationEvent.setException(e);
            return acceptInvitationEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.AddSuggestedFriendsEvent addSuggestedFriends(@NotNull List<? extends UIPerson> newAddFriends) {
        Intrinsics.checkNotNullParameter(newAddFriends, "newAddFriends");
        FriendManager.AddSuggestedFriendsEvent addSuggestedFriendsEvent = new FriendManager.AddSuggestedFriendsEvent(newAddFriends);
        try {
            s.p(!newAddFriends.isEmpty(), EVENT_ERROR_MSG_FRIENDS_LIST_EMPTY, new Object[0]);
            FriendApiClient friendApiClient = this.friendApiClient;
            List<? extends UIPerson> list = newAddFriends;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(UIFriendTransformer.getFriendFromUIPerson((UIPerson) it.next()));
            }
            addSuggestedFriendsEvent.setResult(friendApiClient.createBulkInviteRequest(arrayList));
            return addSuggestedFriendsEvent;
        } catch (Exception e) {
            addSuggestedFriendsEvent.setException(e);
            return addSuggestedFriendsEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.ManagedFriendCreatedEvent createManagedFriend(@NotNull UIManagedFriend newManagedGuest) {
        Intrinsics.checkNotNullParameter(newManagedGuest, "newManagedGuest");
        FriendManager.ManagedFriendCreatedEvent managedFriendCreatedEvent = new FriendManager.ManagedFriendCreatedEvent();
        try {
            managedFriendCreatedEvent.setResult(UIManagedFriendTransformer.getUIManagedFriendFromFriend(this.friendApiClient.createManagedFriend(UIManagedFriendTransformer.getFriendFromUIManagedFriend(newManagedGuest))));
            return managedFriendCreatedEvent;
        } catch (Exception e) {
            managedFriendCreatedEvent.setException(e);
            return managedFriendCreatedEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.ManagedFriendCreatedAndInvitedEvent createManagedFriendAndInvite(@NotNull UIManagedFriend newManagedGuest) {
        Intrinsics.checkNotNullParameter(newManagedGuest, "newManagedGuest");
        FriendManager.ManagedFriendCreatedAndInvitedEvent managedFriendCreatedAndInvitedEvent = new FriendManager.ManagedFriendCreatedAndInvitedEvent();
        try {
            s.p(newManagedGuest.getEmail() != null, "New managed guest email cannot be null", new Object[0]);
            managedFriendCreatedAndInvitedEvent.setResult(UIManagedFriendTransformer.getUIManagedFriendFromFriend(this.friendApiClient.inviteRegisteredGuest(this.friendApiClient.createManagedFriend(UIManagedFriendTransformer.getFriendFromUIManagedFriend(newManagedGuest)))));
            return managedFriendCreatedAndInvitedEvent;
        } catch (Exception e) {
            managedFriendCreatedAndInvitedEvent.setException(e);
            return managedFriendCreatedAndInvitedEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.CreateFriendAndUpdateFriendsListEvent createManagedFriendAndUpdateFriendsList(@NotNull Friend friendToCreate) {
        Intrinsics.checkNotNullParameter(friendToCreate, "friendToCreate");
        FriendManager.CreateFriendAndUpdateFriendsListEvent createFriendAndUpdateFriendsListEvent = new FriendManager.CreateFriendAndUpdateFriendsListEvent();
        try {
            createFriendAndUpdateFriendsListEvent.setTheirFriend(friendToCreate);
            Friend friendCreateManagedFriend = this.friendApiClient.createManagedFriend(friendToCreate);
            createFriendAndUpdateFriendsListEvent.setMyFriend(friendCreateManagedFriend);
            createFriendAndUpdateFriendsListEvent.setResult(friendCreateManagedFriend);
            createFriendAndUpdateFriendsListEvent.setFriendsList(this.friendApiClient.retrieveFriends().getEntries());
            return createFriendAndUpdateFriendsListEvent;
        } catch (Exception e) {
            createFriendAndUpdateFriendsListEvent.setException(e);
            return createFriendAndUpdateFriendsListEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.DeclineInvitationEvent declineInvitation(@NotNull UIReceivedInvitation invitation) {
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        FriendManager.DeclineInvitationEvent declineInvitationEvent = new FriendManager.DeclineInvitationEvent(invitation);
        try {
            String string = StringsKt.trim((CharSequence) invitation.getInvitationId()).toString();
            s.p(string.length() > 0, EVENT_ERROR_MSG_INVITATION_ID_EMPTY, new Object[0]);
            this.friendApiClient.rejectInvite(string);
            declineInvitationEvent.setResult(true);
            return declineInvitationEvent;
        } catch (Exception e) {
            declineInvitationEvent.setException(e);
            return declineInvitationEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.DisconnectManagedFriendEvent disconnectManagedFriend(@NotNull UIManagedFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        FriendManager.DisconnectManagedFriendEvent disconnectManagedFriendEvent = new FriendManager.DisconnectManagedFriendEvent();
        try {
            String guid = uiFriend.getGuid();
            String string = guid != null ? StringsKt.trim((CharSequence) guid).toString() : null;
            boolean z = true;
            s.p(string != null, EVENT_ERROR_MSG_FRIEND_GUID_NULL, new Object[0]);
            Intrinsics.checkNotNull(string);
            if (string.length() <= 0) {
                z = false;
            }
            s.p(z, EVENT_ERROR_MSG_FRIEND_GUID_EMPTY, new Object[0]);
            this.friendApiClient.deleteManagedFriend(string);
            disconnectManagedFriendEvent.setResult(uiFriend);
            return disconnectManagedFriendEvent;
        } catch (Exception e) {
            disconnectManagedFriendEvent.setException(e);
            return disconnectManagedFriendEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.DisconnectUnmanagedFriendEvent disconnectUnmanagedFriend(@NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        FriendManager.DisconnectUnmanagedFriendEvent disconnectUnmanagedFriendEvent = new FriendManager.DisconnectUnmanagedFriendEvent();
        try {
            String xid = uiFriend.getXid();
            s.p(!(xid == null || xid.length() == 0), "Friend XID cannot be null or empty", new Object[0]);
            FriendApiClient friendApiClient = this.friendApiClient;
            String xid2 = uiFriend.getXid();
            Intrinsics.checkNotNull(xid2);
            friendApiClient.deleteUnmanagedFriend(xid2);
            disconnectUnmanagedFriendEvent.setResult(uiFriend);
            return disconnectUnmanagedFriendEvent;
        } catch (Exception e) {
            disconnectUnmanagedFriendEvent.setException(e);
            return disconnectUnmanagedFriendEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.FriendsAndUserEvent fetchFriendsAndUser(@NotNull String swid, @NotNull List<? extends GroupClassificationType> groupClassificationTypes) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(groupClassificationTypes, "groupClassificationTypes");
        FriendManager.FriendsAndUserEvent friendsAndUserEvent = new FriendManager.FriendsAndUserEvent();
        ArrayList arrayList = new ArrayList();
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        if (userMinimumProfile != null) {
            arrayList.add(UIFriendTransformer.getUIFriendFromProfile(userMinimumProfile));
        }
        try {
            List<Friend> entries = ((FriendApiClient) this.friendApiClient.noCache()).retrieveFriends(groupClassificationTypes).getEntries();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<T> it = entries.iterator();
            while (it.hasNext()) {
                arrayList2.add(UIFriendTransformer.getUIFriendFromFriend((Friend) it.next()));
            }
            arrayList.addAll(arrayList2);
        } catch (IOException e) {
            friendsAndUserEvent.setException(e);
        }
        friendsAndUserEvent.setResult(arrayList);
        return friendsAndUserEvent;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.FriendsByPlansEvent fetchFriendsByPlans(@Nullable AgeBand ageBand) {
        UIFriendsByPlans uIFriendsByPlans;
        FriendManager.FriendsByPlansEvent friendsByPlansEvent = new FriendManager.FriendsByPlansEvent();
        try {
            FriendsByPlans friendsByPlansRetrieveFriendsByPlans = ((FriendApiClient) this.friendApiClient.noCache()).retrieveFriendsByPlans(ageBand);
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid != null) {
                List<UIPerson> listExtractFriendsWithPlans = extractFriendsWithPlans(friendsByPlansRetrieveFriendsByPlans, userSwid);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listExtractFriendsWithPlans, 10));
                for (UIPerson uIPerson : listExtractFriendsWithPlans) {
                    Intrinsics.checkNotNull(uIPerson, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIFriend");
                    arrayList.add((UIFriend) uIPerson);
                }
                List<UIPerson> listExtractFriendsWithoutPlans = extractFriendsWithoutPlans(friendsByPlansRetrieveFriendsByPlans, userSwid);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listExtractFriendsWithoutPlans, 10));
                for (UIPerson uIPerson2 : listExtractFriendsWithoutPlans) {
                    Intrinsics.checkNotNull(uIPerson2, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIFriend");
                    arrayList2.add((UIFriend) uIPerson2);
                }
                uIFriendsByPlans = new UIFriendsByPlans(arrayList, arrayList2);
            } else {
                uIFriendsByPlans = new UIFriendsByPlans(CollectionsKt.emptyList(), CollectionsKt.emptyList());
            }
            friendsByPlansEvent.setResult(uIFriendsByPlans);
            return friendsByPlansEvent;
        } catch (IOException e) {
            friendsByPlansEvent.setException(e);
            return friendsByPlansEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.SuggestedFriendsEvent fetchSuggestedFriends(@NotNull String swid) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(swid, "swid");
        FriendManager.SuggestedFriendsEvent suggestedFriendsEvent = new FriendManager.SuggestedFriendsEvent();
        try {
            s.p(StringsKt.trim((CharSequence) swid).toString().length() > 0, EVENT_ERROR_MSG_SWID_EMPTY, new Object[0]);
            List<SuggestedFriend> entries = ((FriendApiClient) this.friendApiClient.noCache()).retrieveSuggestedFriendsList(swid).getEntries();
            if (entries != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : entries) {
                    if (((SuggestedFriend) obj).getStatus() == FriendConnectionStatus.NOT_CONNECTED) {
                        arrayList.add(obj);
                    }
                }
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(UIFriendTransformer.getUIPersonFromSuggestedFriend((SuggestedFriend) it.next()));
                }
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            suggestedFriendsEvent.setResult(listEmptyList);
            return suggestedFriendsEvent;
        } catch (Exception e) {
            suggestedFriendsEvent.setException(e);
            return suggestedFriendsEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.InviteManagedGuestEvent inviteManagedGuest(@NotNull Friend myManagedFriend, @NotNull Friend theirManagedFriend) {
        Intrinsics.checkNotNullParameter(myManagedFriend, "myManagedFriend");
        Intrinsics.checkNotNullParameter(theirManagedFriend, "theirManagedFriend");
        FriendManager.InviteManagedGuestEvent inviteManagedGuestEvent = new FriendManager.InviteManagedGuestEvent(myManagedFriend, theirManagedFriend);
        try {
            this.friendApiClient.inviteManagedGuest(myManagedFriend, theirManagedFriend);
            inviteManagedGuestEvent.setResult(true);
            return inviteManagedGuestEvent;
        } catch (Exception e) {
            inviteManagedGuestEvent.setException(e);
            return inviteManagedGuestEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.InviteRegisteredGuestEvent inviteRegisteredGuest(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        FriendManager.InviteRegisteredGuestEvent inviteRegisteredGuestEvent = new FriendManager.InviteRegisteredGuestEvent();
        try {
            inviteRegisteredGuestEvent.setResult(this.friendApiClient.inviteRegisteredGuest(friend));
            return inviteRegisteredGuestEvent;
        } catch (Exception e) {
            inviteRegisteredGuestEvent.setException(e);
            return inviteRegisteredGuestEvent;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public FriendManager m111noCache() {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public FriendManager m112preload() {
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.ResendInvitationEvent resendInvitation(@NotNull String invitationId) {
        Intrinsics.checkNotNullParameter(invitationId, "invitationId");
        FriendManager.ResendInvitationEvent resendInvitationEvent = new FriendManager.ResendInvitationEvent();
        try {
            String string = StringsKt.trim((CharSequence) invitationId).toString();
            s.p(string.length() > 0, EVENT_ERROR_MSG_INVITATION_ID_EMPTY, new Object[0]);
            this.friendApiClient.resendInvite(string);
            resendInvitationEvent.setResult(true);
            return resendInvitationEvent;
        } catch (Exception e) {
            resendInvitationEvent.setException(e);
            return resendInvitationEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.RetrieveFriendsEvent retrieveFriends() {
        FriendManager.RetrieveFriendsEvent retrieveFriendsEvent = new FriendManager.RetrieveFriendsEvent();
        try {
            retrieveFriendsEvent.setResult(this.friendApiClient.retrieveFriends());
            return retrieveFriendsEvent;
        } catch (IOException e) {
            retrieveFriendsEvent.setException(e);
            return retrieveFriendsEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.GlobalSharePermissionEvent retrieveGlobalSharePermission(boolean refresh) {
        FriendManager.GlobalSharePermissionEvent globalSharePermissionEvent = new FriendManager.GlobalSharePermissionEvent(false, 1, null);
        try {
            globalSharePermissionEvent.setSharingFriends(!Intrinsics.areEqual((refresh ? (FriendApiClient) this.friendApiClient.noCache() : this.friendApiClient).retrieveShareSetting(), "BLOCK_ALL"));
            globalSharePermissionEvent.setResult(true);
            return globalSharePermissionEvent;
        } catch (IOException e) {
            globalSharePermissionEvent.setException(e);
            return globalSharePermissionEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.RetrievePendingSentInvitesEvent retrievePendingSentInvites() {
        FriendManager.RetrievePendingSentInvitesEvent retrievePendingSentInvitesEvent = new FriendManager.RetrievePendingSentInvitesEvent();
        try {
            retrievePendingSentInvitesEvent.setResult(this.friendApiClient.retrievePendingSentInvites());
            return retrievePendingSentInvitesEvent;
        } catch (Exception e) {
            retrievePendingSentInvitesEvent.setException(e);
            return retrievePendingSentInvitesEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.RetrieveSuggestedFriendsListEvent retrieveSuggestedFriendsList(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        FriendManager.RetrieveSuggestedFriendsListEvent retrieveSuggestedFriendsListEvent = new FriendManager.RetrieveSuggestedFriendsListEvent();
        try {
            SuggestedFriendEntries suggestedFriendEntriesRetrieveSuggestedFriendsList = this.friendApiClient.retrieveSuggestedFriendsList(swid);
            populateSuggestedFriendsWithAvatars(suggestedFriendEntriesRetrieveSuggestedFriendsList);
            retrieveSuggestedFriendsListEvent.setResult(suggestedFriendEntriesRetrieveSuggestedFriendsList);
            return retrieveSuggestedFriendsListEvent;
        } catch (Exception e) {
            retrieveSuggestedFriendsListEvent.setException(e);
            return retrieveSuggestedFriendsListEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.RevokeInviteEvent revokeInvite(@NotNull String invitationId) {
        Intrinsics.checkNotNullParameter(invitationId, "invitationId");
        FriendManager.RevokeInviteEvent revokeInviteEvent = new FriendManager.RevokeInviteEvent();
        try {
            this.friendApiClient.revokeInvite(invitationId);
            revokeInviteEvent.setResult(true);
            return revokeInviteEvent;
        } catch (IOException e) {
            revokeInviteEvent.setException(e);
            return revokeInviteEvent;
        } catch (i0 e2) {
            revokeInviteEvent.setException(e2);
            if (e2.getStatusCode() == 409) {
                revokeInviteEvent.setFailDueToConflict(true);
            }
            return revokeInviteEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.SendInvitationEvent sendInvitation(@NotNull UIManagedFriend existingManagedGuest) {
        Intrinsics.checkNotNullParameter(existingManagedGuest, "existingManagedGuest");
        FriendManager.SendInvitationEvent sendInvitationEvent = new FriendManager.SendInvitationEvent();
        try {
            String email = existingManagedGuest.getEmail();
            String string = email != null ? StringsKt.trim((CharSequence) email).toString() : null;
            s.u(string, "Managed guest email cannot be null", new Object[0]);
            Intrinsics.checkNotNull(string);
            s.p(string.length() > 0, "Managed guest email cannot be empty", new Object[0]);
            this.friendApiClient.inviteRegisteredGuest(UIManagedFriendTransformer.getFriendFromUIManagedFriend(existingManagedGuest));
            sendInvitationEvent.setResult(true);
            return sendInvitationEvent;
        } catch (Exception e) {
            sendInvitationEvent.setException(e);
            return sendInvitationEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.UpdateGlobalSharePermissionEvent updateGlobalSharePermission(boolean shareFriends) {
        FriendManager.UpdateGlobalSharePermissionEvent updateGlobalSharePermissionEvent = new FriendManager.UpdateGlobalSharePermissionEvent(shareFriends);
        try {
            this.friendApiClient.updateShareSetting(shareFriends);
            updateGlobalSharePermissionEvent.setResult(true);
            return updateGlobalSharePermissionEvent;
        } catch (IOException e) {
            updateGlobalSharePermissionEvent.setSharingFriends(!shareFriends);
            updateGlobalSharePermissionEvent.setException(e);
            return updateGlobalSharePermissionEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.UpdateManagedFriendEvent updateManagedFriend(@NotNull UIPerson uiPerson) {
        Intrinsics.checkNotNullParameter(uiPerson, "uiPerson");
        FriendManager.UpdateManagedFriendEvent updateManagedFriendEvent = new FriendManager.UpdateManagedFriendEvent();
        try {
            s.p(uiPerson instanceof UIManagedFriend, "Friend is not an instance of UIManagedFriend", new Object[0]);
            updateManagedFriendEvent.setResult(UIManagedFriendTransformer.getUIManagedFriendFromFriend(this.friendApiClient.updateManagedFriend(UIManagedFriendTransformer.getFriendFromUIManagedFriend((UIManagedFriend) uiPerson))));
            return updateManagedFriendEvent;
        } catch (Exception e) {
            updateManagedFriendEvent.setException(e);
            return updateManagedFriendEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.UpdateManagedFriendEvent updateManagedFriendAvatar(@NotNull UIPerson uiPerson) {
        String id;
        Intrinsics.checkNotNullParameter(uiPerson, "uiPerson");
        FriendManager.UpdateManagedFriendEvent updateManagedFriendEvent = new FriendManager.UpdateManagedFriendEvent();
        try {
            s.p(uiPerson instanceof UIManagedFriend, "Friend is not an instance of UIManagedFriend", new Object[0]);
            Friend friendFromUIManagedFriend = UIManagedFriendTransformer.getFriendFromUIManagedFriend((UIManagedFriend) uiPerson);
            Avatar avatar = friendFromUIManagedFriend.getAvatar();
            String string = (avatar == null || (id = avatar.getId()) == null) ? null : StringsKt.trim((CharSequence) id).toString();
            boolean z = true;
            s.p(string != null, "Friend avatar ID cannot be null", new Object[0]);
            Intrinsics.checkNotNull(string);
            if (string.length() <= 0) {
                z = false;
            }
            s.p(z, "Friend avatar ID cannot be empty", new Object[0]);
            updateManagedFriendEvent.setResult(UIManagedFriendTransformer.getUIManagedFriendFromFriend(this.friendApiClient.updateManagedFriend(friendFromUIManagedFriend)));
            return updateManagedFriendEvent;
        } catch (Exception e) {
            updateManagedFriendEvent.setException(e);
            return updateManagedFriendEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.UpdateUnManagedFriendEvent updateUnManagedFriend(@NotNull UIRegisterFriend uiRegisteredFriend) {
        Intrinsics.checkNotNullParameter(uiRegisteredFriend, "uiRegisteredFriend");
        FriendManager.UpdateUnManagedFriendEvent updateUnManagedFriendEvent = new FriendManager.UpdateUnManagedFriendEvent();
        try {
            updateUnManagedFriendEvent.setResult(UIRegisteredFriendTransformer.getUIRegisteredFriendFromFriend(this.friendApiClient.updateUnmanagedFriend(UIRegisteredFriendTransformer.getFriendFromUIRegisteredGuest(uiRegisteredFriend))));
            return updateUnManagedFriendEvent;
        } catch (IOException e) {
            updateUnManagedFriendEvent.setException(e);
            return updateUnManagedFriendEvent;
        } catch (NullPointerException e2) {
            updateUnManagedFriendEvent.setException(e2);
            return updateUnManagedFriendEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.CreateManagedFriendEvent createManagedFriend(@NotNull Friend theirFriend) {
        Intrinsics.checkNotNullParameter(theirFriend, "theirFriend");
        FriendManager.CreateManagedFriendEvent createManagedFriendEvent = new FriendManager.CreateManagedFriendEvent();
        try {
            createManagedFriendEvent.setTheirFriend(theirFriend);
            Friend friendCreateManagedFriend = this.friendApiClient.createManagedFriend(theirFriend);
            createManagedFriendEvent.setMyFriend(friendCreateManagedFriend);
            createManagedFriendEvent.setResult(friendCreateManagedFriend);
            return createManagedFriendEvent;
        } catch (Exception e) {
            createManagedFriendEvent.setException(e);
            return createManagedFriendEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.FriendManager
    @NotNull
    public FriendManager.FriendsByPlansAndInvitationsEvent fetchFriendsByPlans(boolean refresh) {
        FriendManager.FriendsByPlansAndInvitationsEvent friendsByPlansAndInvitationsEvent = new FriendManager.FriendsByPlansAndInvitationsEvent();
        try {
            FriendApiClient friendApiClient = refresh ? (FriendApiClient) this.friendApiClient.noCache() : this.friendApiClient;
            FriendsByPlans friendsByPlansRetrieveFriendsByPlans = friendApiClient.retrieveFriendsByPlans();
            List arrayList = new ArrayList();
            List arrayList2 = new ArrayList();
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid != null) {
                arrayList = CollectionsKt.toMutableList(extractFriendsWithPlans(friendsByPlansRetrieveFriendsByPlans, userSwid));
                arrayList2 = CollectionsKt.toMutableList(extractFriendsWithoutPlans(friendsByPlansRetrieveFriendsByPlans, userSwid));
            }
            UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
            if (userMinimumProfile != null) {
                UIPerson meFriendItemFromProfile = UIFriendTransformer.getMeFriendItemFromProfile(userMinimumProfile);
                if (!arrayList.isEmpty()) {
                    arrayList.add(0, meFriendItemFromProfile);
                } else {
                    arrayList2.add(0, meFriendItemFromProfile);
                }
            }
            List<Invite> listRetrievePendingReceivedInvites = friendApiClient.retrievePendingReceivedInvites();
            boolean z = !Intrinsics.areEqual("BLOCK_ALL", friendApiClient.retrieveShareSetting());
            List listPlus = CollectionsKt.plus(arrayList, arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listPlus) {
                if (obj instanceof UIFriend) {
                    arrayList3.add(obj);
                }
            }
            if (!arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    if (((UIFriend) it.next()).isInvitationPending()) {
                        List<Invite> listRetrievePendingSentInvites = friendApiClient.retrievePendingSentInvites();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : arrayList3) {
                            if (((UIFriend) obj2).isInvitationPending()) {
                                arrayList4.add(obj2);
                            }
                        }
                        Iterator it2 = arrayList4.iterator();
                        while (it2.hasNext()) {
                            SentInvitationMatcher.INSTANCE.enrichFriend((UIFriend) it2.next(), listRetrievePendingSentInvites);
                        }
                        break;
                    }
                }
            }
            friendsByPlansAndInvitationsEvent.setResult(new UIFriendsLanding(arrayList, arrayList2, extractReceiveInvitations(listRetrievePendingReceivedInvites), z));
            return friendsByPlansAndInvitationsEvent;
        } catch (IOException e) {
            friendsByPlansAndInvitationsEvent.setException(e);
            return friendsByPlansAndInvitationsEvent;
        }
    }
}
