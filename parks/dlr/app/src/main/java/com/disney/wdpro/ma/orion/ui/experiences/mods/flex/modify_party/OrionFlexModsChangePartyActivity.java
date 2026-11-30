package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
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
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity.OrionFlexModsChangePartyActivityModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity.OrionFlexModsChangePartyActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity.OrionFlexModsChangePartyActivitySubComponentProvider;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyNavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.ui.OrionFlexModsChangePartyFragment;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002('B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0010\u0010\u0005J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0015¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/di/activity/OrionFlexModsChangePartyActivitySubComponentProvider;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyActivity$OrionFlexModsChangePartyConfig;", "config", "", "displayPartySelectionScreen", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyActivity$OrionFlexModsChangePartyConfig;)V", "injectDependencies", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/di/activity/OrionFlexModsChangePartyActivitySubComponent;", "getFlexModsChangePartyActivitySubComponent", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/di/activity/OrionFlexModsChangePartyActivitySubComponent;", "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "getGlobalCtaAnalyticsHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "setGlobalCtaAnalyticsHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "changePartyActivitySubComponent", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/di/activity/OrionFlexModsChangePartyActivitySubComponent;", "Companion", "OrionFlexModsChangePartyConfig", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsChangePartyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsChangePartyActivity.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n*L\n1#1,135:1\n9#2,4:136\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsChangePartyActivity.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyActivity\n*L\n47#1:136,4\n*E\n"})
public final class OrionFlexModsChangePartyActivity extends DaggerOptionalFoundationStackActivity implements ScreenNavigationHelper, OrionFlexModsChangePartyActivitySubComponentProvider {

    @NotNull
    private static final String ARG_CHANGE_PARTY = "ARG_CHANGE_PARTY";

    @NotNull
    public static final String ARG_CHANGE_PARTY_ACTIVITY_RESULT = "changePartyActivityResultKey";
    public static final int CHANGE_PARTY_REQUEST_CODE = 9997;
    private OrionFlexModsChangePartyActivitySubComponent changePartyActivitySubComponent;

    @Inject
    public OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyActivity$OrionFlexModsChangePartyConfig;", "ARG_CHANGE_PARTY_ACTIVITY_RESULT", "", "CHANGE_PARTY_REQUEST_CODE", "", OrionFlexModsChangePartyActivity.ARG_CHANGE_PARTY, "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionFlexModsChangePartyConfig config) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Intent intent = new Intent(context, (Class<?>) OrionFlexModsChangePartyActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.putExtra(OrionFlexModsChangePartyActivity.ARG_CHANGE_PARTY, config);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull OrionFlexModsChangePartyConfig orionFlexModsChangePartyConfig) {
        return INSTANCE.createIntent(context, orionFlexModsChangePartyConfig);
    }

    private final void displayPartySelectionScreen(OrionFlexModsChangePartyConfig config) {
        if (config != null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(OrionFlexModsChangePartyFragment.INSTANCE.createNewInstance(new OrionFlexModsChangePartyNavData(config.getFacilityInfo(), config.getProductType(), config.getModificationType(), config.getProductId(), config.getAvailTime(), config.getCompletionDeepLink(), config.getSelectedIds(), config.getEligibleGuests(), config.getIneligibleGuests(), config.isOnboarded(), config.getUseItineraryCache(), config.getOriginalFacilityId(), config.getOriginalExperienceName(), config.getOriginalExperienceStartTime()))).m().navigate();
        } else {
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new IllegalStateException("OrionChangePartyConfig is null"));
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void injectDependencies() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionFlexModsChangePartyActivitySubComponent orionFlexModsChangePartyActivitySubComponentPlus = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionFlexModsChangePartyActivityModule(this));
        this.changePartyActivitySubComponent = orionFlexModsChangePartyActivitySubComponentPlus;
        if (orionFlexModsChangePartyActivitySubComponentPlus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changePartyActivitySubComponent");
            orionFlexModsChangePartyActivitySubComponentPlus = null;
        }
        orionFlexModsChangePartyActivitySubComponentPlus.inject(this);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity.OrionFlexModsChangePartyActivitySubComponentProvider
    @NotNull
    public OrionFlexModsChangePartyActivitySubComponent getFlexModsChangePartyActivitySubComponent() {
        OrionFlexModsChangePartyActivitySubComponent orionFlexModsChangePartyActivitySubComponent = this.changePartyActivitySubComponent;
        if (orionFlexModsChangePartyActivitySubComponent != null) {
            return orionFlexModsChangePartyActivitySubComponent;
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
        getGlobalCtaAnalyticsHelper().trackBackAction(OrionAnalyticsProductType.FLEX_MODS);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        injectDependencies();
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orion_change_party);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(ARG_CHANGE_PARTY, OrionFlexModsChangePartyConfig.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ARG_CHANGE_PARTY);
            if (!(parcelableExtra instanceof OrionFlexModsChangePartyConfig)) {
                parcelableExtra = null;
            }
            parcelable = (OrionFlexModsChangePartyConfig) parcelableExtra;
        }
        displayPartySelectionScreen((OrionFlexModsChangePartyConfig) parcelable);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    public final void setGlobalCtaAnalyticsHelper(@NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "<set-?>");
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultCodeAndFinishContainingActivity(int i) {
        super.setResultCodeAndFinishContainingActivity(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultOkAndFinishContainingActivity() {
        super.setResultOkAndFinishContainingActivity();
    }

    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\u000eHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u0010;\u001a\u00020\u0014HÆ\u0003J\t\u0010<\u001a\u00020\u0014HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0019HÆ\u0003Jµ\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001J\u0006\u0010A\u001a\u00020BJ\u0013\u0010C\u001a\u00020\u00142\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020BHÖ\u0001J\t\u0010G\u001a\u00020\tHÖ\u0001J\u0016\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020BR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010,R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006M"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsChangePartyActivity$OrionFlexModsChangePartyConfig;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "modificationType", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "productId", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "selectedIds", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "isOnboarded", "", "useItineraryCache", "originalFacilityId", "originalExperienceName", "originalExperienceStartTime", "Ljava/time/LocalDateTime;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/Set;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "getModificationType", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "getProductId", "()Ljava/lang/String;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getSelectedIds", "()Ljava/util/Set;", "getEligibleGuests", "()Ljava/util/List;", "getIneligibleGuests", "()Z", "getUseItineraryCache", "getOriginalFacilityId", "getOriginalExperienceName", "getOriginalExperienceStartTime", "()Ljava/time/LocalDateTime;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexModsChangePartyConfig implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionFlexModsChangePartyConfig> CREATOR = new Creator();

        @Nullable
        private final LocalTime availTime;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final List<OrionGuestModel> eligibleGuests;

        @Nullable
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final List<OrionGuestModel> ineligibleGuests;
        private final boolean isOnboarded;

        @NotNull
        private final OrionFlexModificationType modificationType;

        @Nullable
        private final String originalExperienceName;

        @Nullable
        private final LocalDateTime originalExperienceStartTime;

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
        public static final class Creator implements Parcelable.Creator<OrionFlexModsChangePartyConfig> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionFlexModsChangePartyConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionFacilityInfo orionFacilityInfoCreateFromParcel = parcel.readInt() == 0 ? null : OrionFacilityInfo.CREATOR.createFromParcel(parcel);
                OrionProductType orionProductTypeValueOf = OrionProductType.valueOf(parcel.readString());
                OrionFlexModificationType orionFlexModificationTypeValueOf = OrionFlexModificationType.valueOf(parcel.readString());
                String string = parcel.readString();
                LocalTime localTime = (LocalTime) parcel.readSerializable();
                String string2 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(parcel.readString());
                }
                int i3 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                int i5 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList2.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                boolean z = true;
                if (parcel.readInt() == 0) {
                    z = false;
                }
                return new OrionFlexModsChangePartyConfig(orionFacilityInfoCreateFromParcel, orionProductTypeValueOf, orionFlexModificationTypeValueOf, string, localTime, string2, linkedHashSet, arrayList, arrayList2, z, parcel.readInt() != 0, parcel.readString(), parcel.readString(), (LocalDateTime) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionFlexModsChangePartyConfig[] newArray(int i) {
                return new OrionFlexModsChangePartyConfig[i];
            }
        }

        public OrionFlexModsChangePartyConfig(@Nullable OrionFacilityInfo orionFacilityInfo, @NotNull OrionProductType orionProductType, @NotNull OrionFlexModificationType orionFlexModificationType, @Nullable String str, @Nullable LocalTime localTime, @Nullable String str2, @NotNull Set<String> set, @NotNull List<OrionGuestModel> list, @NotNull List<OrionGuestModel> list2, boolean z, boolean z2, @Nullable String str3, @Nullable String str4, @Nullable LocalDateTime localDateTime) {
            Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(orionFlexModificationType, "modificationType");
            Intrinsics.checkNotNullParameter(set, "selectedIds");
            Intrinsics.checkNotNullParameter(list, "eligibleGuests");
            Intrinsics.checkNotNullParameter(list2, "ineligibleGuests");
            this.facilityInfo = orionFacilityInfo;
            this.productType = orionProductType;
            this.modificationType = orionFlexModificationType;
            this.productId = str;
            this.availTime = localTime;
            this.completionDeepLink = str2;
            this.selectedIds = set;
            this.eligibleGuests = list;
            this.ineligibleGuests = list2;
            this.isOnboarded = z;
            this.useItineraryCache = z2;
            this.originalFacilityId = str3;
            this.originalExperienceName = str4;
            this.originalExperienceStartTime = localDateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getUseItineraryCache() {
            return this.useItineraryCache;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getOriginalFacilityId() {
            return this.originalFacilityId;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getOriginalExperienceName() {
            return this.originalExperienceName;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final LocalDateTime getOriginalExperienceStartTime() {
            return this.originalExperienceStartTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionProductType getProductType() {
            return this.productType;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionFlexModificationType getModificationType() {
            return this.modificationType;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<String> component7() {
            return this.selectedIds;
        }

        @NotNull
        public final List<OrionGuestModel> component8() {
            return this.eligibleGuests;
        }

        @NotNull
        public final List<OrionGuestModel> component9() {
            return this.ineligibleGuests;
        }

        @NotNull
        public final OrionFlexModsChangePartyConfig copy(@Nullable OrionFacilityInfo facilityInfo, @NotNull OrionProductType productType, @NotNull OrionFlexModificationType modificationType, @Nullable String productId, @Nullable LocalTime availTime, @Nullable String completionDeepLink, @NotNull Set<String> selectedIds, @NotNull List<OrionGuestModel> eligibleGuests, @NotNull List<OrionGuestModel> ineligibleGuests, boolean isOnboarded, boolean useItineraryCache, @Nullable String originalFacilityId, @Nullable String originalExperienceName, @Nullable LocalDateTime originalExperienceStartTime) {
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(modificationType, "modificationType");
            Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
            Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
            Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
            return new OrionFlexModsChangePartyConfig(facilityInfo, productType, modificationType, productId, availTime, completionDeepLink, selectedIds, eligibleGuests, ineligibleGuests, isOnboarded, useItineraryCache, originalFacilityId, originalExperienceName, originalExperienceStartTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexModsChangePartyConfig)) {
                return false;
            }
            OrionFlexModsChangePartyConfig orionFlexModsChangePartyConfig = (OrionFlexModsChangePartyConfig) other;
            return Intrinsics.areEqual(this.facilityInfo, orionFlexModsChangePartyConfig.facilityInfo) && this.productType == orionFlexModsChangePartyConfig.productType && this.modificationType == orionFlexModsChangePartyConfig.modificationType && Intrinsics.areEqual(this.productId, orionFlexModsChangePartyConfig.productId) && Intrinsics.areEqual(this.availTime, orionFlexModsChangePartyConfig.availTime) && Intrinsics.areEqual(this.completionDeepLink, orionFlexModsChangePartyConfig.completionDeepLink) && Intrinsics.areEqual(this.selectedIds, orionFlexModsChangePartyConfig.selectedIds) && Intrinsics.areEqual(this.eligibleGuests, orionFlexModsChangePartyConfig.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, orionFlexModsChangePartyConfig.ineligibleGuests) && this.isOnboarded == orionFlexModsChangePartyConfig.isOnboarded && this.useItineraryCache == orionFlexModsChangePartyConfig.useItineraryCache && Intrinsics.areEqual(this.originalFacilityId, orionFlexModsChangePartyConfig.originalFacilityId) && Intrinsics.areEqual(this.originalExperienceName, orionFlexModsChangePartyConfig.originalExperienceName) && Intrinsics.areEqual(this.originalExperienceStartTime, orionFlexModsChangePartyConfig.originalExperienceStartTime);
        }

        @Nullable
        public final LocalTime getAvailTime() {
            return this.availTime;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final List<OrionGuestModel> getEligibleGuests() {
            return this.eligibleGuests;
        }

        @Nullable
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final List<OrionGuestModel> getIneligibleGuests() {
            return this.ineligibleGuests;
        }

        @NotNull
        public final OrionFlexModificationType getModificationType() {
            return this.modificationType;
        }

        @Nullable
        public final String getOriginalExperienceName() {
            return this.originalExperienceName;
        }

        @Nullable
        public final LocalDateTime getOriginalExperienceStartTime() {
            return this.originalExperienceStartTime;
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
            int iHashCode = (((((orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.modificationType.hashCode()) * 31;
            String str = this.productId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            LocalTime localTime = this.availTime;
            int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
            String str2 = this.completionDeepLink;
            int iHashCode4 = (((((((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.selectedIds.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + Boolean.hashCode(this.useItineraryCache)) * 31;
            String str3 = this.originalFacilityId;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.originalExperienceName;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            LocalDateTime localDateTime = this.originalExperienceStartTime;
            return iHashCode6 + (localDateTime != null ? localDateTime.hashCode() : 0);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "OrionFlexModsChangePartyConfig(facilityInfo=" + this.facilityInfo + ", productType=" + this.productType + ", modificationType=" + this.modificationType + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", selectedIds=" + this.selectedIds + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", isOnboarded=" + this.isOnboarded + ", useItineraryCache=" + this.useItineraryCache + ", originalFacilityId=" + this.originalFacilityId + ", originalExperienceName=" + this.originalExperienceName + ", originalExperienceStartTime=" + this.originalExperienceStartTime + ")";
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
            dest.writeString(this.modificationType.name());
            dest.writeString(this.productId);
            dest.writeSerializable(this.availTime);
            dest.writeString(this.completionDeepLink);
            Set<String> set = this.selectedIds;
            dest.writeInt(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
            List<OrionGuestModel> list = this.eligibleGuests;
            dest.writeInt(list.size());
            Iterator<OrionGuestModel> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
            List<OrionGuestModel> list2 = this.ineligibleGuests;
            dest.writeInt(list2.size());
            Iterator<OrionGuestModel> it3 = list2.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
            dest.writeInt(this.isOnboarded ? 1 : 0);
            dest.writeInt(this.useItineraryCache ? 1 : 0);
            dest.writeString(this.originalFacilityId);
            dest.writeString(this.originalExperienceName);
            dest.writeSerializable(this.originalExperienceStartTime);
        }

        public /* synthetic */ OrionFlexModsChangePartyConfig(OrionFacilityInfo orionFacilityInfo, OrionProductType orionProductType, OrionFlexModificationType orionFlexModificationType, String str, LocalTime localTime, String str2, Set set, List list, List list2, boolean z, boolean z2, String str3, String str4, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionFacilityInfo, (i & 2) != 0 ? OrionProductType.FLEX : orionProductType, orionFlexModificationType, str, localTime, (i & 32) != 0 ? null : str2, set, list, list2, z, z2, (i & 2048) != 0 ? null : str3, (i & 4096) != 0 ? null : str4, (i & 8192) != 0 ? null : localDateTime);
        }
    }
}
