package com.disney.wdpro.friendsservices.business;

import android.os.Build;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.disney.wdpro.friendsservices.FriendEnvironment;
import com.disney.wdpro.friendsservices.XIdProvider;
import com.disney.wdpro.friendsservices.deserializer.DateDeserializer;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.ConnectedFriend;
import com.disney.wdpro.friendsservices.model.ContactInfo;
import com.disney.wdpro.friendsservices.model.CreateInvitations;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendConnectionStatus;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.FriendEntriesMapper;
import com.disney.wdpro.friendsservices.model.FriendIdentifierContainer;
import com.disney.wdpro.friendsservices.model.FriendMapper;
import com.disney.wdpro.friendsservices.model.FriendsByPlans;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import com.disney.wdpro.friendsservices.model.Invitation;
import com.disney.wdpro.friendsservices.model.Invite;
import com.disney.wdpro.friendsservices.model.InvitedGuestName;
import com.disney.wdpro.friendsservices.model.InvitedGuestProfile;
import com.disney.wdpro.friendsservices.model.InvitedManagedGuest;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.ReceivedInvite;
import com.disney.wdpro.friendsservices.model.SentInvite;
import com.disney.wdpro.friendsservices.model.SharePhotoPassClassificationType;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.disney.wdpro.friendsservices.model.VerificationFactor;
import com.disney.wdpro.friendsservices.model.dto.FriendDTO;
import com.disney.wdpro.friendsservices.model.dto.FriendEntriesDTO;
import com.disney.wdpro.friendsservices.model.dto.LinkDTO;
import com.disney.wdpro.friendsservices.model.dto.LinksDTO;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.util.URLUtils;
import com.google.common.base.s;
import com.google.common.collect.q1;
import com.google.common.collect.y0;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000kotlin.text.Regex;
import p000kotlin.text.StringsKt;
import re.a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \u0096\u00012\u00020\u0001:\u0002\u0096\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010\"J+\u0010,\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J#\u00104\u001a\b\u0012\u0004\u0012\u00020\u0017022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001702H\u0002¢\u0006\u0004\b4\u00105J+\u00107\u001a\u00020+2\u0006\u00106\u001a\u00020\u00172\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b7\u00108J\u001b\u0010:\u001a\u0004\u0018\u00010\u00142\b\u00109\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b:\u0010;J\u001b\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u0014H\u0002¢\u0006\u0004\b?\u0010;J\u0017\u0010B\u001a\u00020)2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\bD\u0010EJ\u0011\u0010F\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\bF\u0010EJ/\u0010K\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u0014H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020+2\u0006\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010R\u001a\u00020Q2\u0006\u0010O\u001a\u00020\u001a2\u0006\u0010P\u001a\u00020\u001aH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020\u001aH\u0016¢\u0006\u0004\bW\u0010UJ\u0017\u0010X\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bX\u0010UJ\u0017\u0010Z\u001a\u00020+2\u0006\u0010Y\u001a\u00020\u0014H\u0016¢\u0006\u0004\bZ\u0010NJ\u000f\u0010[\u001a\u00020\u001fH\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010[\u001a\u00020\u001f2\u000e\u0010^\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010\u0016H\u0016¢\u0006\u0004\b[\u0010_J\u000f\u0010`\u001a\u00020\u0014H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\u00142\u0006\u0010b\u001a\u00020QH\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\be\u0010UJ\u0017\u0010g\u001a\u00020+2\u0006\u0010f\u001a\u00020\u0014H\u0016¢\u0006\u0004\bg\u0010NJ\u0015\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\bh\u0010iJ\u0015\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\bj\u0010iJ\u0017\u0010k\u001a\u00020+2\u0006\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bk\u0010NJ\u0017\u0010l\u001a\u00020+2\u0006\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bl\u0010NJ\u0017\u0010n\u001a\u00020.2\u0006\u0010m\u001a\u00020\u0014H\u0016¢\u0006\u0004\bn\u0010oJ\u001d\u0010q\u001a\u00020Q2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016H\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020#H\u0016¢\u0006\u0004\bs\u0010tJ\u0019\u0010s\u001a\u00020#2\b\u0010v\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0004\bs\u0010wJ\u0017\u0010y\u001a\u00020x2\u0006\u0010m\u001a\u00020\u0014H\u0016¢\u0006\u0004\by\u0010zJ\u0011\u0010|\u001a\u0004\u0018\u00010{H\u0016¢\u0006\u0004\b|\u0010}R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010~R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u007fR\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0080\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0081\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0082\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0083\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0084\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0085\u0001R'\u0010\u0088\u0001\u001a\r \u0087\u0001*\u0005\u0018\u00010\u0086\u00010\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R)\u0010\u008c\u0001\u001a\u00020Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R)\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010a\"\u0005\b\u0095\u0001\u0010N¨\u0006\u0097\u0001"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/FriendApiClientImpl;", "Lcom/disney/wdpro/friendsservices/business/FriendApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "Lcom/disney/wdpro/httpclient/x;", "client", "Lcom/disney/wdpro/friendsservices/XIdProvider;", "xidProvider", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "authEnv", "Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "friendEnv", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "avatarApiClient", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/friendsservices/XIdProvider;Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;Lcom/disney/wdpro/friendsservices/FriendEnvironment;Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/n;)V", "", "urlToFormat", "", "Lcom/disney/wdpro/friendsservices/model/Invite;", "retrieveReceiveInvitationWithURLFormat", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "friend", "Lcom/disney/wdpro/friendsservices/model/InvitedManagedGuest;", "createInvitedManagedGuest", "(Lcom/disney/wdpro/friendsservices/model/Friend;)Lcom/disney/wdpro/friendsservices/model/InvitedManagedGuest;", "Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "friendEntries", "cleanUpFriendsResponseAndSetAvatars", "(Lcom/disney/wdpro/friendsservices/model/FriendEntries;)Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "Lcom/disney/wdpro/friendsservices/model/FriendsByPlans;", "friendsByPlans", "setAvatarsOnFriendsByPlans", "(Lcom/disney/wdpro/friendsservices/model/FriendsByPlans;)Lcom/disney/wdpro/friendsservices/model/FriendsByPlans;", "setAvatarsOnFriendEntries", "", "Lcom/disney/wdpro/facility/model/Avatar;", "avatars", "", "setAvatarOnFriend", "(Lcom/disney/wdpro/friendsservices/model/Friend;Ljava/util/Map;)V", "Lcom/disney/wdpro/friendsservices/model/SuggestedFriendEntries;", "suggestedFriends", "setAvatarsOnSuggestedFriends", "(Lcom/disney/wdpro/friendsservices/model/SuggestedFriendEntries;)Lcom/disney/wdpro/friendsservices/model/SuggestedFriendEntries;", "", "invites", "setAvatarsOnListOfInvites", "(Ljava/util/List;)Ljava/util/List;", "invite", "setAvatarOnInvite", "(Lcom/disney/wdpro/friendsservices/model/Invite;Ljava/util/Map;)V", "avatarLink", "getAvatarId", "(Ljava/lang/String;)Ljava/lang/String;", "retrieveAvatarsAsMap", "()Ljava/util/Map;", "avatarId", "splitAvatarId", "Lcom/disney/wdpro/service/model/Avatar;", "profileAvatar", "transformAvatar", "(Lcom/disney/wdpro/service/model/Avatar;)Lcom/disney/wdpro/facility/model/Avatar;", "noCache", "()Lcom/disney/wdpro/friendsservices/business/FriendApiClient;", "preload", "issuedByXid", "invitationId", "accessClassificationCode", "groupClassificationCode", "acceptInvite", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "rejectInvite", "(Ljava/lang/String;)V", "myManagedFriend", "theirManagedFriend", "", "inviteManagedGuest", "(Lcom/disney/wdpro/friendsservices/model/Friend;Lcom/disney/wdpro/friendsservices/model/Friend;)Z", "inviteRegisteredGuest", "(Lcom/disney/wdpro/friendsservices/model/Friend;)Lcom/disney/wdpro/friendsservices/model/Friend;", "newFriend", "createManagedFriend", "updateManagedFriend", "guid", "deleteManagedFriend", "retrieveFriends", "()Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "groupClassificationTypes", "(Ljava/util/List;)Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "retrieveShareSetting", "()Ljava/lang/String;", "shareFriendsWithOthers", "updateShareSetting", "(Z)Ljava/lang/String;", "updateUnmanagedFriend", GuestIdentifier.ID_TYPE_XID, "deleteUnmanagedFriend", "retrievePendingReceivedInvites", "()Ljava/util/List;", "retrievePendingSentInvites", "resendInvite", "revokeInvite", "swid", "retrieveSuggestedFriendsList", "(Ljava/lang/String;)Lcom/disney/wdpro/friendsservices/model/SuggestedFriendEntries;", "friendsToBeInvited", "createBulkInviteRequest", "(Ljava/util/List;)Z", "retrieveFriendsByPlans", "()Lcom/disney/wdpro/friendsservices/model/FriendsByPlans;", "Lcom/disney/wdpro/service/model/AgeBand;", FriendApiClientImpl.AGE_BAND_PARAM, "(Lcom/disney/wdpro/service/model/AgeBand;)Lcom/disney/wdpro/friendsservices/model/FriendsByPlans;", "Lcom/disney/wdpro/friendsservices/model/FriendIdentifierContainer;", "retrieveFriendsIdentifiers", "(Ljava/lang/String;)Lcom/disney/wdpro/friendsservices/model/FriendIdentifierContainer;", "Lcom/disney/wdpro/friendsservices/model/Profile;", "getProfile", "()Lcom/disney/wdpro/friendsservices/model/Profile;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/friendsservices/XIdProvider;", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/n;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "pattern", "Ljava/util/regex/Pattern;", "getPattern", "()Ljava/util/regex/Pattern;", Constants.QR_CODE_LIVE_PARAM, "Z", "getQrCodeLive", "()Z", "setQrCodeLive", "(Z)V", "tripIds", "Ljava/lang/String;", "getTripIds", "setTripIds", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Singleton
@Instrumented
@SourceDebugExtension({"SMAP\nFriendApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendApiClientImpl.kt\ncom/disney/wdpro/friendsservices/business/FriendApiClientImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,806:1\n1#2:807\n1869#3,2:808\n1869#3,2:810\n1869#3,2:812\n1869#3,2:814\n1208#3,2:816\n1236#3,4:818\n*S KotlinDebug\n*F\n+ 1 FriendApiClientImpl.kt\ncom/disney/wdpro/friendsservices/business/FriendApiClientImpl\n*L\n509#1:808,2\n686#1:810,2\n721#1:812,2\n734#1:814,2\n767#1:816,2\n767#1:818,4\n*E\n"})
public final class FriendApiClientImpl implements FriendApiClient {

