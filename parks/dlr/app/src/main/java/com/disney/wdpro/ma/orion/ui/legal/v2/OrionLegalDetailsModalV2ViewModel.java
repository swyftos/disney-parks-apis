package com.disney.wdpro.ma.orion.ui.legal.v2;

import androidx.compose.ui.graphics.i0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.Visibility;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalPolicyContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionLegalPolicyContentV2;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalPolicyUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessage;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository;
import com.disney.wdpro.ma.orion.ui.legal.analytics.OrionLegalDetailsAnalyticsHelper;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import j3.g3;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001BBU\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u001d\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010\"\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b\"\u0010#J?\u0010&\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b(\u0010)J%\u0010+\u001a\u00020*2\u0006\u0010 \u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020-H\u0007¢\u0006\u0004\b0\u0010/J\u001b\u00102\u001a\u0004\u0018\u00010$2\b\u00101\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00107R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00107R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00108R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00109R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010:R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020!0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020!0>8F¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;", "errorMessageContentRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentV2;", "screenContentRepositoryV2", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewItemsFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewItemsFactory;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/analytics/o;)V", "", OrionDeepLinkConstants.POLICY_TYPE_KEY, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", ServicesConstants.PRODUCT_TYPE, "purchasedProductTypeName", "Lkotlin/Function0;", "", "onModalDismissed", "initialize", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;", "loadingErrorMessage", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState;", "createStateScreenContentRepositoryV1", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "purchasedProductType", "createStateScreenContentRepositoryV2", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState;", "trackStateScreenLoad", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;)V", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState$Error;", "getErrorState", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState$Error;", "Lj3/g3;", "getBannerTitleTextStyle", "()Lj3/g3;", "getBannerMessageTextStyle", "productTypeName", "getPurchasedProductType", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewItemsFactory;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/analytics/o;", "Lzm0/d0;", "_uiStateFlow", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "uiStateFlow", "OrionLegalDetailsScreenState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionLegalDetailsModalV2ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLegalDetailsModalV2ViewModel.kt\ncom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,272:1\n27#2,5:273\n*S KotlinDebug\n*F\n+ 1 OrionLegalDetailsModalV2ViewModel.kt\ncom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel\n*L\n261#1:273,5\n*E\n"})
public final class OrionLegalDetailsModalV2ViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<OrionLegalDetailsScreenState> _uiStateFlow;

    @NotNull
    private final OrionLegalDetailsAnalyticsHelper analyticsHelper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionErrorMessageContentRepository errorMessageContentRepository;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final OrionScreenContentRepository<OrionLegalDetailsScreenContent> screenContentRepository;

    @NotNull
    private final OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2> screenContentRepositoryV2;

    @NotNull
    private final x time;

    @NotNull
    private final OrionLegalDetailsModalV2ViewItemsFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState;", "", "<init>", "()V", "ContentRetrieved", "Nothing", "Error", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState$ContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState$Error;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState$Nothing;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionLegalDetailsScreenState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState$ContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState;", "screenContent", "Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ContentRetrieved extends OrionLegalDetailsScreenState {
            public static final int $stable = OrionLegalPolicyUiModel.$stable;

            @NotNull
            private final OrionLegalPolicyUiModel screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentRetrieved(@NotNull OrionLegalPolicyUiModel orionLegalPolicyUiModel) {
                super(null);
                Intrinsics.checkNotNullParameter(orionLegalPolicyUiModel, "screenContent");
                this.screenContent = orionLegalPolicyUiModel;
            }

            public static /* synthetic */ ContentRetrieved copy$default(ContentRetrieved contentRetrieved, OrionLegalPolicyUiModel orionLegalPolicyUiModel, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionLegalPolicyUiModel = contentRetrieved.screenContent;
                }
                return contentRetrieved.copy(orionLegalPolicyUiModel);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionLegalPolicyUiModel getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final ContentRetrieved copy(@NotNull OrionLegalPolicyUiModel screenContent) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                return new ContentRetrieved(screenContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ContentRetrieved) && Intrinsics.areEqual(this.screenContent, ((ContentRetrieved) other).screenContent);
            }

            @NotNull
            public final OrionLegalPolicyUiModel getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return this.screenContent.hashCode();
            }

            @NotNull
            public String toString() {
                return "ContentRetrieved(screenContent=" + this.screenContent + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState$Error;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState;", "bannerConfig", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;)V", "getBannerConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends OrionLegalDetailsScreenState {
            public static final int $stable = MABannerConfig.$stable;

            @NotNull
            private final MABannerConfig bannerConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull MABannerConfig mABannerConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
                this.bannerConfig = mABannerConfig;
            }

            public static /* synthetic */ Error copy$default(Error error, MABannerConfig mABannerConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    mABannerConfig = error.bannerConfig;
                }
                return error.copy(mABannerConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            @NotNull
            public final Error copy(@NotNull MABannerConfig bannerConfig) {
                Intrinsics.checkNotNullParameter(bannerConfig, "bannerConfig");
                return new Error(bannerConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.bannerConfig, ((Error) other).bannerConfig);
            }

            @NotNull
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            public int hashCode() {
                return this.bannerConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(bannerConfig=" + this.bannerConfig + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState$Nothing;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Nothing extends OrionLegalDetailsScreenState {
            public static final int $stable = 0;

            @NotNull
            public static final Nothing INSTANCE = new Nothing();

            private Nothing() {
                super(null);
            }
        }

        public /* synthetic */ OrionLegalDetailsScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrionLegalDetailsScreenState() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlanningOrderProductDomainModel.ProductType.values().length];
            try {
                iArr[PlanningOrderProductDomainModel.ProductType.ULTIMATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlanningOrderProductDomainModel.ProductType.MULTI_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlanningOrderProductDomainModel.ProductType.INDIVIDUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionLegalDetailsModalV2ViewModel(@NotNull OrionLegalDetailsAnalyticsHelper orionLegalDetailsAnalyticsHelper, @NotNull x xVar, @NotNull OrionErrorMessageContentRepository orionErrorMessageContentRepository, @NotNull OrionScreenContentRepository<OrionGenieLegalDetailsScreenContentV2> orionScreenContentRepository, @NotNull OrionScreenContentRepository<OrionLegalDetailsScreenContent> orionScreenContentRepository2, @NotNull OrionLegalDetailsModalV2ViewItemsFactory orionLegalDetailsModalV2ViewItemsFactory, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionLegalDetailsAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionErrorMessageContentRepository, "errorMessageContentRepository");
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "screenContentRepositoryV2");
        Intrinsics.checkNotNullParameter(orionScreenContentRepository2, "screenContentRepository");
        Intrinsics.checkNotNullParameter(orionLegalDetailsModalV2ViewItemsFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.analyticsHelper = orionLegalDetailsAnalyticsHelper;
        this.time = xVar;
        this.errorMessageContentRepository = orionErrorMessageContentRepository;
        this.screenContentRepositoryV2 = orionScreenContentRepository;
        this.screenContentRepository = orionScreenContentRepository2;
        this.viewItemsFactory = orionLegalDetailsModalV2ViewItemsFactory;
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.crashHelper = oVar;
        this._uiStateFlow = s0.a(OrionLegalDetailsScreenState.Nothing.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getErrorState$lambda$0(OrionLegalDetailsModalV2ViewModel orionLegalDetailsModalV2ViewModel, Function0 function0) {
        i.d(s1.a(orionLegalDetailsModalV2ViewModel), (CoroutineContext) null, (r0) null, new OrionLegalDetailsModalV2ViewModel$getErrorState$1$1(function0, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final OrionLegalDetailsScreenState createStateScreenContentRepositoryV1(@NotNull String policyType, @NotNull OrionAnalyticsProductType productType, @NotNull OrionErrorMessage loadingErrorMessage, @NotNull Function0<Unit> onModalDismissed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(policyType, OrionDeepLinkConstants.POLICY_TYPE_KEY);
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(loadingErrorMessage, "loadingErrorMessage");
        Intrinsics.checkNotNullParameter(onModalDismissed, "onModalDismissed");
        Result.Success screenContent = this.screenContentRepository.getScreenContent();
        if (!(screenContent instanceof Result.Success)) {
            if (screenContent instanceof Result.Failure) {
                return getErrorState(loadingErrorMessage, onModalDismissed);
            }
            throw new NoWhenBranchMatchedException();
        }
        OrionLegalPolicyContent orionLegalPolicyContent = (OrionLegalPolicyContent) ((OrionLegalDetailsScreenContent) screenContent.getData()).getLegalPolicies().get(policyType);
        if (orionLegalPolicyContent == null) {
            return getErrorState(loadingErrorMessage, onModalDismissed);
        }
        trackStateScreenLoad(policyType, productType);
        return new OrionLegalDetailsScreenState.ContentRetrieved(this.viewItemsFactory.createViewStateV1(orionLegalPolicyContent));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final OrionLegalDetailsScreenState createStateScreenContentRepositoryV2(@NotNull String policyType, @Nullable PlanningOrderProductDomainModel.ProductType purchasedProductType, @NotNull OrionAnalyticsProductType productType, @NotNull OrionErrorMessage loadingErrorMessage, @NotNull Function0<Unit> onModalDismissed) throws NoWhenBranchMatchedException {
        OrionLegalPolicyContentV2 preArrivalSinglePassPolicyContent;
        Intrinsics.checkNotNullParameter(policyType, OrionDeepLinkConstants.POLICY_TYPE_KEY);
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(loadingErrorMessage, "loadingErrorMessage");
        Intrinsics.checkNotNullParameter(onModalDismissed, "onModalDismissed");
        Result.Success screenContent = this.screenContentRepositoryV2.getScreenContent();
        if (!(screenContent instanceof Result.Success)) {
            if (screenContent instanceof Result.Failure) {
                return getErrorState(loadingErrorMessage, onModalDismissed);
            }
            throw new NoWhenBranchMatchedException();
        }
        int i = purchasedProductType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[purchasedProductType.ordinal()];
        if (i == 1) {
            preArrivalSinglePassPolicyContent = (OrionLegalPolicyContentV2) ((OrionGenieLegalDetailsScreenContentV2) screenContent.getData()).getPremierLegalPolicies().get(policyType);
        } else if (i != 2) {
            preArrivalSinglePassPolicyContent = i != 3 ? (OrionLegalPolicyContentV2) ((OrionGenieLegalDetailsScreenContentV2) screenContent.getData()).getLegalPolicies().get(policyType) : ((OrionGenieLegalDetailsScreenContentV2) screenContent.getData()).getPreArrivalSinglePassPolicyContent();
        } else {
            preArrivalSinglePassPolicyContent = (OrionLegalPolicyContentV2) ((OrionGenieLegalDetailsScreenContentV2) screenContent.getData()).getPreArrivalLegalPolicies().get(policyType);
        }
        if (preArrivalSinglePassPolicyContent == null || preArrivalSinglePassPolicyContent.isTitleEmpty()) {
            return getErrorState(loadingErrorMessage, onModalDismissed);
        }
        if (purchasedProductType != PlanningOrderProductDomainModel.ProductType.ULTIMATE) {
            trackStateScreenLoad(policyType, productType);
        }
        return new OrionLegalDetailsScreenState.ContentRetrieved(OrionLegalDetailsModalV2ViewItemsFactory.createViewStateV2$default(this.viewItemsFactory, null, preArrivalSinglePassPolicyContent, 1, null));
    }

    @NotNull
    public final g3 getBannerMessageTextStyle() {
        return MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, i0.b.k(), (m) null, 24, 8, (Object) null);
    }

    @NotNull
    public final g3 getBannerTitleTextStyle() {
        return MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, i0.b.k(), (m) null, 24, 8, (Object) null);
    }

    @NotNull
    public final OrionLegalDetailsScreenState.Error getErrorState(@NotNull OrionErrorMessage loadingErrorMessage, @NotNull final Function0<Unit> onModalDismissed) {
        Intrinsics.checkNotNullParameter(loadingErrorMessage, "loadingErrorMessage");
        Intrinsics.checkNotNullParameter(onModalDismissed, "onModalDismissed");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(loadingErrorMessage.getTitle(), loadingErrorMessage.getTitle());
        g3 bannerTitleTextStyle = getBannerTitleTextStyle();
        j.a aVar = j.b;
        return new OrionLegalDetailsScreenState.Error(new MABannerConfig.BannerMessageWithCloseORRetry(new MATextStyleConfig(accessibilityText, aVar.f(), bannerTitleTextStyle, (MAPadding) null, 8, (DefaultConstructorMarker) null), new MATextStyleConfig(companion.toAccessibilityText(loadingErrorMessage.getMessage(), loadingErrorMessage.getMessage()), aVar.f(), getBannerMessageTextStyle(), (MAPadding) null, 8, (DefaultConstructorMarker) null), new Visibility(true), false, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.legal.v2.c
            public final Object invoke() {
                return OrionLegalDetailsModalV2ViewModel.getErrorState$lambda$0(this.a, onModalDismissed);
            }
        }, (Function0) null, onModalDismissed, 40, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final PlanningOrderProductDomainModel.ProductType getPurchasedProductType(@Nullable String productTypeName) throws NoWhenBranchMatchedException {
        Result.Success failure;
        o oVar = this.crashHelper;
        if (productTypeName == null) {
            productTypeName = "";
        }
        try {
            failure = new Result.Success(PlanningOrderProductDomainModel.ProductType.valueOf(productTypeName));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        if (failure instanceof Result.Success) {
            return (PlanningOrderProductDomainModel.ProductType) failure.getData();
        }
        if (failure instanceof Result.Failure) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final StateFlow<OrionLegalDetailsScreenState> getUiStateFlow() {
        return k.c(this._uiStateFlow);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0 A[PHI: r1 r6
  0x00a0: PHI (r1v8 com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2ViewModel) = 
  (r1v1 com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2ViewModel)
  (r1v2 com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2ViewModel)
  (r1v9 com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2ViewModel)
 binds: [B:40:0x009e, B:37:0x0091, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r6v6 kotlin.jvm.functions.Function0<kotlin.Unit>) = 
  (r6v1 kotlin.jvm.functions.Function0<kotlin.Unit>)
  (r6v2 kotlin.jvm.functions.Function0<kotlin.Unit>)
  (r6v7 kotlin.jvm.functions.Function0<kotlin.Unit>)
 binds: [B:40:0x009e, B:37:0x0091, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5 A[PHI: r1 r2 r6
  0x00a5: PHI (r1v3 com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2ViewModel) = 
  (r1v1 com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2ViewModel)
  (r1v2 com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2ViewModel)
  (r1v4 com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2ViewModel)
 binds: [B:40:0x009e, B:37:0x0091, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v1 java.lang.String), (r2v3 java.lang.String) binds: [B:40:0x009e, B:37:0x0091, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r6v3 kotlin.jvm.functions.Function0<kotlin.Unit>) = 
  (r6v1 kotlin.jvm.functions.Function0<kotlin.Unit>)
  (r6v2 kotlin.jvm.functions.Function0<kotlin.Unit>)
  (r6v4 kotlin.jvm.functions.Function0<kotlin.Unit>)
 binds: [B:40:0x009e, B:37:0x0091, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r8.equals("EPCOT") == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        r1 = r7;
        r2 = r8;
        r6 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (r8.equals("MULTIPLE_PARKS") == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r8.equals("MAGIC_KINGDOM") == false) goto L9;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0024. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initialize(@Nullable String policyType, @NotNull OrionAnalyticsProductType productType, @Nullable String purchasedProductTypeName, @NotNull Function0<Unit> onModalDismissed) {
        OrionLegalDetailsModalV2ViewModel orionLegalDetailsModalV2ViewModel;
        String str;
        Function0<Unit> function0;
        OrionLegalDetailsScreenState orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2;
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(onModalDismissed, "onModalDismissed");
        PlanningOrderProductDomainModel.ProductType purchasedProductType = getPurchasedProductType(purchasedProductTypeName);
        OrionErrorMessage generalErrorContent = this.errorMessageContentRepository.getGeneralErrorContent();
        if (policyType == null || policyType.length() == 0) {
            this._uiStateFlow.setValue(getErrorState(generalErrorContent, onModalDismissed));
            return;
        }
        switch (policyType.hashCode()) {
            case -1904863459:
                orionLegalDetailsModalV2ViewModel = this;
                str = policyType;
                function0 = onModalDismissed;
                if (!str.equals("HOLLYWOOD_STUDIOS")) {
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.getErrorState(generalErrorContent, function0);
                } else {
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.createStateScreenContentRepositoryV2(str, purchasedProductType, productType, generalErrorContent, function0);
                }
                break;
            case -1750726936:
                orionLegalDetailsModalV2ViewModel = this;
                str = policyType;
                function0 = onModalDismissed;
                if (!str.equals("ANIMAL_KINGDOM")) {
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.getErrorState(generalErrorContent, function0);
                } else {
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.createStateScreenContentRepositoryV2(str, purchasedProductType, productType, generalErrorContent, function0);
                }
                break;
            case -1099914293:
                if (!policyType.equals("GENIE_PLUS_OVERVIEW")) {
                    orionLegalDetailsModalV2ViewModel = this;
                    function0 = onModalDismissed;
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.getErrorState(generalErrorContent, function0);
                } else if (this.parkAppConfiguration.isDLR()) {
                    orionLegalDetailsModalV2ViewModel = this;
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.createStateScreenContentRepositoryV2(policyType, purchasedProductType, productType, generalErrorContent, onModalDismissed);
                } else {
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = createStateScreenContentRepositoryV1(policyType, productType, generalErrorContent, onModalDismissed);
                    orionLegalDetailsModalV2ViewModel = this;
                }
                break;
            case -298746451:
                if (!policyType.equals("GENIE_PLUS")) {
                    orionLegalDetailsModalV2ViewModel = this;
                    function0 = onModalDismissed;
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.getErrorState(generalErrorContent, function0);
                } else if (this.parkAppConfiguration.isDLR()) {
                    orionLegalDetailsModalV2ViewModel = this;
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.createStateScreenContentRepositoryV2(policyType, purchasedProductType, productType, generalErrorContent, onModalDismissed);
                } else {
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = createStateScreenContentRepositoryV1(policyType, productType, generalErrorContent, onModalDismissed);
                    orionLegalDetailsModalV2ViewModel = this;
                }
                break;
            case 2160633:
                if (!policyType.equals("FLEX")) {
                    orionLegalDetailsModalV2ViewModel = this;
                    function0 = onModalDismissed;
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.getErrorState(generalErrorContent, function0);
                } else if (this.parkAppConfiguration.isDLR()) {
                    orionLegalDetailsModalV2ViewModel = this;
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.createStateScreenContentRepositoryV2(policyType, purchasedProductType, productType, generalErrorContent, onModalDismissed);
                } else {
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = createStateScreenContentRepositoryV1(policyType, productType, generalErrorContent, onModalDismissed);
                    orionLegalDetailsModalV2ViewModel = this;
                }
                break;
            case 13440377:
                break;
            case 47992506:
                break;
            case 66173149:
                break;
            case 438800025:
                if (!policyType.equals("INDIVIDUAL")) {
                    orionLegalDetailsModalV2ViewModel = this;
                    function0 = onModalDismissed;
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.getErrorState(generalErrorContent, function0);
                } else if (this.parkAppConfiguration.isDLR()) {
                    orionLegalDetailsModalV2ViewModel = this;
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.createStateScreenContentRepositoryV2(policyType, purchasedProductType, productType, generalErrorContent, onModalDismissed);
                } else {
                    orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = createStateScreenContentRepositoryV1(policyType, productType, generalErrorContent, onModalDismissed);
                    orionLegalDetailsModalV2ViewModel = this;
                }
                break;
            default:
                orionLegalDetailsModalV2ViewModel = this;
                function0 = onModalDismissed;
                orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2 = orionLegalDetailsModalV2ViewModel.getErrorState(generalErrorContent, function0);
                break;
        }
        orionLegalDetailsModalV2ViewModel._uiStateFlow.setValue(orionLegalDetailsScreenStateCreateStateScreenContentRepositoryV2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackStateScreenLoad(@NotNull String policyType, @NotNull OrionAnalyticsProductType productType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(policyType, OrionDeepLinkConstants.POLICY_TYPE_KEY);
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        this.analyticsHelper.trackStateScreenLoad(TimeExtensionsKt.toLocalDate(this.time), policyType, productType);
    }
}
