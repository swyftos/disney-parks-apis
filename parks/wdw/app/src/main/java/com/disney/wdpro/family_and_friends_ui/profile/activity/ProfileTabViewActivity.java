package com.disney.wdpro.family_and_friends_ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedLaunch;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.profile.adapter.ProfileTabPagerAdapter;
import com.disney.wdpro.family_and_friends_ui.profile.adapter.model.TabPageItem;
import com.disney.wdpro.family_and_friends_ui.ui.activity.AddGuestActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendDetailActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendActivityNavigator;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendNavigatorImpl;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AcceptInvitationInformationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.UnownedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.SlidingTabLayout;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;
import com.disney.wdpro.support.anim.g;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \\2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\\B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J%\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0013H\u0017¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0005J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0017¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0005J\u001f\u00108\u001a\u00020\u00062\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b:\u0010\u000eJ%\u0010;\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b;\u0010\u000eJ'\u0010@\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0005J\u0017\u0010E\u001a\u00020\u00062\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010OR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabViewActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendActivityNavigator;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment$FriendLandingFragmentListener;", "<init>", "()V", "", "showLinkedFriendBanner", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment;", "friendLandingFragment", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", Constants.FRIENDS, "openFlutterGuestConnectionMethodsFlow", "(Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment;Ljava/util/List;)V", "openNativeAddGuestFlow", "Landroidx/fragment/app/Fragment;", "fragment", "listenerFragment", "", "requestCode", "startDetailFriendActivityForResult", "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onResumeFragments", "getTitleResourceId", "()I", "getTitleContentDescriptionResourceId", "getAccessibilityScreenNameResId", "getLayoutResourceId", "", AlertDialogFragment.TITLE, "setScreenTitle", "(Ljava/lang/CharSequence;)V", "hideHeaderTitle", "showHeaderTitle", "showHeaderDivider", "hideHeaderDivider", "enableHeaderAndSwipe", "", "opacity", "disableHeaderAndSwipe", "(F)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "logoutDataEvent", "onLogoutEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;)V", "showPaymentMethodsInformationView", "Landroid/app/Activity;", "activity", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl$NavigationInformation;", "navigationInformation", "openFriendPanelActivity", "(Landroid/app/Activity;Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl$NavigationInformation;)V", "onAddGuestItemClick", "onAddGuestFlutterTxpFlow", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "friend", "", "withPlans", "onGuestClick", "(Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment;Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;Z)V", "onAcceptInvitationDisclaimerClicked", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "flutterIntentProvider", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "getFlutterIntentProvider", "()Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "setFlutterIntentProvider", "(Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;)V", "refreshTabs", "Z", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl;", "friendNavigation", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl;", "linkedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "linkedFriendBannerShown", "Landroidx/viewpager/widget/ViewPager$j;", "pageListener", "Landroidx/viewpager/widget/ViewPager$j;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileTabViewActivity extends ProfileViewActivity implements FriendActivityNavigator, FriendLandingFragment.FriendLandingFragmentListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_INITIAL_TAB = "EXTRA_INITIAL_TAB";

    @NotNull
    public static final String EXTRA_LINKED_FRIEND = "EXTRA_LINKED_FRIEND";
    private static final int FAMILY_AND_FRIENDS_TAB_POSITION = 1;
    private static final int PROFILE_TAB_POSITION = 0;

    @Inject
    public FnfEmbedIntentProvider flutterIntentProvider;
    private FriendNavigatorImpl friendNavigation;

    @Nullable
    private UIFriend linkedFriend;
    private boolean linkedFriendBannerShown;

    @NotNull
    private final ViewPager.j pageListener = new ViewPager.j() { // from class: com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabViewActivity$pageListener$1
        public void onPageScrollStateChanged(int state) {
        }

        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }

        public void onPageSelected(int position) {
            String str;
            if (position == 0) {
                str = AnalyticsConstants.ACTION_EDIT_MY_PROFILE_TAB;
            } else if (position != 1) {
                str = null;
            } else {
                ((d) this.this$0).bus.post(new FriendLandingFragment.UpdateFriendLandingEvent());
                this.this$0.showLinkedFriendBanner();
                str = AnalyticsConstants.ACTION_EDIT_FAMILY_AND_FRIENDS_TAB;
            }
            ((d) this.this$0).analyticsHelper.e(str, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
        }
    };
    private boolean refreshTabs;
    private ViewPager viewPager;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabViewActivity$Companion;", "", "<init>", "()V", ProfileTabViewActivity.EXTRA_INITIAL_TAB, "", ProfileTabViewActivity.EXTRA_LINKED_FRIEND, "createTabIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "createFnfTabIntent", "createFnfTabIntentWithLinkedFriend", "linkedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "PROFILE_TAB_POSITION", "", "FAMILY_AND_FRIENDS_TAB_POSITION", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createFnfTabIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentCreateTabIntent = createTabIntent(context);
            intentCreateTabIntent.putExtra(ProfileTabViewActivity.EXTRA_INITIAL_TAB, 1);
            return intentCreateTabIntent;
        }

        @JvmStatic
        @NotNull
        public final Intent createFnfTabIntentWithLinkedFriend(@NotNull Context context, @NotNull UIFriend linkedFriend) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(linkedFriend, "linkedFriend");
            Intent intentCreateFnfTabIntent = createFnfTabIntent(context);
            intentCreateFnfTabIntent.putExtra(ProfileTabViewActivity.EXTRA_LINKED_FRIEND, linkedFriend);
            return intentCreateFnfTabIntent;
        }

        @JvmStatic
        @NotNull
        public final Intent createTabIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentCreateLandingIntent = ProfileViewActivity.Companion.createLandingIntent((IntentNavigationEntry) null, true, context);
            intentCreateLandingIntent.setClass(context, ProfileTabViewActivity.class);
            return intentCreateLandingIntent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createFnfTabIntent(@NotNull Context context) {
        return INSTANCE.createFnfTabIntent(context);
    }

    @JvmStatic
    @NotNull
    public static final Intent createFnfTabIntentWithLinkedFriend(@NotNull Context context, @NotNull UIFriend uIFriend) {
        return INSTANCE.createFnfTabIntentWithLinkedFriend(context, uIFriend);
    }

    @JvmStatic
    @NotNull
    public static final Intent createTabIntent(@NotNull Context context) {
        return INSTANCE.createTabIntent(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1$0(int i, ProfileTabViewActivity profileTabViewActivity) {
        ViewPager viewPager = null;
        if (i != 0) {
            ViewPager viewPager2 = profileTabViewActivity.viewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            viewPager2.setCurrentItem(i, false);
        }
        ViewPager.j jVar = profileTabViewActivity.pageListener;
        ViewPager viewPager3 = profileTabViewActivity.viewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager = viewPager3;
        }
        jVar.onPageSelected(viewPager.getCurrentItem());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void openFlutterGuestConnectionMethodsFlow(FriendLandingFragment friendLandingFragment, List<? extends UIPerson> friends) {
        FragmentNavigationEntry fragmentNavigationEntryK = getNavigator().v(AddGuestFragment.INSTANCE.newInstance(friends)).m().k();
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        FriendNavigatorImpl.NavigationInformation navigationInformationWithListenerFragment = new FriendNavigatorImpl.NavigationInformation(fragmentNavigationEntryK).withRequestCode(10000).withListenerFragment(friendLandingFragment);
        Intent intentCreateIntent = getFlutterIntentProvider().createIntent(this, new FnfEmbedLaunch.GuestConnection.Hub(null, false, 3, null));
        if (intentCreateIntent == null) {
            return;
        }
        openFriendPanelActivity(this, navigationInformationWithListenerFragment.withIntent(intentCreateIntent).setStackActivity(true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void openNativeAddGuestFlow(FriendLandingFragment friendLandingFragment, List<? extends UIPerson> friends) {
        FragmentNavigationEntry fragmentNavigationEntryK = getNavigator().v(AddGuestFragment.INSTANCE.newInstance(friends)).m().k();
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        openFriendPanelActivity(this, new FriendNavigatorImpl.NavigationInformation(fragmentNavigationEntryK).withRequestCode(10000).withListenerFragment(friendLandingFragment).withIntent(AddGuestActivity.INSTANCE.createIntent(this, fragmentNavigationEntryK)).setStackActivity(true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLinkedFriendBanner() {
        UIFriend uIFriend = this.linkedFriend;
        if (uIFriend == null || this.linkedFriendBannerShown) {
            return;
        }
        this.linkedFriendBannerShown = true;
        ((d) this).bus.post(new FriendLandingFragment.ShowLinkedFriendBannerEvent(uIFriend));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startDetailFriendActivityForResult(Fragment fragment, Fragment listenerFragment, int requestCode) {
        FragmentNavigationEntry fragmentNavigationEntryK = getNavigator().v(fragment).m().k();
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        openFriendPanelActivity(this, new FriendNavigatorImpl.NavigationInformation(fragmentNavigationEntryK).withRequestCode(requestCode).withListenerFragment(listenerFragment).withIntent(FriendDetailActivity.INSTANCE.createIntent(this, fragmentNavigationEntryK)));
    }

    public void disableHeaderAndSwipe(float opacity) {
    }

    public void enableHeaderAndSwipe() {
    }

    public int getAccessibilityScreenNameResId() {
        return R.string.profile_accessibility_my_profile_screen_name;
    }

    @NotNull
    public final FnfEmbedIntentProvider getFlutterIntentProvider() {
        FnfEmbedIntentProvider fnfEmbedIntentProvider = this.flutterIntentProvider;
        if (fnfEmbedIntentProvider != null) {
            return fnfEmbedIntentProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterIntentProvider");
        return null;
    }

    public int getLayoutResourceId() {
        return R.layout.activity_profile_tabview;
    }

    public int getTitleContentDescriptionResourceId() {
        return com.disney.wdpro.profile_ui.R.string.profile_tab_row_my_profile;
    }

    public int getTitleResourceId() {
        return com.disney.wdpro.profile_ui.R.string.profile_tab_row_my_profile;
    }

    public void hideHeaderDivider() {
    }

    public void hideHeaderTitle() {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment.FriendLandingFragmentListener
    public void onAcceptInvitationDisclaimerClicked() {
        View view = this.viewPager;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            view = null;
        }
        view.setVisibility(8);
        getNavigator().v(AcceptInvitationInformationFragment.INSTANCE.newInstance()).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment.FriendLandingFragmentListener
    public void onAddGuestFlutterTxpFlow(@NotNull FriendLandingFragment friendLandingFragment, @NotNull List<? extends UIPerson> friends) {
        Intrinsics.checkNotNullParameter(friendLandingFragment, "friendLandingFragment");
        Intrinsics.checkNotNullParameter(friends, Constants.FRIENDS);
        openFlutterGuestConnectionMethodsFlow(friendLandingFragment, friends);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment.FriendLandingFragmentListener
    public void onAddGuestItemClick(@NotNull FriendLandingFragment friendLandingFragment, @NotNull List<? extends UIPerson> friends) {
        Intrinsics.checkNotNullParameter(friendLandingFragment, "friendLandingFragment");
        Intrinsics.checkNotNullParameter(friends, Constants.FRIENDS);
        openNativeAddGuestFlow(friendLandingFragment, friends);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
        setScreenTitle(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this, R.array.my_account_title, new String[0]));
        View view = this.viewPager;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            view = null;
        }
        view.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String strAsProfileGlueText = com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.profile_accessibility_my_profile_screen_name));
        ViewPager viewPager = null;
        this.friendNavigation = new FriendNavigatorImpl(getNavigator(), null, 2, null);
        getSnowballHeader().setHeaderTitle(strAsProfileGlueText);
        getSnowballHeader().setImportantForAccessibility(1);
        getSnowballHeader().setFocusable(true);
        r0.o0(getSnowballHeader(), true);
        getSnowballHeader().setContentDescription(strAsProfileGlueText);
        getSnowballHeader().setTitleContentDescription(strAsProfileGlueText);
        this.linkedFriend = (UIFriend) getIntent().getParcelableExtra(EXTRA_LINKED_FRIEND);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TabPageItem(ProfileViewFragment.Companion.newInstance(), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this, R.array.my_account_tab_my_profile, new String[0])));
        arrayList.add(new TabPageItem(FriendLandingFragment.INSTANCE.newInstanceWithEventUpdate(), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this, R.array.my_account_tab_family_and_friends, new String[0])));
        final int intExtra = getIntent().getIntExtra(EXTRA_INITIAL_TAB, this.linkedFriend == null ? 0 : 1);
        ViewPager viewPagerFindViewById = findViewById(R.id.vp_profile_landing);
        Intrinsics.checkNotNull(viewPagerFindViewById, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
        ViewPager viewPager2 = viewPagerFindViewById;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        viewPager2.setAdapter(new ProfileTabPagerAdapter(supportFragmentManager, arrayList));
        viewPager2.addOnPageChangeListener(this.pageListener);
        viewPager2.post(new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.profile.activity.c
            @Override // java.lang.Runnable
            public final void run() {
                ProfileTabViewActivity.onCreate$lambda$1$0(intExtra, this);
            }
        });
        this.viewPager = viewPager2;
        View viewFindViewById = findViewById(R.id.tabs);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.view.SlidingTabLayout");
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) viewFindViewById;
        ViewPager viewPager3 = this.viewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager = viewPager3;
        }
        slidingTabLayout.setViewPager(viewPager);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0043  */
    /* JADX WARN: Code duplicated, block: B:12:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x007c  */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment.FriendLandingFragmentListener
    public void onGuestClick(@NotNull FriendLandingFragment friendLandingFragment, @NotNull UIFriend friend, boolean withPlans) {
        Pair pair;
        String xid;
        Intrinsics.checkNotNullParameter(friendLandingFragment, "friendLandingFragment");
        Intrinsics.checkNotNullParameter(friend, "friend");
        if (friend.isInvitationPending()) {
            pair = new Pair(PendingInvitationFragment.INSTANCE.newInstance(friend, withPlans), 10004);
        } else {
            boolean z = friend instanceof UIManagedFriend;
            if (z) {
                UIManagedFriend uIManagedFriend = (UIManagedFriend) friend;
                if (uIManagedFriend.getIsManagedByMe()) {
                    pair = new Pair(OwnedGuestFragment.INSTANCE.newInstance(uIManagedFriend, withPlans), 10002);
                } else if (z) {
                    pair = new Pair(UnownedGuestFragment.INSTANCE.newInstance((UIManagedFriend) friend), 10003);
                } else if ((friend instanceof UIRegisterFriend) || (xid = friend.getXid()) == null || xid.length() == 0) {
                    pair = null;
                } else {
                    pair = new Pair(RegisteredGuestDetailFragment.INSTANCE.newInstance((UIRegisterFriend) friend), 10001);
                }
            } else if (z) {
                pair = new Pair(UnownedGuestFragment.INSTANCE.newInstance((UIManagedFriend) friend), 10003);
            } else if (friend instanceof UIRegisterFriend) {
                pair = null;
            } else {
                pair = null;
            }
        }
        if (pair != null) {
            startDetailFriendActivityForResult((Fragment) pair.getFirst(), friendLandingFragment, ((Number) pair.getSecond()).intValue());
        }
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        this.refreshTabs = loginDataEvent.isSuccess();
    }

    @Subscribe
    public void onLogoutEvent(@NotNull ProfileManager.LogoutDataEvent logoutDataEvent) {
        Intrinsics.checkNotNullParameter(logoutDataEvent, "logoutDataEvent");
        super.onLogoutEvent(logoutDataEvent);
    }

    protected void onResumeFragments() {
        super/*androidx.fragment.app.r*/.onResumeFragments();
        if (this.refreshTabs) {
            this.refreshTabs = false;
            ((d) this).bus.post(new FriendLandingFragment.UpdateFriendLandingEvent());
        }
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            if (viewPager.getCurrentItem() == 1) {
                showLinkedFriendBanner();
            }
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendActivityNavigator
    public void openFriendPanelActivity(@NotNull Activity activity, @NotNull FriendNavigatorImpl.NavigationInformation navigationInformation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigationInformation, "navigationInformation");
        FriendNavigatorImpl friendNavigatorImpl = this.friendNavigation;
        if (friendNavigatorImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendNavigation");
            friendNavigatorImpl = null;
        }
        friendNavigatorImpl.openFriendPanelActivity(activity, navigationInformation);
    }

    public final void setFlutterIntentProvider(@NotNull FnfEmbedIntentProvider fnfEmbedIntentProvider) {
        Intrinsics.checkNotNullParameter(fnfEmbedIntentProvider, "<set-?>");
        this.flutterIntentProvider = fnfEmbedIntentProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setScreenTitle(@Nullable CharSequence title) {
        if (Intrinsics.areEqual(title, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this, R.array.fnf_accept_invitation_screen_title, new String[0]))) {
            getSnowballHeader().setHeaderTitle(title);
            getSnowballHeader().setContentDescription(title);
            getSnowballHeader().getRightViewContainer().setVisibility(8);
        } else {
            String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this, R.array.my_account_title, new String[0]);
            getSnowballHeader().setHeaderTitle(strResolveGlueTextFromRes);
            getSnowballHeader().setContentDescription(strResolveGlueTextFromRes);
            getSnowballHeader().getRightViewContainer().setVisibility(0);
        }
    }

    public void showHeaderDivider() {
    }

    public void showHeaderTitle() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showPaymentMethodsInformationView() {
        if (getProfileConfiguration().isWalledIdEnabled()) {
            getNavigator().o(ProfileTabPaymentMethodActivity.INSTANCE.navigationEntryBuilder(this).m());
        } else {
            super.showPaymentMethodsInformationView();
        }
    }
}