    @NotNull
    public static final String AGE_BAND_PARAM = "ageBand";

    @NotNull
    public static final String SENSOR_DATA_HEADER = "X-acf-sensor-data";

    @NotNull
    public static final String USER_AGENT_VALUE = "%s/%s(%s) Android/%s";

    @NotNull
    private final AuthEnvironment authEnv;

    @NotNull
    private final AuthenticationManager authManager;

    @NotNull
    private final AvatarApiClient avatarApiClient;

    @NotNull
    private final x client;

    @NotNull
    private final FriendEnvironment friendEnv;

    @NotNull
    private final n parkAppConfiguration;
    private final Pattern pattern;
    private boolean qrCodeLive;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @Nullable
    private String tripIds;

    @NotNull
    private final XIdProvider xidProvider;

    @Inject
    public FriendApiClientImpl(@NotNull AuthenticationManager authenticationManager, @NotNull x xVar, @NotNull XIdProvider xIdProvider, @NotNull AuthEnvironment authEnvironment, @NotNull FriendEnvironment friendEnvironment, @NotNull AvatarApiClient avatarApiClient, @NotNull com.disney.wdpro.commons.x xVar2, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        Intrinsics.checkNotNullParameter(xVar, "client");
        Intrinsics.checkNotNullParameter(xIdProvider, "xidProvider");
        Intrinsics.checkNotNullParameter(authEnvironment, "authEnv");
        Intrinsics.checkNotNullParameter(friendEnvironment, "friendEnv");
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        Intrinsics.checkNotNullParameter(xVar2, "time");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.authManager = authenticationManager;
        this.client = xVar;
        this.xidProvider = xIdProvider;
        this.authEnv = authEnvironment;
        this.friendEnv = friendEnvironment;
        this.avatarApiClient = avatarApiClient;
        this.time = xVar2;
        this.parkAppConfiguration = nVar;
        this.pattern = Pattern.compile(Constants.REGEX_NUMBERS);
    }

