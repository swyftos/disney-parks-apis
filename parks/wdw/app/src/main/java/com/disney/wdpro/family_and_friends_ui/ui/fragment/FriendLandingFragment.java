package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter;
import com.disney.wdpro.family_and_friends_ui.adapter.FriendLandingAdapter;
import com.disney.wdpro.family_and_friends_ui.analytics.FriendLandingAnalyticsHelper;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsLanding;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIReceiveInvitationContainer;
import com.disney.wdpro.family_and_friends_ui.model.UIReceivedInvitation;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.model.util.UIFriendTransformer;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.ResultsForActivityResult;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.VistaRadialLoaderFactory;
import com.disney.wdpro.friendsservices.FriendEnvironment;
import com.disney.wdpro.friendsservices.model.FriendConnectionStatus;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 x2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004uvwxB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0016J&\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001092\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u001a\u0010:\u001a\u0002012\u0006\u0010;\u001a\u0002052\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0006\u0010<\u001a\u000201J\b\u0010=\u001a\u000201H\u0016J\u0010\u0010>\u001a\u0002012\u0006\u0010?\u001a\u000203H\u0016J\"\u0010@\u001a\u0002012\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020B2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u001a\u0010F\u001a\u0002012\u0006\u0010A\u001a\u00020B2\b\u0010D\u001a\u0004\u0018\u00010EH\u0002J\b\u0010K\u001a\u00020HH\u0016J\u0010\u0010L\u001a\u0002012\u0006\u0010M\u001a\u00020NH\u0016J\u0010\u0010O\u001a\u0002012\u0006\u0010P\u001a\u00020QH\u0016J\u0010\u0010R\u001a\u0002012\u0006\u0010P\u001a\u00020QH\u0016J\b\u0010S\u001a\u000201H\u0016J\b\u0010T\u001a\u000201H\u0016J\u0010\u0010U\u001a\u0002012\u0006\u0010V\u001a\u00020/H\u0016J\u0010\u0010W\u001a\u0002012\u0006\u0010X\u001a\u00020BH\u0016J\u0010\u0010Y\u001a\u0002012\u0006\u0010Z\u001a\u00020[H\u0002J\u0010\u0010\\\u001a\u0002012\u0006\u0010]\u001a\u00020^H\u0007J\u0010\u0010_\u001a\u0002012\u0006\u0010]\u001a\u00020`H\u0007J\u0010\u0010a\u001a\u0002012\u0006\u0010]\u001a\u00020bH\u0007J\u0010\u0010c\u001a\u0002012\u0006\u0010]\u001a\u00020dH\u0007J\u0012\u0010e\u001a\u0002012\b\u0010]\u001a\u0004\u0018\u00010fH\u0007J\u0010\u0010g\u001a\u0002012\u0006\u0010]\u001a\u00020hH\u0007J\u0012\u0010i\u001a\u0002012\b\u0010j\u001a\u0004\u0018\u00010NH\u0002J$\u0010k\u001a\u0002012\b\b\u0001\u0010l\u001a\u00020B2\b\b\u0001\u0010m\u001a\u00020B2\u0006\u0010n\u001a\u00020HH\u0002J\u0010\u0010o\u001a\u0002012\u0006\u0010p\u001a\u00020/H\u0002J\b\u0010q\u001a\u000201H\u0002J\u0010\u0010r\u001a\u0002012\u0006\u0010s\u001a\u00020tH\u0002R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010G\u001a\u00020H8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006y"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseFragment;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendAdapter$OnUIFriendClickListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$ReceivedInvitationsAction;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$OnAddGuestItemClickListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter$SharingFriendsGlobalPermissionChanged;", "<init>", "()V", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "friendLandingAnalyticsHelper", "Lcom/disney/wdpro/family_and_friends_ui/analytics/FriendLandingAnalyticsHelper;", "getFriendLandingAnalyticsHelper", "()Lcom/disney/wdpro/family_and_friends_ui/analytics/FriendLandingAnalyticsHelper;", "setFriendLandingAnalyticsHelper", "(Lcom/disney/wdpro/family_and_friends_ui/analytics/FriendLandingAnalyticsHelper;)V", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "friendEnv", "Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "getFriendEnv", "()Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "setFriendEnv", "(Lcom/disney/wdpro/friendsservices/FriendEnvironment;)V", "guestConnectionMethodsFlutterRouting", "Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "getGuestConnectionMethodsFlutterRouting", "()Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "setGuestConnectionMethodsFlutterRouting", "(Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;)V", "friendLandingFragmentListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment$FriendLandingFragmentListener;", "landingLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "friendLandingRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "friendLandingAdapter", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FriendLandingAdapter;", "allowSecondLevelNavigation", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "configureLoader", "onResume", "onSaveInstanceState", "outState", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "handleOkResponse", "headerTitle", "", "getHeaderTitle", "()Ljava/lang/String;", "getAnalyticsPageName", "onUIFriendClick", "friendItem", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "acceptInvitation", "invitation", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "declineInvitation", "showLegalDisclaimer", "onAddGuestItemClick", "changeSharingFriendsGlobalPermissions", "sharingFriends", "legalCopyExpanded", "position", "resolveLinkInvitationsAsConnected", "landing", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsLanding;", "onFriendsByPlansAndInvitationsEvent", "event", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansAndInvitationsEvent;", "onAcceptInvitation", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$AcceptInvitationEvent;", "onDeclineInvitation", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$DeclineInvitationEvent;", "onUpdateGlobalSharePermissionEvent", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$UpdateGlobalSharePermissionEvent;", "onUpdateFriendLandingEvent", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment$UpdateFriendLandingEvent;", "onShowLinkedFriendBannerEvent", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment$ShowLinkedFriendBannerEvent;", "showLinkedFriendBanner", "linkedFriend", "showBanner", "titleId", "messageId", "firstName", "showLandingLoader", "show", "retrieveInformation", "searchAndUpdateForUpdatedRegisteredGuest", "registerFriendUpdated", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "FriendLandingFragmentListener", "UpdateFriendLandingEvent", "ShowLinkedFriendBannerEvent", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendLandingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendLandingFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,481:1\n808#2,11:482\n774#2:493\n865#2,2:494\n1869#2,2:496\n295#2,2:498\n*S KotlinDebug\n*F\n+ 1 FriendLandingFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment\n*L\n302#1:482,11\n304#1:493\n304#1:494,2\n305#1:496,2\n433#1:498,2\n*E\n"})
public final class FriendLandingFragment extends FriendBaseFragment implements FriendAdapter.OnUIFriendClickListener, FriendLandingAdapter.ReceivedInvitationsAction, FriendLandingAdapter.OnAddGuestItemClickListener, FriendLandingAdapter.SharingFriendsGlobalPermissionChanged {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LINKED_FRIEND = "LINKED_FRIEND";
    private static final int LINKED_FRIEND_BANNER_DISMISS_DELAY_MS = 5000;

