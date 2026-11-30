package com.disney.wdpro.family_and_friends_ui.ui.activity.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendSecondLevelActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendFoundationStackActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendActivityNavigator;", "<init>", "()V", "friendNavigation", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "openFriendPanelActivity", "activity", "Landroid/app/Activity;", "navigationInformation", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl$NavigationInformation;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FriendSecondLevelActivity extends FriendFoundationStackActivity implements FriendActivityNavigator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private FriendNavigatorImpl friendNavigation;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendSecondLevelActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable FragmentNavigationEntry pendingNavigation) {
            Intent intent = new Intent(context, (Class<?>) FriendSecondLevelActivity.class);
            intent.putExtra(FriendFoundationStackActivity.PENDING_NAVIGATION_KEY, (Parcelable) pendingNavigation);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry) {
        return INSTANCE.createIntent(context, fragmentNavigationEntry);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        this.friendNavigation = new FriendNavigatorImpl(cVar, null, 2, null);
        navigateToPendingFragmentIfNeeded();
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
}