    private final FriendEntries cleanUpFriendsResponseAndSetAvatars(FriendEntries friendEntries) {
        friendEntries.removeArchivedEntries();
        friendEntries.renameTertiaries();
        return setAvatarsOnFriendEntries(friendEntries);
    }

    private final InvitedManagedGuest createInvitedManagedGuest(Friend friend) {
        InvitedManagedGuest invitedManagedGuest = new InvitedManagedGuest(null, 1, null);
        InvitedGuestProfile invitedGuestProfile = new InvitedGuestProfile(null, (short) 0, 3, null);
        InvitedGuestName invitedGuestName = new InvitedGuestName(null, null, null, null, null, 31, null);
        invitedGuestName.setFirstName(friend.getFirstName());
        invitedGuestName.setLastName(friend.getLastName());
        invitedGuestName.setMiddleName(friend.getMiddleName());
        invitedGuestName.setSuffix(friend.getSuffix());
        invitedGuestName.setTitle(friend.getTitle());
        invitedGuestProfile.setName(invitedGuestName);
        invitedGuestProfile.setAge((short) friend.getAge());
        invitedManagedGuest.setProfile(invitedGuestProfile);
        return invitedManagedGuest;
    }

    private final String getAvatarId(String avatarLink) {
        if (avatarLink == null || avatarLink.length() == 0) {
            return null;
        }
        Matcher matcher = this.pattern.matcher(avatarLink);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    private final Map<String, Avatar> retrieveAvatarsAsMap() {
        try {
            List entries = this.avatarApiClient.retrieveAvatarsByMediaSync(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE).getEntries();
            if (entries == null) {
                return MapsKt.emptyMap();
            }
            List list = entries;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                String id = ((Avatar) obj).getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                linkedHashMap.put(splitAvatarId(id), obj);
            }
            return linkedHashMap;
        } catch (IOException unused) {
            return MapsKt.emptyMap();
        }
    }

