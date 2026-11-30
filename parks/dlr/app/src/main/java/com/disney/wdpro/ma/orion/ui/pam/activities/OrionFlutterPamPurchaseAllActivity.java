package com.disney.wdpro.ma.orion.ui.pam.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.ma.orion.ui.pam.MAFlutterActivityIntentFactory;
import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamPurchaseAllActivity;", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionBaseFlutterFragmentActivity;", "<init>", "()V", "Lcom/disney/wdpro/aligator/d;", "getType", "()Lcom/disney/wdpro/aligator/d;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@com.disney.wdpro.aligator.b
public final class OrionFlutterPamPurchaseAllActivity extends OrionBaseFlutterFragmentActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamPurchaseAllActivity$Companion;", "Lcom/disney/wdpro/ma/orion/ui/pam/MAFlutterActivityIntentFactory;", "<init>", "()V", "newIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lcom/disney/wdpro/ma/orion/ui/pam/OrionFlutterActivityConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            Intent intent = new Intent(context, (Class<?>) OrionFlutterPamPurchaseAllActivity.class);
            intent.putExtra(OrionBaseFlutterFragmentActivity.ROUTE_KEY, config.getInitialRoute());
            return intent;
        }

        private Companion() {
        }
    }

    @NotNull
    public com.disney.wdpro.aligator.d getType() {
        return com.disney.wdpro.aligator.d.STACK;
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
                displayFlutterRouteWithPooledEngine(stringExtra, getDartEntrypointFunctionName(), OrionFlutterPamPurchaseAllFragment.class);
            }
        }
    }
}
