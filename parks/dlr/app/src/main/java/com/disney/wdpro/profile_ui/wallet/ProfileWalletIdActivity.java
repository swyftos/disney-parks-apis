package com.disney.wdpro.profile_ui.wallet;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationConfig;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationConfig;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileWalletIdActivity extends ProfileFoundationConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "createIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "navigationEntryBuilder", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry$b;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ProfileWalletIdActivity.class);
            ScreenBaymaxDesign.Type defaultBaymaxDesign = HelperBaymaxDesign.INSTANCE.getDefaultBaymaxDesign(context);
            intent.putExtra(HelperBaymaxDesign.SCREEN_BAYMAX_DESIGN_CONFIG_KEY, defaultBaymaxDesign);
            intent.putExtra(HelperBaymaxDesign.SHOW_BOTTOM_BAR, false);
            ProfileFoundationStackActivity.INSTANCE.applyScreenType(intent, defaultBaymaxDesign);
            return intent;
        }

        @NotNull
        public final IntentNavigationEntry.b navigationEntryBuilder(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(createIntent(context)).withLoginCheck().withAnimations(new SlidingUpAnimation());
            Intrinsics.checkNotNullExpressionValue(bVarWithAnimations, "withAnimations(...)");
            return bVarWithAnimations;
        }

        private Companion() {
        }
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationConfig, com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            getNavigator().v(new ProfileWalletIdFragment()).m().navigate();
        }
    }
}
