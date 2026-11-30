package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.View;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.base.FadeBaseRecyclerViewAdapter;
import com.disney.wdpro.family_and_friends_ui.model.ReceivedInvitationsSection;
import com.disney.wdpro.family_and_friends_ui.model.Section;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsLanding;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIReceiveInvitationContainer;
import com.disney.wdpro.family_and_friends_ui.model.UIReceivedInvitation;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstantsForSection;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.profile_ui.QRCodeLinkingConfig;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u008f\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u00052\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0012\u0004\u0012\u00020\t0\b:\b\u0090\u0001\u0091\u0001\u0092\u0001\u008f\u0001B9\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010\"J\u001b\u0010&\u001a\u00020\u001d2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010$2\u0006\u0010(\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u00020\u001a2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001aH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020 2\u0006\u0010-\u001a\u00020\u001aH\u0016¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u001aH\u0016¢\u0006\u0004\b3\u00104J!\u00105\u001a\u00020\u001d2\b\u00102\u001a\u0004\u0018\u00010\u00032\u0006\u0010(\u001a\u00020\u001aH\u0016¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u00020\u001aH\u0016¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u001d2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u001d2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010>\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u0007H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010?J#\u0010B\u001a\u00020\u001d2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bB\u0010CJ#\u0010D\u001a\u00020\u001d2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010CJ#\u0010E\u001a\u00020\u001d2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bE\u0010CJ#\u0010F\u001a\u00020\u001d2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010CJ)\u0010I\u001a\u00020\u001d2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00070GH\u0016¢\u0006\u0004\bI\u0010JJ)\u0010K\u001a\u00020\u001d2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00070GH\u0016¢\u0006\u0004\bK\u0010JJ\u001f\u0010N\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\t2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020\u001d2\u0006\u00109\u001a\u000208¢\u0006\u0004\bP\u0010;J\u0015\u0010S\u001a\u00020\u001d2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ\u0015\u0010W\u001a\u00020\u001d2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\u00020\u001d2\u0006\u00109\u001a\u000208¢\u0006\u0004\bY\u0010;J\u001d\u0010[\u001a\u00020\u001d2\u0006\u00109\u001a\u0002082\u0006\u0010Z\u001a\u00020 ¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\u00020\u001d2\u0006\u0010]\u001a\u00020 ¢\u0006\u0004\b^\u0010_J\u0015\u0010a\u001a\u00020\u001d2\u0006\u0010`\u001a\u00020 ¢\u0006\u0004\ba\u0010_J\r\u0010b\u001a\u00020\u001a¢\u0006\u0004\bb\u00107J\u0015\u0010c\u001a\u00020 2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bc\u0010dJ\u0015\u0010f\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020U¢\u0006\u0004\bf\u0010XR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010gR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010hR\"\u0010i\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bi\u0010\"\"\u0004\bk\u0010_R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020m0l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00180$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00180$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010qR\u0014\u0010s\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010u\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010tR\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010y\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010tR\u0014\u0010z\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010}\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u00107R\u0018\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180G8F¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0019\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180G8F¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u007fR5\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180G2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180G8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\u0084\u0001\u0010\u007f\"\u0006\b\u0085\u0001\u0010\u0086\u0001R(\u0010\u008d\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0089\u00010\u0088\u0001j\n\u0012\u0005\u0012\u00030\u0089\u0001`\u008a\u00018F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0013\u0010\u008e\u0001\u001a\u00020 8F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\"¨\u0006\u0093\u0001"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/base/FadeBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationActions;", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "Lcom/disney/wdpro/family_and_friends_ui/model/Section$SectionUpdateListener;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderAdapter$RadioButtonWithInlineLoaderViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "onUIFriendClickListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$ReceivedInvitationsAction;", "receivedInvitationsAction", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$OnAddGuestItemClickListener;", "onAddGuestClickListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$SharingFriendsGlobalPermissionChanged;", "sharingFriendsGlobalPermissionListener", "Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "qrCodeLinkingConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$ReceivedInvitationsAction;Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$OnAddGuestItemClickListener;Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$SharingFriendsGlobalPermissionChanged;Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "uiPerson", "", "getUIPersonHeaderType", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;)I", "", "checkSections", "()V", "", "shouldShowAcceptInvitationDisclaimer", "()Z", "shouldShowPlansHeader", "Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "section", "addSectionAndItems", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;)V", AnalyticsAttribute.TYPE_ATTRIBUTE, "getSectionByViewType", "(I)Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "getSectionPosition", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;)I", "position", "getHeaderType", "(I)I", "isHeader", "(I)Z", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onBindHeaderViewHolder", "getNextHeaderOffset", "()I", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "invitation", "acceptInvitation", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;)V", "declineInvitation", "recyclerViewType", "positionInGroup", "(Lcom/disney/wdpro/commons/adapter/g;)I", "sizeGroup", "item", "notifyItemAndHeaderInserted", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;Lcom/disney/wdpro/commons/adapter/g;)V", "notifyItemAndHeaderRemoved", "notifyItemInserted", "notifyItemRemoved", "", "items", "notifyItemsInserted", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;Ljava/util/List;)V", "notifyItemsAndHeaderInserted", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "selectedOption", "onCheckedOptionSelected", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderAdapter$RadioButtonWithInlineLoaderViewType;Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;)V", "removeInvitationAndAddFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsLanding;", "uiFriendsLanding", "setFriendsByPlans", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsLanding;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "uiFriend", "removeDisconnectedGuest", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "removeInvitation", "show", "showInvitationProgressWheel", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;Z)V", "sharingFriends", "updateSharingFriends", "(Z)V", "loading", "loadingSharingFriendsPermissions", "sharingFriendsItemPosition", "isFriendWithPlans", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)Z", "updatedFriend", "updateFriend", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$ReceivedInvitationsAction;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$SharingFriendsGlobalPermissionChanged;", "isInvitationCallInProgress", "Z", "setInvitationCallInProgress", "", "Lcom/disney/wdpro/family_and_friends_ui/model/ReceivedInvitationsSection;", "receivedInvitationItemSections", "Ljava/util/List;", "withPlansSection", "Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "withoutPlansSection", "emptyListViewType", "Lcom/disney/wdpro/commons/adapter/g;", "addAGuestViewType", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "globalSharePermissionLegalCopy", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "acceptInvitationLegalDisclaimer", "optionsShareGlobalPermission", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderAdapter$RadioButtonWithInlineLoaderViewType;", "getReceiveInvitationSectionsOffset", "receiveInvitationSectionsOffset", "getFriendsWithPlans", "()Ljava/util/List;", "friendsWithPlans", "getFriendsWithOutPlans", "friendsWithOutPlans", "friendList", "getFriends", "setFriends", "(Ljava/util/List;)V", Constants.FRIENDS, "Ljava/util/ArrayList;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceiveInvitationContainer;", "Lkotlin/collections/ArrayList;", "getReceivedInvitations", "()Ljava/util/ArrayList;", "receivedInvitations", "isSharingFriends", "Companion", "ReceivedInvitationsAction", "OnAddGuestItemClickListener", "SharingFriendsGlobalPermissionChanged", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendLandingAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendLandingAdapter.kt\ncom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,572:1\n295#2,2:573\n295#2,2:575\n1869#2,2:577\n1761#2,3:579\n*S KotlinDebug\n*F\n+ 1 FriendLandingAdapter.kt\ncom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter\n*L\n290#1:573,2\n309#1:575,2\n510#1:577,2\n534#1:579,3\n*E\n"})
public final class FriendLandingAdapter extends FadeBaseRecyclerViewAdapter implements com.disney.wdpro.support.sticky_header.l<RecyclerView.g0>, ReceivedInvitationAdapter.ReceivedInvitationActions, AccessibilityUtils.AccessibilityPositionAwareProvider, Section.SectionUpdateListener<com.disney.wdpro.commons.adapter.g>, RadioButtonAdapter.OptionSelectedListener<RadioButtonWithInlineLoaderAdapter.RadioButtonWithInlineLoaderViewType> {
    private static final int POSITION_NOT_FOUND = -1;
    private static final int VIEWS_TYPES_COUNT = 10;

