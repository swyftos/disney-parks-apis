package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004R\u001a\u0010\u000e\u001a\u00020\r8\u0014X\u0094D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/active_features/HawkeyeMBPActiveFeaturesActivity;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/active_features/b$a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDismiss", "u", "i", "", "hasModalDash", "Z", "getHasModalDash", "()Z", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HawkeyeMBPActiveFeaturesActivity extends MABottomSheetActivity implements b.a {

    @NotNull
    private static final String EXTRA_FEATURE = "ACTIVE_FEATURES_FEATURE";

    @NotNull
    public static final String EXTRA_RESULT = "ACTIVE_FEATURES_RESULT";

    @NotNull
    private static final String EXTRA_VARIANT = "ACTIVE_FEATURES_VARIANT";
    private final boolean hasModalDash = true;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.HawkeyeMBPActiveFeaturesActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/active_features/HawkeyeMBPActiveFeaturesActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "feature", "variant", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "EXTRA_RESULT", "Ljava/lang/String;", "EXTRA_FEATURE", "EXTRA_VARIANT", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull String feature, @NotNull String variant) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.checkNotNullParameter(variant, "variant");
            Intent intent = new Intent(context, (Class<?>) HawkeyeMBPActiveFeaturesActivity.class);
            intent.putExtra(HawkeyeMBPActiveFeaturesActivity.EXTRA_FEATURE, feature);
            intent.putExtra(HawkeyeMBPActiveFeaturesActivity.EXTRA_VARIANT, variant);
            return intent;
        }

        private Companion() {
        }
    }

    protected boolean getHasModalDash() {
        return this.hasModalDash;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.b.a
    public void i() {
        setResult(-1, new Intent().putExtra(EXTRA_RESULT, ActiveFeaturesResult.StartAssignAdmission.INSTANCE));
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra(EXTRA_FEATURE);
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra(EXTRA_VARIANT);
        getSupportFragmentManager().r().b(getFragmentContainerId(), b.INSTANCE.a(stringExtra, stringExtra2 != null ? stringExtra2 : "")).k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.b.a
    public void onDismiss() {
        setResult(0);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.b.a
    public void u() {
        setResult(-1, new Intent().putExtra(EXTRA_RESULT, ActiveFeaturesResult.StartBandPairing.INSTANCE));
        finish();
    }
}
