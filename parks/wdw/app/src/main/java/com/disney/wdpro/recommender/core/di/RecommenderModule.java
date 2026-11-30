package com.disney.wdpro.recommender.core.di;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.hub.OrionHubTabSource;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.cms.database.RecommenderRepository;
import com.disney.wdpro.recommender.cms.di.RecommenderCBChannel;
import com.disney.wdpro.recommender.cms.di.RecommenderExpDocumentId;
import com.disney.wdpro.recommender.cms.di.RecommenderMobileMADocumentId;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCache;
import com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCacheImpl;
import com.disney.wdpro.recommender.core.RecommenderStackActivity;
import com.disney.wdpro.recommender.core.fragments.ItineraryFragment;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.FacilityManagerImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderVirtualQueueDashboardProviderImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.helper.RecommenderHomeTileInfoHelper;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProviderImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProviderImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.usecase.RecommenderCanAddTSRToDashboardUseCase;
import com.disney.wdpro.recommender.core.manager.dashboard.usecase.RecommenderCanAddTSRToDashboardUseCaseImpl;
import com.disney.wdpro.recommender.core.manager.use_cases.DLROnBoardingServiceCallUseCaseImpl;
import com.disney.wdpro.recommender.core.manager.use_cases.OnBoardingServiceCallUseCase;
import com.disney.wdpro.recommender.core.manager.use_cases.WDWOnBoardingServiceCallUseCaseImpl;
import com.disney.wdpro.recommender.core.repository.DLRRecommenderGetHomeTileRepositoryImpl;
import com.disney.wdpro.recommender.core.repository.RecommenderGetHomeTileRepository;
import com.disney.wdpro.recommender.core.repository.WDWRecommenderGetHomeTileRepositoryImpl;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.RecommenderSubMenuSharedViewModel;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerRepository;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerRepositoryImpl;
import com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepository;
import com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepositoryImpl;
import com.disney.wdpro.recommender.services.RecommenderServiceApi;
import com.disney.wdpro.recommender.services.RecommenderServiceApiImpl;
import com.disney.wdpro.recommender.services.di.GenieVASServiceHeaderProvider;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApiImpl;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderMAHeaderProvider;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerResponse;
import com.disney.wdpro.recommender.ui.interfaces.KaleidoscopeProvider;
import com.disney.wdpro.recommender.ui.lottie.KaleidoscopeNetworkProvider;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000ô\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010#\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b!\u0010\"J\u0017\u0010)\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b'\u0010(J\u001f\u0010/\u001a\u00020,2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b-\u0010.J\u001f\u00105\u001a\u0002022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00101\u001a\u000200H\u0001¢\u0006\u0004\b3\u00104J\u001f\u0010=\u001a\u00020:2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0001¢\u0006\u0004\b;\u0010<J9\u0010F\u001a\u00020C2\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0001\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\nH\u0001¢\u0006\u0004\bD\u0010EJ3\u0010N\u001a\u00020K2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u00109\u001a\u0002082\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020I0GH\u0001¢\u0006\u0004\bL\u0010MJ\u001f\u0010T\u001a\u00020Q2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010P\u001a\u00020OH\u0001¢\u0006\u0004\bR\u0010SJ\u001f\u0010Z\u001a\u00020W2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010V\u001a\u00020UH\u0001¢\u0006\u0004\bX\u0010YJ\u001f\u0010`\u001a\u00020]2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\\\u001a\u00020[H\u0001¢\u0006\u0004\b^\u0010_J\u0017\u0010e\u001a\u00020b2\u0006\u0010+\u001a\u00020aH\u0001¢\u0006\u0004\bc\u0010dJ\u001f\u0010k\u001a\u00020h2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010g\u001a\u00020fH\u0001¢\u0006\u0004\bi\u0010jJ'\u0010s\u001a\u00020p2\u0006\u0010%\u001a\u00020$2\u0006\u0010m\u001a\u00020l2\u0006\u0010o\u001a\u00020nH\u0001¢\u0006\u0004\bq\u0010rJ\u001f\u0010y\u001a\u00020v2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010u\u001a\u00020tH\u0001¢\u0006\u0004\bw\u0010xJ\u001f\u0010}\u001a\u00020z2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\nH\u0001¢\u0006\u0004\b{\u0010|J\u001b\u0010\u0083\u0001\u001a\u00030\u0080\u00012\u0006\u0010\u007f\u001a\u00020~H\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0087\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u007f\u001a\u00030\u0084\u0001H\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J5\u0010\u008d\u0001\u001a\u00020n2\u0006\u0010%\u001a\u00020$2\u0007\u0010\u0088\u0001\u001a\u00020&2\b\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0006\u0010m\u001a\u00020lH\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0013\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001b\u0010\u0092\u0001\u001a\u00030\u0091\u00012\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001d\u0010\u0097\u0001\u001a\u00020@2\t\b\u0001\u0010\u0094\u0001\u001a\u00020@H\u0001¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001e\u0010\u009b\u0001\u001a\u00030\u0098\u00012\t\b\u0001\u0010\u0094\u0001\u001a\u00020@H\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J7\u0010£\u0001\u001a\u00030 \u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u009d\u0001\u001a\u00030\u009c\u00012\b\u0010\u009f\u0001\u001a\u00030\u009e\u0001H\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001¨\u0006¤\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/RecommenderModule;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "", "providesMerlinContentId$recommender_lib_release", "(Lcom/disney/wdpro/commons/n;)Ljava/lang/String;", "providesMerlinContentId", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "providesExpContentId$recommender_lib_release", "(Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)Ljava/lang/String;", "providesExpContentId", "providesMobileMADocumentId$recommender_lib_release", "providesMobileMADocumentId", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/recommender/services/RecommenderServiceApiImpl;", "recommenderServiceApi", "Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;", "provideRecommenderApi$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/recommender/services/RecommenderServiceApiImpl;)Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;", "provideRecommenderApi", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApiImpl;", "recommenderGenieVASServiceApi", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "provideRecommenderGenieVASServiceApi$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApiImpl;)Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "provideRecommenderGenieVASServiceApi", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "provideMAHeaderProvider$recommender_lib_release", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "provideMAHeaderProvider", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "provideRecommenderPicassoUtils$recommender_lib_release", "(Landroid/content/Context;)Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "provideRecommenderPicassoUtils", "Lcom/disney/wdpro/recommender/ui/lottie/KaleidoscopeNetworkProvider;", "impl", "Lcom/disney/wdpro/recommender/ui/interfaces/KaleidoscopeProvider;", "provideKaleidoscopeProvider$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/recommender/ui/lottie/KaleidoscopeNetworkProvider;)Lcom/disney/wdpro/recommender/ui/interfaces/KaleidoscopeProvider;", "provideKaleidoscopeProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardProviderImpl;", "recommenderVirtualQueueDashboardProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardProvider;", "provideRecommenderVirtualQueueDashboardProvider$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardProviderImpl;)Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardProvider;", "provideRecommenderVirtualQueueDashboardProvider", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCase;", "provideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_release", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCase;", "provideRecommenderGenieNextPlanDashboardUseCase", "Lcom/disney/wdpro/recommender/core/manager/dashboard/helper/RecommenderHomeTileInfoHelper;", "homeTileInfoHelper", "Landroid/content/SharedPreferences;", "sharedPreferences", "maParkAppConfiguration", "Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;", "provideGetHomeTileRepository$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/helper/RecommenderHomeTileInfoHelper;Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroid/content/SharedPreferences;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;", "provideGetHomeTileRepository", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerResponse;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "mapper", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepository;", "provideMultiPassHomeBannerRepository$recommender_lib_release", "(Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerRepository;", "provideMultiPassHomeBannerRepository", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl;", "recommenderGenieNextPlanDashboardProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProvider;", "provideRecommenderGenieNextPlanDashboardProvider$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl;)Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProvider;", "provideRecommenderGenieNextPlanDashboardProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProviderImpl;", "recommenderGenieOfferCardProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProvider;", "provideRecommenderGenieOfferCardProvider$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProviderImpl;)Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProvider;", "provideRecommenderGenieOfferCardProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProviderImpl;", "recommenderPrePurchasePassBannerProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProvider;", "provideRecommenderPrePurchasePassBannerProvider$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProviderImpl;)Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProvider;", "provideRecommenderPrePurchasePassBannerProvider", "Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepositoryImpl;", "Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepository;", "provideRecommenderHomePremierBannerRepository$recommender_lib_release", "(Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepositoryImpl;)Lcom/disney/wdpro/recommender/domain/home_banner/premier/RecommenderHomePremierBannerRepository;", "provideRecommenderHomePremierBannerRepository", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProviderImpl;", "postPurchaseCardsModuleProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProvider;", "provideRecommenderPostPurchaseCardsModuleProvider$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProviderImpl;)Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProvider;", "provideRecommenderPostPurchaseCardsModuleProvider", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "provideLinkedGuestUtils$recommender_lib_release", "(Landroid/content/Context;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "provideLinkedGuestUtils", "Lcom/disney/wdpro/recommender/core/manager/FacilityManagerImpl;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "provideFacilityManager$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/recommender/core/manager/FacilityManagerImpl;)Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "provideFacilityManager", "Lcom/disney/wdpro/commons/deeplink/c0;", "provideDeepLinkNavigationProvider$recommender_lib_release", "(Landroid/content/Context;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)Lcom/disney/wdpro/commons/deeplink/c0;", "provideDeepLinkNavigationProvider", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "model", "Landroidx/lifecycle/r1;", "provideOnboardingViewModel$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)Landroidx/lifecycle/r1;", "provideOnboardingViewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "provideRecommenderSubMenuSharedViewModel$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;)Landroidx/lifecycle/r1;", "provideRecommenderSubMenuSharedViewModel", "picassoUtils", "Lcom/disney/wdpro/recommender/cms/database/RecommenderRepository;", "recommenderRepository", "provideRecommenderThemer$recommender_lib_release", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;Lcom/disney/wdpro/recommender/cms/database/RecommenderRepository;Lcom/disney/wdpro/service/business/DestinationCode;)Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "provideRecommenderThemer", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabSource;", "provideDayViewTabSource", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubTabSource;", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "providesRecommenderMapDetailsProvider", "(Landroid/content/Context;)Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", RecommenderConstants.PREFERENCES_DOCUMENT, "providesEncryptedSharedPreferences$recommender_lib_release", "(Landroid/content/SharedPreferences;)Landroid/content/SharedPreferences;", "providesEncryptedSharedPreferences", "Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCache;", "providesRecommenderOnboardingPassthroughParamsCache$recommender_lib_release", "(Landroid/content/SharedPreferences;)Lcom/disney/wdpro/recommender/core/RecommenderOnboardingPassthroughParamsCache;", "providesRecommenderOnboardingPassthroughParamsCache", "Lcom/disney/wdpro/recommender/core/manager/use_cases/WDWOnBoardingServiceCallUseCaseImpl;", "wdwUseCaseImpl", "Lcom/disney/wdpro/recommender/core/manager/use_cases/DLROnBoardingServiceCallUseCaseImpl;", "dlrUseCaseImpl", "Lcom/disney/wdpro/recommender/core/manager/use_cases/OnBoardingServiceCallUseCase;", "providesOnboardingServiceCallUseCase$recommender_lib_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/recommender/core/manager/use_cases/WDWOnBoardingServiceCallUseCaseImpl;Lcom/disney/wdpro/recommender/core/manager/use_cases/DLROnBoardingServiceCallUseCaseImpl;)Lcom/disney/wdpro/recommender/core/manager/use_cases/OnBoardingServiceCallUseCase;", "providesOnboardingServiceCallUseCase", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nRecommenderModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderModule.kt\ncom/disney/wdpro/recommender/core/di/RecommenderModule\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,590:1\n413#2:591\n1252#3,2:592\n1563#3:594\n1634#3,3:595\n1255#3:598\n*S KotlinDebug\n*F\n+ 1 RecommenderModule.kt\ncom/disney/wdpro/recommender/core/di/RecommenderModule\n*L\n492#1:591\n492#1:592,2\n493#1:594\n493#1:595,3\n492#1:598\n*E\n"})
public final class RecommenderModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$0(Context context, MAParkAppConfiguration mAParkAppConfiguration, Uri uri) {
        String string;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("merlinStep");
        String queryParameter2 = uri.getQueryParameter(QueryParametersConstants.QP_VERSION);
        String queryParameter3 = uri.getQueryParameter(QueryParametersConstants.QP_DAY_VIEW);
        Intent intentCreateIntent = RecommenderStackActivity.INSTANCE.createIntent(context);
        com.disney.wdpro.support.anim.c cVar = new com.disney.wdpro.support.anim.c();
        if (queryParameter != null) {
            intentCreateIntent.putExtra("merlinStep", Integer.parseInt(queryParameter));
        }
        if (queryParameter2 != null) {
            if (Integer.parseInt(queryParameter2) == 3) {
                String queryParameter4 = uri.getQueryParameter("isRopeDrop");
                Boolean boolValueOf = queryParameter4 != null ? Boolean.valueOf(Boolean.parseBoolean(queryParameter4)) : null;
                String queryParameter5 = uri.getQueryParameter(RecommenderConstants.DeepLinkParameters.EDIT_PREFERENCES);
                Boolean boolValueOf2 = queryParameter5 != null ? Boolean.valueOf(Boolean.parseBoolean(queryParameter5)) : null;
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(boolValueOf2, bool)) {
                    intentCreateIntent.putExtra(RecommenderConstants.DeepLinkParameters.EDIT_PREFERENCES, true);
                }
                boolean booleanQueryParameter = uri.getBooleanQueryParameter("hasOnboarded", false);
                boolean zIsWDW = mAParkAppConfiguration.isWDW();
                boolean booleanQueryParameter2 = uri.getBooleanQueryParameter(QueryParametersConstants.QP_SKIP_VQS, false);
                if (zIsWDW) {
                    booleanQueryParameter2 = true;
                }
                intentCreateIntent.putExtra(QueryParametersConstants.QP_SKIP_VQS, booleanQueryParameter2);
                intentCreateIntent.putExtra(QueryParametersConstants.QP_SKIP_EAS, zIsWDW ? true : uri.getBooleanQueryParameter(QueryParametersConstants.QP_SKIP_EAS, false));
                intentCreateIntent.putExtra("hasGeniePlus", uri.getBooleanQueryParameter("hasGeniePlus", false));
                intentCreateIntent.putExtra(QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE, uri.getBooleanQueryParameter(QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE, false));
                String queryParameter6 = uri.getQueryParameter("guestIds");
                String queryParameter7 = uri.getQueryParameter("hasGateClicked");
                intentCreateIntent.putExtra("guestIds", queryParameter6);
                if (Intrinsics.areEqual(boolValueOf, bool) && booleanQueryParameter) {
                    string = RecommenderEntryPoint.Onboarding_RopeDrop.toString();
                } else {
                    string = Intrinsics.areEqual(boolValueOf, Boolean.FALSE) ? RecommenderEntryPoint.Onboarding_PreArrival.toString() : RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.toString();
                }
                intentCreateIntent.putExtra(RecommenderConstants.ENTRY_POINT, string);
                if (queryParameter7 != null) {
                    intentCreateIntent.putExtra("hasGateClicked", queryParameter7);
                }
                String queryParameter8 = uri.getQueryParameter("parkId");
                if (queryParameter8 != null) {
                    intentCreateIntent.putExtra("parkId", queryParameter8);
                }
                String queryParameter9 = uri.getQueryParameter("date");
                if (queryParameter9 != null) {
                    intentCreateIntent.putExtra("date", queryParameter9);
                }
                String queryParameter10 = uri.getQueryParameter("guestType");
                if (queryParameter10 != null) {
                    intentCreateIntent.putExtra("guestType", queryParameter10);
                }
                String queryParameter11 = uri.getQueryParameter(QueryParametersConstants.QP_ITINERARY_ANALYTICS_ENTITLEMENTS);
                if (queryParameter11 != null) {
                    intentCreateIntent.putExtra(QueryParametersConstants.QP_ITINERARY_ANALYTICS_ENTITLEMENTS, queryParameter11);
                }
            } else {
                intentCreateIntent.putExtra(RecommenderConstants.ENTRY_POINT, RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.toString());
            }
        }
        if (queryParameter3 != null) {
            intentCreateIntent.putExtra(QueryParametersConstants.QP_DAY_VIEW, queryParameter3);
        }
        IntentNavigationEntry.b bVarQ = new IntentNavigationEntry.b(intentCreateIntent).w(com.disney.wdpro.aligator.d.STACK).withAnimations(cVar).v(RecommenderConstants.RECOMMENDER_ONBOARDING_REQUEST).o().q();
        if (queryParameter2 == null) {
            bVarQ.withLoginCheck();
        }
        return bVarQ.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$1(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intentCreateIntent = RecommenderStackActivity.INSTANCE.createIntent(context);
        String queryParameter = uri.getQueryParameter("parkId");
        if (queryParameter != null) {
            intentCreateIntent.putExtra("parkId", queryParameter);
        }
        String queryParameter2 = uri.getQueryParameter("date");
        if (queryParameter2 != null) {
            intentCreateIntent.putExtra("date", queryParameter2);
        }
        intentCreateIntent.putExtra(RecommenderConstants.ENTRY_POINT, RecommenderEntryPoint.Preferences.toString());
        return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().w(com.disney.wdpro.aligator.d.STACK).v(RecommenderConstants.RECOMMENDER_PREFERENCES_REQUEST).m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$2(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intentCreateIntent = RecommenderStackActivity.INSTANCE.createIntent(context);
        String queryParameter = uri.getQueryParameter("guestType");
        String queryParameter2 = uri.getQueryParameter(QueryParametersConstants.QP_RESORT_GUEST_TYPE);
        String queryParameter3 = uri.getQueryParameter("guestIds");
        String queryParameter4 = uri.getQueryParameter(QueryParametersConstants.QP_IS_PRE_ARRIVAL);
        boolean z = queryParameter4 != null ? Boolean.parseBoolean(queryParameter4) : false;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("hasOnboarded", false);
        if (!z) {
            intentCreateIntent.putExtra(QueryParametersConstants.QP_SKIP_HOW_TO_PURCHASE_SETUP, true);
        }
        intentCreateIntent.putExtra("guestType", queryParameter);
        intentCreateIntent.putExtra(QueryParametersConstants.QP_RESORT_GUEST_TYPE, queryParameter2);
        intentCreateIntent.putExtra("guestIds", queryParameter3);
        intentCreateIntent.putExtra("hasOnboarded", booleanQueryParameter);
        String queryParameter5 = uri.getQueryParameter("parkId");
        if (queryParameter5 != null) {
            intentCreateIntent.putExtra("parkId", queryParameter5);
        }
        String queryParameter6 = uri.getQueryParameter("date");
        if (queryParameter6 != null) {
            intentCreateIntent.putExtra("date", queryParameter6);
        }
        String queryParameter7 = uri.getQueryParameter("confirmationNumber");
        if (queryParameter7 != null) {
            intentCreateIntent.putExtra("confirmationNumber", queryParameter7);
        }
        String queryParameter8 = uri.getQueryParameter("hasGateClicked");
        if (queryParameter8 != null) {
            intentCreateIntent.putExtra("hasGateClicked", queryParameter8);
        }
        String queryParameter9 = uri.getQueryParameter(QueryParametersConstants.QP_GENIE_PLUS_PRICE);
        if (queryParameter9 != null) {
            intentCreateIntent.putExtra(QueryParametersConstants.QP_GENIE_PLUS_PRICE, Float.parseFloat(queryParameter9));
        }
        String queryParameter10 = uri.getQueryParameter(QueryParametersConstants.QP_ITINERARY_ANALYTICS_ENTITLEMENTS);
        if (queryParameter10 != null) {
            intentCreateIntent.putExtra(QueryParametersConstants.QP_ITINERARY_ANALYTICS_ENTITLEMENTS, queryParameter10);
        }
        intentCreateIntent.putExtra(RecommenderConstants.ENTRY_POINT, RecommenderEntryPoint.GeniePlusStandalone.toString());
        return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().w(com.disney.wdpro.aligator.d.STACK).v(RecommenderConstants.RECOMMENDER_GENIE_PLUS_STANDALONE_REQUEST).m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinkNavigationProvider$lambda$3(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intentCreateIntent = RecommenderStackActivity.INSTANCE.createIntent(context);
        String queryParameter = uri.getQueryParameter("date");
        if (queryParameter != null) {
            intentCreateIntent.putExtra("date", queryParameter);
        }
        String queryParameter2 = uri.getQueryParameter("parkId");
        if (queryParameter2 != null) {
            intentCreateIntent.putExtra("parkId", queryParameter2);
        }
        String queryParameter3 = uri.getQueryParameter(RecommenderConstants.DeepLinkParameters.PARK_HOPPING_TIMES);
        if (queryParameter3 != null) {
            Object objFromJson = GsonInstrumentation.fromJson(new Gson(), queryParameter3, new HashMap().getClass());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            HashMap map = new HashMap();
            for (Map.Entry entry : ((HashMap) objFromJson).entrySet()) {
                Object key = entry.getKey();
                Iterable<Double> iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                for (Double d : iterable) {
                    arrayList.add(d != null ? Long.valueOf(MathKt.roundToLong(d.doubleValue())) : null);
                }
                map.put(key, CollectionsKt.toList(arrayList));
            }
            intentCreateIntent.putExtra(RecommenderConstants.DeepLinkParameters.PARK_HOPPING_TIMES, map);
        }
        intentCreateIntent.putExtra("hasOnboarded", true);
        intentCreateIntent.putExtra(QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE, true);
        intentCreateIntent.putExtra(RecommenderConstants.ENTRY_POINT, RecommenderEntryPoint.Onboarding_ParkHopper.toString());
        return new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().w(com.disney.wdpro.aligator.d.STACK).v(RecommenderConstants.RECOMMENDER_PARKHOPPER_REQUEST).m();
    }

    @NotNull
    public final OrionHubTabSource provideDayViewTabSource() {
        return new OrionHubTabSource() { // from class: com.disney.wdpro.recommender.core.di.RecommenderModule.provideDayViewTabSource.1
            public Fragment createFragment() {
                return new ItineraryFragment();
            }

            public OrionHubTabType getType() {
                return OrionHubTabType.DAY_VIEW;
            }
        };
    }

    @Singleton
    @NotNull
    public final c0 provideDeepLinkNavigationProvider$recommender_lib_release(@NotNull final Context context, @NotNull final MAParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(QueryParametersConstants.QP_PATH_MERLIN_ONBOARDING, new Function1() { // from class: com.disney.wdpro.recommender.core.di.a
            public final Object invoke(Object obj) {
                return RecommenderModule.provideDeepLinkNavigationProvider$lambda$0(context, parkAppConfiguration, (Uri) obj);
            }
        });
        bVar.register(QueryParametersConstants.QP_MERLIN_PREFERENCES, new Function1() { // from class: com.disney.wdpro.recommender.core.di.b
            public final Object invoke(Object obj) {
                return RecommenderModule.provideDeepLinkNavigationProvider$lambda$1(context, (Uri) obj);
            }
        });
        bVar.register(QueryParametersConstants.QP_GENIE_PLUS_STANDALONE, new Function1() { // from class: com.disney.wdpro.recommender.core.di.c
            public final Object invoke(Object obj) {
                return RecommenderModule.provideDeepLinkNavigationProvider$lambda$2(context, (Uri) obj);
            }
        });
        bVar.register(QueryParametersConstants.QP_PARK_HOPPER, new Function1() { // from class: com.disney.wdpro.recommender.core.di.d
            public final Object invoke(Object obj) {
                return RecommenderModule.provideDeepLinkNavigationProvider$lambda$3(context, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    @NotNull
    public final FacilityManager provideFacilityManager$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull FacilityManagerImpl facilityManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
        Object objCreateProxy = proxyFactory.createProxy(facilityManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (FacilityManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final RecommenderGetHomeTileRepository provideGetHomeTileRepository$recommender_lib_release(@NotNull RecommenderHomeTileInfoHelper homeTileInfoHelper, @NotNull RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, @NotNull AuthenticationManager authenticationManager, @NotNull SharedPreferences sharedPreferences, @NotNull MAParkAppConfiguration maParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(homeTileInfoHelper, "homeTileInfoHelper");
        Intrinsics.checkNotNullParameter(recommenderGenieVASServiceApi, "recommenderGenieVASServiceApi");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(maParkAppConfiguration, "maParkAppConfiguration");
        return maParkAppConfiguration.isWDW() ? new WDWRecommenderGetHomeTileRepositoryImpl(homeTileInfoHelper, recommenderGenieVASServiceApi, authenticationManager, sharedPreferences) : new DLRRecommenderGetHomeTileRepositoryImpl(homeTileInfoHelper, recommenderGenieVASServiceApi, authenticationManager, sharedPreferences);
    }

    @Singleton
    @NotNull
    public final KaleidoscopeProvider provideKaleidoscopeProvider$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull KaleidoscopeNetworkProvider impl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Object objCreateProxy = proxyFactory.createProxy(impl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (KaleidoscopeProvider) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final LinkedGuestUtils provideLinkedGuestUtils$recommender_lib_release(@NotNull Context context, @NotNull DestinationCode destinationCode, @NotNull RecommenderThemer themer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(themer, "themer");
        return new LinkedGuestUtils(context, destinationCode, themer);
    }

    @GenieVASServiceHeaderProvider
    @NotNull
    public final MAHeaderProvider provideMAHeaderProvider$recommender_lib_release(@NotNull final AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new RecommenderMAHeaderProvider(new Function0() { // from class: com.disney.wdpro.recommender.core.di.e
            public final Object invoke() {
                return authenticationManager.getUserSwid();
            }
        });
    }

    @Singleton
    @NotNull
    public final RecommenderMultiPassHomeBannerRepository provideMultiPassHomeBannerRepository$recommender_lib_release(@NotNull RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, @NotNull o crashHelper, @NotNull ModelMapper<GetMultiPassHomeBannerResponse, RecommenderMultiPassHomeBannerDisplayData> mapper) {
        Intrinsics.checkNotNullParameter(recommenderGenieVASServiceApi, "recommenderGenieVASServiceApi");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new RecommenderMultiPassHomeBannerRepositoryImpl(recommenderGenieVASServiceApi, crashHelper, mapper);
    }

    @Named("view_models")
    @NotNull
    public final r1 provideOnboardingViewModel$recommender_lib_release(@NotNull OldOnboardingViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Singleton
    @NotNull
    public final RecommenderServiceApi provideRecommenderApi$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull RecommenderServiceApiImpl recommenderServiceApi) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(recommenderServiceApi, "recommenderServiceApi");
        Object objCreateProxy = proxyFactory.createProxy(recommenderServiceApi);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RecommenderServiceApi) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final RecommenderGenieNextPlanDashboardProvider provideRecommenderGenieNextPlanDashboardProvider$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProvider) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(recommenderGenieNextPlanDashboardProvider, "recommenderGenieNextPlanDashboardProvider");
        Object objCreateProxy = proxyFactory.createProxy(recommenderGenieNextPlanDashboardProvider);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RecommenderGenieNextPlanDashboardProvider) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final RecommenderCanAddTSRToDashboardUseCase provideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_release(@NotNull x time, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new RecommenderCanAddTSRToDashboardUseCaseImpl(time, crashHelper);
    }

    @Singleton
    @NotNull
    public final RecommenderGenieOfferCardProvider provideRecommenderGenieOfferCardProvider$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProvider) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(recommenderGenieOfferCardProvider, "recommenderGenieOfferCardProvider");
        Object objCreateProxy = proxyFactory.createProxy(recommenderGenieOfferCardProvider);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RecommenderGenieOfferCardProvider) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final RecommenderGenieVASServiceApi provideRecommenderGenieVASServiceApi$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull RecommenderGenieVASServiceApiImpl recommenderGenieVASServiceApi) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(recommenderGenieVASServiceApi, "recommenderGenieVASServiceApi");
        Object objCreateProxy = proxyFactory.createProxy(recommenderGenieVASServiceApi);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RecommenderGenieVASServiceApi) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final RecommenderHomePremierBannerRepository provideRecommenderHomePremierBannerRepository$recommender_lib_release(@NotNull RecommenderHomePremierBannerRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final PicassoUtils provideRecommenderPicassoUtils$recommender_lib_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PicassoUtils(context);
    }

    @Singleton
    @NotNull
    public final RecommenderPostPurchaseCardsModuleProvider provideRecommenderPostPurchaseCardsModuleProvider$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull RecommenderPostPurchaseCardsModuleProviderImpl postPurchaseCardsModuleProvider) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(postPurchaseCardsModuleProvider, "postPurchaseCardsModuleProvider");
        Object objCreateProxy = proxyFactory.createProxy(postPurchaseCardsModuleProvider);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RecommenderPostPurchaseCardsModuleProvider) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final RecommenderPrePurchasePassBannerProvider provideRecommenderPrePurchasePassBannerProvider$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull RecommenderPrePurchasePassBannerProviderImpl recommenderPrePurchasePassBannerProvider) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(recommenderPrePurchasePassBannerProvider, "recommenderPrePurchasePassBannerProvider");
        Object objCreateProxy = proxyFactory.createProxy(recommenderPrePurchasePassBannerProvider);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RecommenderPrePurchasePassBannerProvider) objCreateProxy;
    }

    @Singleton
    @Named("view_models")
    @NotNull
    public final r1 provideRecommenderSubMenuSharedViewModel$recommender_lib_release(@NotNull RecommenderSubMenuSharedViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Singleton
    @NotNull
    public final RecommenderThemer provideRecommenderThemer$recommender_lib_release(@NotNull Context context, @NotNull PicassoUtils picassoUtils, @NotNull RecommenderRepository recommenderRepository, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(recommenderRepository, "recommenderRepository");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        return new RecommenderThemer(context, recommenderRepository, picassoUtils, destinationCode);
    }

    @Singleton
    @NotNull
    public final RecommenderVirtualQueueDashboardProvider provideRecommenderVirtualQueueDashboardProvider$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull RecommenderVirtualQueueDashboardProviderImpl recommenderVirtualQueueDashboardProvider) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(recommenderVirtualQueueDashboardProvider, "recommenderVirtualQueueDashboardProvider");
        Object objCreateProxy = proxyFactory.createProxy(recommenderVirtualQueueDashboardProvider);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RecommenderVirtualQueueDashboardProvider) objCreateProxy;
    }

    @Named("disney_shared_prefs")
    @NotNull
    public final SharedPreferences providesEncryptedSharedPreferences$recommender_lib_release(@NotNull SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, RecommenderConstants.PREFERENCES_DOCUMENT);
        return preferences;
    }

    @Singleton
    @RecommenderExpDocumentId
    @NotNull
    public final String providesExpContentId$recommender_lib_release(@NotNull MAParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return parkAppConfiguration.isDLR() ? RecommenderConstants.INSTANCE.getDEFAULT_EXP_CONTENT_ID_DLR() : RecommenderConstants.INSTANCE.getDEFAULT_EXP_CONTENT_ID_WDW();
    }

    @Singleton
    @RecommenderCBChannel
    @NotNull
    public final String providesMerlinContentId$recommender_lib_release(@NotNull n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return Intrinsics.areEqual(parkAppConfiguration.h(), DestinationCode.DLR.getDestinationCode()) ? RecommenderConstants.INSTANCE.getDEFAULT_MERLIN_CONTENT_ID_DLR() : RecommenderConstants.INSTANCE.getDEFAULT_MERLIN_CONTENT_ID_WDW();
    }

    @Singleton
    @RecommenderMobileMADocumentId
    @NotNull
    public final String providesMobileMADocumentId$recommender_lib_release(@NotNull MAParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return parkAppConfiguration.isDLR() ? RecommenderConstants.INSTANCE.getDEFAULT_MOBILE_MA_CONTENT_ID_DLR() : RecommenderConstants.INSTANCE.getDEFAULT_MOBILE_MA_CONTENT_ID_WDW();
    }

    @NotNull
    public final OnBoardingServiceCallUseCase providesOnboardingServiceCallUseCase$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull MAParkAppConfiguration parkAppConfiguration, @NotNull WDWOnBoardingServiceCallUseCaseImpl wdwUseCaseImpl, @NotNull DLROnBoardingServiceCallUseCaseImpl dlrUseCaseImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(wdwUseCaseImpl, "wdwUseCaseImpl");
        Intrinsics.checkNotNullParameter(dlrUseCaseImpl, "dlrUseCaseImpl");
        if (parkAppConfiguration.isWDW()) {
            Object objCreateProxy = proxyFactory.createProxy(wdwUseCaseImpl);
            Intrinsics.checkNotNull(objCreateProxy);
            return (OnBoardingServiceCallUseCase) objCreateProxy;
        }
        Object objCreateProxy2 = proxyFactory.createProxy(dlrUseCaseImpl);
        Intrinsics.checkNotNull(objCreateProxy2);
        return (OnBoardingServiceCallUseCase) objCreateProxy2;
    }

    @Singleton
    @NotNull
    public final RecommenderMapDetailsProvider providesRecommenderMapDetailsProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RecommenderMapDetailsProviderImpl(context);
    }

    @NotNull
    public final RecommenderOnboardingPassthroughParamsCache providesRecommenderOnboardingPassthroughParamsCache$recommender_lib_release(@NotNull SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, RecommenderConstants.PREFERENCES_DOCUMENT);
        return new RecommenderOnboardingPassthroughParamsCacheImpl(preferences);
    }
}
