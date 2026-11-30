package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionPreferences;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporterImpl;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionInMemoryParkSelectionChannel;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepositoryImpl;
import com.disney.wdpro.ma.orion.services.di.OrionServiceHeaderProvider;
import com.disney.wdpro.ma.orion.services.tipboard.di.OrionTipBoardServiceHeaderProvider;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSourceImpl;
import com.disney.wdpro.ma.orion.ui.common.config.DefaultOrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.genie.OrionOnboardingParkList;
import com.disney.wdpro.ma.orion.ui.genie.OrionOnboardingParkListImpl;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.services.di.MAVASSimpleHeaderProvider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0015\u001a\u00020\u000e2\b\b\u0001\u0010\u0012\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010'\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u0017\u001a\u00020-H\u0007¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u0002022\u0006\u0010\u0017\u001a\u000201H\u0007¢\u0006\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionUiModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "provideOrionSharedPreferences$orion_ui_release", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "provideOrionSharedPreferences", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "provideMAHeaderProvider$orion_ui_release", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/n;)Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "provideMAHeaderProvider", "serviceHeaderProvider", "provideTipBoardServicesHeaderProvider$orion_ui_release", "(Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;)Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "provideTipBoardServicesHeaderProvider", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSourceImpl;", "impl", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "provideOrionFacilityConsumableDataSource$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSourceImpl;)Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "provideOrionFacilityConsumableDataSource", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionInMemoryParkSelectionChannel;", "inMemoryParkSelectionChannel", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "provideOrionParkPreselectionChannel$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionInMemoryParkSelectionChannel;)Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "provideOrionParkPreselectionChannel", "Lcom/disney/wdpro/ma/orion/ui/common/config/DefaultOrionFlowConfiguration;", "orionFlowConfiguration", "Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;", "provideOrionFlowConfiguration$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/config/DefaultOrionFlowConfiguration;)Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;", "provideOrionFlowConfiguration", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkListImpl;", "onboardingImpl", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkList;", "provideOrionOnboardingParkList", "(Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkListImpl;)Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkList;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "providePamFlowTypeRepository", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepositoryImpl;)Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "provideOrionPamNewRelicReporter", "(Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl;)Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionUiModule {
    public static final int $stable = 0;

    @NotNull
    public static final String flutterGroupId = "Magic Access Orion Flutter Engine Group ID";

    @OrionServiceHeaderProvider
    @NotNull
    public final MAHeaderProvider provideMAHeaderProvider$orion_ui_release(@NotNull final AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.commons.n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        String strF = parkAppConfiguration.f();
        Intrinsics.checkNotNullExpressionValue(strF, "getAppVersionName(...)");
        return new MAVASSimpleHeaderProvider("EA_ANDROID_UI", strF, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.v
            public final Object invoke() {
                return authenticationManager.getUserSwid();
            }
        });
    }

    @Singleton
    @NotNull
    public final OrionFacilityConsumableDataSource provideOrionFacilityConsumableDataSource$orion_ui_release(@NotNull OrionFacilityConsumableDataSourceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final OrionFlowConfiguration provideOrionFlowConfiguration$orion_ui_release(@NotNull DefaultOrionFlowConfiguration orionFlowConfiguration) {
        Intrinsics.checkNotNullParameter(orionFlowConfiguration, "orionFlowConfiguration");
        return orionFlowConfiguration;
    }

    @Singleton
    @NotNull
    public final OrionOnboardingParkList provideOrionOnboardingParkList(@NotNull OrionOnboardingParkListImpl onboardingImpl) {
        Intrinsics.checkNotNullParameter(onboardingImpl, "onboardingImpl");
        return onboardingImpl;
    }

    @Singleton
    @NotNull
    public final OrionPamNewRelicReporter provideOrionPamNewRelicReporter(@NotNull OrionPamNewRelicReporterImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final OrionParkPreselectionChannel provideOrionParkPreselectionChannel$orion_ui_release(@NotNull OrionInMemoryParkSelectionChannel inMemoryParkSelectionChannel) {
        Intrinsics.checkNotNullParameter(inMemoryParkSelectionChannel, "inMemoryParkSelectionChannel");
        return inMemoryParkSelectionChannel;
    }

    @Singleton
    @OrionPreferences
    @NotNull
    public final SharedPreferences provideOrionSharedPreferences$orion_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getString(R.string.orion_shared_preferences), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Singleton
    @NotNull
    public final PamFlowTypeRepository providePamFlowTypeRepository(@NotNull PamFlowTypeRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @OrionTipBoardServiceHeaderProvider
    @NotNull
    public final MAHeaderProvider provideTipBoardServicesHeaderProvider$orion_ui_release(@OrionServiceHeaderProvider @NotNull MAHeaderProvider serviceHeaderProvider) {
        Intrinsics.checkNotNullParameter(serviceHeaderProvider, "serviceHeaderProvider");
        return serviceHeaderProvider;
    }
}
