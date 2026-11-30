package com.disney.wdpro.ma.orion.ui.pam.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.flutter.commons.fragments.BaseFlutterFragment;
import com.disney.wdpro.ma.orion.ui.pam.MAFlutterActivityIntentFactory;
import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterTripsActivity;", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionBaseFlutterFragmentActivity;", "<init>", "()V", "isFoundationActivity", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "OrionFlutterTripsFragment", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlutterTripsActivity extends OrionBaseFlutterFragmentActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterTripsActivity$Companion;", "Lcom/disney/wdpro/ma/orion/ui/pam/MAFlutterActivityIntentFactory;", "<init>", "()V", "newIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lcom/disney/wdpro/ma/orion/ui/pam/OrionFlutterActivityConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements MAFlutterActivityIntentFactory {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.disney.wdpro.ma.orion.ui.pam.MAFlutterActivityIntentFactory
        public /* bridge */ boolean isFoundationActivity() {
            return super.isFoundationActivity();
        }

        @Override // com.disney.wdpro.ma.orion.ui.pam.MAFlutterActivityIntentFactory
        @NotNull
        public Intent newIntent(@NotNull Context context, @NotNull OrionFlutterActivityConfig config) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            config.getInitialRoute();
            Intent intent = new Intent(context, (Class<?>) OrionFlutterTripsActivity.class);
            intent.putExtra(OrionBaseFlutterFragmentActivity.ROUTE_KEY, config.getInitialRoute());
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterTripsActivity$OrionFlutterTripsFragment;", "Lcom/disney/wdpro/flutter/commons/fragments/BaseFlutterFragment;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrionFlutterTripsFragment extends BaseFlutterFragment {
        public static final int $stable = 8;
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity
    public boolean isFoundationActivity() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            String stringExtra = getIntent().getStringExtra(OrionBaseFlutterFragmentActivity.ROUTE_KEY);
            if (stringExtra == null) {
                finish();
            } else {
                displayFlutterRouteWithPooledEngine(stringExtra, getDartEntrypointFunctionName(), OrionFlutterTripsFragment.class);
            }
        }
    }
}
