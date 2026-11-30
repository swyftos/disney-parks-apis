package com.disney.wdpro.profile_ui.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarDismissListener;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.support.activities.StackActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileStackActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0015H\u0014R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity;", "Lcom/disney/wdpro/support/activities/StackActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;", "()V", "bottomBarView", "Landroid/view/View;", "getBottomBarView", "()Landroid/view/View;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "getNavigator", "()Lcom/disney/wdpro/aligator/Navigator;", "screenDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "getScreenDesign", "()Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "snowballNavigationUtils", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "getSnowballNavigationUtils", "()Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "trackDismiss", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileStackActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1855#2,2:56\n*S KotlinDebug\n*F\n+ 1 ProfileStackActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity\n*L\n39#1:56,2\n*E\n"})
public class ProfileStackActivity extends StackActivity implements ScreenBaymaxDesign {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final View bottomBarView;
    private final ScreenBaymaxDesign.Type screenDesign = ScreenBaymaxDesign.Type.BAYMAX_SCREEN;
    private final NavigationUtils snowballNavigationUtils;

    @Override // com.disney.wdpro.support.activities.StackActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentNavigationEntry fragmentNavigationEntry = (FragmentNavigationEntry) getIntent().getParcelableExtra("pending_navigation");
        if (fragmentNavigationEntry != null) {
            this.navigator.to(fragmentNavigationEntry.getTarget()).noPush().navigate();
        }
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    public ScreenBaymaxDesign.Type getScreenDesign() {
        return this.screenDesign;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    public Navigator getNavigator() {
        Navigator navigator = this.navigator;
        Intrinsics.checkNotNullExpressionValue(navigator, "navigator");
        return navigator;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    public View getBottomBarView() {
        return this.bottomBarView;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    public NavigationUtils getSnowballNavigationUtils() {
        return this.snowballNavigationUtils;
    }

    @Override // com.disney.wdpro.support.activities.StackActivity
    protected void trackDismiss() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "supportFragmentManager.fragments");
        for (LifecycleOwner lifecycleOwner : fragments) {
            AvatarDismissListener avatarDismissListener = lifecycleOwner instanceof AvatarDismissListener ? (AvatarDismissListener) lifecycleOwner : null;
            if (avatarDismissListener != null) {
                avatarDismissListener.onAvatarDismiss();
            }
        }
    }

    /* JADX INFO: compiled from: ProfileStackActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity$Companion;", "", "()V", "PENDING_NAVIGATION", "", "createDefaultIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileStackActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent createDefaultIntent(Context context, FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ProfileStackActivity.class);
            if (pendingNavigation != null) {
                intent.putExtra("pending_navigation", pendingNavigation);
            }
            intent.putExtra("ProfileBaymaxDesign.ScreenBaymaxConfigKey", ScreenBaymaxDesign.Type.BAYMAX_SCREEN);
            return intent;
        }
    }
}
