package com.disney.wdpro.family_and_friends_ui.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedLaunch;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationBaseActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendNavigatorImpl;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AcceptInvitationInformationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.UnownedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.support.anim.g;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\u001e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J\u001e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J\u001e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J \u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0013H\u0016J \u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020*H\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006,"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/FriendLandingActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendFoundationBaseActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment$FriendLandingFragmentListener;", "<init>", "()V", "flutterIntentProvider", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "getFlutterIntentProvider", "()Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "setFlutterIntentProvider", "(Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;)V", "fnfEmbedCompletionHandler", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;", "getFnfEmbedCompletionHandler$annotations", "getFnfEmbedCompletionHandler", "()Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;", "setFnfEmbedCompletionHandler", "(Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onAddGuestItemClick", "friendLandingFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment;", Constants.FRIENDS, "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "onAddGuestFlutterTxpFlow", "openFlutterGuestConnectionMethodsFlow", "openNativeAddGuestFlow", "onGuestClick", "friend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "withPlans", "", "onAcceptInvitationDisclaimerClicked", "startDetailFriendActivityForResult", "fragment", "Landroidx/fragment/app/Fragment;", "listenerFragment", "requestCode", "", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FriendLandingActivity extends FriendFoundationBaseActivity implements FriendLandingFragment.FriendLandingFragmentListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LINKED_FRIEND = "LINKED_FRIEND";

    @Inject
    public FnfEmbedIntentProvider flutterIntentProvider;

    @Inject
    public FnfEmbedCompletionHandler fnfEmbedCompletionHandler;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/FriendLandingActivity$Companion;", "", "<init>", "()V", FriendLandingActivity.LINKED_FRIEND, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "createIntentWithLinkedFriend", "linkedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) FriendLandingActivity.class);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentWithLinkedFriend(@NotNull Context context, @NotNull UIFriend linkedFriend) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(linkedFriend, "linkedFriend");
            Intent intentCreateIntent = createIntent(context);
            intentCreateIntent.putExtra(FriendLandingActivity.LINKED_FRIEND, linkedFriend);
            return intentCreateIntent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentWithLinkedFriend(@NotNull Context context, @NotNull UIFriend uIFriend) {
        return INSTANCE.createIntentWithLinkedFriend(context, uIFriend);
    }

    public static /* synthetic */ void getFnfEmbedCompletionHandler$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void openFlutterGuestConnectionMethodsFlow(FriendLandingFragment friendLandingFragment, List<? extends UIPerson> friends) {
        FragmentNavigationEntry fragmentNavigationEntryK = ((d) this).navigator.v(AddGuestFragment.INSTANCE.newInstance(friends)).m().k();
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
        FragmentNavigationEntry fragmentNavigationEntryK = ((d) this).navigator.v(AddGuestFragment.INSTANCE.newInstance(friends)).m().k();
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        openFriendPanelActivity(this, new FriendNavigatorImpl.NavigationInformation(fragmentNavigationEntryK).withRequestCode(10000).withListenerFragment(friendLandingFragment).withIntent(AddGuestActivity.INSTANCE.createIntent(this, fragmentNavigationEntryK)).setStackActivity(true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startDetailFriendActivityForResult(Fragment fragment, Fragment listenerFragment, int requestCode) {
        FragmentNavigationEntry fragmentNavigationEntryK = ((d) this).navigator.v(fragment).m().k();
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        openFriendPanelActivity(this, new FriendNavigatorImpl.NavigationInformation(fragmentNavigationEntryK).withRequestCode(requestCode).withListenerFragment(listenerFragment).withIntent(FriendDetailActivity.INSTANCE.createIntent(this, fragmentNavigationEntryK)));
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

    @NotNull
    public final FnfEmbedCompletionHandler getFnfEmbedCompletionHandler() {
        FnfEmbedCompletionHandler fnfEmbedCompletionHandler = this.fnfEmbedCompletionHandler;
        if (fnfEmbedCompletionHandler != null) {
            return fnfEmbedCompletionHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fnfEmbedCompletionHandler");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment.FriendLandingFragmentListener
    public void onAcceptInvitationDisclaimerClicked() {
        ((d) this).navigator.v(AcceptInvitationInformationFragment.INSTANCE.newInstance()).withAnimations(new g()).navigate();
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
    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationBaseActivity, com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            if (((d) this).authenticationManager.getUserData() == null) {
                finish();
                Toast.makeText((Context) this, (CharSequence) "You must login first", 1).show();
            } else if (getIntent().hasExtra(LINKED_FRIEND)) {
                ((d) this).navigator.v(FriendLandingFragment.INSTANCE.newInstanceWithLinkedFriend((UIFriend) getIntent().getParcelableExtra(LINKED_FRIEND))).withLoginCheck().m().navigate();
            } else {
                ((d) this).navigator.v(FriendLandingFragment.INSTANCE.newInstance()).withLoginCheck().m().navigate();
            }
        }
        setScreenTitle(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getApplicationContext(), R.array.fnf_friend_and_friends_landing_title, new String[0]));
        setScreenTitleContentDescription(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getApplicationContext(), R.array.fnf_friend_and_friends_landing_title, new String[0]));
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment.FriendLandingFragmentListener
    public void onGuestClick(@NotNull FriendLandingFragment friendLandingFragment, @NotNull UIFriend friend, boolean withPlans) {
        String xid;
        Intrinsics.checkNotNullParameter(friendLandingFragment, "friendLandingFragment");
        Intrinsics.checkNotNullParameter(friend, "friend");
        if (friend.isInvitationPending()) {
            startDetailFriendActivityForResult(PendingInvitationFragment.INSTANCE.newInstance(friend, withPlans), friendLandingFragment, 10004);
            return;
        }
        if (friend instanceof UIManagedFriend) {
            UIManagedFriend uIManagedFriend = (UIManagedFriend) friend;
            if (uIManagedFriend.getIsManagedByMe()) {
                startDetailFriendActivityForResult(OwnedGuestFragment.INSTANCE.newInstance(uIManagedFriend, withPlans), friendLandingFragment, 10002);
                return;
            } else {
                startDetailFriendActivityForResult(UnownedGuestFragment.INSTANCE.newInstance(uIManagedFriend), friendLandingFragment, 10003);
                return;
            }
        }
        if (!(friend instanceof UIRegisterFriend) || (xid = friend.getXid()) == null || xid.length() == 0) {
            return;
        }
        startDetailFriendActivityForResult(RegisteredGuestDetailFragment.INSTANCE.newInstance((UIRegisterFriend) friend), friendLandingFragment, 10001);
    }

    public final void setFlutterIntentProvider(@NotNull FnfEmbedIntentProvider fnfEmbedIntentProvider) {
        Intrinsics.checkNotNullParameter(fnfEmbedIntentProvider, "<set-?>");
        this.flutterIntentProvider = fnfEmbedIntentProvider;
    }

    public final void setFnfEmbedCompletionHandler(@NotNull FnfEmbedCompletionHandler fnfEmbedCompletionHandler) {
        Intrinsics.checkNotNullParameter(fnfEmbedCompletionHandler, "<set-?>");
        this.fnfEmbedCompletionHandler = fnfEmbedCompletionHandler;
    }
}