    @NotNull
    private static final String SHARING_FRIENDS_KEY = "SHARING_FRIENDS_KEY";

    @NotNull
    private static final String USE_EVENT_TO_UPDATE = "USE_EVENT_TO_UPDATE";
    private boolean allowSecondLevelNavigation = true;

    @Inject
    public FriendEnvironment friendEnv;
    private FriendLandingAdapter friendLandingAdapter;

    @Inject
    public FriendLandingAnalyticsHelper friendLandingAnalyticsHelper;
    private FriendLandingFragmentListener friendLandingFragmentListener;
    private RecyclerView friendLandingRecyclerView;

    @Inject
    public FriendManager friendManager;

    @Inject
    public GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting;
    private VistaRadialLoader landingLoader;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\u000bH\u0007J\u0012\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment$Companion;", "", "<init>", "()V", FriendLandingFragment.SHARING_FRIENDS_KEY, "", FriendLandingFragment.USE_EVENT_TO_UPDATE, FriendLandingFragment.LINKED_FRIEND, "LINKED_FRIEND_BANNER_DISMISS_DELAY_MS", "", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment;", "newInstanceWithEventUpdate", "newInstanceWithLinkedFriend", "linkedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FriendLandingFragment newInstance() {
            return new FriendLandingFragment();
        }

        @JvmStatic
        @NotNull
        public final FriendLandingFragment newInstanceWithEventUpdate() {
            FriendLandingFragment friendLandingFragmentNewInstance = newInstance();
            friendLandingFragmentNewInstance.setArguments(t4.e.a(new Pair[]{TuplesKt.to(FriendLandingFragment.USE_EVENT_TO_UPDATE, Boolean.TRUE)}));
            return friendLandingFragmentNewInstance;
        }

        @JvmStatic
        @NotNull
        public final FriendLandingFragment newInstanceWithLinkedFriend(@Nullable UIFriend linkedFriend) {
            FriendLandingFragment friendLandingFragmentNewInstance = newInstance();
            friendLandingFragmentNewInstance.setArguments(t4.e.a(new Pair[]{TuplesKt.to(FriendLandingFragment.LINKED_FRIEND, linkedFriend)}));
            return friendLandingFragmentNewInstance;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment$FriendLandingFragmentListener;", "", "onAddGuestItemClick", "", "friendLandingFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment;", Constants.FRIENDS, "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "onAddGuestFlutterTxpFlow", "onGuestClick", "friend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "withPlans", "", "onAcceptInvitationDisclaimerClicked", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface FriendLandingFragmentListener {
        void onAcceptInvitationDisclaimerClicked();

        void onAddGuestFlutterTxpFlow(@NotNull FriendLandingFragment friendLandingFragment, @NotNull List<? extends UIPerson> friends);

        void onAddGuestItemClick(@NotNull FriendLandingFragment friendLandingFragment, @NotNull List<? extends UIPerson> friends);

        void onGuestClick(@NotNull FriendLandingFragment friendLandingFragment, @NotNull UIFriend friend, boolean withPlans);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment$ShowLinkedFriendBannerEvent;", "", "linkedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "getLinkedFriend", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowLinkedFriendBannerEvent {

        @NotNull
        private final UIFriend linkedFriend;

        public ShowLinkedFriendBannerEvent(@NotNull UIFriend uIFriend) {
            Intrinsics.checkNotNullParameter(uIFriend, "linkedFriend");
            this.linkedFriend = uIFriend;
        }

        @NotNull
        public final UIFriend getLinkedFriend() {
            return this.linkedFriend;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment$UpdateFriendLandingEvent;", "", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateFriendLandingEvent {
    }

    private final void handleOkResponse(int requestCode, final Intent data) {
        List listListOf = CollectionsKt.listOf(new Integer[]{10001, 10003, 10002});
        if (requestCode == 10000) {
            retrieveInformation();
            return;
        }
        if (listListOf.contains(Integer.valueOf(requestCode)) && data != null && data.hasExtra(ResultsForActivityResult.ResultDataKeys.REMOVED_GUEST)) {
            View viewRequireView = requireView();
            Runnable runnable = new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.w
                @Override // java.lang.Runnable
                public final void run() {
                    FriendLandingFragment.handleOkResponse$lambda$0(this.a, data);
                }
            };
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            viewRequireView.postDelayed(runnable, FriendUIViewUtils.getSlideDownAnimationFinishedTime(rVarRequireActivity));
            return;
        }
        if (requestCode == 10001 && data != null && data.hasExtra(ResultsForActivityResult.ResultDataKeys.REGISTERED_GUEST_UPDATED_KEY)) {
            Parcelable parcelableExtra = data.getParcelableExtra(ResultsForActivityResult.ResultDataKeys.REGISTERED_GUEST_UPDATED_KEY);
            Intrinsics.checkNotNull(parcelableExtra);
            searchAndUpdateForUpdatedRegisteredGuest((UIRegisterFriend) parcelableExtra);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleOkResponse$lambda$0(FriendLandingFragment friendLandingFragment, Intent intent) {
        FriendLandingAdapter friendLandingAdapter = friendLandingFragment.friendLandingAdapter;
        if (friendLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter = null;
        }
        Parcelable parcelableExtra = intent.getParcelableExtra(ResultsForActivityResult.ResultDataKeys.REMOVED_GUEST);
        Intrinsics.checkNotNull(parcelableExtra);
        friendLandingAdapter.removeDisconnectedGuest((UIFriend) parcelableExtra);
    }

    @JvmStatic
    @NotNull
    public static final FriendLandingFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @JvmStatic
    @NotNull
    public static final FriendLandingFragment newInstanceWithEventUpdate() {
        return INSTANCE.newInstanceWithEventUpdate();
    }

    @JvmStatic
    @NotNull
    public static final FriendLandingFragment newInstanceWithLinkedFriend(@Nullable UIFriend uIFriend) {
        return INSTANCE.newInstanceWithLinkedFriend(uIFriend);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAcceptInvitation$lambda$0(FriendLandingFragment friendLandingFragment, FriendManager.AcceptInvitationEvent acceptInvitationEvent) {
        FriendLandingAdapter friendLandingAdapter = friendLandingFragment.friendLandingAdapter;
        if (friendLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter = null;
        }
        friendLandingAdapter.acceptInvitation(acceptInvitationEvent.getInvitation());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeclineInvitation$lambda$0(FriendLandingFragment friendLandingFragment, FriendManager.DeclineInvitationEvent declineInvitationEvent) {
        FriendLandingAdapter friendLandingAdapter = friendLandingFragment.friendLandingAdapter;
        if (friendLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter = null;
        }
        friendLandingAdapter.declineInvitation(declineInvitationEvent.getInvitation());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFriendsByPlansAndInvitationsEvent$lambda$0$0(FriendLandingFragment friendLandingFragment) {
        friendLandingFragment.retrieveInformation();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUpdateGlobalSharePermissionEvent$lambda$0(FriendLandingFragment friendLandingFragment, FriendManager.UpdateGlobalSharePermissionEvent updateGlobalSharePermissionEvent) {
        FriendLandingAdapter friendLandingAdapter = friendLandingFragment.friendLandingAdapter;
        if (friendLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter = null;
        }
        friendLandingAdapter.loadingSharingFriendsPermissions(true);
        friendLandingFragment.getFriendManager().updateGlobalSharePermission(!updateGlobalSharePermissionEvent.getIsSharingFriends());
        return Unit.INSTANCE;
    }

    private final void resolveLinkInvitationsAsConnected(UIFriendsLanding landing) {
        List<UIPerson> withoutPlans = landing.getWithoutPlans();
        ArrayList arrayList = new ArrayList();
        for (Object obj : withoutPlans) {
            if (obj instanceof UIFriend) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            UIFriend uIFriend = (UIFriend) obj2;
            if (uIFriend.isInvitationPending() && Intrinsics.areEqual(uIFriend.getInvitationType(), Constants.INVITATION_TYPE_LINK)) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((UIFriend) it.next()).setStatus(FriendConnectionStatus.ALREADY_CONNECTED);
        }
    }

    private final void retrieveInformation() {
        showLandingLoader(true);
        getFriendManager().fetchFriendsByPlans(true);
    }

    private final void searchAndUpdateForUpdatedRegisteredGuest(UIRegisterFriend registerFriendUpdated) {
        ArrayList arrayList = new ArrayList();
        FriendLandingAdapter friendLandingAdapter = this.friendLandingAdapter;
        Object obj = null;
        if (friendLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter = null;
        }
        arrayList.addAll(friendLandingAdapter.getFriendsWithPlans());
        FriendLandingAdapter friendLandingAdapter2 = this.friendLandingAdapter;
        if (friendLandingAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter2 = null;
        }
        arrayList.addAll(friendLandingAdapter2.getFriendsWithOutPlans());
        for (Object obj2 : arrayList) {
            UIPerson uIPerson = (UIPerson) obj2;
            if ((uIPerson instanceof UIRegisterFriend) && Intrinsics.areEqual(((UIRegisterFriend) uIPerson).getSwid(), registerFriendUpdated.getSwid())) {
                obj = obj2;
                break;
            }
        }
        UIPerson uIPerson2 = (UIPerson) obj;
        if (uIPerson2 != null) {
            ((UIRegisterFriend) uIPerson2).setAccessClassification(registerFriendUpdated.getAccessClassification());
        }
    }

    private final void showBanner(int titleId, int messageId, String firstName) {
        Banner.from(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), messageId, firstName), FriendBannerConstants.FRIEND_LINKED, getActivity()).C(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), titleId, new String[0])).w(Banner.a.MESSAGE).g().e(5000).y();
    }

    private final void showLandingLoader(boolean show) {
        View view = this.landingLoader;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingLoader");
            view = null;
        }
        view.setVisibility(show ? 0 : 8);
        View view3 = this.friendLandingRecyclerView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingRecyclerView");
        } else {
            view2 = view3;
        }
        view2.setVisibility(show ? 8 : 0);
    }

    private final void showLinkedFriendBanner(UIFriend linkedFriend) {
        if (linkedFriend != null) {
            showBanner(R.array.banner_friend_linked_title, R.array.banner_friend_linked_message, linkedFriend.getFirstName());
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendLandingAdapter.ReceivedInvitationsAction
    public void acceptInvitation(@NotNull UIReceivedInvitation invitation) {
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        getFriendManager().acceptInvitation(invitation);
        getFriendLandingAnalyticsHelper().sendInvitationAcceptedEvent();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendLandingAdapter.SharingFriendsGlobalPermissionChanged
    public void changeSharingFriendsGlobalPermissions(boolean sharingFriends) {
        getFriendManager().updateGlobalSharePermission(sharingFriends);
    }

    public final void configureLoader() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        VistaRadialLoaderFactory vistaRadialLoaderFactory = VistaRadialLoaderFactory.INSTANCE;
        com.disney.wdpro.support.radial_spinner.g gVarCreateModel = vistaRadialLoaderFactory.createModel(context, R.array.fnf_loading_friend_list);
        String simpleName = FriendLandingFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        com.disney.wdpro.support.radial_spinner.a aVarCreateReportModel = vistaRadialLoaderFactory.createReportModel("FriendsAndFamilyLoader", simpleName);
        VistaRadialLoader vistaRadialLoader = this.landingLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(gVarCreateModel, aVarCreateReportModel);
        vistaRadialLoader.u();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendLandingAdapter.ReceivedInvitationsAction
    public void declineInvitation(@NotNull UIReceivedInvitation invitation) {
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        getFriendManager().declineInvitation(invitation);
        getFriendLandingAnalyticsHelper().sendInvitationDeclinedEvent();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final FriendEnvironment getFriendEnv() {
        FriendEnvironment friendEnvironment = this.friendEnv;
        if (friendEnvironment != null) {
            return friendEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("friendEnv");
        return null;
    }

    @NotNull
    public final FriendLandingAnalyticsHelper getFriendLandingAnalyticsHelper() {
        FriendLandingAnalyticsHelper friendLandingAnalyticsHelper = this.friendLandingAnalyticsHelper;
        if (friendLandingAnalyticsHelper != null) {
            return friendLandingAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("friendLandingAnalyticsHelper");
        return null;
    }

    @NotNull
    public final FriendManager getFriendManager() {
        FriendManager friendManager = this.friendManager;
        if (friendManager != null) {
            return friendManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("friendManager");
        return null;
    }

    @NotNull
    public final GuestConnectionMethodsFlutterRouting getGuestConnectionMethodsFlutterRouting() {
        GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting = this.guestConnectionMethodsFlutterRouting;
        if (guestConnectionMethodsFlutterRouting != null) {
            return guestConnectionMethodsFlutterRouting;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestConnectionMethodsFlutterRouting");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_and_friends_landing_title, new String[0]);
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendLandingAdapter.SharingFriendsGlobalPermissionChanged
    public void legalCopyExpanded(int position) {
        RecyclerView recyclerView = this.friendLandingRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingRecyclerView");
            recyclerView = null;
        }
        recyclerView.smoothScrollToPosition(position);
    }

    @Subscribe
    public final void onAcceptInvitation(@NotNull final FriendManager.AcceptInvitationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FriendLandingAdapter friendLandingAdapter = this.friendLandingAdapter;
        FriendLandingAdapter friendLandingAdapter2 = null;
        if (friendLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter = null;
        }
        friendLandingAdapter.setInvitationCallInProgress(false);
        FriendLandingAdapter friendLandingAdapter3 = this.friendLandingAdapter;
        if (friendLandingAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter3 = null;
        }
        friendLandingAdapter3.showInvitationProgressWheel(event.getInvitation(), false);
        if (!event.isSuccess()) {
            showErrorBanner(R.array.banner_error_trouble_finalizing_request, FriendBannerConstants.ACCEPTING_PENDING_INVITATION_FAILED, new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.v
                public final Object invoke() {
                    return FriendLandingFragment.onAcceptInvitation$lambda$0(this.a, event);
                }
            });
            return;
        }
        if (event.getInvitation().getIsForLoggedUser()) {
            FriendLandingAdapter friendLandingAdapter4 = this.friendLandingAdapter;
            if (friendLandingAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            } else {
                friendLandingAdapter2 = friendLandingAdapter4;
            }
            friendLandingAdapter2.removeInvitationAndAddFriend(event.getInvitation());
            return;
        }
        FriendLandingAdapter friendLandingAdapter5 = this.friendLandingAdapter;
        if (friendLandingAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
        } else {
            friendLandingAdapter2 = friendLandingAdapter5;
        }
        friendLandingAdapter2.removeInvitation(event.getInvitation());
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (resultCode == -1) {
            handleOkResponse(requestCode, data);
            return;
        }
        switch (resultCode) {
            case 10000:
            case 10001:
            case 10002:
            case 10003:
            case 10004:
                retrieveInformation();
                break;
            case 10005:
                showLinkedFriendBanner(data != null ? (UIFriend) data.getParcelableExtra(ResultsForActivityResult.ResultDataKeys.OWNED_GUEST_UPDATED_RESULT) : null);
                retrieveInformation();
                break;
            default:
                super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
                break;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendLandingAdapter.OnAddGuestItemClickListener
    public void onAddGuestItemClick() {
        if (this.allowSecondLevelNavigation) {
            this.allowSecondLevelNavigation = false;
            FriendLandingAdapter friendLandingAdapter = null;
            if (getGuestConnectionMethodsFlutterRouting().shouldRouteToFlutterGuestConnection()) {
                FriendLandingFragmentListener friendLandingFragmentListener = this.friendLandingFragmentListener;
                if (friendLandingFragmentListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendLandingFragmentListener");
                    friendLandingFragmentListener = null;
                }
                FriendLandingAdapter friendLandingAdapter2 = this.friendLandingAdapter;
                if (friendLandingAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
                } else {
                    friendLandingAdapter = friendLandingAdapter2;
                }
                friendLandingFragmentListener.onAddGuestFlutterTxpFlow(this, friendLandingAdapter.getFriends());
            } else {
                FriendLandingFragmentListener friendLandingFragmentListener2 = this.friendLandingFragmentListener;
                if (friendLandingFragmentListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendLandingFragmentListener");
                    friendLandingFragmentListener2 = null;
                }
                FriendLandingAdapter friendLandingAdapter3 = this.friendLandingAdapter;
                if (friendLandingAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
                } else {
                    friendLandingAdapter = friendLandingAdapter3;
                }
                friendLandingFragmentListener2.onAddGuestItemClick(this, friendLandingAdapter.getFriends());
            }
            getFriendLandingAnalyticsHelper().sendAddGuestClickedEvent();
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!(getActivity() instanceof FriendLandingFragmentListener)) {
            throw new ClassCastException(getActivity() + " must implement FriendLandingFragmentListener");
        }
        FriendLandingFragmentListener activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment.FriendLandingFragmentListener");
        this.friendLandingFragmentListener = activity;
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        re.a.b(requireActivity().getApplication(), getFriendEnv().getFriendsByPlansServiceUrl());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_friend_landing, container, false);
        VistaRadialLoader vistaRadialLoaderFindViewById = viewInflate.findViewById(R.id.loader_fnf_landing);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        this.landingLoader = vistaRadialLoaderFindViewById;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.recycler_view_friend_landing);
        RecyclerView recyclerView = recyclerViewFindViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "apply(...)");
        this.friendLandingRecyclerView = recyclerView;
        return viewInflate;
    }

    @Subscribe
    public final void onDeclineInvitation(@NotNull final FriendManager.DeclineInvitationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FriendLandingAdapter friendLandingAdapter = this.friendLandingAdapter;
        FriendLandingAdapter friendLandingAdapter2 = null;
        if (friendLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter = null;
        }
        friendLandingAdapter.setInvitationCallInProgress(false);
        FriendLandingAdapter friendLandingAdapter3 = this.friendLandingAdapter;
        if (friendLandingAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter3 = null;
        }
        friendLandingAdapter3.showInvitationProgressWheel(event.getInvitation(), false);
        if (event.isSuccess()) {
            FriendLandingAdapter friendLandingAdapter4 = this.friendLandingAdapter;
            if (friendLandingAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            } else {
                friendLandingAdapter2 = friendLandingAdapter4;
            }
            friendLandingAdapter2.removeInvitation(event.getInvitation());
            return;
        }
        FriendLandingAdapter friendLandingAdapter5 = this.friendLandingAdapter;
        if (friendLandingAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
        } else {
            friendLandingAdapter2 = friendLandingAdapter5;
        }
        friendLandingAdapter2.showInvitationProgressWheel(event.getInvitation(), false);
        showErrorBanner(R.array.banner_error_trouble_finalizing_request_try_again, FriendBannerConstants.DECLINING_PENDING_INVITATION_FAILED, new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.u
            public final Object invoke() {
                return FriendLandingFragment.onDeclineInvitation$lambda$0(this.a, event);
            }
        });
    }

    @Subscribe
    public final void onFriendsByPlansAndInvitationsEvent(@NotNull FriendManager.FriendsByPlansAndInvitationsEvent event) {
        List<? extends UIPerson> listEmptyList;
        Intrinsics.checkNotNullParameter(event, "event");
        showLandingLoader(false);
        FriendLandingAdapter friendLandingAdapter = null;
        if (!event.isSuccess()) {
            UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData();
            if (userMinimumProfile != null) {
                FriendLandingAdapter friendLandingAdapter2 = this.friendLandingAdapter;
                if (friendLandingAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
                } else {
                    friendLandingAdapter = friendLandingAdapter2;
                }
                try {
                    listEmptyList = com.google.common.collect.q1.l(new UIPerson[]{UIFriendTransformer.getMeFriendItemFromProfile(userMinimumProfile)});
                    Intrinsics.checkNotNull(listEmptyList);
                } catch (Exception unused) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                friendLandingAdapter.setFriends(listEmptyList);
                showErrorBanner(R.array.banner_error_getting_friend_list, FriendBannerConstants.LOADING_FRIEND_LANDING_FAILED, new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.t
                    public final Object invoke() {
                        return FriendLandingFragment.onFriendsByPlansAndInvitationsEvent$lambda$0$0(this.a);
                    }
                });
                return;
            }
            return;
        }
        if (!getGuestConnectionMethodsFlutterRouting().shouldRouteToFlutterGuestConnection()) {
            Object payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            resolveLinkInvitationsAsConnected((UIFriendsLanding) payload);
        }
        FriendLandingAdapter friendLandingAdapter3 = this.friendLandingAdapter;
        if (friendLandingAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
        } else {
            friendLandingAdapter = friendLandingAdapter3;
        }
        Object payload2 = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload2, "getPayload(...)");
        friendLandingAdapter.setFriendsByPlans((UIFriendsLanding) payload2);
        FriendLandingAnalyticsHelper friendLandingAnalyticsHelper = getFriendLandingAnalyticsHelper();
        Object payload3 = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload3, "getPayload(...)");
        friendLandingAnalyticsHelper.sendLandingLoadedEvent((UIFriendsLanding) payload3);
    }

    public void onResume() {
        super.onResume();
        this.allowSecondLevelNavigation = true;
        getSnowballHeaderActionsListener().setScreenTitle(getHeaderTitle());
        View view = this.landingLoader;
        FriendLandingAdapter friendLandingAdapter = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landingLoader");
            view = null;
        }
        if (view.getVisibility() == 8) {
            FriendLandingAnalyticsHelper friendLandingAnalyticsHelper = getFriendLandingAnalyticsHelper();
            FriendLandingAdapter friendLandingAdapter2 = this.friendLandingAdapter;
            if (friendLandingAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
                friendLandingAdapter2 = null;
            }
            List<UIPerson> friendsWithPlans = friendLandingAdapter2.getFriendsWithPlans();
            FriendLandingAdapter friendLandingAdapter3 = this.friendLandingAdapter;
            if (friendLandingAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
                friendLandingAdapter3 = null;
            }
            List<UIPerson> friendsWithOutPlans = friendLandingAdapter3.getFriendsWithOutPlans();
            FriendLandingAdapter friendLandingAdapter4 = this.friendLandingAdapter;
            if (friendLandingAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
                friendLandingAdapter4 = null;
            }
            ArrayList<UIReceiveInvitationContainer> receivedInvitations = friendLandingAdapter4.getReceivedInvitations();
            FriendLandingAdapter friendLandingAdapter5 = this.friendLandingAdapter;
            if (friendLandingAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            } else {
                friendLandingAdapter = friendLandingAdapter5;
            }
            friendLandingAnalyticsHelper.sendLandingLoadedEvent(new UIFriendsLanding(friendsWithPlans, friendsWithOutPlans, receivedInvitations, friendLandingAdapter.isSharingFriends()));
        }
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        FriendLandingAdapter friendLandingAdapter = this.friendLandingAdapter;
        FriendLandingAdapter friendLandingAdapter2 = null;
        if (friendLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter = null;
        }
        outState.putParcelableArrayList(UIPerson.FRIENDS_WITH_PLANS_KEY, com.google.common.collect.q1.j(friendLandingAdapter.getFriendsWithPlans()));
        FriendLandingAdapter friendLandingAdapter3 = this.friendLandingAdapter;
        if (friendLandingAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter3 = null;
        }
        outState.putParcelableArrayList(UIPerson.FRIENDS_WITHOUT_PLANS_KEY, com.google.common.collect.q1.j(friendLandingAdapter3.getFriendsWithOutPlans()));
        FriendLandingAdapter friendLandingAdapter4 = this.friendLandingAdapter;
        if (friendLandingAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter4 = null;
        }
        outState.putParcelableArrayList(UIReceivedInvitation.RECEIVE_INVITATIONS_KEY, friendLandingAdapter4.getReceivedInvitations());
        FriendLandingAdapter friendLandingAdapter5 = this.friendLandingAdapter;
        if (friendLandingAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
        } else {
            friendLandingAdapter2 = friendLandingAdapter5;
        }
        outState.putBoolean(SHARING_FRIENDS_KEY, friendLandingAdapter2.isSharingFriends());
    }

    @Subscribe
    public final void onShowLinkedFriendBannerEvent(@NotNull ShowLinkedFriendBannerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        showLinkedFriendBanner(event.getLinkedFriend());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendAdapter.OnUIFriendClickListener
    public void onUIFriendClick(@NotNull UIFriend friendItem) {
        Intrinsics.checkNotNullParameter(friendItem, "friendItem");
        if (this.allowSecondLevelNavigation) {
            this.allowSecondLevelNavigation = false;
            FriendLandingFragmentListener friendLandingFragmentListener = this.friendLandingFragmentListener;
            FriendLandingAdapter friendLandingAdapter = null;
            if (friendLandingFragmentListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendLandingFragmentListener");
                friendLandingFragmentListener = null;
            }
            FriendLandingAdapter friendLandingAdapter2 = this.friendLandingAdapter;
            if (friendLandingAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            } else {
                friendLandingAdapter = friendLandingAdapter2;
            }
            friendLandingFragmentListener.onGuestClick(this, friendItem, friendLandingAdapter.isFriendWithPlans(friendItem));
            getFriendLandingAnalyticsHelper().sendLandingItemClickedEvent(friendItem);
        }
    }

    @Subscribe
    public final void onUpdateFriendLandingEvent(@Nullable UpdateFriendLandingEvent event) {
        retrieveInformation();
    }

    @Subscribe
    public final void onUpdateGlobalSharePermissionEvent(@NotNull final FriendManager.UpdateGlobalSharePermissionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FriendLandingAdapter friendLandingAdapter = this.friendLandingAdapter;
        FriendLandingAdapter friendLandingAdapter2 = null;
        if (friendLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            friendLandingAdapter = null;
        }
        friendLandingAdapter.updateSharingFriends(event.getIsSharingFriends());
        RecyclerView recyclerView = this.friendLandingRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingRecyclerView");
            recyclerView = null;
        }
        FriendLandingAdapter friendLandingAdapter3 = this.friendLandingAdapter;
        if (friendLandingAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
        } else {
            friendLandingAdapter2 = friendLandingAdapter3;
        }
        recyclerView.smoothScrollToPosition(friendLandingAdapter2.sharingFriendsItemPosition());
        if (event.isSuccess()) {
            return;
        }
        showErrorBanner(R.array.banner_error_changing_global_sharing_permissions, FriendBannerConstants.SHARING_FRIENDS, new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.x
            public final Object invoke() {
                return FriendLandingFragment.onUpdateGlobalSharePermissionEvent$lambda$0(this.a, event);
            }
        });
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        UIFriend uIFriend;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.friendLandingAdapter = new FriendLandingAdapter(contextRequireContext, this, this, this, this, getProfileConfiguration().getQrCodeLinkingConfig());
        configureLoader();
        FriendLandingAdapter friendLandingAdapter = null;
        if (savedInstanceState == null || !savedInstanceState.containsKey(UIPerson.FRIENDS_WITH_PLANS_KEY)) {
            Bundle arguments = getArguments();
            if (arguments == null || !arguments.getBoolean(USE_EVENT_TO_UPDATE, false)) {
                retrieveInformation();
            }
        } else {
            List parcelableArrayList = savedInstanceState.getParcelableArrayList(UIPerson.FRIENDS_WITH_PLANS_KEY);
            if (parcelableArrayList == null) {
                parcelableArrayList = CollectionsKt.emptyList();
            }
            List parcelableArrayList2 = savedInstanceState.getParcelableArrayList(UIPerson.FRIENDS_WITHOUT_PLANS_KEY);
            if (parcelableArrayList2 == null) {
                parcelableArrayList2 = CollectionsKt.emptyList();
            }
            List parcelableArrayList3 = savedInstanceState.getParcelableArrayList(UIReceivedInvitation.RECEIVE_INVITATIONS_KEY);
            if (parcelableArrayList3 == null) {
                parcelableArrayList3 = CollectionsKt.emptyList();
            }
            UIFriendsLanding uIFriendsLanding = new UIFriendsLanding(parcelableArrayList, parcelableArrayList2, parcelableArrayList3, savedInstanceState.getBoolean(SHARING_FRIENDS_KEY));
            FriendLandingAdapter friendLandingAdapter2 = this.friendLandingAdapter;
            if (friendLandingAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
                friendLandingAdapter2 = null;
            }
            friendLandingAdapter2.setFriendsByPlans(uIFriendsLanding);
        }
        RecyclerView recyclerView = this.friendLandingRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingRecyclerView");
            recyclerView = null;
        }
        RecyclerView.h hVar = this.friendLandingAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        RecyclerView recyclerView2 = this.friendLandingRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingRecyclerView");
            recyclerView2 = null;
        }
        FriendLandingAdapter friendLandingAdapter3 = this.friendLandingAdapter;
        if (friendLandingAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingAdapter");
        } else {
            friendLandingAdapter = friendLandingAdapter3;
        }
        recyclerView2.addItemDecoration(new com.disney.wdpro.support.sticky_header.m(friendLandingAdapter));
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (uIFriend = (UIFriend) arguments2.getParcelable(LINKED_FRIEND)) == null) {
            return;
        }
        showLinkedFriendBanner(uIFriend);
    }

    public final void setFriendEnv(@NotNull FriendEnvironment friendEnvironment) {
        Intrinsics.checkNotNullParameter(friendEnvironment, "<set-?>");
        this.friendEnv = friendEnvironment;
    }

    public final void setFriendLandingAnalyticsHelper(@NotNull FriendLandingAnalyticsHelper friendLandingAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(friendLandingAnalyticsHelper, "<set-?>");
        this.friendLandingAnalyticsHelper = friendLandingAnalyticsHelper;
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }

    public final void setGuestConnectionMethodsFlutterRouting(@NotNull GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting) {
        Intrinsics.checkNotNullParameter(guestConnectionMethodsFlutterRouting, "<set-?>");
        this.guestConnectionMethodsFlutterRouting = guestConnectionMethodsFlutterRouting;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.FriendLandingAdapter.ReceivedInvitationsAction
    public void showLegalDisclaimer() {
        FriendLandingFragmentListener friendLandingFragmentListener = this.friendLandingFragmentListener;
        if (friendLandingFragmentListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingFragmentListener");
            friendLandingFragmentListener = null;
        }
        friendLandingFragmentListener.onAcceptInvitationDisclaimerClicked();
    }
}
