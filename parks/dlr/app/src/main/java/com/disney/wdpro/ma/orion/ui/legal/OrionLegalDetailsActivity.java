package com.disney.wdpro.ma.orion.ui.legal;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.n0;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.legal.di.OrionLegalDetailsActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.legal.di.OrionLegalDetailsActivitySubcomponentProvider;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\nH\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0017R\u0014\u0010\u0005\u001a\u00020\u0006X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsActivity;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lcom/disney/wdpro/ma/orion/ui/legal/di/OrionLegalDetailsActivitySubcomponentProvider;", "<init>", "()V", "hasModalDash", "", "getHasModalDash", "()Z", "subcomponent", "Lcom/disney/wdpro/ma/orion/ui/legal/di/OrionLegalDetailsActivitySubcomponent;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getLegalDetailsActivitySubcomponent", "onBackPressed", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionLegalDetailsActivity extends MABottomSheetActivity implements OrionLegalDetailsActivitySubcomponentProvider {

    @NotNull
    private static final String ARG_PARK_ID = "ARG_PARK_ID";

    @NotNull
    private static final String ARG_POLICY_TYPE = "ARG_POLICY_TYPE";

    @NotNull
    private static final String ARG_PRODUCT_TYPE = "ARG_PRODUCT_TYPE";

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;
    private final boolean hasModalDash = true;
    private OrionAnalyticsProductType productType;
    private OrionLegalDetailsActivitySubcomponent subcomponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsActivity$Companion;", "", "<init>", "()V", OrionLegalDetailsActivity.ARG_POLICY_TYPE, "", OrionLegalDetailsActivity.ARG_PARK_ID, OrionLegalDetailsActivity.ARG_PRODUCT_TYPE, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", OrionDeepLinkConstants.POLICY_TYPE_KEY, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", "parkId", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, OrionAnalyticsProductType orionAnalyticsProductType, String str2, int i, Object obj) {
            if ((i & 8) != 0) {
                str2 = null;
            }
            return companion.createIntent(context, str, orionAnalyticsProductType, str2);
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String policyType, @NotNull OrionAnalyticsProductType productType, @Nullable String parkId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(policyType, OrionDeepLinkConstants.POLICY_TYPE_KEY);
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intent intent = new Intent(context, (Class<?>) OrionLegalDetailsActivity.class);
            intent.putExtra(OrionLegalDetailsActivity.ARG_POLICY_TYPE, policyType);
            intent.putExtra(OrionLegalDetailsActivity.ARG_PRODUCT_TYPE, productType.name());
            intent.putExtra(OrionLegalDetailsActivity.ARG_PARK_ID, parkId);
            return intent;
        }

        private Companion() {
        }
    }

    @NotNull
    public final OrionGlobalCtaAnalyticsHelper getGlobalCtaAnalyticsHelper() {
        OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper = this.globalCtaAnalyticsHelper;
        if (orionGlobalCtaAnalyticsHelper != null) {
            return orionGlobalCtaAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalCtaAnalyticsHelper");
        return null;
    }

    protected boolean getHasModalDash() {
        return this.hasModalDash;
    }

    @Override // com.disney.wdpro.ma.orion.ui.legal.di.OrionLegalDetailsActivitySubcomponentProvider
    @NotNull
    public OrionLegalDetailsActivitySubcomponent getLegalDetailsActivitySubcomponent() {
        OrionLegalDetailsActivitySubcomponent orionLegalDetailsActivitySubcomponent = this.subcomponent;
        if (orionLegalDetailsActivitySubcomponent != null) {
            return orionLegalDetailsActivitySubcomponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subcomponent");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super.onBackPressed();
        OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper = getGlobalCtaAnalyticsHelper();
        OrionAnalyticsProductType orionAnalyticsProductType = this.productType;
        if (orionAnalyticsProductType == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServicesConstants.PRODUCT_TYPE);
            orionAnalyticsProductType = null;
        }
        globalCtaAnalyticsHelper.trackBackAction(orionAnalyticsProductType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        String stringExtra;
        String stringExtra2;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionLegalDetailsActivitySubcomponent legalDetailsActivitySubcomponent = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().getLegalDetailsActivitySubcomponent();
        this.subcomponent = legalDetailsActivitySubcomponent;
        if (legalDetailsActivitySubcomponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subcomponent");
            legalDetailsActivitySubcomponent = null;
        }
        legalDetailsActivitySubcomponent.inject(this);
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra(ARG_PRODUCT_TYPE)) == null) {
            stringExtra = "";
        }
        this.productType = OrionAnalyticsProductType.valueOf(stringExtra);
        n0 n0VarR = getSupportFragmentManager().r();
        int fragmentContainerId = getFragmentContainerId();
        OrionLegalDetailsFragment.Companion companion = OrionLegalDetailsFragment.INSTANCE;
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra2 = intent2.getStringExtra(ARG_POLICY_TYPE)) != null) {
            str = stringExtra2;
        }
        OrionAnalyticsProductType orionAnalyticsProductType = this.productType;
        if (orionAnalyticsProductType == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServicesConstants.PRODUCT_TYPE);
            orionAnalyticsProductType = null;
        }
        Intent intent3 = getIntent();
        n0VarR.c(fragmentContainerId, companion.createInstance(str, orionAnalyticsProductType, intent3 != null ? intent3.getStringExtra(ARG_PARK_ID) : null), (String) null).k();
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }
}
