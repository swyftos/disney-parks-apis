package com.disney.wdpro.ma.orion.ui.party.change;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.OrionGeniePlusPurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.change.di.activity.OrionChangePartyActivityModule;
import com.disney.wdpro.ma.orion.ui.party.change.di.activity.OrionChangePartyActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.party.change.di.activity.OrionChangePartyActivitySubComponentProvider;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyNavData;
import com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyFragment;
import com.disney.wdpro.ma.orion.ui.pricing_segments.MAPricingSegmentsFragment;
import com.disney.wdpro.ma.orion.ui.pricing_segments.di.MAPricingSegmentsFragmentSubcomponent;
import com.disney.wdpro.ma.orion.ui.pricing_segments.di.MAPricingSegmentsSubcomponentBuilderProvider;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 A2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042(\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000b0\u0005j\u0002`\f:\u0002BAB\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u0019\u0010\u0018\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u001a\u0010\u000eJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J)\u0010&\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010$H\u0015¢\u0006\u0004\b&\u0010'J1\u0010-\u001a\u00020\u00112\n\u0010)\u001a\u0006\u0012\u0002\b\u00030(2\u0006\u0010*\u001a\u00020\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070+H\u0016¢\u0006\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b\u0015\u00109\"\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/OrionChangePartyActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/change/di/activity/OrionChangePartyActivitySubComponentProvider;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/di/MAPricingSegmentsSubcomponentBuilderProvider;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseGraphActionController;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/ui/party/change/OrionChangePartyActivity$OrionChangePartyConfig;", "config", "", "displayPartySelectionScreen", "(Lcom/disney/wdpro/ma/orion/ui/party/change/OrionChangePartyActivity$OrionChangePartyConfig;)V", "injectDependencies", "getPricingSegmentsSubcomponentBuilder", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/party/change/di/activity/OrionChangePartyActivitySubComponent;", "getChangePartyActivitySubComponent", "()Lcom/disney/wdpro/ma/orion/ui/party/change/di/activity/OrionChangePartyActivitySubComponent;", "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Ljava/lang/Class;", "currentClass", "graphAction", "", "actionModifiers", "handleAction", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;Ljava/util/List;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/di/MAPricingSegmentsFragmentSubcomponent$Builder;", "pricingSegmentsSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/di/MAPricingSegmentsFragmentSubcomponent$Builder;", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/di/MAPricingSegmentsFragmentSubcomponent$Builder;", "setPricingSegmentsSubcomponentBuilder", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/di/MAPricingSegmentsFragmentSubcomponent$Builder;)V", "changePartyActivitySubComponent", "Lcom/disney/wdpro/ma/orion/ui/party/change/di/activity/OrionChangePartyActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", "Companion", "OrionChangePartyConfig", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionChangePartyActivity extends DaggerOptionalFoundationStackActivity implements ScreenNavigationHelper, OrionChangePartyActivitySubComponentProvider, MAPricingSegmentsSubcomponentBuilderProvider, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusPurchaseNavigationScreenAction>> {

    @NotNull
    private static final String ARG_ANALYTICS_PRODUCT_TYPE = "ARG_ANALYTICS_PRODUCT_TYPE";

    @NotNull
    private static final String ARG_CHANGE_PARTY = "ARG_CHANGE_PARTY";

    @NotNull
    public static final String ARG_CHANGE_PARTY_ACTIVITY_RESULT = "changePartyActivityResultKey";
    public static final int CHANGE_PARTY_REQUEST_CODE = 9997;
    private OrionChangePartyActivitySubComponent changePartyActivitySubComponent;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;
    public MAPricingSegmentsFragmentSubcomponent.Builder pricingSegmentsSubcomponentBuilder;
    private OrionAnalyticsProductType productType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/OrionChangePartyActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lcom/disney/wdpro/ma/orion/ui/party/change/OrionChangePartyActivity$OrionChangePartyConfig;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", "ARG_CHANGE_PARTY_ACTIVITY_RESULT", "", "CHANGE_PARTY_REQUEST_CODE", "", OrionChangePartyActivity.ARG_CHANGE_PARTY, OrionChangePartyActivity.ARG_ANALYTICS_PRODUCT_TYPE, "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionChangePartyConfig config, @NotNull OrionAnalyticsProductType productType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intent intent = new Intent(context, (Class<?>) OrionChangePartyActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.putExtra(OrionChangePartyActivity.ARG_CHANGE_PARTY, config);
            intent.putExtra(OrionChangePartyActivity.ARG_ANALYTICS_PRODUCT_TYPE, productType.name());
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull OrionChangePartyConfig orionChangePartyConfig, @NotNull OrionAnalyticsProductType orionAnalyticsProductType) {
        return INSTANCE.createIntent(context, orionChangePartyConfig, orionAnalyticsProductType);
    }

    private final void displayPartySelectionScreen(OrionChangePartyConfig config) {
        if (config != null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(OrionChangePartyFragment.INSTANCE.createNewInstance(new OrionChangePartyNavData(config.getFacilityInfo(), config.getProductType(), config.getProductId(), config.getAvailTime(), config.getCompletionDeepLink(), config.getSelectedIds(), config.isOnboarded(), config.getUseItineraryCache(), config.getOriginalFacilityId()))).m().navigate();
        } else {
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new IllegalStateException("OrionChangePartyConfig is null"));
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void injectDependencies() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionChangePartyActivitySubComponent orionChangePartyActivitySubComponentPlus = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionChangePartyActivityModule(this));
        this.changePartyActivitySubComponent = orionChangePartyActivitySubComponentPlus;
        if (orionChangePartyActivitySubComponentPlus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changePartyActivitySubComponent");
            orionChangePartyActivitySubComponentPlus = null;
        }
        orionChangePartyActivitySubComponentPlus.inject(this);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.change.di.activity.OrionChangePartyActivitySubComponentProvider
    @NotNull
    public OrionChangePartyActivitySubComponent getChangePartyActivitySubComponent() {
        OrionChangePartyActivitySubComponent orionChangePartyActivitySubComponent = this.changePartyActivitySubComponent;
        if (orionChangePartyActivitySubComponent != null) {
            return orionChangePartyActivitySubComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("changePartyActivitySubComponent");
        return null;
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

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @Nullable
    public c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @Override // com.disney.wdpro.ma.orion.ui.pricing_segments.di.MAPricingSegmentsSubcomponentBuilderProvider
    @NotNull
    /* JADX INFO: renamed from: getPricingSegmentsSubcomponentBuilder, reason: collision with other method in class */
    public MAPricingSegmentsFragmentSubcomponent.Builder mo616getPricingSegmentsSubcomponentBuilder() {
        MAPricingSegmentsFragmentSubcomponent.Builder builder = this.pricingSegmentsSubcomponentBuilder;
        if (builder != null) {
            return builder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pricingSegmentsSubcomponentBuilder");
        return null;
    }

    public void handleAction(@NotNull Class<?> currentClass, @NotNull MAGraphAction graphAction, @NotNull List<? extends OrionScreenActionModifier> actionModifiers) {
        Intrinsics.checkNotNullParameter(currentClass, "currentClass");
        Intrinsics.checkNotNullParameter(graphAction, "graphAction");
        Intrinsics.checkNotNullParameter(actionModifiers, "actionModifiers");
        if (graphAction instanceof OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction) {
            Fragment fragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
            if (fragmentN0 instanceof MAPricingSegmentsFragment) {
                ((MAPricingSegmentsFragment) fragmentN0).finishChangingSegmentedParty(CollectionsKt.toSet(((OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction) graphAction).getData().getGuests()));
            }
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        Fragment fragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (fragmentN0 != null) {
            fragmentN0.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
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
        injectDependencies();
        getPricingSegmentsSubcomponentBuilder();
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orion_change_party);
        displayPartySelectionScreen((OrionChangePartyConfig) getIntent().getParcelableExtra(ARG_CHANGE_PARTY));
        String stringExtra = getIntent().getStringExtra(ARG_ANALYTICS_PRODUCT_TYPE);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.productType = OrionAnalyticsProductType.valueOf(stringExtra);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.pricing_segments.di.MAPricingSegmentsSubcomponentBuilderProvider
    public void setPricingSegmentsSubcomponentBuilder(@NotNull MAPricingSegmentsFragmentSubcomponent.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.pricingSegmentsSubcomponentBuilder = builder;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultCodeAndFinishContainingActivity(int i) {
        super.setResultCodeAndFinishContainingActivity(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultOkAndFinishContainingActivity() {
        super.setResultOkAndFinishContainingActivity();
    }

    private final void getPricingSegmentsSubcomponentBuilder() {
        OrionChangePartyActivitySubComponent orionChangePartyActivitySubComponent = this.changePartyActivitySubComponent;
        if (orionChangePartyActivitySubComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changePartyActivitySubComponent");
            orionChangePartyActivitySubComponent = null;
        }
        setPricingSegmentsSubcomponentBuilder(orionChangePartyActivitySubComponent.getPricingSegmentsSubcomponentBuilder());
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\fHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003Js\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010+\u001a\u00020,J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020,HÖ\u0001J\t\u00101\u001a\u00020\u0007HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020,R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/OrionChangePartyActivity$OrionChangePartyConfig;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productId", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "selectedIds", "", "isOnboarded", "", "useItineraryCache", "originalFacilityId", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/Set;ZZLjava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getProductId", "()Ljava/lang/String;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getSelectedIds", "()Ljava/util/Set;", "()Z", "getUseItineraryCache", "getOriginalFacilityId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionChangePartyConfig implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionChangePartyConfig> CREATOR = new Creator();

        @Nullable
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @Nullable
        private final OrionFacilityInfo facilityInfo;
        private final boolean isOnboarded;

        @Nullable
        private final String originalFacilityId;

        @Nullable
        private final String productId;

        @NotNull
        private final OrionProductType productType;

        @NotNull
        private final Set<String> selectedIds;
        private final boolean useItineraryCache;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionChangePartyConfig> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionChangePartyConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                String string = parcel.readString();
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                String string2 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(parcel.readString());
                }
                boolean z = true;
                if (parcel.readInt() == 0) {
                    z = false;
                }
                return new OrionChangePartyConfig(orionFacilityInfoCreateFromParcel, orionProductTypeValueOf, string, localTime, string2, linkedHashSet, z, parcel.readInt() != 0, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionChangePartyConfig[] newArray(int i) {
                return new OrionChangePartyConfig[i];
            }
        }

        public OrionChangePartyConfig(@Nullable OrionFacilityInfo orionFacilityInfo, @NotNull OrionProductType orionProductType, @Nullable String str, @Nullable LocalTime localTime, @Nullable String str2, @NotNull Set<String> set, boolean z, boolean z2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(set, "selectedIds");
            this.facilityInfo = orionFacilityInfo;
            this.productType = orionProductType;
            this.productId = str;
            this.availTime = localTime;
            this.completionDeepLink = str2;
            this.selectedIds = set;
            this.isOnboarded = z;
            this.useItineraryCache = z2;
            this.originalFacilityId = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionChangePartyConfig copy$default(OrionChangePartyConfig orionChangePartyConfig, OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, String str, LocalTime localTime, String str2, Set set, boolean z, boolean z2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = orionChangePartyConfig.facilityInfo;
            }
            if ((i & 2) != 0) {
                orionProductType = orionChangePartyConfig.productType;
            }
            if ((i & 4) != 0) {
                str = orionChangePartyConfig.productId;
            }
            if ((i & 8) != 0) {
                localTime = orionChangePartyConfig.availTime;
            }
            if ((i & 16) != 0) {
                str2 = orionChangePartyConfig.completionDeepLink;
            }
            if ((i & 32) != 0) {
                set = orionChangePartyConfig.selectedIds;
            }
            if ((i & 64) != 0) {
                z = orionChangePartyConfig.isOnboarded;
            }
            if ((i & 128) != 0) {
                z2 = orionChangePartyConfig.useItineraryCache;
            }
            if ((i & 256) != 0) {
                str3 = orionChangePartyConfig.originalFacilityId;
            }
            boolean z3 = z2;
            String str4 = str3;
            Set set2 = set;
            boolean z4 = z;
            String str5 = str2;
            String str6 = str;
            return orionChangePartyConfig.copy(orionFacilityInfo, orionProductType, str6, localTime, str5, set2, z4, z3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<String> component6() {
            return this.selectedIds;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getUseItineraryCache() {
            return this.useItineraryCache;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getOriginalFacilityId() {
            return this.originalFacilityId;
        }

        @NotNull
        public final OrionChangePartyConfig copy(@Nullable OrionFacilityInfo facilityInfo, @NotNull OrionProductType productType, @Nullable String productId, @Nullable LocalTime availTime, @Nullable String completionDeepLink, @NotNull Set<String> selectedIds, boolean isOnboarded, boolean useItineraryCache, @Nullable String originalFacilityId) {
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
            return new OrionChangePartyConfig(facilityInfo, productType, productId, availTime, completionDeepLink, selectedIds, isOnboarded, useItineraryCache, originalFacilityId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionChangePartyConfig)) {
                return false;
            }
            OrionChangePartyConfig orionChangePartyConfig = (OrionChangePartyConfig) other;
            return Intrinsics.areEqual(this.facilityInfo, orionChangePartyConfig.facilityInfo) && this.productType == orionChangePartyConfig.productType && Intrinsics.areEqual(this.productId, orionChangePartyConfig.productId) && Intrinsics.areEqual(this.availTime, orionChangePartyConfig.availTime) && Intrinsics.areEqual(this.completionDeepLink, orionChangePartyConfig.completionDeepLink) && Intrinsics.areEqual(this.selectedIds, orionChangePartyConfig.selectedIds) && this.isOnboarded == orionChangePartyConfig.isOnboarded && this.useItineraryCache == orionChangePartyConfig.useItineraryCache && Intrinsics.areEqual(this.originalFacilityId, orionChangePartyConfig.originalFacilityId);
        }

        @Nullable
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @Nullable
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        public final String getOriginalFacilityId() {
            return this.originalFacilityId;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final Set<String> getSelectedIds() {
            return this.selectedIds;
        }

        public final boolean getUseItineraryCache() {
            return this.useItineraryCache;
        }

        public int hashCode() {
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            int iHashCode = (((orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode()) * 31) + this.productType.hashCode()) * 31;
            String str = this.productId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            LocalTime localTime = this.availTime;
            int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
            String str2 = this.completionDeepLink;
            int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.selectedIds.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + Boolean.hashCode(this.useItineraryCache)) * 31;
            String str3 = this.originalFacilityId;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "OrionChangePartyConfig(facilityInfo=" + this.facilityInfo + ", productType=" + this.productType + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", selectedIds=" + this.selectedIds + ", isOnboarded=" + this.isOnboarded + ", useItineraryCache=" + this.useItineraryCache + ", originalFacilityId=" + this.originalFacilityId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            OrionFacilityInfo orionFacilityInfo = this.facilityInfo;
            if (orionFacilityInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionFacilityInfo.writeToParcel(dest, flags);
            }
            dest.writeString(this.productType.name());
            dest.writeString(this.productId);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            Set<String> set = this.selectedIds;
            dest.writeInt(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
            dest.writeInt(this.isOnboarded ? 1 : 0);
            dest.writeInt(this.useItineraryCache ? 1 : 0);
            dest.writeString(this.originalFacilityId);
        }

        public /* synthetic */ OrionChangePartyConfig(OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, String str, LocalTime localTime, String str2, Set set, boolean z, boolean z2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionFacilityInfo, (i & 2) != 0 ? OrionProductType.INDIVIDUAL : orionProductType, str, localTime, (i & 16) != 0 ? null : str2, set, z, z2, (i & 256) != 0 ? null : str3);
        }
    }
}
