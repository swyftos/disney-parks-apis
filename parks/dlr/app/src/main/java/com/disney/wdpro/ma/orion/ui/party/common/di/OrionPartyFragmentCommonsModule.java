package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.party.common.DefaultOrionPartyGuestNameFormatter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultPartyCommonTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultPartyNotEligibleGuestTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultPartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyAccessibilityGenieGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyCommonTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyNotEligibleGuestTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyViewTypeFactoryProvider;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAnalyticsProductStringFactory;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilderImpl;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartySelectionAnalyticsManagerImpl;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyAlertsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyEligibilityAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyGeneralAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionDefaultPartyExperienceInfoFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyExperienceInfoFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowViewTypesProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.DefaultOrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.choose_party.sorting.MADefaultGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010'\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&J\u0017\u0010-\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b+\u0010,JA\u0010:\u001a\u0002072\b\b\u0001\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\u001e2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b8\u00109J\u0017\u0010@\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0001¢\u0006\u0004\b>\u0010?Jo\u0010Z\u001a\u00020W2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020K2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020$2\u0006\u0010T\u001a\u00020\u00062\u0006\u0010V\u001a\u00020UH\u0001¢\u0006\u0004\bX\u0010YJ\u0017\u0010`\u001a\u00020]2\u0006\u0010\\\u001a\u00020[H\u0001¢\u0006\u0004\b^\u0010_J\u0017\u0010e\u001a\u00020I2\u0006\u0010b\u001a\u00020aH\u0001¢\u0006\u0004\bc\u0010dJ\u0017\u0010j\u001a\u00020g2\u0006\u0010b\u001a\u00020fH\u0001¢\u0006\u0004\bh\u0010iJ\u0017\u0010p\u001a\u00020m2\u0006\u0010l\u001a\u00020kH\u0001¢\u0006\u0004\bn\u0010oJ\u0017\u0010t\u001a\u0002052\u0006\u0010q\u001a\u00020mH\u0001¢\u0006\u0004\br\u0010s¨\u0006u"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/di/OrionPartyFragmentCommonsModule;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;", "flowConfiguration", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "provideOrionPartyScreenConfiguration$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "provideOrionPartyScreenConfiguration", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "providePixelDimensionTransformer$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "providePixelDimensionTransformer", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "provideSortingProvider", "()Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "bannerMessagesDataSource", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper;", "provideOrionChoosePartyAlertsAnalyticsHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper;", "provideOrionChoosePartyAlertsAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyGeneralAnalyticsHelper;", "provideOrionChoosePartyEAAnalyticsHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/k;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyGeneralAnalyticsHelper;", "provideOrionChoosePartyEAAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyEligibilityAnalyticsHelper;", "provideOrionChoosePartyEligibilityAnalyticsHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/k;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyEligibilityAnalyticsHelper;", "provideOrionChoosePartyEligibilityAnalyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/DefaultOrionGuestViewTypeConfigProvider;", "viewTypeConfigProvider", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "provideOrionViewTypeConfigProvider$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/DefaultOrionGuestViewTypeConfigProvider;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "provideOrionViewTypeConfigProvider", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionDefaultPartyExperienceInfoFactory;", "experienceInfoFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory;", "provideOrionExperienceInfoFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionDefaultPartyExperienceInfoFactory;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory;", "provideOrionExperienceInfoFactory", "", "callingClass", "alertsAnalyticsHelper", "eaAnalyticsHelper", "accessibilityEligibilityAnalyticsHelper", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;", "productStringFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/OrionPartyAnalyticsManager;", "provideOrionChoosePartyAnalyticsManager$orion_ui_release", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyGeneralAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyEligibilityAnalyticsHelper;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/OrionPartyAnalyticsManager;", "provideOrionChoosePartyAnalyticsManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/DefaultOrionPartyGuestNameFormatter;", "formatter", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;", "provideOrionPartyGuestNameFormatter$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/DefaultOrionPartyGuestNameFormatter;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;", "provideOrionPartyGuestNameFormatter", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "stickyHeaderFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "paddingFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "displayMessageFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider;", "productFlowViewTypesProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "textReplacementHelper", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "eligibleAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;", "genieAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "notEligibleAccessibilityHelper", "configProvider", "screenConfig", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "provideViewTypeFactoryProvider$orion_ui_release", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyViewTypeFactoryProvider;", "provideViewTypeFactoryProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter;", "maxPartyLimiter", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "provideOrionMaxPartyLimiter$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "provideOrionMaxPartyLimiter", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyCommonTextReplacementHelper;", "helper", "provideOrionPartyCommonTextReplacementHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyCommonTextReplacementHelper;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "provideOrionPartyCommonTextReplacementHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyNotEligibleGuestTextReplacementHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyNotEligibleGuestTextReplacementHelper;", "provideOrionPartyNotEligibleGuestTextReplacementHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyNotEligibleGuestTextReplacementHelper;)Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyNotEligibleGuestTextReplacementHelper;", "provideOrionPartyNotEligibleGuestTextReplacementHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilderImpl;", "impl", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder;", "provideOrionPartyEVar36Builder$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilderImpl;)Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder;", "provideOrionPartyEVar36Builder", "eVarBuilder", "provideOrionPartyAnalyticsProductStringFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder;)Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;", "provideOrionPartyAnalyticsProductStringFactory", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPartyFragmentCommonsModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionChoosePartyAlertsAnalyticsHelper provideOrionChoosePartyAlertsAnalyticsHelper$orion_ui_release(@NotNull k analyticsHelper, @NotNull OrionErrorBannerMsgsDataSource bannerMessagesDataSource) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(bannerMessagesDataSource, "bannerMessagesDataSource");
        return new OrionChoosePartyAlertsAnalyticsHelper(analyticsHelper, bannerMessagesDataSource);
    }

    @NotNull
    public final OrionPartyAnalyticsManager provideOrionChoosePartyAnalyticsManager$orion_ui_release(@MACallingClass @NotNull String callingClass, @NotNull OrionChoosePartyAlertsAnalyticsHelper alertsAnalyticsHelper, @NotNull OrionChoosePartyGeneralAnalyticsHelper eaAnalyticsHelper, @NotNull OrionChoosePartyEligibilityAnalyticsHelper accessibilityEligibilityAnalyticsHelper, @NotNull MAAnalyticsSearchDataFactory analyticsSearchDataFactory, @NotNull OrionPartyAnalyticsProductStringFactory productStringFactory) {
        Intrinsics.checkNotNullParameter(callingClass, "callingClass");
        Intrinsics.checkNotNullParameter(alertsAnalyticsHelper, "alertsAnalyticsHelper");
        Intrinsics.checkNotNullParameter(eaAnalyticsHelper, "eaAnalyticsHelper");
        Intrinsics.checkNotNullParameter(accessibilityEligibilityAnalyticsHelper, "accessibilityEligibilityAnalyticsHelper");
        Intrinsics.checkNotNullParameter(analyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(productStringFactory, "productStringFactory");
        return new OrionPartySelectionAnalyticsManagerImpl(callingClass, alertsAnalyticsHelper, eaAnalyticsHelper, accessibilityEligibilityAnalyticsHelper, analyticsSearchDataFactory, productStringFactory);
    }

    @NotNull
    public final OrionChoosePartyGeneralAnalyticsHelper provideOrionChoosePartyEAAnalyticsHelper$orion_ui_release(@NotNull k analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new OrionChoosePartyGeneralAnalyticsHelper(analyticsHelper);
    }

    @NotNull
    public final OrionChoosePartyEligibilityAnalyticsHelper provideOrionChoosePartyEligibilityAnalyticsHelper$orion_ui_release(@NotNull k analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new OrionChoosePartyEligibilityAnalyticsHelper(analyticsHelper);
    }

    @NotNull
    public final OrionPartyExperienceInfoFactory provideOrionExperienceInfoFactory$orion_ui_release(@NotNull OrionDefaultPartyExperienceInfoFactory experienceInfoFactory) {
        Intrinsics.checkNotNullParameter(experienceInfoFactory, "experienceInfoFactory");
        return experienceInfoFactory;
    }

    @NotNull
    public final OrionMaxPartyLimiter provideOrionMaxPartyLimiter$orion_ui_release(@NotNull OrionDefaultMaxPartyLimiter maxPartyLimiter) {
        Intrinsics.checkNotNullParameter(maxPartyLimiter, "maxPartyLimiter");
        return maxPartyLimiter;
    }

    @NotNull
    public final OrionPartyAnalyticsProductStringFactory provideOrionPartyAnalyticsProductStringFactory$orion_ui_release(@NotNull OrionPartyEVarBuilder eVarBuilder) {
        Intrinsics.checkNotNullParameter(eVarBuilder, "eVarBuilder");
        return new OrionPartyAnalyticsProductStringFactory(eVarBuilder);
    }

    @NotNull
    public final OrionPartyCommonTextReplacementHelper provideOrionPartyCommonTextReplacementHelper$orion_ui_release(@NotNull OrionDefaultPartyCommonTextReplacementHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final OrionPartyEVarBuilder provideOrionPartyEVar36Builder$orion_ui_release(@NotNull OrionPartyEVarBuilderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OrionPartyGuestNameFormatter provideOrionPartyGuestNameFormatter$orion_ui_release(@NotNull DefaultOrionPartyGuestNameFormatter formatter) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        return formatter;
    }

    @NotNull
    public final OrionPartyNotEligibleGuestTextReplacementHelper provideOrionPartyNotEligibleGuestTextReplacementHelper$orion_ui_release(@NotNull OrionDefaultPartyNotEligibleGuestTextReplacementHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final OrionPartyScreenConfig provideOrionPartyScreenConfiguration$orion_ui_release(@NotNull OrionFlowConfiguration flowConfiguration) {
        Intrinsics.checkNotNullParameter(flowConfiguration, "flowConfiguration");
        return flowConfiguration.getChoosePartyConfig();
    }

    @NotNull
    public final OrionGuestViewTypeConfigProvider provideOrionViewTypeConfigProvider$orion_ui_release(@NotNull DefaultOrionGuestViewTypeConfigProvider viewTypeConfigProvider) {
        Intrinsics.checkNotNullParameter(viewTypeConfigProvider, "viewTypeConfigProvider");
        return viewTypeConfigProvider;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final MAGuestPriorityMapSortingProvider provideSortingProvider() {
        return new MADefaultGuestPriorityMapSortingProvider();
    }

    @NotNull
    public final OrionPartyViewTypeFactoryProvider provideViewTypeFactoryProvider$orion_ui_release(@NotNull MAStickyHeaderViewTypeFactory stickyHeaderFactory, @NotNull MAPaddingFactory paddingFactory, @NotNull MADisplayMessageViewTypeFactory displayMessageFactory, @NotNull OrionPartyProductFlowViewTypesProvider productFlowViewTypesProvider, @NotNull OrionPartyCommonTextReplacementHelper textReplacementHelper, @NotNull MAAccessibilityManager accessibilityManager, @NotNull OrionPartyAccessibilityEligibleGuestHelper eligibleAccessibilityHelper, @NotNull OrionPartyAccessibilityGenieGuestHelper genieAccessibilityHelper, @NotNull OrionPartyAccessibilityNotEligibleGuestHelper notEligibleAccessibilityHelper, @NotNull OrionGuestViewTypeConfigProvider configProvider, @NotNull OrionPartyScreenConfig screenConfig, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(stickyHeaderFactory, "stickyHeaderFactory");
        Intrinsics.checkNotNullParameter(paddingFactory, "paddingFactory");
        Intrinsics.checkNotNullParameter(displayMessageFactory, "displayMessageFactory");
        Intrinsics.checkNotNullParameter(productFlowViewTypesProvider, "productFlowViewTypesProvider");
        Intrinsics.checkNotNullParameter(textReplacementHelper, "textReplacementHelper");
        Intrinsics.checkNotNullParameter(accessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(eligibleAccessibilityHelper, "eligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(genieAccessibilityHelper, "genieAccessibilityHelper");
        Intrinsics.checkNotNullParameter(notEligibleAccessibilityHelper, "notEligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(screenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new OrionDefaultPartyViewTypeFactoryProvider(stickyHeaderFactory, paddingFactory, displayMessageFactory, productFlowViewTypesProvider, textReplacementHelper, accessibilityManager, eligibleAccessibilityHelper, genieAccessibilityHelper, notEligibleAccessibilityHelper, configProvider, screenConfig, crashHelper);
    }
}
