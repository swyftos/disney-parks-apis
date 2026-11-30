package com.disney.wdpro.family_and_friends_ui.ui.activity.base;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.support.activities.b;
import com.disney.wdpro.support.anim.d;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendActivityNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "navigationUtils", "<init>", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;)V", "Landroid/app/Activity;", "activity", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl$NavigationInformation;", "navigationInformation", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "getIntentNavigationEntry", "(Landroid/app/Activity;Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl$NavigationInformation;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "", "verifyFoundation", "(Landroid/app/Activity;)Z", "", "openFriendPanelActivity", "(Landroid/app/Activity;Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl$NavigationInformation;)V", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "NavigationInformation", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FriendNavigatorImpl implements FriendActivityNavigator {

    @Nullable
    private final NavigationUtils navigationUtils;

    @NotNull
    private final c navigator;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl$NavigationInformation;", "", "navigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "<init>", "(Lcom/disney/wdpro/aligator/FragmentNavigationEntry;)V", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "Landroidx/fragment/app/Fragment;", "listenerFragment", "getListenerFragment", "()Landroidx/fragment/app/Fragment;", "", "requestCode", "getRequestCode", "()I", "Landroid/content/Intent;", "intent", "getIntent", "()Landroid/content/Intent;", "", "isStackActivity", "()Z", "withIntent", "withListenerFragment", "withRequestCode", "setStackActivity", "stackActivity", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigationInformation {

        @Nullable
        private Intent intent;
        private boolean isStackActivity;

        @Nullable
        private Fragment listenerFragment;

        @NotNull
        private final FragmentNavigationEntry navigationEntry;
        private int requestCode;

        public NavigationInformation(@NotNull FragmentNavigationEntry fragmentNavigationEntry) {
            Intrinsics.checkNotNullParameter(fragmentNavigationEntry, "navigationEntry");
            this.navigationEntry = fragmentNavigationEntry;
            this.requestCode = -1;
        }

        @Nullable
        public final Intent getIntent() {
            return this.intent;
        }

        @Nullable
        public final Fragment getListenerFragment() {
            return this.listenerFragment;
        }

        @NotNull
        public final FragmentNavigationEntry getNavigationEntry() {
            return this.navigationEntry;
        }

        public final int getRequestCode() {
            return this.requestCode;
        }

        /* JADX INFO: renamed from: isStackActivity, reason: from getter */
        public final boolean getIsStackActivity() {
            return this.isStackActivity;
        }

        @NotNull
        public final NavigationInformation setStackActivity(boolean stackActivity) {
            this.isStackActivity = stackActivity;
            return this;
        }

        @NotNull
        public final NavigationInformation withIntent(@NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            this.intent = intent;
            return this;
        }

        @NotNull
        public final NavigationInformation withListenerFragment(@NotNull Fragment listenerFragment) {
            Intrinsics.checkNotNullParameter(listenerFragment, "listenerFragment");
            this.listenerFragment = listenerFragment;
            return this;
        }

        @NotNull
        public final NavigationInformation withRequestCode(int requestCode) {
            this.requestCode = requestCode;
            return this;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public FriendNavigatorImpl(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        NavigationUtils navigationUtils = null;
        this(cVar, navigationUtils, 2, navigationUtils);
    }

    private final IntentNavigationEntry.b getIntentNavigationEntry(Activity activity, NavigationInformation navigationInformation) {
        if (!verifyFoundation(activity) || navigationInformation.getIsStackActivity()) {
            IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(navigationInformation.getIntent()).withAnimations(new d());
            Intrinsics.checkNotNull(bVarWithAnimations);
            return bVarWithAnimations;
        }
        com.disney.wdpro.support.activities.d.a aVar = com.disney.wdpro.support.activities.d.Companion;
        Intent intent = navigationInformation.getIntent();
        Intrinsics.checkNotNull(intent);
        return aVar.a(activity, intent);
    }

    private final boolean verifyFoundation(Activity activity) {
        return activity instanceof b;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendActivityNavigator
    public void openFriendPanelActivity(@NotNull Activity activity, @NotNull NavigationInformation navigationInformation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigationInformation, "navigationInformation");
        if (navigationInformation.getIntent() == null) {
            navigationInformation.withIntent(FriendSecondLevelActivity.Companion.createIntent(activity, navigationInformation.getNavigationEntry()));
        }
        IntentNavigationEntry.b intentNavigationEntry = getIntentNavigationEntry(activity, navigationInformation);
        if (navigationInformation.getRequestCode() != -1) {
            intentNavigationEntry.v(navigationInformation.getRequestCode());
        }
        Fragment listenerFragment = navigationInformation.getListenerFragment();
        if (listenerFragment != null) {
            intentNavigationEntry.r(listenerFragment);
        }
        this.navigator.o(intentNavigationEntry.m());
    }

    @JvmOverloads
    public FriendNavigatorImpl(@NotNull c cVar, @Nullable NavigationUtils navigationUtils) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        this.navigator = cVar;
        this.navigationUtils = navigationUtils;
    }

    public /* synthetic */ FriendNavigatorImpl(c cVar, NavigationUtils navigationUtils, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, (i & 2) != 0 ? null : navigationUtils);
    }
}