    private final List<Invite> retrieveReceiveInvitationWithURLFormat(String urlToFormat) throws IOException {
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(urlToFormat, Arrays.copyOf(new Object[]{this.friendEnv.getGamAssemblyServiceUrl(), URLUtils.urlEncode(this.authManager.getUserSwid()), "0", Constants.LIMIT_ITEM_VALUE}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        JSONObject jSONObject = (JSONObject) x.a.d(this.client.c(this.friendEnv.getApimExpandServiceUrl(), JSONObject.class), (List) null, 1, (Object) null).f("expand").u("url", str).u("expand", "received-invitations(.(issuedBy(self)))").u("ignoreMissingLinks", "true").m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).y(new h.b()).i().c();
        ArrayList arrayListI = q1.i();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("received-invitations");
        if (jSONArrayOptJSONArray != null) {
            arrayListI.addAll(ReceivedInvite.INSTANCE.invitesFromJson(jSONArrayOptJSONArray, this.time));
        }
        Intrinsics.checkNotNull(arrayListI);
        return setAvatarsOnListOfInvites(arrayListI);
    }

    private final void setAvatarOnFriend(Friend friend, Map<String, ? extends Avatar> avatars) {
        String avatarId = getAvatarId(friend.getAvatarLink());
        if (avatarId == null || Intrinsics.areEqual(avatarId, Constants.DEFAULT_AVATAR_ID) || Intrinsics.areEqual(avatarId, Constants.DEFAULT_AVATAR_GRAY_ID)) {
            return;
        }
        friend.setAvatar(avatars.get(avatarId));
    }

    private final void setAvatarOnInvite(Invite invite, Map<String, ? extends Avatar> avatars) {
        LinkDTO avatarLink;
        FriendDTO issuedBy = invite.getIssuedBy();
        if (issuedBy != null) {
            LinksDTO links = issuedBy.getLinks();
            String avatarId = getAvatarId((links == null || (avatarLink = links.getAvatarLink()) == null) ? null : avatarLink.getHref());
            if (avatarId == null || Intrinsics.areEqual(avatarId, Constants.DEFAULT_AVATAR_ID) || Intrinsics.areEqual(avatarId, Constants.DEFAULT_AVATAR_GRAY_ID)) {
                return;
            }
            Avatar avatar = avatars.get(avatarId);
            issuedBy.setAvatarURL(avatar != null ? avatar.getImageAvatar() : null);
        }
    }

    private final FriendEntries setAvatarsOnFriendEntries(FriendEntries friendEntries) {
        List<Friend> entries = friendEntries.getEntries();
        if (entries != null && !entries.isEmpty()) {
            Map<String, Avatar> mapRetrieveAvatarsAsMap = retrieveAvatarsAsMap();
            Iterator<Friend> it = friendEntries.getEntries().iterator();
            while (it.hasNext()) {
                setAvatarOnFriend(it.next(), mapRetrieveAvatarsAsMap);
            }
        }
        return friendEntries;
    }

    private final FriendsByPlans setAvatarsOnFriendsByPlans(FriendsByPlans friendsByPlans) {
        if (!friendsByPlans.getAllFriends().isEmpty()) {
            Map<String, Avatar> mapRetrieveAvatarsAsMap = retrieveAvatarsAsMap();
            for (ConnectedFriend connectedFriend : friendsByPlans.getAllFriends()) {
                String avatarId = connectedFriend.getAvatarId();
                if (avatarId != null && avatarId.length() != 0) {
                    Avatar avatar = mapRetrieveAvatarsAsMap.get(connectedFriend.getAvatarId());
                    connectedFriend.setAvatarUrl(avatar != null ? avatar.getImageAvatar() : null);
                }
            }
        }
        return friendsByPlans;
    }

    private final List<Invite> setAvatarsOnListOfInvites(List<Invite> invites) {
        if (!invites.isEmpty()) {
            Map<String, Avatar> mapRetrieveAvatarsAsMap = retrieveAvatarsAsMap();
            Iterator<T> it = invites.iterator();
            while (it.hasNext()) {
                setAvatarOnInvite((Invite) it.next(), mapRetrieveAvatarsAsMap);
            }
        }
        return invites;
    }

    private final SuggestedFriendEntries setAvatarsOnSuggestedFriends(SuggestedFriendEntries suggestedFriends) {
        if (!suggestedFriends.isEmpty()) {
            Map<String, Avatar> mapRetrieveAvatarsAsMap = retrieveAvatarsAsMap();
            List<SuggestedFriend> entries = suggestedFriends.getEntries();
            if (entries != null) {
                for (SuggestedFriend suggestedFriend : entries) {
                    String avatarId = suggestedFriend.getAvatarId();
                    if (avatarId != null && avatarId.length() != 0) {
                        Avatar avatar = mapRetrieveAvatarsAsMap.get(suggestedFriend.getAvatarId());
                        suggestedFriend.setAvatarUrl(avatar != null ? avatar.getImageAvatar() : null);
                    }
                }
            }
        }
        return suggestedFriends;
    }

    private final String splitAvatarId(String avatarId) {
        String strSubstring = avatarId.substring(0, StringsKt.indexOf$default((CharSequence) avatarId, Constants.SEMICOLON_STRING, 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final Avatar transformAvatar(com.disney.wdpro.service.model.Avatar profileAvatar) {
        String key = Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.getKey();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNull(key);
        linkedHashMap.put(key, new MobileThumbnailUrl(profileAvatar.getImageAvatar(), key, ""));
        return new Avatar(profileAvatar.getId(), profileAvatar.getName(), linkedHashMap);
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    public void acceptInvite(@NotNull String issuedByXid, @NotNull String invitationId, @NotNull String accessClassificationCode, @NotNull String groupClassificationCode) throws IOException {
        Intrinsics.checkNotNullParameter(issuedByXid, "issuedByXid");
        Intrinsics.checkNotNullParameter(invitationId, "invitationId");
        Intrinsics.checkNotNullParameter(accessClassificationCode, "accessClassificationCode");
        Intrinsics.checkNotNullParameter(groupClassificationCode, "groupClassificationCode");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Constants.ACCEPT_INVITE_REQUEST_BODY, Arrays.copyOf(new Object[]{invitationId, accessClassificationCode, groupClassificationCode}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        x.a.d(this.client.d(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(Constants.GUEST).g(issuedByXid).f(Constants.FRIENDS).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).p(str).i();
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    public boolean createBulkInviteRequest(@NotNull List<? extends Friend> friendsToBeInvited) throws IOException {
        Intrinsics.checkNotNullParameter(friendsToBeInvited, "friendsToBeInvited");
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        s.F(!friendsToBeInvited.isEmpty(), "Empty List of Friends Passed", new Object[0]);
        s.F(friendsToBeInvited.size() <= 10, "Bulk InviteState Accept Limit Crossed!!", new Object[0]);
        CreateInvitations createInvitations = new CreateInvitations(null, 1, null);
        ArrayList arrayList = new ArrayList();
        for (Friend friend : friendsToBeInvited) {
            Invitation invitation = new Invitation(null, null, null, null, null, null, null, null, 255, null);
            invitation.setInvitationType(CreateInvitations.InvitationType.Convert.getValue());
            invitation.setAccessClassification("PLAN_VIEW_ALL");
            invitation.setGroupClassification("TRAVELLING_PARTY");
            invitation.setShareClassification(y0.y("SHARE_MEDIA_NONE"));
            if (friend.isRegistered()) {
                invitation.setGuestIdType("swid");
                invitation.setGuestIdValue(friend.getSwid());
            } else if (friend.isManaged()) {
                invitation.setGuestIdType("guid");
                invitation.setGuestIdValue(friend.getGuid());
            }
            invitation.setManagedGuest(createInvitedManagedGuest(friend));
            invitation.setVerificationFactors(CollectionsKt.listOf(new VerificationFactor(VerificationFactor.TYPE_FRIENDS_FRIENDS, null, 2, null)));
            arrayList.add(invitation);
        }
        createInvitations.setInvitations(arrayList);
        return x.a.d(this.client.d(this.friendEnv.getGamAssemblyServiceUrl(), JSONObject.class), (List) null, 1, (Object) null).m().c().f(Constants.GUEST).g(this.xidProvider.getXid()).f("sent-bulk-invitations").t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).p(GsonInstrumentation.toJson(new Gson(), createInvitations)).i().d() == 204;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public Friend createManagedFriend(@NotNull Friend newFriend) throws IOException, CloneNotSupportedException {
        List<String> listSplit;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(newFriend, "newFriend");
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        String str = null;
        l.d dVarT = x.a.d(this.client.d(this.friendEnv.getGamAssemblyServiceUrl(), JSONObject.class), (List) null, 1, (Object) null).f(Constants.GUEST).f(Constants.ID_SWID + URLUtils.urlEncode(this.authManager.getUserSwid())).f("managed-guests").m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE);
        JSONObject jSONObject = newFriend.toJSONObject();
        try {
            JSONObject jSONObjectOptJSONObject2 = ((JSONObject) dVarT.p(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).y(new h.b()).i().c()).optJSONObject("links");
            String strOptString = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("self")) == null) ? null : jSONObjectOptJSONObject.optString("href");
            if (strOptString != null && (listSplit = new Regex("guid=").split(strOptString, 0)) != null) {
                str = listSplit.get(1);
            }
        } catch (NullPointerException unused) {
        }
        newFriend.setGuid(str);
        return newFriend;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    public void deleteManagedFriend(@NotNull String guid) throws IOException {
        Intrinsics.checkNotNullParameter(guid, "guid");
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        x.a.d(this.client.b(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(Constants.MANAGED_GUEST).f(Constants.ID_GUID + guid).n().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).i();
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    public void deleteUnmanagedFriend(@NotNull String xid) throws IOException {
        Intrinsics.checkNotNullParameter(xid, GuestIdentifier.ID_TYPE_XID);
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        x.a.d(this.client.b(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(Constants.GUEST).g(this.xidProvider.getXid()).f("friend").m().g(xid).d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).i();
    }

    public final Pattern getPattern() {
        return this.pattern;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @Nullable
    public Profile getProfile() throws IOException {
        com.disney.wdpro.service.model.Avatar avatar;
        h.a aVar = new h.a();
        aVar.a().registerTypeAdapter(ContactInfo.class, new ContactInfo.ContactInfoDeserializer());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s/guest/id;swid=%s/profile", Arrays.copyOf(new Object[]{this.friendEnv.getGamAssemblyServiceUrl(), URLUtils.urlEncode(this.authManager.getUserSwid())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Profile profile = (Profile) x.a.d(this.client.c(str, Profile.class), (List) null, 1, (Object) null).y(aVar).i().c();
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authManager.getUserData();
        if (userMinimumProfile != null && (avatar = userMinimumProfile.getAvatar()) != null) {
            profile.setAvatar(transformAvatar(avatar));
        }
        return profile;
    }

    public final boolean getQrCodeLive() {
        return this.qrCodeLive;
    }

    @Nullable
    public final String getTripIds() {
        return this.tripIds;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    public boolean inviteManagedGuest(@NotNull Friend myManagedFriend, @NotNull Friend theirManagedFriend) throws IOException {
        Intrinsics.checkNotNullParameter(myManagedFriend, "myManagedFriend");
        Intrinsics.checkNotNullParameter(theirManagedFriend, "theirManagedFriend");
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        GroupClassificationType groupClassification = myManagedFriend.getGroupClassification();
        Intrinsics.checkNotNull(groupClassification);
        String strName = groupClassification.name();
        AccessClassificationType accessClassification = myManagedFriend.getAccessClassification();
        Intrinsics.checkNotNull(accessClassification);
        String str = String.format(Constants.INVITE_MANAGED_GUEST_BODY, Arrays.copyOf(new Object[]{strName, accessClassification.name(), myManagedFriend.getGuid(), theirManagedFriend.getGuid(), myManagedFriend.getFirstName(), myManagedFriend.getLastName()}, 6));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        x.a.d(this.client.d(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(Constants.GUEST).g(this.xidProvider.getXid()).f(Constants.RESEND_INVITATION).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).p(str).i();
        return true;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public Friend inviteRegisteredGuest(@NotNull Friend friend) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(friend, "friend");
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        if (friend.getEmail() != null) {
            GroupClassificationType groupClassification = friend.getGroupClassification();
            Intrinsics.checkNotNull(groupClassification);
            String strName = groupClassification.name();
            AccessClassificationType accessClassification = friend.getAccessClassification();
            Intrinsics.checkNotNull(accessClassification);
            str = String.format(Constants.INVITE_REGISTERED_GUEST_BY_EMAIL_BODY, Arrays.copyOf(new Object[]{strName, accessClassification.name(), friend.getGuid(), friend.getEmail(), friend.getFirstName(), friend.getLastName()}, 6));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            GroupClassificationType groupClassification2 = friend.getGroupClassification();
            Intrinsics.checkNotNull(groupClassification2);
            String strName2 = groupClassification2.name();
            AccessClassificationType accessClassification2 = friend.getAccessClassification();
            Intrinsics.checkNotNull(accessClassification2);
            str = String.format(Constants.INVITE_REGISTERED_GUEST_BY_SWID_BODY, Arrays.copyOf(new Object[]{strName2, accessClassification2.name(), friend.getGuid(), friend.getSwid()}, 4));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        x.a.d(this.client.d(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(Constants.GUEST).g(this.xidProvider.getXid()).f(Constants.RESEND_INVITATION).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).p(str).i();
        return friend;
    }

    @Nullable
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public FriendApiClient m167noCache() {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public FriendApiClient m168preload() {
        return null;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    public void rejectInvite(@NotNull String invitationId) throws IOException {
        Intrinsics.checkNotNullParameter(invitationId, "invitationId");
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        x.a.d(this.client.d(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(Constants.GUEST).g(this.xidProvider.getXid()).f(Constants.RECEIVED_INVITATION).g(invitationId).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).p(Constants.DECLINE_INVITE_REQUEST_BODY).i();
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    public void resendInvite(@NotNull String invitationId) throws IOException {
        Intrinsics.checkNotNullParameter(invitationId, "invitationId");
        l.d dVarT = x.a.d(this.client.d(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(Constants.GUEST).g(this.xidProvider.getXid()).f(Constants.RESEND_INVITATION).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Constants.RESEND_INVITATION_REQUEST_BODY, Arrays.copyOf(new Object[]{invitationId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarT.p(str).i();
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public FriendEntries retrieveFriends() throws IOException {
        return retrieveFriends(null);
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public FriendsByPlans retrieveFriendsByPlans() throws IOException {
        return retrieveFriendsByPlans(null);
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public FriendIdentifierContainer retrieveFriendsIdentifiers(@NotNull String swid) throws IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Object objC = x.a.d(this.client.c(this.friendEnv.getGamAssemblyServiceUrl(), FriendIdentifierContainer.class), (List) null, 1, (Object) null).g(Constants.FRIENDS).u(Constants.GUEST_ID_TYPE_PARAM, "swid").u(Constants.GUEST_ID_VALUE_PARAM, swid).u("group-classification-code", com.google.common.base.l.k(",").g(GroupClassificationType.FRIENDS, GroupClassificationType.TERTIARY, new Object[]{GroupClassificationType.TRAVELLING_PARTY})).u("guest-locators", GuestIdentifier.ID_TYPE_XID).u("ignoreMissingLinks", "true").u(Constants.LIMIT_ITEM_PARAM, Constants.LIMIT_ITEM_VALUE).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (FriendIdentifierContainer) objC;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public List<Invite> retrievePendingReceivedInvites() throws IOException {
        return retrieveReceiveInvitationWithURLFormat(Constants.RECEIVE_INVITATIONS_PENDING);
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public List<Invite> retrievePendingSentInvites() throws IOException {
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Constants.RESEND_INVITATIONS_PENDING, Arrays.copyOf(new Object[]{this.friendEnv.getGamAssemblyServiceUrl(), URLUtils.urlEncode(this.authManager.getUserSwid())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        JSONObject jSONObject = (JSONObject) x.a.d(this.client.c(str, JSONObject.class), (List) null, 1, (Object) null).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).y(new h.b()).i().c();
        ArrayList arrayListI = q1.i();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.RESEND_INVITATION);
        if (jSONArrayOptJSONArray != null) {
            arrayListI.addAll(SentInvite.INSTANCE.invitesFromJson(jSONArrayOptJSONArray, this.time));
        }
        Intrinsics.checkNotNullExpressionValue(arrayListI, "apply(...)");
        return arrayListI;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public String retrieveShareSetting() throws IOException {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        JSONObject jSONObject = (JSONObject) x.a.d(this.client.c(this.friendEnv.getGamAssemblyServiceUrl(), JSONObject.class), (List) null, 1, (Object) null).f(Constants.GUEST).g(Constants.ID_SWID + this.authManager.getUserSwid()).f(Constants.INDICATOR_SET).u(Constants.KEYS, Constants.SHARE_FNF_LIST).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).y(new h.b()).i().c();
        return (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("guestIndicators")) == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (strOptString = jSONObjectOptJSONObject.optString(Constants.SHARE_FNF_LIST, null)) == null) ? "" : strOptString;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public SuggestedFriendEntries retrieveSuggestedFriendsList(@NotNull String swid) throws Exception {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Object objC = x.a.d(this.client.c(this.friendEnv.getGamAssemblyServiceUrl(), SuggestedFriendEntries.class), (List) null, 1, (Object) null).f(VerificationFactor.TYPE_FRIENDS_FRIENDS).m().d().u(Constants.GUEST_ID_TYPE_PARAM, "swid").u(Constants.GUEST_ID_VALUE_PARAM, swid).u(Constants.START_ITEM_PARAM, "0").u(Constants.LIMIT_ITEM_PARAM, Constants.LIMIT_ITEM_VALUE).t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return setAvatarsOnSuggestedFriends((SuggestedFriendEntries) objC);
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    public void revokeInvite(@NotNull String invitationId) throws IOException {
        Intrinsics.checkNotNullParameter(invitationId, "invitationId");
        x.a.d(this.client.d(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).f(Constants.GUEST).g(this.xidProvider.getXid()).f(Constants.REVOKE_INVITATION).f(invitationId).p(Constants.REVOKE_INVITATION_REQUEST_BODY).m().d().i();
    }

    public final void setQrCodeLive(boolean z) {
        this.qrCodeLive = z;
    }

    public final void setTripIds(@Nullable String str) {
        this.tripIds = str;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public Friend updateManagedFriend(@NotNull Friend friend) throws IOException {
        Intrinsics.checkNotNullParameter(friend, "friend");
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        l.d dVarT = x.a.d(this.client.e(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(Constants.MANAGED_GUEST).f(Constants.ID_GUID + friend.getGuid()).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE);
        JSONObject jSONObject = friend.toJSONObject();
        dVarT.p(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).i();
        return friend;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public String updateShareSetting(boolean shareFriendsWithOthers) throws IOException {
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        String str = shareFriendsWithOthers ? "BLOCK_NONE" : "BLOCK_ALL";
        l.d dVarT = x.a.d(this.client.d(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(Constants.GUEST).g(this.xidProvider.getXid()).f(Constants.INDICATOR_SET).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("{\"%s\":\"%s\"}", Arrays.copyOf(new Object[]{Constants.SHARE_FNF_LIST, str}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dVarT.p(str2).i();
        return str;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public Friend updateUnmanagedFriend(@NotNull Friend friend) throws JSONException, IOException {
        String strName;
        Intrinsics.checkNotNullParameter(friend, "friend");
        JSONObject jSONObject = new JSONObject();
        GroupClassificationType groupClassification = friend.getGroupClassification();
        jSONObject.put("group-classification", groupClassification != null ? groupClassification.name() : null);
        AccessClassificationType accessClassification = friend.getAccessClassification();
        jSONObject.put("access-classification", accessClassification != null ? accessClassification.name() : null);
        SharePhotoPassClassificationType photoPassClassificationType = friend.getPhotoPassClassificationType();
        jSONObject.put("share-classification", (photoPassClassificationType == null || (strName = photoPassClassificationType.name()) == null) ? null : new JSONArray().put(strName));
        String string = JSONObjectInstrumentation.toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        x.a.d(this.client.e(this.friendEnv.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f("friend").g(friend.getXid()).m().d().t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).p(string).i();
        return friend;
    }

    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public FriendEntries retrieveFriends(@Nullable List<? extends GroupClassificationType> groupClassificationTypes) throws IOException {
        String str;
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        List<? extends GroupClassificationType> list = groupClassificationTypes;
        if (list == null || list.isEmpty()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(Constants.RETRIEVE_FRIENDS_WITHOUT_GROUP, Arrays.copyOf(new Object[]{this.friendEnv.getGamAssemblyServiceUrl(), URLUtils.urlEncode(this.authManager.getUserSwid())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            String strF = com.google.common.base.l.k(",").l().f(groupClassificationTypes);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(Constants.RETRIEVE_FRIENDS, Arrays.copyOf(new Object[]{this.friendEnv.getGamAssemblyServiceUrl(), URLUtils.urlEncode(this.authManager.getUserSwid()), URLUtils.urlEncode(strF)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        FriendMapper friendMapper = null;
        FriendEntriesDTO friendEntriesDTO = (FriendEntriesDTO) x.a.d(this.client.c(this.friendEnv.getApimExpandServiceUrl(), FriendEntriesDTO.class), (List) null, 1, (Object) null).f("expand").u("url", str).u("expand", Constants.FRIENDS_EXPAND_PARAM).u("fields", Constants.FRIENDS_FIELDS_PARAM).u("ignoreMissingLinks", "true").t("swid", this.authManager.getUserSwid()).t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).m().d().i().c();
        FriendEntriesMapper friendEntriesMapper = new FriendEntriesMapper(friendMapper, 1, friendMapper);
        Intrinsics.checkNotNull(friendEntriesDTO);
        return cleanUpFriendsResponseAndSetAvatars(friendEntriesMapper.map(friendEntriesDTO));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0118  */
    @Override // com.disney.wdpro.friendsservices.business.FriendApiClient
    @NotNull
    public FriendsByPlans retrieveFriendsByPlans(@Nullable AgeBand ageBand) throws IOException {
        FriendsByPlans friendsByPlans;
        String gamFriendsByPlansServiceUrl;
        s.F(this.authManager.isUserAuthenticated(), Constants.MESSAGE_USER_NOT_LOGGED_IN, new Object[0]);
        String userSwid = this.authManager.getUserSwid();
        if (userSwid != null) {
            h.a aVar = new h.a();
            GsonBuilder gsonBuilderA = aVar.a();
            gsonBuilderA.registerTypeAdapter(Date.class, new DateDeserializer(this.time));
            gsonBuilderA.registerTypeAdapter(FriendConnectionStatus.class, new FriendConnectionStatus.FriendConnectionStatusDeserializer(null, 1, null));
            gsonBuilderA.registerTypeAdapter(SharePhotoPassClassificationType.class, new SharePhotoPassClassificationType.SharePhotoPassClassificationTypeDeserializer());
            gsonBuilderA.registerTypeAdapter(GroupClassificationType.class, new GroupClassificationType.GroupClassificationTypeDeserializer());
            gsonBuilderA.registerTypeAdapter(AccessClassificationType.class, new AccessClassificationType.AccessClassificationTypeDeserializer());
            if (this.friendEnv.getFriendsByPlansAPIURLVersion() == 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                gamFriendsByPlansServiceUrl = String.format(this.friendEnv.getFriendsByPlansServiceUrl(), Arrays.copyOf(new Object[]{this.authEnv.getAuthzClientId()}, 1));
                Intrinsics.checkNotNullExpressionValue(gamFriendsByPlansServiceUrl, "format(...)");
            } else {
                gamFriendsByPlansServiceUrl = this.friendEnv.getGamFriendsByPlansServiceUrl();
            }
            n nVar = this.parkAppConfiguration;
            String str = String.format(USER_AGENT_VALUE, Arrays.copyOf(new Object[]{nVar.c(), nVar.f(), nVar.b(), Build.VERSION.RELEASE}, 4));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            l.d dVarM = x.a.d(this.client.c(gamFriendsByPlansServiceUrl, FriendsByPlans.class), (List) null, 1, (Object) null).f(Constants.FRIENDS_BY_PLANS).t("swid", userSwid).t(Constants.KEY_CACHE_CONTROL, Constants.VALUE_NO_CACHE).t("User-Agent", str).t("X-acf-sensor-data", a.a()).u(Constants.GUEST_ID_TYPE_PARAM, "swid").u(Constants.GUEST_ID_VALUE_PARAM, userSwid).y(aVar).d().m();
            if (this.qrCodeLive) {
                dVarM.u(Constants.QR_CODE_LIVE_PARAM, "true");
            }
            if (ageBand != null) {
                dVarM.u(AGE_BAND_PARAM, ageBand.toString());
            }
            String str2 = this.tripIds;
            if (str2 != null) {
                dVarM.u(Constants.GUEST_TRIP_IDS_PARAM, str2);
            }
            friendsByPlans = (FriendsByPlans) dVarM.i().c();
            if (friendsByPlans == null) {
                friendsByPlans = new FriendsByPlans(null, 1, null);
            }
        } else {
            friendsByPlans = new FriendsByPlans(null, 1, null);
        }
        return setAvatarsOnFriendsByPlans(friendsByPlans);
    }
}
