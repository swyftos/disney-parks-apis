package com.disney.wdpro.family_and_friends_ui.ui.activity.base;

import android.app.Activity;
import android.os.Bundle;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.support.accessibility.a;
import com.disney.wdpro.support.util.b;
import com.disney.wdpro.support.widget.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0006J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendFoundationBaseActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendFoundationStackActivity;", "Lcom/disney/wdpro/support/accessibility/a;", "Lcom/disney/wdpro/support/widget/q;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendActivityNavigator;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Activity;", "activity", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl$NavigationInformation;", "navigationInformation", "openFriendPanelActivity", "(Landroid/app/Activity;Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl$NavigationInformation;)V", "", "opacity", "setHeaderOpacity", "(F)V", "enableHeaderAndSwipe", "disableHeaderAndSwipe", "", "msg", "announceScreenName", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl;", "friendNavigation", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendNavigatorImpl;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FriendFoundationBaseActivity extends FriendFoundationStackActivity implements a, q, FriendActivityNavigator {
    private FriendNavigatorImpl friendNavigation;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    public void announceScreenName(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        b.E(this, msg);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    public void disableHeaderAndSwipe(float opacity) {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    public void enableHeaderAndSwipe() {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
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

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    public void setHeaderOpacity(float opacity) {
    }
}
