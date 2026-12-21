package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.aligator.ScreenType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$string;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeMbpUpdateScreenState;
import com.go.disney.disneycruise.widget.HeaderView;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0002¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setupHeaderState", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeMagicBandPlusUpdateActivity extends DclActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams;
        super.onCreate(savedInstanceState);
        applySnowballBlueSystemBars();
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateActivity.onCreate.1
            public void handleOnBackPressed() {
            }
        });
        showHeader(0);
        setupHeaderState();
        setupHeader(getString(R$string.magicband_update_title_page));
        getHeaderView().setOnUpNavigationButtonClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HawkeyeMagicBandPlusUpdateActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        Intent intent = getIntent();
        if (intent == null || (hawkeyeUpdateScreenParams = (HawkeyeUpdateScreenParams) intent.getParcelableExtra("UPDATE_CONFIG_ARG_KEY")) == null) {
            return;
        }
        Navigator navigator = getNavigator();
        HawkeyeMagicBandPlusUpdateFragment.Companion companion = HawkeyeMagicBandPlusUpdateFragment.INSTANCE;
        navigator.navigateTo(companion.createNavigationEntry$dcl_magicband_plus_release(hawkeyeUpdateScreenParams));
        HawkeyeMagicBandPlusUpdateFragment companion2 = companion.getInstance();
        HeaderView headerView = getHeaderView();
        Intrinsics.checkNotNullExpressionValue(headerView, "getHeaderView(...)");
        companion2.setHeader(headerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$0(HawkeyeMagicBandPlusUpdateActivity hawkeyeMagicBandPlusUpdateActivity, View view) {
        if (HawkeyeMagicBandPlusUpdateFragment.INSTANCE.getInstance().getCurrentState() instanceof HawkeyeMbpUpdateScreenState.UpdateSucceeded) {
            hawkeyeMagicBandPlusUpdateActivity.setResult(-1);
        } else {
            hawkeyeMagicBandPlusUpdateActivity.setResult(0);
        }
        hawkeyeMagicBandPlusUpdateActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupHeaderState() {
        getHeaderView().setUpNavigationButtonColor(new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}, new int[]{-16842910}}, new int[]{ContextCompat.getColor(this, R$color.polaris_active_teal), ContextCompat.getColor(this, R$color.polaris_inactive_teal)}));
    }

    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateActivity$Companion;", "", "<init>", "()V", "UPDATE_CONFIG_ARG_KEY", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "updateConfig", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent createIntent(Context context, HawkeyeUpdateScreenParams updateConfig) {
            Intrinsics.checkNotNullParameter(updateConfig, "updateConfig");
            Intent intent = new Intent(context, (Class<?>) HawkeyeMagicBandPlusUpdateActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) ScreenType.STACK);
            intent.putExtra("UPDATE_CONFIG_ARG_KEY", updateConfig);
            return intent;
        }
    }
}