    @NotNull
    private final com.disney.wdpro.commons.adapter.g acceptInvitationLegalDisclaimer;

    @NotNull
    private final com.disney.wdpro.commons.adapter.g addAGuestViewType;

    @NotNull
    private final com.disney.wdpro.commons.adapter.g emptyListViewType;

    @NotNull
    private final ExpandableNorgieAdapter.ExpandableNorgieViewType globalSharePermissionLegalCopy;
    private boolean isInvitationCallInProgress;

    @NotNull
    private final RadioButtonWithInlineLoaderAdapter.RadioButtonWithInlineLoaderViewType optionsShareGlobalPermission;

    @NotNull
    private final List<ReceivedInvitationsSection> receivedInvitationItemSections;

    @NotNull
    private final ReceivedInvitationsAction receivedInvitationsAction;

    @NotNull
    private final SharingFriendsGlobalPermissionChanged sharingFriendsGlobalPermissionListener;

    @NotNull
    private final Section<UIPerson> withPlansSection;

    @NotNull
    private final Section<UIPerson> withoutPlansSection;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$OnAddGuestItemClickListener;", "", "onAddGuestItemClick", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnAddGuestItemClickListener {
        void onAddGuestItemClick();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$ReceivedInvitationsAction;", "", "acceptInvitation", "", "invitation", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "declineInvitation", "showLegalDisclaimer", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ReceivedInvitationsAction {
        void acceptInvitation(@NotNull UIReceivedInvitation invitation);

