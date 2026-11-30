package com.disney.wdpro.family_and_friends_ui.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendSecondLevelActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarSelectorFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.ResultsForActivityResult;
import com.disney.wdpro.support.activities.u;
import h70.f;
import h70.l;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/FriendAvatarSelectorActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendSecondLevelActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment$UpdateAvatarListener;", "Lcom/disney/wdpro/support/activities/u;", "<init>", "()V", "", "setupCloseButton", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "uiFriend", "onUpdateAvatarListener", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "", "disableSlidingPanel", "disableTouchSlidingUpPanel", "(Z)V", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FriendAvatarSelectorActivity extends FriendSecondLevelActivity implements FriendAvatarSelectorFragment.UpdateAvatarListener, u {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/FriendAvatarSelectorActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pendingNavigation, "pendingNavigation");
            Intent intentCreateIntent = FriendSecondLevelActivity.INSTANCE.createIntent(context, pendingNavigation);
            intentCreateIntent.setClass(context, FriendAvatarSelectorActivity.class);
            return intentCreateIntent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull FragmentNavigationEntry fragmentNavigationEntry) {
        return INSTANCE.createIntent(context, fragmentNavigationEntry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupCloseButton() {
        getSnowballHeader().setNavigationIcon(new r70.a(this, f.peptasia, l.icon_close, 17.0f, (Integer) null, 16, (DefaultConstructorMarker) null));
        getSnowballHeader().getToolbar().setNavigationContentDescription(l.close_button);
        getSnowballHeader().getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.activity.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onDismiss();
            }
        });
    }

    public void disableTouchSlidingUpPanel(boolean disableSlidingPanel) {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendSecondLevelActivity, com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupCloseButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarSelectorFragment.UpdateAvatarListener
    public void onUpdateAvatarListener(@NotNull UIFriend uiFriend) {
        Intrinsics.checkNotNullParameter(uiFriend, "uiFriend");
        setResult(-1, new Intent().putExtra(ResultsForActivityResult.ResultDataKeys.OWNED_GUEST_CHANGED_AVATAR_RESULT, uiFriend));
        finish();
    }
}
