package com.disney.wdpro.family_and_friends_ui.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsLanding;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIReceiveInvitationContainer;
import com.disney.wdpro.family_and_friends_ui.model.UIReceivedInvitation;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u0019J\u0015\u0010 \u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/analytics/FriendLandingAnalyticsHelper;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "uiFriend", "", "getItemViewType", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)Ljava/lang/String;", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "personsList", "", "getPendingInvitationCount", "(Ljava/util/List;)I", "getManagedByMeCount", "getSharedFriendsCount", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceiveInvitationContainer;", "invitationContainers", "getReceivedInvitation", "(Ljava/util/List;)Ljava/lang/String;", "", "sendAddGuestClickedEvent", "()V", "sendLandingItemClickedEvent", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "sendInvitationAcceptedEvent", "sendInvitationDeclinedEvent", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsLanding;", "friendsLanding", "sendLandingLoadedEvent", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsLanding;)V", "Lcom/disney/wdpro/analytics/k;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendLandingAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendLandingAnalyticsHelper.kt\ncom/disney/wdpro/family_and_friends_ui/analytics/FriendLandingAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1788#2,4:95\n1788#2,4:99\n1788#2,4:103\n1#3:107\n*S KotlinDebug\n*F\n+ 1 FriendLandingAnalyticsHelper.kt\ncom/disney/wdpro/family_and_friends_ui/analytics/FriendLandingAnalyticsHelper\n*L\n80#1:95,4\n84#1:99,4\n88#1:103,4\n*E\n"})
public final class FriendLandingAnalyticsHelper {

    @NotNull
    private final k analyticsHelper;

    @Inject
    public FriendLandingAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    private final String getItemViewType(UIFriend uiFriend) {
        boolean z = uiFriend instanceof UIManagedFriend;
        if (z && ((UIManagedFriend) uiFriend).getIsManagedByMe()) {
            return AnalyticsConstants.FAMILY_AND_FRIENDS_MANAGED;
        }
        return z ? AnalyticsConstants.FAMILY_AND_FRIENDS_UNMANAGED : "friend";
    }

    private final int getManagedByMeCount(List<? extends UIPerson> personsList) {
        List<? extends UIPerson> list = personsList;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        for (UIPerson uIPerson : list) {
            if (uIPerson instanceof UIManagedFriend) {
                UIManagedFriend uIManagedFriend = (UIManagedFriend) uIPerson;
                if (uIManagedFriend.getIsManagedByMe() && !uIManagedFriend.isInvitationPending() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    private final int getPendingInvitationCount(List<? extends UIPerson> personsList) {
        List<? extends UIPerson> list = personsList;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        for (UIPerson uIPerson : list) {
            if ((uIPerson instanceof UIFriend) && ((UIFriend) uIPerson).isInvitationPending() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    private final String getReceivedInvitation(List<UIReceiveInvitationContainer> invitationContainers) {
        Iterator<T> it = invitationContainers.iterator();
        int size = 0;
        while (it.hasNext()) {
            List<UIReceivedInvitation> receivedInvitations = ((UIReceiveInvitationContainer) it.next()).getReceivedInvitations();
            size += receivedInvitations != null ? receivedInvitations.size() : 0;
        }
        return String.valueOf(size);
    }

    private final int getSharedFriendsCount(List<? extends UIPerson> personsList) {
        List<? extends UIPerson> list = personsList;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        for (UIPerson uIPerson : list) {
            if ((uIPerson instanceof UIRegisterFriend) && ((UIRegisterFriend) uIPerson).getAccessClassification() == AccessClassificationType.PLAN_VIEW_ALL && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final void sendAddGuestClickedEvent() {
        this.analyticsHelper.e(AnalyticsConstants.ACTION_FAMILY_AND_FRIENDS_ADD_GUEST, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
    }

    public final void sendInvitationAcceptedEvent() {
        this.analyticsHelper.e(AnalyticsConstants.ACTION_LANDING_ACCEPT_INVITATION, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
    }

    public final void sendInvitationDeclinedEvent() {
        this.analyticsHelper.e(AnalyticsConstants.ACTION_LANDING_DECLINE_INVITATION, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
    }

    public final void sendLandingItemClickedEvent(@NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        k kVar = this.analyticsHelper;
        Map mapR = kVar.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.LINK_CATEGORY, "Profile");
        mapR.put(AnalyticsConstants.FAMILY_AND_FRIENDS_TYPE, getItemViewType(uiFriend));
        Unit unit = Unit.INSTANCE;
        kVar.b(AnalyticsConstants.ACTION_FAMILY_AND_FRIENDS_DETAIL, mapR);
    }

    public final void sendLandingLoadedEvent(@NotNull UIFriendsLanding friendsLanding) {
        Intrinsics.checkNotNullParameter(friendsLanding, "friendsLanding");
        List<? extends UIPerson> mutableList = CollectionsKt.toMutableList(friendsLanding.getWithoutPlans());
        mutableList.addAll(friendsLanding.getWithPlans());
        k kVar = this.analyticsHelper;
        String simpleName = FriendLandingAnalyticsHelper.class.getSimpleName();
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.FNF_TOTAL_FRIENDS, String.valueOf(mutableList.size() - 1));
        mapR.put(AnalyticsConstants.FNF_SHARED, String.valueOf(getSharedFriendsCount(mutableList)));
        mapR.put(AnalyticsConstants.FNF_RECEIVED_INVITATION, getReceivedInvitation(friendsLanding.getReceivedInvites()));
        mapR.put(AnalyticsConstants.FNF_MANAGED_FRIENDS, String.valueOf(getManagedByMeCount(mutableList)));
        mapR.put(AnalyticsConstants.FNF_PENDING_INVITATION, String.valueOf(getPendingInvitationCount(mutableList)));
        Unit unit = Unit.INSTANCE;
        kVar.d(AnalyticsConstants.STATE_FRIEND_LANDING, simpleName, mapR);
    }
}