        void declineInvitation(@NotNull UIReceivedInvitation invitation);

        void showLegalDisclaimer();
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$SharingFriendsGlobalPermissionChanged;", "", "changeSharingFriendsGlobalPermissions", "", "sharingFriends", "", "legalCopyExpanded", "position", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SharingFriendsGlobalPermissionChanged {
        void changeSharingFriendsGlobalPermissions(boolean sharingFriends);

        void legalCopyExpanded(int position);
    }

    public FriendLandingAdapter(@NotNull Context context, @Nullable FriendAdapter.OnUIFriendClickListener onUIFriendClickListener, @NotNull ReceivedInvitationsAction receivedInvitationsAction, @NotNull final OnAddGuestItemClickListener onAddGuestItemClickListener, @NotNull SharingFriendsGlobalPermissionChanged sharingFriendsGlobalPermissionChanged, @NotNull QRCodeLinkingConfig qRCodeLinkingConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receivedInvitationsAction, "receivedInvitationsAction");
        Intrinsics.checkNotNullParameter(onAddGuestItemClickListener, "onAddGuestClickListener");
        Intrinsics.checkNotNullParameter(sharingFriendsGlobalPermissionChanged, "sharingFriendsGlobalPermissionListener");
        Intrinsics.checkNotNullParameter(qRCodeLinkingConfig, "qrCodeLinkingConfig");
        this.receivedInvitationsAction = receivedInvitationsAction;
        this.sharingFriendsGlobalPermissionListener = sharingFriendsGlobalPermissionChanged;
        this.receivedInvitationItemSections = new ArrayList();
        Section<UIPerson> section = new Section<>(RecyclerViewConstants.WITH_PLANS_SECTION, R.array.fnf_shared_plans_section, R.array.fnf_accessibility_shared_plans_section, false, true, this, null);
        this.withPlansSection = section;
        Section<UIPerson> section2 = new Section<>(RecyclerViewConstants.WITHOUT_PLANS_SECTION, R.array.fnf_no_shared_plans_section, R.array.fnf_accessibility_no_shared_plans_section, false, true, this, null);
        this.withoutPlansSection = section2;
        FadeRecyclerViewType fadeRecyclerViewType = new FadeRecyclerViewType(RecyclerViewConstants.VIEW_GENERIC_TYPE);
        this.emptyListViewType = fadeRecyclerViewType;
        FadeRecyclerViewType fadeRecyclerViewType2 = new FadeRecyclerViewType(RecyclerViewConstants.ADD_GUEST_VIEW_TYPE);
        this.addAGuestViewType = fadeRecyclerViewType2;
        ExpandableNorgieAdapter.ExpandableNorgieViewType expandableNorgieViewType = new ExpandableNorgieAdapter.ExpandableNorgieViewType(RecyclerViewConstants.GLOBAL_SHARE_PERMISSION_LEGAL_COPY);
        this.globalSharePermissionLegalCopy = expandableNorgieViewType;
        FadeRecyclerViewType fadeRecyclerViewType3 = new FadeRecyclerViewType(RecyclerViewConstants.ACCEPT_INVITATION_LEGAL_DISCLAIMER);
        this.acceptInvitationLegalDisclaimer = fadeRecyclerViewType3;
        RadioButtonWithInlineLoaderAdapter.RadioButtonWithInlineLoaderViewType radioButtonWithInlineLoaderViewType = new RadioButtonWithInlineLoaderAdapter.RadioButtonWithInlineLoaderViewType(R.array.fnf_label_global_sharing_permission_title, R.array.fnf_label_global_sharing_permission_first_option, R.array.fnf_label_global_sharing_permission_second_option, R.array.fnf_label_global_sharing_permission_description, R.array.fnf_label_global_sharing_permission_loading_message);
        this.optionsShareGlobalPermission = radioButtonWithInlineLoaderViewType;
        m1 m1Var = new m1(10);
        m1Var.k(fadeRecyclerViewType.getViewType(), new GenericFadeLayoutAdapter(R.layout.item_empty_friend_list));
        m1Var.k(RecyclerViewConstants.PERSON, new PersonAdapter(this));
        m1Var.k(RecyclerViewConstants.FRIEND, new FriendAdapter(onUIFriendClickListener, this));
        m1Var.k(RecyclerViewConstants.MANAGE_FRIEND, new ManagedFriendAdapter(qRCodeLinkingConfig, onUIFriendClickListener, this));
        m1Var.k(RecyclerViewConstants.RECEIVED_INVITATION_TYPE, new ReceivedInvitationAdapter(this));
        m1Var.k(section.getViewType(), new SectionAdapter(0, 1, null));
        m1Var.k(section2.getViewType(), new SectionAdapter(0, 1, null));
        m1Var.k(fadeRecyclerViewType2.getViewType(), new GenericFadeLayoutAdapter(R.layout.item_add_guest, new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendLandingAdapter.d0(onAddGuestItemClickListener, view);
            }
        }));
        m1Var.k(fadeRecyclerViewType3.getViewType(), new GenericFadeLayoutAdapter(R.layout.layout_accept_invitation_legal_disclaimer, new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendLandingAdapter.g0(this.a, view);
            }
        }));
        m1Var.k(radioButtonWithInlineLoaderViewType.getViewType(), new RadioButtonWithInlineLoaderAdapter(context, this));
        m1Var.k(expandableNorgieViewType.getViewType(), new ExpandableNorgieAdapter(R.layout.global_share_permission_legal_copy, new ExpandableNorgieAdapter.ExpandableNorgieAdapterListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.FriendLandingAdapter$1$3
            @Override // com.disney.wdpro.family_and_friends_ui.adapter.ExpandableNorgieAdapter.ExpandableNorgieAdapterListener
            public void onStateChanged(boolean firstTime, ExpandableNorgieAdapter.ExpandableNorgieViewType item) {
                if (firstTime) {
                    return;
                }
                this.this$0.sharingFriendsGlobalPermissionListener.legalCopyExpanded(((com.disney.wdpro.commons.adapter.e) this.this$0).items.indexOf(item));
            }
        }));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _get_receivedInvitations_$lambda$0(ReceivedInvitationsSection receivedInvitationsSection) {
        Intrinsics.checkNotNull(receivedInvitationsSection);
        return !receivedInvitationsSection.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _get_receivedInvitations_$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UIReceiveInvitationContainer _get_receivedInvitations_$lambda$2(ReceivedInvitationsSection receivedInvitationsSection) {
        Intrinsics.checkNotNull(receivedInvitationsSection);
        return new UIReceiveInvitationContainer(receivedInvitationsSection.getIsLoggedUserSection(), receivedInvitationsSection.getInvitationFor(), receivedInvitationsSection.getItems());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UIReceiveInvitationContainer _get_receivedInvitations_$lambda$3(Function1 function1, Object obj) {
        return (UIReceiveInvitationContainer) function1.invoke(obj);
    }

    private final void addSectionAndItems(Section<?> section) {
        if (section.isEmpty()) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(section);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(section.getItems());
    }

    private final void checkSections() {
        int iSizeIncludingSection = 0;
        if (shouldShowAcceptInvitationDisclaimer()) {
            addViewTypeOnceAndNotify(0, this.acceptInvitationLegalDisclaimer);
            iSizeIncludingSection = 1;
        } else {
            removeViewTypeAndNotify(this.acceptInvitationLegalDisclaimer);
        }
        for (ReceivedInvitationsSection receivedInvitationsSection : this.receivedInvitationItemSections) {
            if (receivedInvitationsSection.isEmpty()) {
                removeViewTypeAndNotify(receivedInvitationsSection);
            } else {
                addViewTypeOnceAndNotify(iSizeIncludingSection, receivedInvitationsSection);
                iSizeIncludingSection += receivedInvitationsSection.sizeIncludingSection();
            }
        }
        if (!shouldShowPlansHeader()) {
            removeViewTypeAndNotify(this.withPlansSection);
            removeViewTypeAndNotify(this.withoutPlansSection);
            return;
        }
        int receiveInvitationSectionsOffset = getReceiveInvitationSectionsOffset();
        addViewTypeOnceAndNotify(receiveInvitationSectionsOffset, this.withPlansSection);
        if (this.withoutPlansSection.isEmpty()) {
            return;
        }
        addViewTypeOnceAndNotify(receiveInvitationSectionsOffset + this.withPlansSection.sizeIncludingSection(), this.withoutPlansSection);
    }

    public static void d0(OnAddGuestItemClickListener onAddGuestItemClickListener, View view) {
        onAddGuestItemClickListener.onAddGuestItemClick();
    }

    public static void g0(FriendLandingAdapter friendLandingAdapter, View view) {
        friendLandingAdapter.receivedInvitationsAction.showLegalDisclaimer();
    }

    private final int getReceiveInvitationSectionsOffset() {
        Iterator<ReceivedInvitationsSection> it = this.receivedInvitationItemSections.iterator();
        int iSizeIncludingSection = 0;
        while (it.hasNext()) {
            iSizeIncludingSection += it.next().sizeIncludingSection();
        }
        return (iSizeIncludingSection <= 0 || !((com.disney.wdpro.commons.adapter.e) this).items.contains(this.acceptInvitationLegalDisclaimer)) ? iSizeIncludingSection : iSizeIncludingSection + 1;
    }

    private final Section<?> getSectionByViewType(int type) {
        if (type == this.withoutPlansSection.getViewType()) {
            return this.withoutPlansSection;
        }
        return type == this.withPlansSection.getViewType() ? this.withPlansSection : (Section) Section.INSTANCE.findSectionByViewType(this.receivedInvitationItemSections, type).h();
    }

    private final int getSectionPosition(Section<?> section) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(section);
        return iIndexOf == -1 ? getReceiveInvitationSectionsOffset() : iIndexOf + 1;
    }

    private final int getUIPersonHeaderType(UIPerson uiPerson) {
        if (this.withPlansSection.contains(uiPerson) && ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.withPlansSection)) {
            return this.withPlansSection.getViewType();
        }
        if (this.withoutPlansSection.contains(uiPerson) && ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.withoutPlansSection)) {
            return this.withoutPlansSection.getViewType();
        }
        return -1;
    }

    private final boolean shouldShowAcceptInvitationDisclaimer() {
        List<ReceivedInvitationsSection> list = this.receivedInvitationItemSections;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((ReceivedInvitationsSection) it.next()).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private final boolean shouldShowPlansHeader() {
        return !this.withPlansSection.isEmpty();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.ReceivedInvitationAdapter.ReceivedInvitationActions
    public void acceptInvitation(@NotNull UIReceivedInvitation invitation) {
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        if (this.isInvitationCallInProgress) {
            return;
        }
        this.isInvitationCallInProgress = true;
        showInvitationProgressWheel(invitation, true);
        this.receivedInvitationsAction.acceptInvitation(invitation);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.ReceivedInvitationAdapter.ReceivedInvitationActions
    public void declineInvitation(@NotNull UIReceivedInvitation invitation) {
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        if (this.isInvitationCallInProgress) {
            return;
        }
        this.isInvitationCallInProgress = true;
        showInvitationProgressWheel(invitation, true);
        this.receivedInvitationsAction.declineInvitation(invitation);
    }

    @NotNull
    public final List<UIPerson> getFriends() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.withPlansSection.getItems());
        arrayList.addAll(this.withoutPlansSection.getItems());
        return arrayList;
    }

    @NotNull
    public final List<UIPerson> getFriendsWithOutPlans() {
        return CollectionsKt.toList(this.withoutPlansSection.getItems());
    }

    @NotNull
    public final List<UIPerson> getFriendsWithPlans() {
        return CollectionsKt.toList(this.withPlansSection.getItems());
    }

    public int getHeaderType(int position) {
        Integer numValueOf;
        com.disney.wdpro.commons.adapter.g gVar = (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(position);
        if (gVar instanceof UIPerson) {
            numValueOf = Integer.valueOf(getUIPersonHeaderType((UIPerson) gVar));
        } else if (gVar instanceof UIReceivedInvitation) {
            ReceivedInvitationsSection receivedInvitationsSection = (ReceivedInvitationsSection) Section.INSTANCE.findSectionContaining(this.receivedInvitationItemSections, gVar).h();
            numValueOf = receivedInvitationsSection != null ? Integer.valueOf(receivedInvitationsSection.getViewType()) : null;
        } else {
            numValueOf = gVar instanceof Section ? Integer.valueOf(((Section) gVar).getViewType()) : -1;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    public int getNextHeaderOffset() {
        return 0;
    }

    @NotNull
    public final ArrayList<UIReceiveInvitationContainer> getReceivedInvitations() {
        g0 g0VarQ = g0.q(this.receivedInvitationItemSections);
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.f
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FriendLandingAdapter._get_receivedInvitations_$lambda$0((ReceivedInvitationsSection) obj));
            }
        };
        g0 g0VarK = g0VarQ.k(new t() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.g
            public final boolean apply(Object obj) {
                return FriendLandingAdapter._get_receivedInvitations_$lambda$1(function1, obj);
            }
        });
        final Function1 function2 = new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.h
            public final Object invoke(Object obj) {
                return FriendLandingAdapter._get_receivedInvitations_$lambda$2((ReceivedInvitationsSection) obj);
            }
        };
        ArrayList<UIReceiveInvitationContainer> arrayListJ = q1.j(g0VarK.y(new com.google.common.base.k() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.i
            public final Object apply(Object obj) {
                return FriendLandingAdapter._get_receivedInvitations_$lambda$3(function2, obj);
            }
        }));
        Intrinsics.checkNotNullExpressionValue(arrayListJ, "newArrayList(...)");
        return arrayListJ;
    }

    public final boolean isFriendWithPlans(@NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        return this.withPlansSection.contains(uiFriend);
    }

    public boolean isHeader(int position) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.get(position) instanceof Section;
    }

    /* JADX INFO: renamed from: isInvitationCallInProgress, reason: from getter */
    public final boolean getIsInvitationCallInProgress() {
        return this.isInvitationCallInProgress;
    }

    public final boolean isSharingFriends() {
        return ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.optionsShareGlobalPermission) && RadioButtonAdapter.OptionSelectedListener.SelectedOption.FIRST_OPTION == this.optionsShareGlobalPermission.getSelectedOption();
    }

    public final void loadingSharingFriendsPermissions(boolean loading) {
        this.optionsShareGlobalPermission.setLoading(loading);
        changeFadeOutAllExcept(loading, this.optionsShareGlobalPermission);
        notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.optionsShareGlobalPermission));
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemAndHeaderInserted(@NotNull Section<?> section, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(item, "item");
        checkSections();
        notifyItemInserted(section, item);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemAndHeaderRemoved(@NotNull Section<?> section, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(item, "item");
        removeViewTypeAndNotify(section);
        removeViewTypeAndNotify(item);
        checkSections();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemInserted(@NotNull Section<?> section, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(item, "item");
        addViewTypeOnceAndNotify(getSectionPosition(section) + section.indexOf(item), item);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemRemoved(@NotNull Section<?> section, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(item, "item");
        removeViewTypeAndNotify(item);
        if (item instanceof UIReceivedInvitation) {
            notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(section));
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemsAndHeaderInserted(@NotNull Section<?> section, @NotNull List<? extends com.disney.wdpro.commons.adapter.g> items) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(items, "items");
        checkSections();
        int sectionPosition = getSectionPosition(section);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(sectionPosition, items);
        notifyItemRangeInserted(sectionPosition, items.size());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.Section.SectionUpdateListener
    public void notifyItemsInserted(@NotNull Section<?> section, @NotNull List<? extends com.disney.wdpro.commons.adapter.g> items) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(items, "items");
        int sectionPosition = getSectionPosition(section);
        for (com.disney.wdpro.commons.adapter.g gVar : items) {
            addViewTypeOnceAndNotify(section.indexOf(gVar) + sectionPosition, gVar);
        }
    }

    public void onBindHeaderViewHolder(@Nullable RecyclerView.g0 viewHolder, int type) {
        com.disney.wdpro.commons.adapter.c cVar;
        Section<?> sectionByViewType = getSectionByViewType(type);
        if (sectionByViewType == null || (cVar = (com.disney.wdpro.commons.adapter.c) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType())) == null) {
            return;
        }
        cVar.onBindViewHolder(viewHolder, sectionByViewType);
    }

    public void onBindStickyHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int type) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Section<?> sectionByViewType = getSectionByViewType(type);
        if (sectionByViewType != null) {
            Object objE = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?, @[FlexibleNullability] com.disney.wdpro.commons.adapter.RecyclerViewType?>");
            ((com.disney.wdpro.support.sticky_header.f) objE).onBindStickyHeaderViewHolder(viewHolder, sectionByViewType);
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils.AccessibilityPositionAwareProvider
    public int positionInGroup(@NotNull com.disney.wdpro.commons.adapter.g recyclerViewType) {
        Object next;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        if (!(recyclerViewType instanceof UIPerson)) {
            if (recyclerViewType instanceof UIReceivedInvitation) {
                Iterator<T> it = this.receivedInvitationItemSections.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((ReceivedInvitationsSection) next).contains(recyclerViewType));
                ReceivedInvitationsSection receivedInvitationsSection = (ReceivedInvitationsSection) next;
                if (receivedInvitationsSection != null) {
                    iIndexOf = receivedInvitationsSection.indexOf(recyclerViewType);
                }
            }
            return 0;
        }
        if (this.withPlansSection.contains(recyclerViewType)) {
            iIndexOf = this.withPlansSection.indexOf(recyclerViewType);
        } else {
            if (!this.withoutPlansSection.contains(recyclerViewType)) {
                return 0;
            }
            iIndexOf = this.withoutPlansSection.indexOf(recyclerViewType);
        }
        return iIndexOf + 1;
    }

    public final void removeDisconnectedGuest(@NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        if (this.withPlansSection.contains(uiFriend)) {
            this.withPlansSection.removeAndNotify(uiFriend);
        } else if (this.withoutPlansSection.contains(uiFriend)) {
            this.withoutPlansSection.removeAndNotify(uiFriend);
        }
    }

    public final void removeInvitation(@NotNull UIReceivedInvitation invitation) {
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        ReceivedInvitationsSection receivedInvitationsSection = (ReceivedInvitationsSection) Section.INSTANCE.findSectionContaining(this.receivedInvitationItemSections, invitation).h();
        if (receivedInvitationsSection != null) {
            receivedInvitationsSection.removeAndNotify(invitation);
        }
    }

    public final void removeInvitationAndAddFriend(@NotNull UIReceivedInvitation invitation) {
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        com.google.common.base.p pVarFindSectionContaining = Section.INSTANCE.findSectionContaining(this.receivedInvitationItemSections, invitation);
        if (pVarFindSectionContaining.d()) {
            ((ReceivedInvitationsSection) pVarFindSectionContaining.c()).removeAndNotify(invitation);
            this.withoutPlansSection.addAndNotify(invitation.getRegisterFriend());
        }
    }

    public final void setFriends(@NotNull List<? extends UIPerson> list) {
        Intrinsics.checkNotNullParameter(list, "friendList");
        clearItemsAndNotify();
        if (((com.disney.wdpro.commons.adapter.e) this).items.isEmpty() && list.isEmpty()) {
            addViewTypeOnceAndNotify(this.emptyListViewType);
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.addAGuestViewType);
        notifyItemInserted(((com.disney.wdpro.commons.adapter.e) this).items.size());
    }

    public final void setFriendsByPlans(@NotNull UIFriendsLanding uiFriendsLanding) {
        Intrinsics.checkNotNullParameter(uiFriendsLanding, "uiFriendsLanding");
        clearItemsAndNotify();
        this.receivedInvitationItemSections.clear();
        if (!uiFriendsLanding.getReceivedInvites().isEmpty()) {
            addViewTypeOnceAndNotify(this.acceptInvitationLegalDisclaimer);
        }
        int i = RecyclerViewConstantsForSection.BASE_RECEIVED_INVITATIONS_SECTION;
        for (UIReceiveInvitationContainer uIReceiveInvitationContainer : uiFriendsLanding.getReceivedInvites()) {
            int i2 = i + 1;
            String invitationFor = uIReceiveInvitationContainer.getInvitationFor();
            Intrinsics.checkNotNull(invitationFor);
            int i3 = R.array.fnf_managed_guests_invitation_received_section;
            FriendLandingAdapter friendLandingAdapter = this;
            ReceivedInvitationsSection receivedInvitationsSection = new ReceivedInvitationsSection(invitationFor, i2, i3, i3, uIReceiveInvitationContainer.getIsLoggedUserInvitations(), false, friendLandingAdapter, null);
            List<UIReceivedInvitation> receivedInvitations = uIReceiveInvitationContainer.getReceivedInvitations();
            Intrinsics.checkNotNull(receivedInvitations);
            receivedInvitationsSection.init(receivedInvitations);
            ((com.disney.wdpro.commons.adapter.e) friendLandingAdapter).delegateAdapters.k(receivedInvitationsSection.getViewType(), new ReceivedInvitationsSectionAdapter());
            friendLandingAdapter.receivedInvitationItemSections.add(receivedInvitationsSection);
            friendLandingAdapter.addSectionAndItems(receivedInvitationsSection);
            i = i2;
            this = friendLandingAdapter;
        }
        FriendLandingAdapter friendLandingAdapter2 = this;
        friendLandingAdapter2.withPlansSection.init(uiFriendsLanding.getWithPlans());
        friendLandingAdapter2.withoutPlansSection.init(uiFriendsLanding.getWithoutPlans());
        if (friendLandingAdapter2.shouldShowPlansHeader()) {
            friendLandingAdapter2.addSectionAndItems(friendLandingAdapter2.withPlansSection);
            friendLandingAdapter2.addSectionAndItems(friendLandingAdapter2.withoutPlansSection);
        } else {
            ((com.disney.wdpro.commons.adapter.e) friendLandingAdapter2).items.addAll(friendLandingAdapter2.withPlansSection.getItems());
            ((com.disney.wdpro.commons.adapter.e) friendLandingAdapter2).items.addAll(friendLandingAdapter2.withoutPlansSection.getItems());
        }
        ((com.disney.wdpro.commons.adapter.e) friendLandingAdapter2).items.add(friendLandingAdapter2.addAGuestViewType);
        uiFriendsLanding.getIsSharingFriends();
        friendLandingAdapter2.optionsShareGlobalPermission.setSelectedOption(uiFriendsLanding.getIsSharingFriends() ? RadioButtonAdapter.OptionSelectedListener.SelectedOption.FIRST_OPTION : RadioButtonAdapter.OptionSelectedListener.SelectedOption.SECOND_OPTION);
        ((com.disney.wdpro.commons.adapter.e) friendLandingAdapter2).items.add(friendLandingAdapter2.optionsShareGlobalPermission);
        ((com.disney.wdpro.commons.adapter.e) friendLandingAdapter2).items.add(friendLandingAdapter2.globalSharePermissionLegalCopy);
        friendLandingAdapter2.notifyItemRangeInserted(0, ((com.disney.wdpro.commons.adapter.e) friendLandingAdapter2).items.size());
    }

    public final void setInvitationCallInProgress(boolean z) {
        this.isInvitationCallInProgress = z;
    }

    public final int sharingFriendsItemPosition() {
        return ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.optionsShareGlobalPermission);
    }

    public final void showInvitationProgressWheel(@NotNull UIReceivedInvitation invitation, boolean show) {
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        if (((com.disney.wdpro.commons.adapter.e) this).items.indexOf(invitation) != -1) {
            invitation.setOnProgress(show);
            changeFadeOutAllExcept(show, invitation);
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils.AccessibilityPositionAwareProvider
    public int sizeGroup(@NotNull com.disney.wdpro.commons.adapter.g recyclerViewType) {
        Object next;
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        if (recyclerViewType instanceof UIPerson) {
            if (this.withPlansSection.contains(recyclerViewType)) {
                return this.withPlansSection.size();
            }
            if (this.withoutPlansSection.contains(recyclerViewType)) {
                return this.withoutPlansSection.size();
            }
            return 0;
        }
        if (recyclerViewType instanceof UIReceivedInvitation) {
            Iterator<T> it = this.receivedInvitationItemSections.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((ReceivedInvitationsSection) next).contains(recyclerViewType));
            ReceivedInvitationsSection receivedInvitationsSection = (ReceivedInvitationsSection) next;
            if (receivedInvitationsSection != null) {
                return receivedInvitationsSection.size();
            }
        }
        return 0;
    }

    public final void updateFriend(@NotNull UIFriend updatedFriend) {
        Intrinsics.checkNotNullParameter(updatedFriend, "updatedFriend");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        list.set(list.indexOf(updatedFriend), updatedFriend);
        if (this.withoutPlansSection.contains(updatedFriend)) {
            Section<UIPerson> section = this.withoutPlansSection;
            section.set(section.indexOf(updatedFriend), updatedFriend);
        } else if (this.withPlansSection.contains(updatedFriend)) {
            Section<UIPerson> section2 = this.withPlansSection;
            section2.set(section2.indexOf(updatedFriend), updatedFriend);
        }
        notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(updatedFriend));
    }

    public final void updateSharingFriends(boolean sharingFriends) {
        this.optionsShareGlobalPermission.setSelectedOption(sharingFriends ? RadioButtonAdapter.OptionSelectedListener.SelectedOption.FIRST_OPTION : RadioButtonAdapter.OptionSelectedListener.SelectedOption.SECOND_OPTION);
        loadingSharingFriendsPermissions(false);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter.OptionSelectedListener
    public void onCheckedOptionSelected(@NotNull RadioButtonWithInlineLoaderAdapter.RadioButtonWithInlineLoaderViewType item, @NotNull RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        if (item.getSelectedOption() != selectedOption) {
            item.setSelectedOption(selectedOption);
            this.sharingFriendsGlobalPermissionListener.changeSharingFriendsGlobalPermissions(RadioButtonAdapter.OptionSelectedListener.SelectedOption.FIRST_OPTION == selectedOption);
            item.setLoading(true);
            changeFadeOutAllExcept(true, item);
        }
    }
}
