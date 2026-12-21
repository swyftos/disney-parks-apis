package com.disney.wdpro.profile_ui.wallet;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationConfig;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileWalletIdActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationConfig;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileWalletIdActivity extends ProfileFoundationConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationConfig, com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.support.activities.SwipeToDismissWithHeaderActivity, com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.commons.BaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.snowballHeader = (SnowballHeader) findViewById(R$id.snowball_header);
        if (savedInstanceState == null) {
            this.navigator.to(new ProfileWalletIdFragment()).noPush().navigate();
        }
    }

    /* JADX INFO: compiled from: ProfileWalletIdActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdActivity$Companion;", "", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "navigationEntryBuilder", "Lcom/disney/wdpro/aligator/IntentNavigationEntry$Builder;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) ProfileWalletIdActivity.class);
        }

        public final IntentNavigationEntry.Builder navigationEntryBuilder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentNavigationEntry.Builder builderWithAnimations = new IntentNavigationEntry.Builder(createIntent(context)).withLoginCheck().withAnimations(new SlidingUpAnimation());
            Intrinsics.checkNotNullExpressionValue(builderWithAnimations, "Builder(createIntent(con…ons(SlidingUpAnimation())");
            return builderWithAnimations;
        }
    }
}
