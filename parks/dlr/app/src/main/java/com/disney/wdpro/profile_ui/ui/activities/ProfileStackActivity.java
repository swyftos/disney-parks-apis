package com.disney.wdpro.profile_ui.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarDismissListener;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.support.activities.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity;", "Lcom/disney/wdpro/support/activities/k;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "trackDismiss", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "screenDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "getScreenDesign", "()Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "Landroid/view/View;", "bottomBarView", "Landroid/view/View;", "getBottomBarView", "()Landroid/view/View;", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "snowballNavigationUtils", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "getSnowballNavigationUtils", "()Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "navigator", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileStackActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1869#2,2:56\n*S KotlinDebug\n*F\n+ 1 ProfileStackActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity\n*L\n39#1:56,2\n*E\n"})
public class ProfileStackActivity extends k implements ScreenBaymaxDesign {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String PENDING_NAVIGATION = "pending_navigation";

    @Nullable
    private final View bottomBarView;

    @NotNull
    private final ScreenBaymaxDesign.Type screenDesign = ScreenBaymaxDesign.Type.BAYMAX_SCREEN;

    @Nullable
    private final NavigationUtils snowballNavigationUtils;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity$Companion;", "", "<init>", "()V", "PENDING_NAVIGATION", "", "createDefaultIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileStackActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileStackActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createDefaultIntent$default(Companion companion, Context context, FragmentNavigationEntry fragmentNavigationEntry, int i, Object obj) {
            if ((i & 2) != 0) {
                fragmentNavigationEntry = null;
            }
            return companion.createDefaultIntent(context, fragmentNavigationEntry);
        }

        @JvmStatic
        @NotNull
        public final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ProfileStackActivity.class);
            if (pendingNavigation != null) {
                intent.putExtra(ProfileStackActivity.PENDING_NAVIGATION, (Parcelable) pendingNavigation);
            }
            intent.putExtra(HelperBaymaxDesign.SCREEN_BAYMAX_DESIGN_CONFIG_KEY, ScreenBaymaxDesign.Type.BAYMAX_SCREEN);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry) {
        return INSTANCE.createDefaultIntent(context, fragmentNavigationEntry);
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @Nullable
    public View getBottomBarView() {
        return this.bottomBarView;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @NotNull
    public com.disney.wdpro.aligator.c getNavigator() {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @NotNull
    public ScreenBaymaxDesign.Type getScreenDesign() {
        return this.screenDesign;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign
    @Nullable
    public NavigationUtils getSnowballNavigationUtils() {
        return this.snowballNavigationUtils;
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(androidx.activity.e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentNavigationEntry parcelableExtra = getIntent().getParcelableExtra(PENDING_NAVIGATION);
        if (parcelableExtra != null) {
            getNavigator().v((Fragment) parcelableExtra.getTarget()).m().navigate();
        }
    }

    protected void trackDismiss() {
        List<AvatarDismissListener> listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        for (AvatarDismissListener avatarDismissListener : listE0) {
            AvatarDismissListener avatarDismissListener2 = avatarDismissListener instanceof AvatarDismissListener ? avatarDismissListener : null;
            if (avatarDismissListener2 != null) {
                avatarDismissListener2.onAvatarDismiss();
            }
        }
    }
}
