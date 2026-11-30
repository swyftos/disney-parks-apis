package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailabilityProduct;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.ProductHeaderDataRaw;
import com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusPurchaseRoutingNavOutputsV2;
import com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusV2PurchaseRoutingFragmentNavData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002<=B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJI\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0090\u0001\u0010+\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*0%j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*`&\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010#*\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000%j\b\u0012\u0004\u0012\u00028\u0000`&0$2\u001c\u0010'\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00010%j\b\u0012\u0004\u0012\u00028\u0001`&0$2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190(H\u0086H¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u00103R\u001c\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0019\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105088F¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "getUserEligibilityUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailabilityUseCase;", "geniePlusAvailabilityUseCase", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusPurchaseRoutingNavOutputsV2;", "orionGeniePlusPurchaseNavOutputs", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailabilityUseCase;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusPurchaseRoutingNavOutputsV2;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "geniePlusAvailability", "", OrionDeepLinkConstants.ORDER_ID_KEY, "", "onboardedIds", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2;", "orionCommonScreenContentV2", "", "cameFromIntroScreen", "", "handleNavigationOnUserEligible", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2;Z)V", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusV2PurchaseRoutingFragmentNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusV2PurchaseRoutingFragmentNavData;)V", "A", "B", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "nextDeferred", "Lkotlin/Function1;", "continueAfterFirstDeferredSuccess", "Lkotlin/Pair;", "combineCancellingNext", "(Lkotlinx/coroutines/w0;Lkotlinx/coroutines/w0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailabilityUseCase;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusPurchaseRoutingNavOutputsV2;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusV2PurchaseRoutingFragmentNavData;", "Lzm0/d0;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState;", "_state", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "UIState", "FailureMessageContent", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2PurchaseRoutingViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<UIState> _state;

    @NotNull
    private final OrionCommonScreenContentRepositoryV2 contentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionGeniePlusAvailabilityUseCase geniePlusAvailabilityUseCase;

    @NotNull
    private final OrionGetUserEligibilityUseCase getUserEligibilityUseCase;
    private OrionGeniePlusV2PurchaseRoutingFragmentNavData navData;

    @NotNull
    private final OrionGeniePlusPurchaseRoutingNavOutputsV2 orionGeniePlusPurchaseNavOutputs;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$FailureMessageContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "description", "link", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getLink", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FailureMessageContent {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility link;

        @NotNull
        private final TextWithAccessibility title;

        public FailureMessageContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "description");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "link");
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.link = textWithAccessibility3;
        }

        public static /* synthetic */ FailureMessageContent copy$default(FailureMessageContent failureMessageContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = failureMessageContent.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = failureMessageContent.description;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = failureMessageContent.link;
            }
            return failureMessageContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getLink() {
            return this.link;
        }

        @NotNull
        public final FailureMessageContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility link) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(link, "link");
            return new FailureMessageContent(title, description, link);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailureMessageContent)) {
                return false;
            }
            FailureMessageContent failureMessageContent = (FailureMessageContent) other;
            return Intrinsics.areEqual(this.title, failureMessageContent.title) && Intrinsics.areEqual(this.description, failureMessageContent.description) && Intrinsics.areEqual(this.link, failureMessageContent.link);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getLink() {
            return this.link;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.link.hashCode();
        }

        @NotNull
        public String toString() {
            return "FailureMessageContent(title=" + this.title + ", description=" + this.description + ", link=" + this.link + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState;", "", "<init>", "()V", "Loading", "DismissLoader", "Failure", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState$DismissLoader;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState$Loading;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState$DismissLoader;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DismissLoader extends UIState {
            public static final int $stable = 0;

            @NotNull
            public static final DismissLoader INSTANCE = new DismissLoader();

            private DismissLoader() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState;", "msg", "", "content", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$FailureMessageContent;", "throwable", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$FailureMessageContent;Ljava/lang/Throwable;)V", "getMsg", "()Ljava/lang/String;", "getContent", "()Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$FailureMessageContent;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final FailureMessageContent content;

            @NotNull
            private final String msg;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull String str, @NotNull FailureMessageContent failureMessageContent, @NotNull Throwable th) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "msg");
                Intrinsics.checkNotNullParameter(failureMessageContent, "content");
                Intrinsics.checkNotNullParameter(th, "throwable");
                this.msg = str;
                this.content = failureMessageContent;
                this.throwable = th;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, FailureMessageContent failureMessageContent, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failure.msg;
                }
                if ((i & 2) != 0) {
                    failureMessageContent = failure.content;
                }
                if ((i & 4) != 0) {
                    th = failure.throwable;
                }
                return failure.copy(str, failureMessageContent, th);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMsg() {
                return this.msg;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final FailureMessageContent getContent() {
                return this.content;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Failure copy(@NotNull String msg, @NotNull FailureMessageContent content, @NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new Failure(msg, content, throwable);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.areEqual(this.msg, failure.msg) && Intrinsics.areEqual(this.content, failure.content) && Intrinsics.areEqual(this.throwable, failure.throwable);
            }

            @NotNull
            public final FailureMessageContent getContent() {
                return this.content;
            }

            @NotNull
            public final String getMsg() {
                return this.msg;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                return (((this.msg.hashCode() * 31) + this.content.hashCode()) * 31) + this.throwable.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(msg=" + this.msg + ", content=" + this.content + ", throwable=" + this.throwable + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionFullScreenLoaderConfig loaderConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull OrionFullScreenLoaderConfig orionFullScreenLoaderConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(orionFullScreenLoaderConfig, "loaderConfig");
                this.loaderConfig = orionFullScreenLoaderConfig;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFullScreenLoaderConfig = loading.loaderConfig;
                }
                return loading.copy(orionFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Loading copy(@NotNull OrionFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new Loading(loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loaderConfig, ((Loading) other).loaderConfig);
            }

            @NotNull
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            public int hashCode() {
                return this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loaderConfig=" + this.loaderConfig + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel$combineCancellingNext$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel", f = "OrionGeniePlusV2PurchaseRoutingViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {OppErrorCodes.DISNEY_ERR_CODE_CART_NOT_INITIALIZED, 224}, m = "combineCancellingNext", n = {"$this$combineCancellingNext", "nextDeferred", "continueAfterFirstDeferredSuccess", "$i$f$combineCancellingNext", "$this$combineCancellingNext", "nextDeferred", "continueAfterFirstDeferredSuccess", "firstResult", "firstData", "$i$f$combineCancellingNext"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusV2PurchaseRoutingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2PurchaseRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$combineCancellingNext$1\n*L\n1#1,231:1\n*E\n"})
    static final class AnonymousClass1<A, B> extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGeniePlusV2PurchaseRoutingViewModel.this.combineCancellingNext(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1", f = "OrionGeniePlusV2PurchaseRoutingViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS}, l = {77, 79, 235, 247, 127, 141}, m = "invokeSuspend", n = {"$this$launch", "crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1", "$this$launch", "crashHelper$iv", "$this$onSuccess$iv", "commonModel", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1", "$i$f$onSuccess", "$i$a$-onSuccess-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1", "$this$launch", "crashHelper$iv", "$this$onSuccess$iv", "commonModel", "userEligibilityJobDeferred", "geniePlusAvailabilityDeferred", "this_$iv", "$this$combineCancellingNext$iv", "nextDeferred$iv", "$completion$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1", "$i$f$onSuccess", "$i$a$-onSuccess-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1", "$i$f$combineCancellingNext", "$this$launch", "crashHelper$iv", "$this$onSuccess$iv", "commonModel", "userEligibilityJobDeferred", "geniePlusAvailabilityDeferred", "this_$iv", "$this$combineCancellingNext$iv", "nextDeferred$iv", "$completion$iv", "firstResult$iv", "firstData$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1", "$i$f$onSuccess", "$i$a$-onSuccess-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1", "$i$f$combineCancellingNext", "$this$launch", "crashHelper$iv", "$this$onSuccess$iv", "commonModel", "userEligibilityJobDeferred", "geniePlusAvailabilityDeferred", "$this$onFailure$iv", "it", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1", "$i$f$onSuccess", "$i$a$-onSuccess-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1", "$i$f$onFailure", "$i$a$-onFailure-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$3", "$this$launch", "crashHelper$iv", "$this$onFailure$iv", "it", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1", "$i$f$onFailure", "$i$a$-onFailure-OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$2"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusV2PurchaseRoutingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2PurchaseRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 4 OrionGeniePlusV2PurchaseRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel\n*L\n1#1,231:1\n27#2,2:232\n29#2,3:257\n62#3:234\n62#3,2:250\n71#3,2:252\n63#3:254\n71#3,2:255\n212#4,15:235\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2PurchaseRoutingViewModel.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1\n*L\n76#1:232,2\n76#1:257,3\n78#1:234\n116#1:250,2\n126#1:252,2\n78#1:254\n140#1:255,2\n99#1:235,15\n*E\n"})
    static final class C01901 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionGeniePlusV2PurchaseRoutingFragmentNavData $navData;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[OrionUserEligibility.Type.values().length];
                try {
                    iArr[OrionUserEligibility.Type.ELIGIBLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01901(OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData, Continuation<? super C01901> continuation) {
            super(2, continuation);
            this.$navData = orionGeniePlusV2PurchaseRoutingFragmentNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01901 c01901 = OrionGeniePlusV2PurchaseRoutingViewModel.this.new C01901(this.$navData, continuation);
            c01901.L$0 = obj;
            return c01901;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:102:0x0478 A[Catch: Exception -> 0x002a, TryCatch #3 {Exception -> 0x002a, blocks: (B:7:0x0025, B:107:0x04d7, B:100:0x0474, B:102:0x0478, B:64:0x0325, B:66:0x032b, B:83:0x039b, B:85:0x039f, B:87:0x03ce, B:89:0x03d2, B:68:0x0347, B:70:0x034b, B:71:0x0358, B:72:0x035d), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:105:0x04d5  */
        /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:41:0x0182 A[Catch: Exception -> 0x0104, TRY_LEAVE, TryCatch #4 {Exception -> 0x0104, blocks: (B:22:0x00ea, B:50:0x0272, B:52:0x027c, B:54:0x0280, B:60:0x02ba, B:57:0x029d, B:74:0x0367, B:76:0x036e, B:78:0x037c, B:80:0x0380, B:97:0x0469, B:98:0x046e, B:39:0x017b, B:41:0x0182, B:35:0x015c), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:44:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:49:0x025d  */
        /* JADX WARN: Code duplicated, block: B:52:0x027c A[Catch: Exception -> 0x0104, TryCatch #4 {Exception -> 0x0104, blocks: (B:22:0x00ea, B:50:0x0272, B:52:0x027c, B:54:0x0280, B:60:0x02ba, B:57:0x029d, B:74:0x0367, B:76:0x036e, B:78:0x037c, B:80:0x0380, B:97:0x0469, B:98:0x046e, B:39:0x017b, B:41:0x0182, B:35:0x015c), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0280 A[Catch: Exception -> 0x0104, TryCatch #4 {Exception -> 0x0104, blocks: (B:22:0x00ea, B:50:0x0272, B:52:0x027c, B:54:0x0280, B:60:0x02ba, B:57:0x029d, B:74:0x0367, B:76:0x036e, B:78:0x037c, B:80:0x0380, B:97:0x0469, B:98:0x046e, B:39:0x017b, B:41:0x0182, B:35:0x015c), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:56:0x029c  */
        /* JADX WARN: Code duplicated, block: B:57:0x029d A[Catch: Exception -> 0x0104, TryCatch #4 {Exception -> 0x0104, blocks: (B:22:0x00ea, B:50:0x0272, B:52:0x027c, B:54:0x0280, B:60:0x02ba, B:57:0x029d, B:74:0x0367, B:76:0x036e, B:78:0x037c, B:80:0x0380, B:97:0x0469, B:98:0x046e, B:39:0x017b, B:41:0x0182, B:35:0x015c), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:59:0x02b8  */
        /* JADX WARN: Code duplicated, block: B:63:0x031b  */
        /* JADX WARN: Code duplicated, block: B:66:0x032b A[Catch: Exception -> 0x002a, TryCatch #3 {Exception -> 0x002a, blocks: (B:7:0x0025, B:107:0x04d7, B:100:0x0474, B:102:0x0478, B:64:0x0325, B:66:0x032b, B:83:0x039b, B:85:0x039f, B:87:0x03ce, B:89:0x03d2, B:68:0x0347, B:70:0x034b, B:71:0x0358, B:72:0x035d), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:68:0x0347 A[Catch: Exception -> 0x002a, TryCatch #3 {Exception -> 0x002a, blocks: (B:7:0x0025, B:107:0x04d7, B:100:0x0474, B:102:0x0478, B:64:0x0325, B:66:0x032b, B:83:0x039b, B:85:0x039f, B:87:0x03ce, B:89:0x03d2, B:68:0x0347, B:70:0x034b, B:71:0x0358, B:72:0x035d), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:70:0x034b A[Catch: Exception -> 0x002a, TryCatch #3 {Exception -> 0x002a, blocks: (B:7:0x0025, B:107:0x04d7, B:100:0x0474, B:102:0x0478, B:64:0x0325, B:66:0x032b, B:83:0x039b, B:85:0x039f, B:87:0x03ce, B:89:0x03d2, B:68:0x0347, B:70:0x034b, B:71:0x0358, B:72:0x035d), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0358 A[Catch: Exception -> 0x002a, TryCatch #3 {Exception -> 0x002a, blocks: (B:7:0x0025, B:107:0x04d7, B:100:0x0474, B:102:0x0478, B:64:0x0325, B:66:0x032b, B:83:0x039b, B:85:0x039f, B:87:0x03ce, B:89:0x03d2, B:68:0x0347, B:70:0x034b, B:71:0x0358, B:72:0x035d), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:73:0x035e  */
        /* JADX WARN: Code duplicated, block: B:76:0x036e A[Catch: Exception -> 0x0104, TryCatch #4 {Exception -> 0x0104, blocks: (B:22:0x00ea, B:50:0x0272, B:52:0x027c, B:54:0x0280, B:60:0x02ba, B:57:0x029d, B:74:0x0367, B:76:0x036e, B:78:0x037c, B:80:0x0380, B:97:0x0469, B:98:0x046e, B:39:0x017b, B:41:0x0182, B:35:0x015c), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:78:0x037c A[Catch: Exception -> 0x0104, TryCatch #4 {Exception -> 0x0104, blocks: (B:22:0x00ea, B:50:0x0272, B:52:0x027c, B:54:0x0280, B:60:0x02ba, B:57:0x029d, B:74:0x0367, B:76:0x036e, B:78:0x037c, B:80:0x0380, B:97:0x0469, B:98:0x046e, B:39:0x017b, B:41:0x0182, B:35:0x015c), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:80:0x0380 A[Catch: Exception -> 0x0104, TRY_LEAVE, TryCatch #4 {Exception -> 0x0104, blocks: (B:22:0x00ea, B:50:0x0272, B:52:0x027c, B:54:0x0280, B:60:0x02ba, B:57:0x029d, B:74:0x0367, B:76:0x036e, B:78:0x037c, B:80:0x0380, B:97:0x0469, B:98:0x046e, B:39:0x017b, B:41:0x0182, B:35:0x015c), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:85:0x039f A[Catch: Exception -> 0x002a, TryCatch #3 {Exception -> 0x002a, blocks: (B:7:0x0025, B:107:0x04d7, B:100:0x0474, B:102:0x0478, B:64:0x0325, B:66:0x032b, B:83:0x039b, B:85:0x039f, B:87:0x03ce, B:89:0x03d2, B:68:0x0347, B:70:0x034b, B:71:0x0358, B:72:0x035d), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:86:0x03cc  */
        /* JADX WARN: Code duplicated, block: B:89:0x03d2 A[Catch: Exception -> 0x002a, TRY_LEAVE, TryCatch #3 {Exception -> 0x002a, blocks: (B:7:0x0025, B:107:0x04d7, B:100:0x0474, B:102:0x0478, B:64:0x0325, B:66:0x032b, B:83:0x039b, B:85:0x039f, B:87:0x03ce, B:89:0x03d2, B:68:0x0347, B:70:0x034b, B:71:0x0358, B:72:0x035d), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:93:0x0456  */
        /* JADX WARN: Code duplicated, block: B:95:0x045f  */
        /* JADX WARN: Code duplicated, block: B:97:0x0469 A[Catch: Exception -> 0x0104, TRY_ENTER, TryCatch #4 {Exception -> 0x0104, blocks: (B:22:0x00ea, B:50:0x0272, B:52:0x027c, B:54:0x0280, B:60:0x02ba, B:57:0x029d, B:74:0x0367, B:76:0x036e, B:78:0x037c, B:80:0x0380, B:97:0x0469, B:98:0x046e, B:39:0x017b, B:41:0x0182, B:35:0x015c), top: B:114:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:99:0x046f  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 7, insn: 0x005e: MOVE (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:15:0x005e */
        /* JADX WARN: Type inference failed for: r29v1 */
        /* JADX WARN: Type inference failed for: r29v10 */
        /* JADX WARN: Type inference failed for: r29v12 */
        /* JADX WARN: Type inference failed for: r29v13 */
        /* JADX WARN: Type inference failed for: r29v14 */
        /* JADX WARN: Type inference failed for: r29v15 */
        /* JADX WARN: Type inference failed for: r29v16 */
        /* JADX WARN: Type inference failed for: r29v17 */
        /* JADX WARN: Type inference failed for: r29v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r29v6 */
        /* JADX WARN: Type inference failed for: r29v7 */
        /* JADX WARN: Type inference failed for: r29v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r29v9 */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.p0] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v24 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v32, types: [kotlinx.coroutines.p0] */
        /* JADX WARN: Type inference failed for: r2v33, types: [kotlinx.coroutines.p0] */
        /* JADX WARN: Type inference failed for: r2v4, types: [com.disney.wdpro.analytics.o] */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r3v0, types: [int] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object obj2;
            o oVar;
            OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel;
            Object screenContent;
            OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData;
            int i;
            int i2;
            Result result;
            ?? r29;
            o oVar2;
            int i3;
            Result result2;
            OrionCommonScreenContentV2 orionCommonScreenContentV2;
            d0 d0Var;
            UIState.Loading loading;
            o oVar3;
            OrionCommonScreenContentV2 orionCommonScreenContentV3;
            OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel2;
            Result result3;
            OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData2;
            int i4;
            int i5;
            int i6;
            int i7;
            w0 w0VarB;
            w0 w0VarB2;
            int i8;
            Object objAwait;
            Object obj3;
            w0 w0Var;
            Object obj4;
            int i9;
            Result result4;
            OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData3;
            OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel3;
            OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel4;
            w0 w0Var2;
            w0 w0Var3;
            OrionCommonScreenContentV2 orionCommonScreenContentV4;
            int i11;
            C01901 c01901;
            o oVar4;
            w0 w0Var4;
            Result.Success success;
            w0 w0Var5;
            w0 w0Var6;
            int i12;
            Result.Success failure;
            Result.Success failure2;
            int i13;
            int i14;
            int i15;
            OrionCommonScreenContentV2 orionCommonScreenContentV5;
            OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel5;
            w0 w0Var7;
            w0 w0Var8;
            Object data;
            OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel6;
            Result result5;
            Object objAwait2;
            int i16;
            int i17;
            OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel7;
            OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData4;
            int i18;
            w0 w0Var9;
            OrionUserEligibility orionUserEligibility;
            ?? r210;
            OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel8;
            d0 d0Var2;
            UIState.Failure failure3;
            Result result6;
            o oVar5;
            ?? r211;
            Result.Success success2;
            d0 d0Var3;
            UIState.Failure failure4;
            Result result7;
            ?? r212;
            ?? r213;
            ?? r2 = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r3 = this.label;
            try {
                try {
                    try {
                        switch (r3) {
                            case 0:
                                ResultKt.throwOnFailure(obj);
                                oVar = OrionGeniePlusV2PurchaseRoutingViewModel.this.crashHelper;
                                orionGeniePlusV2PurchaseRoutingViewModel = OrionGeniePlusV2PurchaseRoutingViewModel.this;
                                OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData5 = this.$navData;
                                OrionCommonScreenContentRepositoryV2 orionCommonScreenContentRepositoryV2 = orionGeniePlusV2PurchaseRoutingViewModel.contentRepository;
                                this.L$0 = r2;
                                this.L$1 = oVar;
                                this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel;
                                this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData5;
                                this.I$0 = 0;
                                this.I$1 = 0;
                                this.label = 1;
                                screenContent = orionCommonScreenContentRepositoryV2.getScreenContent(this);
                                if (screenContent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                orionGeniePlusV2PurchaseRoutingFragmentNavData = orionGeniePlusV2PurchaseRoutingFragmentNavData5;
                                i = 0;
                                i2 = 0;
                                result = (Result) screenContent;
                                if (result instanceof Result.Success) {
                                    orionCommonScreenContentV2 = (OrionCommonScreenContentV2) ((Result.Success) result).getData();
                                    d0Var = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                    loading = new UIState.Loading(new OrionFullScreenLoaderConfig(false, orionCommonScreenContentV2.getLoader().getTextWithAccessibility().getText(), R.style.DefaultFadeinAndOutAnimation, orionCommonScreenContentV2.getLoader().getElapsedLoadingMessage(), orionCommonScreenContentV2.getLoader().getElapsedLoadingMessageThresholdInSeconds(), null, 32, null));
                                    this.L$0 = r2;
                                    this.L$1 = oVar;
                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel;
                                    this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData;
                                    this.L$4 = result;
                                    this.L$5 = orionCommonScreenContentV2;
                                    this.I$0 = i2;
                                    this.I$1 = i;
                                    this.I$2 = 0;
                                    this.I$3 = 0;
                                    this.label = 2;
                                    if (d0Var.emit(loading, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    oVar3 = oVar;
                                    orionCommonScreenContentV3 = orionCommonScreenContentV2;
                                    orionGeniePlusV2PurchaseRoutingViewModel2 = orionGeniePlusV2PurchaseRoutingViewModel;
                                    result3 = result;
                                    orionGeniePlusV2PurchaseRoutingFragmentNavData2 = orionGeniePlusV2PurchaseRoutingFragmentNavData;
                                    i4 = 0;
                                    i5 = 0;
                                    i6 = i;
                                    i7 = i2;
                                    int i19 = i4;
                                    w0VarB = i.b((p0) r2, g1.b(), (r0) null, new OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$userEligibilityJobDeferred$1(orionGeniePlusV2PurchaseRoutingViewModel2, null), 2, (Object) null);
                                    w0VarB2 = i.b((p0) r2, g1.b(), (r0) null, new OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$geniePlusAvailabilityDeferred$1(orionGeniePlusV2PurchaseRoutingViewModel2, orionGeniePlusV2PurchaseRoutingFragmentNavData2, null), 2, (Object) null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r2);
                                    this.L$1 = oVar3;
                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel2;
                                    this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData2;
                                    this.L$4 = result3;
                                    this.L$5 = orionCommonScreenContentV3;
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(w0VarB);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(w0VarB2);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(orionGeniePlusV2PurchaseRoutingViewModel2);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(w0VarB);
                                    this.L$10 = w0VarB2;
                                    this.L$11 = this;
                                    this.I$0 = i7;
                                    this.I$1 = i6;
                                    this.I$2 = i5;
                                    i8 = i19;
                                    this.I$3 = i8;
                                    this.I$4 = 0;
                                    this.label = 3;
                                    objAwait = w0VarB.await(this);
                                    obj3 = coroutine_suspended;
                                    if (objAwait != obj3) {
                                        w0Var = w0VarB;
                                        obj4 = objAwait;
                                        i9 = i7;
                                        result4 = result3;
                                        orionGeniePlusV2PurchaseRoutingFragmentNavData3 = orionGeniePlusV2PurchaseRoutingFragmentNavData2;
                                        orionGeniePlusV2PurchaseRoutingViewModel3 = orionGeniePlusV2PurchaseRoutingViewModel2;
                                        orionGeniePlusV2PurchaseRoutingViewModel4 = orionGeniePlusV2PurchaseRoutingViewModel3;
                                        w0Var2 = w0Var;
                                        w0Var3 = w0VarB2;
                                        orionCommonScreenContentV4 = orionCommonScreenContentV3;
                                        i11 = 0;
                                        c01901 = this;
                                        oVar4 = oVar3;
                                        w0Var4 = w0Var3;
                                        success = (Result) obj4;
                                        w0Var5 = w0Var2;
                                        if (success instanceof Result.Failure) {
                                            w0Var6 = w0Var3;
                                            i12 = 1;
                                        } else {
                                            if (success instanceof Result.Success) {
                                                orionUserEligibility = (OrionUserEligibility) success.getData();
                                                w0Var6 = w0Var3;
                                                if (WhenMappings.$EnumSwitchMapping$0[orionUserEligibility.getType().ordinal()] == 1) {
                                                    orionGeniePlusV2PurchaseRoutingViewModel4.orionGeniePlusPurchaseNavOutputs.navigateUserNotEligible(orionUserEligibility.getType(), SetsKt.emptySet(), SetsKt.emptySet());
                                                    i12 = 1;
                                                }
                                            } else {
                                                w0Var6 = w0Var3;
                                            }
                                            Intrinsics.checkNotNull(success, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<A of com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel.combineCancellingNext>");
                                            data = success.getData();
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r2);
                                            this.L$1 = oVar4;
                                            orionGeniePlusV2PurchaseRoutingViewModel6 = orionGeniePlusV2PurchaseRoutingViewModel4;
                                            this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel6;
                                            this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData3;
                                            this.L$4 = result4;
                                            this.L$5 = orionCommonScreenContentV4;
                                            result5 = result4;
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(w0Var6);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(orionGeniePlusV2PurchaseRoutingViewModel3);
                                            this.L$9 = SpillingKt.nullOutSpilledVariable(w0Var5);
                                            this.L$10 = SpillingKt.nullOutSpilledVariable(w0Var4);
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(c01901);
                                            this.L$12 = SpillingKt.nullOutSpilledVariable(success);
                                            this.L$13 = data;
                                            this.I$0 = i9;
                                            this.I$1 = i6;
                                            this.I$2 = i5;
                                            this.I$3 = i8;
                                            this.I$4 = i11;
                                            this.label = 4;
                                            objAwait2 = w0Var4.await(c01901);
                                            if (objAwait2 != obj3) {
                                                oVar2 = oVar4;
                                                i16 = i8;
                                                i17 = i5;
                                                w0Var7 = w0Var;
                                                orionGeniePlusV2PurchaseRoutingViewModel7 = orionGeniePlusV2PurchaseRoutingViewModel6;
                                                orionGeniePlusV2PurchaseRoutingFragmentNavData4 = orionGeniePlusV2PurchaseRoutingFragmentNavData3;
                                                i18 = i6;
                                                w0Var9 = w0Var6;
                                                r211 = r2;
                                                success2 = (Result) objAwait2;
                                                if (success2 instanceof Result.Success) {
                                                    failure2 = new Result.Success(TuplesKt.to(data, success2.getData()));
                                                } else {
                                                    if (!(success2 instanceof Result.Failure)) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    failure2 = new Result.Failure(new Exception("Next deferred failed"));
                                                }
                                                i13 = i16;
                                                i15 = i18;
                                                orionCommonScreenContentV5 = orionCommonScreenContentV4;
                                                orionGeniePlusV2PurchaseRoutingFragmentNavData3 = orionGeniePlusV2PurchaseRoutingFragmentNavData4;
                                                orionGeniePlusV2PurchaseRoutingViewModel5 = orionGeniePlusV2PurchaseRoutingViewModel7;
                                                i5 = i17;
                                                i14 = i9;
                                                w0Var8 = w0Var9;
                                                result2 = result5;
                                                r210 = r211;
                                                if (failure2 instanceof Result.Success) {
                                                    orionGeniePlusV2PurchaseRoutingViewModel5.handleNavigationOnUserEligible((OrionGeniePlusAvailability) ((Pair) failure2.getData()).component2(), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOrderId(), CollectionsKt.toSet(orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOnboardedIds()), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCompletionDeepLink(), orionCommonScreenContentV5, orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCameFromIntroScreen());
                                                }
                                                if (failure2 instanceof Result.Failure) {
                                                    Exception exception = ((Result.Failure) failure2).getException();
                                                    d0Var2 = orionGeniePlusV2PurchaseRoutingViewModel5._state;
                                                    Object obj5 = obj3;
                                                    failure3 = new UIState.Failure("Failed getting data", new FailureMessageContent(orionCommonScreenContentV5.getLoadingFailedError().getTitle(), orionCommonScreenContentV5.getLoadingFailedError().getDescription(), orionCommonScreenContentV5.getLoadingFailedError().getRetryLinkText()), exception);
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r210);
                                                    this.L$1 = oVar2;
                                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                    this.L$3 = result2;
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContentV5);
                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(w0Var7);
                                                    this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                                    this.L$7 = failure2;
                                                    this.L$8 = SpillingKt.nullOutSpilledVariable(exception);
                                                    this.L$9 = null;
                                                    this.L$10 = null;
                                                    this.L$11 = null;
                                                    this.L$12 = null;
                                                    this.L$13 = null;
                                                    this.I$0 = i14;
                                                    this.I$1 = i15;
                                                    this.I$2 = i5;
                                                    this.I$3 = i13;
                                                    this.I$4 = 0;
                                                    this.I$5 = 0;
                                                    this.label = 5;
                                                    obj3 = obj5;
                                                    if (d0Var2.emit(failure3, this) != obj3) {
                                                        orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                        result6 = result2;
                                                        oVar5 = oVar2;
                                                        r213 = r210;
                                                        int i20 = i14;
                                                        i = i15;
                                                        i3 = i20;
                                                        oVar2 = oVar5;
                                                        result2 = result6;
                                                        r212 = r213;
                                                    }
                                                } else {
                                                    int i21 = i14;
                                                    i = i15;
                                                    i3 = i21;
                                                    orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                    r212 = r210;
                                                }
                                                Object obj6 = obj3;
                                                orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                                coroutine_suspended = obj6;
                                                r29 = r212;
                                            }
                                        }
                                        f2.a.b(w0Var4, (CancellationException) null, i12, (Object) null);
                                        if (success instanceof Result.Success) {
                                            failure = new Result.Failure(new Exception("Next deferred was cancelled"));
                                        } else {
                                            if (success instanceof Result.Failure) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            failure = new Result.Failure(new Exception("First deferred failed"));
                                        }
                                        failure2 = failure;
                                        oVar2 = oVar4;
                                        i13 = i8;
                                        i14 = i9;
                                        i15 = i6;
                                        orionCommonScreenContentV5 = orionCommonScreenContentV4;
                                        orionGeniePlusV2PurchaseRoutingViewModel5 = orionGeniePlusV2PurchaseRoutingViewModel4;
                                        result2 = result4;
                                        w0Var7 = w0Var;
                                        w0Var8 = w0Var6;
                                        r210 = r2;
                                        if (failure2 instanceof Result.Success) {
                                            orionGeniePlusV2PurchaseRoutingViewModel5.handleNavigationOnUserEligible((OrionGeniePlusAvailability) ((Pair) failure2.getData()).component2(), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOrderId(), CollectionsKt.toSet(orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOnboardedIds()), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCompletionDeepLink(), orionCommonScreenContentV5, orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCameFromIntroScreen());
                                        }
                                        if (failure2 instanceof Result.Failure) {
                                            Exception exception2 = ((Result.Failure) failure2).getException();
                                            d0Var2 = orionGeniePlusV2PurchaseRoutingViewModel5._state;
                                            Object obj7 = obj3;
                                            failure3 = new UIState.Failure("Failed getting data", new FailureMessageContent(orionCommonScreenContentV5.getLoadingFailedError().getTitle(), orionCommonScreenContentV5.getLoadingFailedError().getDescription(), orionCommonScreenContentV5.getLoadingFailedError().getRetryLinkText()), exception2);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r210);
                                            this.L$1 = oVar2;
                                            this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                            this.L$3 = result2;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContentV5);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(w0Var7);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                            this.L$7 = failure2;
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(exception2);
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.L$12 = null;
                                            this.L$13 = null;
                                            this.I$0 = i14;
                                            this.I$1 = i15;
                                            this.I$2 = i5;
                                            this.I$3 = i13;
                                            this.I$4 = 0;
                                            this.I$5 = 0;
                                            this.label = 5;
                                            obj3 = obj7;
                                            if (d0Var2.emit(failure3, this) != obj3) {
                                                orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                result6 = result2;
                                                oVar5 = oVar2;
                                                r213 = r210;
                                                int i22 = i14;
                                                i = i15;
                                                i3 = i22;
                                                oVar2 = oVar5;
                                                result2 = result6;
                                                r212 = r213;
                                            }
                                        } else {
                                            int i23 = i14;
                                            i = i15;
                                            i3 = i23;
                                            orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                            r212 = r210;
                                        }
                                        Object obj8 = obj3;
                                        orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                        coroutine_suspended = obj8;
                                        r29 = r212;
                                    }
                                    return obj3;
                                }
                                r29 = r2;
                                oVar2 = oVar;
                                i3 = i2;
                                result2 = result;
                                if (result2 instanceof Result.Failure) {
                                    Exception exception3 = ((Result.Failure) result2).getException();
                                    d0Var3 = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                    TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                                    failure4 = new UIState.Failure("Failed getting screen content", new FailureMessageContent(companion.empty(), companion.empty(), companion.empty()), exception3);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r29);
                                    this.L$1 = oVar2;
                                    this.L$2 = result2;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(exception3);
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$12 = null;
                                    this.L$13 = null;
                                    this.I$0 = i3;
                                    this.I$1 = i;
                                    this.I$2 = 0;
                                    this.I$3 = 0;
                                    this.label = 6;
                                    if (d0Var3.emit(failure4, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    result7 = result2;
                                    result2 = result7;
                                }
                                new Result.Success(result2);
                                return Unit.INSTANCE;
                            case 1:
                                int i24 = this.I$1;
                                int i25 = this.I$0;
                                OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData6 = (OrionGeniePlusV2PurchaseRoutingFragmentNavData) this.L$3;
                                orionGeniePlusV2PurchaseRoutingViewModel = (OrionGeniePlusV2PurchaseRoutingViewModel) this.L$2;
                                o oVar6 = (o) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                i = i24;
                                oVar = oVar6;
                                i2 = i25;
                                orionGeniePlusV2PurchaseRoutingFragmentNavData = orionGeniePlusV2PurchaseRoutingFragmentNavData6;
                                screenContent = obj;
                                result = (Result) screenContent;
                                if (result instanceof Result.Success) {
                                    orionCommonScreenContentV2 = (OrionCommonScreenContentV2) ((Result.Success) result).getData();
                                    d0Var = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                    loading = new UIState.Loading(new OrionFullScreenLoaderConfig(false, orionCommonScreenContentV2.getLoader().getTextWithAccessibility().getText(), R.style.DefaultFadeinAndOutAnimation, orionCommonScreenContentV2.getLoader().getElapsedLoadingMessage(), orionCommonScreenContentV2.getLoader().getElapsedLoadingMessageThresholdInSeconds(), null, 32, null));
                                    this.L$0 = r2;
                                    this.L$1 = oVar;
                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel;
                                    this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData;
                                    this.L$4 = result;
                                    this.L$5 = orionCommonScreenContentV2;
                                    this.I$0 = i2;
                                    this.I$1 = i;
                                    this.I$2 = 0;
                                    this.I$3 = 0;
                                    this.label = 2;
                                    if (d0Var.emit(loading, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    oVar3 = oVar;
                                    orionCommonScreenContentV3 = orionCommonScreenContentV2;
                                    orionGeniePlusV2PurchaseRoutingViewModel2 = orionGeniePlusV2PurchaseRoutingViewModel;
                                    result3 = result;
                                    orionGeniePlusV2PurchaseRoutingFragmentNavData2 = orionGeniePlusV2PurchaseRoutingFragmentNavData;
                                    i4 = 0;
                                    i5 = 0;
                                    i6 = i;
                                    i7 = i2;
                                    int i110 = i4;
                                    w0VarB = i.b((p0) r2, g1.b(), (r0) null, new OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$userEligibilityJobDeferred$1(orionGeniePlusV2PurchaseRoutingViewModel2, null), 2, (Object) null);
                                    w0VarB2 = i.b((p0) r2, g1.b(), (r0) null, new OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$geniePlusAvailabilityDeferred$1(orionGeniePlusV2PurchaseRoutingViewModel2, orionGeniePlusV2PurchaseRoutingFragmentNavData2, null), 2, (Object) null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r2);
                                    this.L$1 = oVar3;
                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel2;
                                    this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData2;
                                    this.L$4 = result3;
                                    this.L$5 = orionCommonScreenContentV3;
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(w0VarB);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(w0VarB2);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(orionGeniePlusV2PurchaseRoutingViewModel2);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(w0VarB);
                                    this.L$10 = w0VarB2;
                                    this.L$11 = this;
                                    this.I$0 = i7;
                                    this.I$1 = i6;
                                    this.I$2 = i5;
                                    i8 = i110;
                                    this.I$3 = i8;
                                    this.I$4 = 0;
                                    this.label = 3;
                                    objAwait = w0VarB.await(this);
                                    obj3 = coroutine_suspended;
                                    if (objAwait != obj3) {
                                        w0Var = w0VarB;
                                        obj4 = objAwait;
                                        i9 = i7;
                                        result4 = result3;
                                        orionGeniePlusV2PurchaseRoutingFragmentNavData3 = orionGeniePlusV2PurchaseRoutingFragmentNavData2;
                                        orionGeniePlusV2PurchaseRoutingViewModel3 = orionGeniePlusV2PurchaseRoutingViewModel2;
                                        orionGeniePlusV2PurchaseRoutingViewModel4 = orionGeniePlusV2PurchaseRoutingViewModel3;
                                        w0Var2 = w0Var;
                                        w0Var3 = w0VarB2;
                                        orionCommonScreenContentV4 = orionCommonScreenContentV3;
                                        i11 = 0;
                                        c01901 = this;
                                        oVar4 = oVar3;
                                        w0Var4 = w0Var3;
                                        success = (Result) obj4;
                                        w0Var5 = w0Var2;
                                        if (success instanceof Result.Failure) {
                                            if (success instanceof Result.Success) {
                                                orionUserEligibility = (OrionUserEligibility) success.getData();
                                                w0Var6 = w0Var3;
                                                if (WhenMappings.$EnumSwitchMapping$0[orionUserEligibility.getType().ordinal()] == 1) {
                                                    orionGeniePlusV2PurchaseRoutingViewModel4.orionGeniePlusPurchaseNavOutputs.navigateUserNotEligible(orionUserEligibility.getType(), SetsKt.emptySet(), SetsKt.emptySet());
                                                    i12 = 1;
                                                }
                                            } else {
                                                w0Var6 = w0Var3;
                                            }
                                            Intrinsics.checkNotNull(success, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<A of com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel.combineCancellingNext>");
                                            data = success.getData();
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r2);
                                            this.L$1 = oVar4;
                                            orionGeniePlusV2PurchaseRoutingViewModel6 = orionGeniePlusV2PurchaseRoutingViewModel4;
                                            this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel6;
                                            this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData3;
                                            this.L$4 = result4;
                                            this.L$5 = orionCommonScreenContentV4;
                                            result5 = result4;
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(w0Var6);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(orionGeniePlusV2PurchaseRoutingViewModel3);
                                            this.L$9 = SpillingKt.nullOutSpilledVariable(w0Var5);
                                            this.L$10 = SpillingKt.nullOutSpilledVariable(w0Var4);
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(c01901);
                                            this.L$12 = SpillingKt.nullOutSpilledVariable(success);
                                            this.L$13 = data;
                                            this.I$0 = i9;
                                            this.I$1 = i6;
                                            this.I$2 = i5;
                                            this.I$3 = i8;
                                            this.I$4 = i11;
                                            this.label = 4;
                                            objAwait2 = w0Var4.await(c01901);
                                            if (objAwait2 != obj3) {
                                                oVar2 = oVar4;
                                                i16 = i8;
                                                i17 = i5;
                                                w0Var7 = w0Var;
                                                orionGeniePlusV2PurchaseRoutingViewModel7 = orionGeniePlusV2PurchaseRoutingViewModel6;
                                                orionGeniePlusV2PurchaseRoutingFragmentNavData4 = orionGeniePlusV2PurchaseRoutingFragmentNavData3;
                                                i18 = i6;
                                                w0Var9 = w0Var6;
                                                r211 = r2;
                                                success2 = (Result) objAwait2;
                                                if (success2 instanceof Result.Success) {
                                                    failure2 = new Result.Success(TuplesKt.to(data, success2.getData()));
                                                } else {
                                                    if (!(success2 instanceof Result.Failure)) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    failure2 = new Result.Failure(new Exception("Next deferred failed"));
                                                }
                                                i13 = i16;
                                                i15 = i18;
                                                orionCommonScreenContentV5 = orionCommonScreenContentV4;
                                                orionGeniePlusV2PurchaseRoutingFragmentNavData3 = orionGeniePlusV2PurchaseRoutingFragmentNavData4;
                                                orionGeniePlusV2PurchaseRoutingViewModel5 = orionGeniePlusV2PurchaseRoutingViewModel7;
                                                i5 = i17;
                                                i14 = i9;
                                                w0Var8 = w0Var9;
                                                result2 = result5;
                                                r210 = r211;
                                                if (failure2 instanceof Result.Success) {
                                                    orionGeniePlusV2PurchaseRoutingViewModel5.handleNavigationOnUserEligible((OrionGeniePlusAvailability) ((Pair) failure2.getData()).component2(), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOrderId(), CollectionsKt.toSet(orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOnboardedIds()), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCompletionDeepLink(), orionCommonScreenContentV5, orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCameFromIntroScreen());
                                                }
                                                if (failure2 instanceof Result.Failure) {
                                                    Exception exception4 = ((Result.Failure) failure2).getException();
                                                    d0Var2 = orionGeniePlusV2PurchaseRoutingViewModel5._state;
                                                    Object obj9 = obj3;
                                                    failure3 = new UIState.Failure("Failed getting data", new FailureMessageContent(orionCommonScreenContentV5.getLoadingFailedError().getTitle(), orionCommonScreenContentV5.getLoadingFailedError().getDescription(), orionCommonScreenContentV5.getLoadingFailedError().getRetryLinkText()), exception4);
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r210);
                                                    this.L$1 = oVar2;
                                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                    this.L$3 = result2;
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContentV5);
                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(w0Var7);
                                                    this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                                    this.L$7 = failure2;
                                                    this.L$8 = SpillingKt.nullOutSpilledVariable(exception4);
                                                    this.L$9 = null;
                                                    this.L$10 = null;
                                                    this.L$11 = null;
                                                    this.L$12 = null;
                                                    this.L$13 = null;
                                                    this.I$0 = i14;
                                                    this.I$1 = i15;
                                                    this.I$2 = i5;
                                                    this.I$3 = i13;
                                                    this.I$4 = 0;
                                                    this.I$5 = 0;
                                                    this.label = 5;
                                                    obj3 = obj9;
                                                    if (d0Var2.emit(failure3, this) != obj3) {
                                                        orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                        result6 = result2;
                                                        oVar5 = oVar2;
                                                        r213 = r210;
                                                        int i26 = i14;
                                                        i = i15;
                                                        i3 = i26;
                                                        oVar2 = oVar5;
                                                        result2 = result6;
                                                        r212 = r213;
                                                    }
                                                } else {
                                                    int i27 = i14;
                                                    i = i15;
                                                    i3 = i27;
                                                    orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                    r212 = r210;
                                                }
                                                Object obj10 = obj3;
                                                orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                                coroutine_suspended = obj10;
                                                r29 = r212;
                                            }
                                        } else {
                                            w0Var6 = w0Var3;
                                            i12 = 1;
                                        }
                                        f2.a.b(w0Var4, (CancellationException) null, i12, (Object) null);
                                        if (success instanceof Result.Success) {
                                            failure = new Result.Failure(new Exception("Next deferred was cancelled"));
                                        } else {
                                            if (success instanceof Result.Failure) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            failure = new Result.Failure(new Exception("First deferred failed"));
                                        }
                                        failure2 = failure;
                                        oVar2 = oVar4;
                                        i13 = i8;
                                        i14 = i9;
                                        i15 = i6;
                                        orionCommonScreenContentV5 = orionCommonScreenContentV4;
                                        orionGeniePlusV2PurchaseRoutingViewModel5 = orionGeniePlusV2PurchaseRoutingViewModel4;
                                        result2 = result4;
                                        w0Var7 = w0Var;
                                        w0Var8 = w0Var6;
                                        r210 = r2;
                                        if (failure2 instanceof Result.Success) {
                                            orionGeniePlusV2PurchaseRoutingViewModel5.handleNavigationOnUserEligible((OrionGeniePlusAvailability) ((Pair) failure2.getData()).component2(), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOrderId(), CollectionsKt.toSet(orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOnboardedIds()), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCompletionDeepLink(), orionCommonScreenContentV5, orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCameFromIntroScreen());
                                        }
                                        if (failure2 instanceof Result.Failure) {
                                            Exception exception5 = ((Result.Failure) failure2).getException();
                                            d0Var2 = orionGeniePlusV2PurchaseRoutingViewModel5._state;
                                            Object obj11 = obj3;
                                            failure3 = new UIState.Failure("Failed getting data", new FailureMessageContent(orionCommonScreenContentV5.getLoadingFailedError().getTitle(), orionCommonScreenContentV5.getLoadingFailedError().getDescription(), orionCommonScreenContentV5.getLoadingFailedError().getRetryLinkText()), exception5);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r210);
                                            this.L$1 = oVar2;
                                            this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                            this.L$3 = result2;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContentV5);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(w0Var7);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                            this.L$7 = failure2;
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(exception5);
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.L$12 = null;
                                            this.L$13 = null;
                                            this.I$0 = i14;
                                            this.I$1 = i15;
                                            this.I$2 = i5;
                                            this.I$3 = i13;
                                            this.I$4 = 0;
                                            this.I$5 = 0;
                                            this.label = 5;
                                            obj3 = obj11;
                                            if (d0Var2.emit(failure3, this) != obj3) {
                                                orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                result6 = result2;
                                                oVar5 = oVar2;
                                                r213 = r210;
                                                int i28 = i14;
                                                i = i15;
                                                i3 = i28;
                                                oVar2 = oVar5;
                                                result2 = result6;
                                                r212 = r213;
                                            }
                                        } else {
                                            int i29 = i14;
                                            i = i15;
                                            i3 = i29;
                                            orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                            r212 = r210;
                                        }
                                        Object obj12 = obj3;
                                        orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                        coroutine_suspended = obj12;
                                        r29 = r212;
                                    }
                                    return obj3;
                                }
                                r29 = r2;
                                oVar2 = oVar;
                                i3 = i2;
                                result2 = result;
                                if (result2 instanceof Result.Failure) {
                                    Exception exception6 = ((Result.Failure) result2).getException();
                                    d0Var3 = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                    TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
                                    failure4 = new UIState.Failure("Failed getting screen content", new FailureMessageContent(companion2.empty(), companion2.empty(), companion2.empty()), exception6);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r29);
                                    this.L$1 = oVar2;
                                    this.L$2 = result2;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(exception6);
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$12 = null;
                                    this.L$13 = null;
                                    this.I$0 = i3;
                                    this.I$1 = i;
                                    this.I$2 = 0;
                                    this.I$3 = 0;
                                    this.label = 6;
                                    if (d0Var3.emit(failure4, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    result7 = result2;
                                    result2 = result7;
                                }
                                new Result.Success(result2);
                                return Unit.INSTANCE;
                            case 2:
                                i4 = this.I$3;
                                int i30 = this.I$2;
                                int i31 = this.I$1;
                                int i32 = this.I$0;
                                OrionCommonScreenContentV2 orionCommonScreenContentV6 = (OrionCommonScreenContentV2) this.L$5;
                                Result result8 = (Result) this.L$4;
                                OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData7 = (OrionGeniePlusV2PurchaseRoutingFragmentNavData) this.L$3;
                                OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel9 = (OrionGeniePlusV2PurchaseRoutingViewModel) this.L$2;
                                oVar3 = (o) this.L$1;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    i5 = i30;
                                    result3 = result8;
                                    orionGeniePlusV2PurchaseRoutingFragmentNavData2 = orionGeniePlusV2PurchaseRoutingFragmentNavData7;
                                    orionGeniePlusV2PurchaseRoutingViewModel2 = orionGeniePlusV2PurchaseRoutingViewModel9;
                                    i6 = i31;
                                    i7 = i32;
                                    orionCommonScreenContentV3 = orionCommonScreenContentV6;
                                    int i111 = i4;
                                    w0VarB = i.b((p0) r2, g1.b(), (r0) null, new OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$userEligibilityJobDeferred$1(orionGeniePlusV2PurchaseRoutingViewModel2, null), 2, (Object) null);
                                    w0VarB2 = i.b((p0) r2, g1.b(), (r0) null, new OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$geniePlusAvailabilityDeferred$1(orionGeniePlusV2PurchaseRoutingViewModel2, orionGeniePlusV2PurchaseRoutingFragmentNavData2, null), 2, (Object) null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r2);
                                    this.L$1 = oVar3;
                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel2;
                                    this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData2;
                                    this.L$4 = result3;
                                    this.L$5 = orionCommonScreenContentV3;
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(w0VarB);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(w0VarB2);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(orionGeniePlusV2PurchaseRoutingViewModel2);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(w0VarB);
                                    this.L$10 = w0VarB2;
                                    this.L$11 = this;
                                    this.I$0 = i7;
                                    this.I$1 = i6;
                                    this.I$2 = i5;
                                    i8 = i111;
                                    this.I$3 = i8;
                                    this.I$4 = 0;
                                    this.label = 3;
                                    objAwait = w0VarB.await(this);
                                    obj3 = coroutine_suspended;
                                    if (objAwait != obj3) {
                                        w0Var = w0VarB;
                                        obj4 = objAwait;
                                        i9 = i7;
                                        result4 = result3;
                                        orionGeniePlusV2PurchaseRoutingFragmentNavData3 = orionGeniePlusV2PurchaseRoutingFragmentNavData2;
                                        orionGeniePlusV2PurchaseRoutingViewModel3 = orionGeniePlusV2PurchaseRoutingViewModel2;
                                        orionGeniePlusV2PurchaseRoutingViewModel4 = orionGeniePlusV2PurchaseRoutingViewModel3;
                                        w0Var2 = w0Var;
                                        w0Var3 = w0VarB2;
                                        orionCommonScreenContentV4 = orionCommonScreenContentV3;
                                        i11 = 0;
                                        c01901 = this;
                                        oVar4 = oVar3;
                                        w0Var4 = w0Var3;
                                        success = (Result) obj4;
                                        w0Var5 = w0Var2;
                                        if (success instanceof Result.Failure) {
                                            if (success instanceof Result.Success) {
                                                orionUserEligibility = (OrionUserEligibility) success.getData();
                                                w0Var6 = w0Var3;
                                                if (WhenMappings.$EnumSwitchMapping$0[orionUserEligibility.getType().ordinal()] == 1) {
                                                    orionGeniePlusV2PurchaseRoutingViewModel4.orionGeniePlusPurchaseNavOutputs.navigateUserNotEligible(orionUserEligibility.getType(), SetsKt.emptySet(), SetsKt.emptySet());
                                                    i12 = 1;
                                                }
                                            } else {
                                                w0Var6 = w0Var3;
                                            }
                                            Intrinsics.checkNotNull(success, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<A of com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel.combineCancellingNext>");
                                            data = success.getData();
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r2);
                                            this.L$1 = oVar4;
                                            orionGeniePlusV2PurchaseRoutingViewModel6 = orionGeniePlusV2PurchaseRoutingViewModel4;
                                            this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel6;
                                            this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData3;
                                            this.L$4 = result4;
                                            this.L$5 = orionCommonScreenContentV4;
                                            result5 = result4;
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(w0Var6);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(orionGeniePlusV2PurchaseRoutingViewModel3);
                                            this.L$9 = SpillingKt.nullOutSpilledVariable(w0Var5);
                                            this.L$10 = SpillingKt.nullOutSpilledVariable(w0Var4);
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(c01901);
                                            this.L$12 = SpillingKt.nullOutSpilledVariable(success);
                                            this.L$13 = data;
                                            this.I$0 = i9;
                                            this.I$1 = i6;
                                            this.I$2 = i5;
                                            this.I$3 = i8;
                                            this.I$4 = i11;
                                            this.label = 4;
                                            objAwait2 = w0Var4.await(c01901);
                                            if (objAwait2 != obj3) {
                                                oVar2 = oVar4;
                                                i16 = i8;
                                                i17 = i5;
                                                w0Var7 = w0Var;
                                                orionGeniePlusV2PurchaseRoutingViewModel7 = orionGeniePlusV2PurchaseRoutingViewModel6;
                                                orionGeniePlusV2PurchaseRoutingFragmentNavData4 = orionGeniePlusV2PurchaseRoutingFragmentNavData3;
                                                i18 = i6;
                                                w0Var9 = w0Var6;
                                                r211 = r2;
                                                success2 = (Result) objAwait2;
                                                if (success2 instanceof Result.Success) {
                                                    failure2 = new Result.Success(TuplesKt.to(data, success2.getData()));
                                                } else {
                                                    if (!(success2 instanceof Result.Failure)) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    failure2 = new Result.Failure(new Exception("Next deferred failed"));
                                                }
                                                i13 = i16;
                                                i15 = i18;
                                                orionCommonScreenContentV5 = orionCommonScreenContentV4;
                                                orionGeniePlusV2PurchaseRoutingFragmentNavData3 = orionGeniePlusV2PurchaseRoutingFragmentNavData4;
                                                orionGeniePlusV2PurchaseRoutingViewModel5 = orionGeniePlusV2PurchaseRoutingViewModel7;
                                                i5 = i17;
                                                i14 = i9;
                                                w0Var8 = w0Var9;
                                                result2 = result5;
                                                r210 = r211;
                                                if (failure2 instanceof Result.Success) {
                                                    orionGeniePlusV2PurchaseRoutingViewModel5.handleNavigationOnUserEligible((OrionGeniePlusAvailability) ((Pair) failure2.getData()).component2(), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOrderId(), CollectionsKt.toSet(orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOnboardedIds()), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCompletionDeepLink(), orionCommonScreenContentV5, orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCameFromIntroScreen());
                                                }
                                                if (failure2 instanceof Result.Failure) {
                                                    Exception exception7 = ((Result.Failure) failure2).getException();
                                                    d0Var2 = orionGeniePlusV2PurchaseRoutingViewModel5._state;
                                                    Object obj13 = obj3;
                                                    failure3 = new UIState.Failure("Failed getting data", new FailureMessageContent(orionCommonScreenContentV5.getLoadingFailedError().getTitle(), orionCommonScreenContentV5.getLoadingFailedError().getDescription(), orionCommonScreenContentV5.getLoadingFailedError().getRetryLinkText()), exception7);
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r210);
                                                    this.L$1 = oVar2;
                                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                    this.L$3 = result2;
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContentV5);
                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(w0Var7);
                                                    this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                                    this.L$7 = failure2;
                                                    this.L$8 = SpillingKt.nullOutSpilledVariable(exception7);
                                                    this.L$9 = null;
                                                    this.L$10 = null;
                                                    this.L$11 = null;
                                                    this.L$12 = null;
                                                    this.L$13 = null;
                                                    this.I$0 = i14;
                                                    this.I$1 = i15;
                                                    this.I$2 = i5;
                                                    this.I$3 = i13;
                                                    this.I$4 = 0;
                                                    this.I$5 = 0;
                                                    this.label = 5;
                                                    obj3 = obj13;
                                                    if (d0Var2.emit(failure3, this) != obj3) {
                                                        orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                        result6 = result2;
                                                        oVar5 = oVar2;
                                                        r213 = r210;
                                                        int i210 = i14;
                                                        i = i15;
                                                        i3 = i210;
                                                        oVar2 = oVar5;
                                                        result2 = result6;
                                                        r212 = r213;
                                                    }
                                                } else {
                                                    int i211 = i14;
                                                    i = i15;
                                                    i3 = i211;
                                                    orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                    r212 = r210;
                                                }
                                                Object obj14 = obj3;
                                                orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                                coroutine_suspended = obj14;
                                                r29 = r212;
                                                if (result2 instanceof Result.Failure) {
                                                    Exception exception8 = ((Result.Failure) result2).getException();
                                                    d0Var3 = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                                    TextWithAccessibility.Companion companion3 = TextWithAccessibility.Companion;
                                                    failure4 = new UIState.Failure("Failed getting screen content", new FailureMessageContent(companion3.empty(), companion3.empty(), companion3.empty()), exception8);
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r29);
                                                    this.L$1 = oVar2;
                                                    this.L$2 = result2;
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(exception8);
                                                    this.L$4 = null;
                                                    this.L$5 = null;
                                                    this.L$6 = null;
                                                    this.L$7 = null;
                                                    this.L$8 = null;
                                                    this.L$9 = null;
                                                    this.L$10 = null;
                                                    this.L$11 = null;
                                                    this.L$12 = null;
                                                    this.L$13 = null;
                                                    this.I$0 = i3;
                                                    this.I$1 = i;
                                                    this.I$2 = 0;
                                                    this.I$3 = 0;
                                                    this.label = 6;
                                                    if (d0Var3.emit(failure4, this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    result7 = result2;
                                                    result2 = result7;
                                                }
                                                new Result.Success(result2);
                                                return Unit.INSTANCE;
                                            }
                                        } else {
                                            w0Var6 = w0Var3;
                                            i12 = 1;
                                        }
                                        f2.a.b(w0Var4, (CancellationException) null, i12, (Object) null);
                                        if (success instanceof Result.Success) {
                                            failure = new Result.Failure(new Exception("Next deferred was cancelled"));
                                        } else {
                                            if (success instanceof Result.Failure) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            failure = new Result.Failure(new Exception("First deferred failed"));
                                        }
                                        failure2 = failure;
                                        oVar2 = oVar4;
                                        i13 = i8;
                                        i14 = i9;
                                        i15 = i6;
                                        orionCommonScreenContentV5 = orionCommonScreenContentV4;
                                        orionGeniePlusV2PurchaseRoutingViewModel5 = orionGeniePlusV2PurchaseRoutingViewModel4;
                                        result2 = result4;
                                        w0Var7 = w0Var;
                                        w0Var8 = w0Var6;
                                        r210 = r2;
                                        if (failure2 instanceof Result.Success) {
                                            orionGeniePlusV2PurchaseRoutingViewModel5.handleNavigationOnUserEligible((OrionGeniePlusAvailability) ((Pair) failure2.getData()).component2(), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOrderId(), CollectionsKt.toSet(orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOnboardedIds()), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCompletionDeepLink(), orionCommonScreenContentV5, orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCameFromIntroScreen());
                                        }
                                        if (failure2 instanceof Result.Failure) {
                                            Exception exception9 = ((Result.Failure) failure2).getException();
                                            d0Var2 = orionGeniePlusV2PurchaseRoutingViewModel5._state;
                                            Object obj15 = obj3;
                                            failure3 = new UIState.Failure("Failed getting data", new FailureMessageContent(orionCommonScreenContentV5.getLoadingFailedError().getTitle(), orionCommonScreenContentV5.getLoadingFailedError().getDescription(), orionCommonScreenContentV5.getLoadingFailedError().getRetryLinkText()), exception9);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r210);
                                            this.L$1 = oVar2;
                                            this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                            this.L$3 = result2;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContentV5);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(w0Var7);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                            this.L$7 = failure2;
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(exception9);
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.L$12 = null;
                                            this.L$13 = null;
                                            this.I$0 = i14;
                                            this.I$1 = i15;
                                            this.I$2 = i5;
                                            this.I$3 = i13;
                                            this.I$4 = 0;
                                            this.I$5 = 0;
                                            this.label = 5;
                                            obj3 = obj15;
                                            if (d0Var2.emit(failure3, this) != obj3) {
                                                orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                result6 = result2;
                                                oVar5 = oVar2;
                                                r213 = r210;
                                                int i212 = i14;
                                                i = i15;
                                                i3 = i212;
                                                oVar2 = oVar5;
                                                result2 = result6;
                                                r212 = r213;
                                            }
                                        } else {
                                            int i213 = i14;
                                            i = i15;
                                            i3 = i213;
                                            orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                            r212 = r210;
                                        }
                                        Object obj16 = obj3;
                                        orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                        coroutine_suspended = obj16;
                                        r29 = r212;
                                        if (result2 instanceof Result.Failure) {
                                            Exception exception10 = ((Result.Failure) result2).getException();
                                            d0Var3 = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                            TextWithAccessibility.Companion companion4 = TextWithAccessibility.Companion;
                                            failure4 = new UIState.Failure("Failed getting screen content", new FailureMessageContent(companion4.empty(), companion4.empty(), companion4.empty()), exception10);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r29);
                                            this.L$1 = oVar2;
                                            this.L$2 = result2;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(exception10);
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.L$12 = null;
                                            this.L$13 = null;
                                            this.I$0 = i3;
                                            this.I$1 = i;
                                            this.I$2 = 0;
                                            this.I$3 = 0;
                                            this.label = 6;
                                            if (d0Var3.emit(failure4, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            result7 = result2;
                                            result2 = result7;
                                        }
                                        new Result.Success(result2);
                                        return Unit.INSTANCE;
                                    }
                                    return obj3;
                                } catch (Exception e) {
                                    e = e;
                                    r2 = oVar3;
                                    r2.recordHandledException(e);
                                    new Result.Failure(e);
                                }
                                break;
                            case 3:
                                int i33 = this.I$4;
                                i8 = this.I$3;
                                int i34 = this.I$2;
                                int i35 = this.I$1;
                                i9 = this.I$0;
                                c01901 = (C01901) this.L$11;
                                w0Var4 = (w0) this.L$10;
                                w0 w0Var10 = (w0) this.L$9;
                                OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel10 = (OrionGeniePlusV2PurchaseRoutingViewModel) this.L$8;
                                w0Var3 = (w0) this.L$7;
                                w0 w0Var11 = (w0) this.L$6;
                                OrionCommonScreenContentV2 orionCommonScreenContentV7 = (OrionCommonScreenContentV2) this.L$5;
                                Result result9 = (Result) this.L$4;
                                OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData8 = (OrionGeniePlusV2PurchaseRoutingFragmentNavData) this.L$3;
                                orionGeniePlusV2PurchaseRoutingViewModel4 = (OrionGeniePlusV2PurchaseRoutingViewModel) this.L$2;
                                oVar4 = (o) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                obj3 = coroutine_suspended;
                                i11 = i33;
                                orionGeniePlusV2PurchaseRoutingViewModel3 = orionGeniePlusV2PurchaseRoutingViewModel10;
                                w0Var2 = w0Var10;
                                orionCommonScreenContentV4 = orionCommonScreenContentV7;
                                i6 = i35;
                                w0Var = w0Var11;
                                i5 = i34;
                                orionGeniePlusV2PurchaseRoutingFragmentNavData3 = orionGeniePlusV2PurchaseRoutingFragmentNavData8;
                                obj4 = obj;
                                result4 = result9;
                                success = (Result) obj4;
                                w0Var5 = w0Var2;
                                if (success instanceof Result.Failure) {
                                    if (success instanceof Result.Success) {
                                        orionUserEligibility = (OrionUserEligibility) success.getData();
                                        w0Var6 = w0Var3;
                                        if (WhenMappings.$EnumSwitchMapping$0[orionUserEligibility.getType().ordinal()] == 1) {
                                            orionGeniePlusV2PurchaseRoutingViewModel4.orionGeniePlusPurchaseNavOutputs.navigateUserNotEligible(orionUserEligibility.getType(), SetsKt.emptySet(), SetsKt.emptySet());
                                            i12 = 1;
                                        }
                                    } else {
                                        w0Var6 = w0Var3;
                                    }
                                    Intrinsics.checkNotNull(success, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<A of com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel.combineCancellingNext>");
                                    data = success.getData();
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r2);
                                    this.L$1 = oVar4;
                                    orionGeniePlusV2PurchaseRoutingViewModel6 = orionGeniePlusV2PurchaseRoutingViewModel4;
                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel6;
                                    this.L$3 = orionGeniePlusV2PurchaseRoutingFragmentNavData3;
                                    this.L$4 = result4;
                                    this.L$5 = orionCommonScreenContentV4;
                                    result5 = result4;
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(w0Var6);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(orionGeniePlusV2PurchaseRoutingViewModel3);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(w0Var5);
                                    this.L$10 = SpillingKt.nullOutSpilledVariable(w0Var4);
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(c01901);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(success);
                                    this.L$13 = data;
                                    this.I$0 = i9;
                                    this.I$1 = i6;
                                    this.I$2 = i5;
                                    this.I$3 = i8;
                                    this.I$4 = i11;
                                    this.label = 4;
                                    objAwait2 = w0Var4.await(c01901);
                                    if (objAwait2 != obj3) {
                                        oVar2 = oVar4;
                                        i16 = i8;
                                        i17 = i5;
                                        w0Var7 = w0Var;
                                        orionGeniePlusV2PurchaseRoutingViewModel7 = orionGeniePlusV2PurchaseRoutingViewModel6;
                                        orionGeniePlusV2PurchaseRoutingFragmentNavData4 = orionGeniePlusV2PurchaseRoutingFragmentNavData3;
                                        i18 = i6;
                                        w0Var9 = w0Var6;
                                        r211 = r2;
                                        success2 = (Result) objAwait2;
                                        if (success2 instanceof Result.Success) {
                                            failure2 = new Result.Success(TuplesKt.to(data, success2.getData()));
                                        } else {
                                            if (!(success2 instanceof Result.Failure)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            failure2 = new Result.Failure(new Exception("Next deferred failed"));
                                        }
                                        i13 = i16;
                                        i15 = i18;
                                        orionCommonScreenContentV5 = orionCommonScreenContentV4;
                                        orionGeniePlusV2PurchaseRoutingFragmentNavData3 = orionGeniePlusV2PurchaseRoutingFragmentNavData4;
                                        orionGeniePlusV2PurchaseRoutingViewModel5 = orionGeniePlusV2PurchaseRoutingViewModel7;
                                        i5 = i17;
                                        i14 = i9;
                                        w0Var8 = w0Var9;
                                        result2 = result5;
                                        r210 = r211;
                                        if (failure2 instanceof Result.Success) {
                                            orionGeniePlusV2PurchaseRoutingViewModel5.handleNavigationOnUserEligible((OrionGeniePlusAvailability) ((Pair) failure2.getData()).component2(), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOrderId(), CollectionsKt.toSet(orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOnboardedIds()), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCompletionDeepLink(), orionCommonScreenContentV5, orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCameFromIntroScreen());
                                        }
                                        if (failure2 instanceof Result.Failure) {
                                            Exception exception11 = ((Result.Failure) failure2).getException();
                                            d0Var2 = orionGeniePlusV2PurchaseRoutingViewModel5._state;
                                            Object obj17 = obj3;
                                            failure3 = new UIState.Failure("Failed getting data", new FailureMessageContent(orionCommonScreenContentV5.getLoadingFailedError().getTitle(), orionCommonScreenContentV5.getLoadingFailedError().getDescription(), orionCommonScreenContentV5.getLoadingFailedError().getRetryLinkText()), exception11);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r210);
                                            this.L$1 = oVar2;
                                            this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                            this.L$3 = result2;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContentV5);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(w0Var7);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                            this.L$7 = failure2;
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(exception11);
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.L$12 = null;
                                            this.L$13 = null;
                                            this.I$0 = i14;
                                            this.I$1 = i15;
                                            this.I$2 = i5;
                                            this.I$3 = i13;
                                            this.I$4 = 0;
                                            this.I$5 = 0;
                                            this.label = 5;
                                            obj3 = obj17;
                                            if (d0Var2.emit(failure3, this) != obj3) {
                                                orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                                result6 = result2;
                                                oVar5 = oVar2;
                                                r213 = r210;
                                                int i214 = i14;
                                                i = i15;
                                                i3 = i214;
                                                oVar2 = oVar5;
                                                result2 = result6;
                                                r212 = r213;
                                            }
                                        } else {
                                            int i215 = i14;
                                            i = i15;
                                            i3 = i215;
                                            orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                            r212 = r210;
                                        }
                                        Object obj18 = obj3;
                                        orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                        coroutine_suspended = obj18;
                                        r29 = r212;
                                        if (result2 instanceof Result.Failure) {
                                            Exception exception12 = ((Result.Failure) result2).getException();
                                            d0Var3 = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                            TextWithAccessibility.Companion companion5 = TextWithAccessibility.Companion;
                                            failure4 = new UIState.Failure("Failed getting screen content", new FailureMessageContent(companion5.empty(), companion5.empty(), companion5.empty()), exception12);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r29);
                                            this.L$1 = oVar2;
                                            this.L$2 = result2;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(exception12);
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.L$12 = null;
                                            this.L$13 = null;
                                            this.I$0 = i3;
                                            this.I$1 = i;
                                            this.I$2 = 0;
                                            this.I$3 = 0;
                                            this.label = 6;
                                            if (d0Var3.emit(failure4, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            result7 = result2;
                                            result2 = result7;
                                        }
                                        new Result.Success(result2);
                                        return Unit.INSTANCE;
                                    }
                                    return obj3;
                                }
                                w0Var6 = w0Var3;
                                i12 = 1;
                                f2.a.b(w0Var4, (CancellationException) null, i12, (Object) null);
                                if (success instanceof Result.Success) {
                                    failure = new Result.Failure(new Exception("Next deferred was cancelled"));
                                } else {
                                    if (success instanceof Result.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    failure = new Result.Failure(new Exception("First deferred failed"));
                                }
                                failure2 = failure;
                                oVar2 = oVar4;
                                i13 = i8;
                                i14 = i9;
                                i15 = i6;
                                orionCommonScreenContentV5 = orionCommonScreenContentV4;
                                orionGeniePlusV2PurchaseRoutingViewModel5 = orionGeniePlusV2PurchaseRoutingViewModel4;
                                result2 = result4;
                                w0Var7 = w0Var;
                                w0Var8 = w0Var6;
                                r210 = r2;
                                if (failure2 instanceof Result.Success) {
                                    orionGeniePlusV2PurchaseRoutingViewModel5.handleNavigationOnUserEligible((OrionGeniePlusAvailability) ((Pair) failure2.getData()).component2(), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOrderId(), CollectionsKt.toSet(orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOnboardedIds()), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCompletionDeepLink(), orionCommonScreenContentV5, orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCameFromIntroScreen());
                                }
                                if (failure2 instanceof Result.Failure) {
                                    Exception exception13 = ((Result.Failure) failure2).getException();
                                    d0Var2 = orionGeniePlusV2PurchaseRoutingViewModel5._state;
                                    Object obj19 = obj3;
                                    failure3 = new UIState.Failure("Failed getting data", new FailureMessageContent(orionCommonScreenContentV5.getLoadingFailedError().getTitle(), orionCommonScreenContentV5.getLoadingFailedError().getDescription(), orionCommonScreenContentV5.getLoadingFailedError().getRetryLinkText()), exception13);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r210);
                                    this.L$1 = oVar2;
                                    this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                    this.L$3 = result2;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContentV5);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(w0Var7);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                    this.L$7 = failure2;
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(exception13);
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$12 = null;
                                    this.L$13 = null;
                                    this.I$0 = i14;
                                    this.I$1 = i15;
                                    this.I$2 = i5;
                                    this.I$3 = i13;
                                    this.I$4 = 0;
                                    this.I$5 = 0;
                                    this.label = 5;
                                    obj3 = obj19;
                                    if (d0Var2.emit(failure3, this) != obj3) {
                                        orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                        result6 = result2;
                                        oVar5 = oVar2;
                                        r213 = r210;
                                        int i216 = i14;
                                        i = i15;
                                        i3 = i216;
                                        oVar2 = oVar5;
                                        result2 = result6;
                                        r212 = r213;
                                    }
                                    return obj3;
                                }
                                int i217 = i14;
                                i = i15;
                                i3 = i217;
                                orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                r212 = r210;
                                Object obj110 = obj3;
                                orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                coroutine_suspended = obj110;
                                r29 = r212;
                                if (result2 instanceof Result.Failure) {
                                    Exception exception14 = ((Result.Failure) result2).getException();
                                    d0Var3 = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                    TextWithAccessibility.Companion companion6 = TextWithAccessibility.Companion;
                                    failure4 = new UIState.Failure("Failed getting screen content", new FailureMessageContent(companion6.empty(), companion6.empty(), companion6.empty()), exception14);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r29);
                                    this.L$1 = oVar2;
                                    this.L$2 = result2;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(exception14);
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$12 = null;
                                    this.L$13 = null;
                                    this.I$0 = i3;
                                    this.I$1 = i;
                                    this.I$2 = 0;
                                    this.I$3 = 0;
                                    this.label = 6;
                                    if (d0Var3.emit(failure4, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    result7 = result2;
                                    result2 = result7;
                                }
                                new Result.Success(result2);
                                return Unit.INSTANCE;
                            case 4:
                                i16 = this.I$3;
                                i17 = this.I$2;
                                i18 = this.I$1;
                                int i36 = this.I$0;
                                Object obj20 = this.L$13;
                                w0Var9 = (w0) this.L$7;
                                w0Var7 = (w0) this.L$6;
                                orionCommonScreenContentV4 = (OrionCommonScreenContentV2) this.L$5;
                                Result result10 = (Result) this.L$4;
                                orionGeniePlusV2PurchaseRoutingFragmentNavData4 = (OrionGeniePlusV2PurchaseRoutingFragmentNavData) this.L$3;
                                orionGeniePlusV2PurchaseRoutingViewModel7 = (OrionGeniePlusV2PurchaseRoutingViewModel) this.L$2;
                                o oVar7 = (o) this.L$1;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    result5 = result10;
                                    data = obj20;
                                    i9 = i36;
                                    obj3 = coroutine_suspended;
                                    objAwait2 = obj;
                                    r211 = r2;
                                    oVar2 = oVar7;
                                    success2 = (Result) objAwait2;
                                    if (success2 instanceof Result.Success) {
                                        failure2 = new Result.Success(TuplesKt.to(data, success2.getData()));
                                    } else {
                                        if (!(success2 instanceof Result.Failure)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        failure2 = new Result.Failure(new Exception("Next deferred failed"));
                                    }
                                    i13 = i16;
                                    i15 = i18;
                                    orionCommonScreenContentV5 = orionCommonScreenContentV4;
                                    orionGeniePlusV2PurchaseRoutingFragmentNavData3 = orionGeniePlusV2PurchaseRoutingFragmentNavData4;
                                    orionGeniePlusV2PurchaseRoutingViewModel5 = orionGeniePlusV2PurchaseRoutingViewModel7;
                                    i5 = i17;
                                    i14 = i9;
                                    w0Var8 = w0Var9;
                                    result2 = result5;
                                    r210 = r211;
                                    if (failure2 instanceof Result.Success) {
                                        orionGeniePlusV2PurchaseRoutingViewModel5.handleNavigationOnUserEligible((OrionGeniePlusAvailability) ((Pair) failure2.getData()).component2(), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOrderId(), CollectionsKt.toSet(orionGeniePlusV2PurchaseRoutingFragmentNavData3.getOnboardedIds()), orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCompletionDeepLink(), orionCommonScreenContentV5, orionGeniePlusV2PurchaseRoutingFragmentNavData3.getCameFromIntroScreen());
                                    }
                                    if (failure2 instanceof Result.Failure) {
                                        Exception exception15 = ((Result.Failure) failure2).getException();
                                        d0Var2 = orionGeniePlusV2PurchaseRoutingViewModel5._state;
                                        Object obj111 = obj3;
                                        failure3 = new UIState.Failure("Failed getting data", new FailureMessageContent(orionCommonScreenContentV5.getLoadingFailedError().getTitle(), orionCommonScreenContentV5.getLoadingFailedError().getDescription(), orionCommonScreenContentV5.getLoadingFailedError().getRetryLinkText()), exception15);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r210);
                                        this.L$1 = oVar2;
                                        this.L$2 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                        this.L$3 = result2;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(orionCommonScreenContentV5);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(w0Var7);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                        this.L$7 = failure2;
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(exception15);
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.L$12 = null;
                                        this.L$13 = null;
                                        this.I$0 = i14;
                                        this.I$1 = i15;
                                        this.I$2 = i5;
                                        this.I$3 = i13;
                                        this.I$4 = 0;
                                        this.I$5 = 0;
                                        this.label = 5;
                                        obj3 = obj111;
                                        if (d0Var2.emit(failure3, this) != obj3) {
                                            orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                            result6 = result2;
                                            oVar5 = oVar2;
                                            r213 = r210;
                                            int i218 = i14;
                                            i = i15;
                                            i3 = i218;
                                            oVar2 = oVar5;
                                            result2 = result6;
                                            r212 = r213;
                                        }
                                        return obj3;
                                    }
                                    int i219 = i14;
                                    i = i15;
                                    i3 = i219;
                                    orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel5;
                                    r212 = r210;
                                    Object obj112 = obj3;
                                    orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                    coroutine_suspended = obj112;
                                    r29 = r212;
                                    if (result2 instanceof Result.Failure) {
                                        Exception exception16 = ((Result.Failure) result2).getException();
                                        d0Var3 = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                        TextWithAccessibility.Companion companion7 = TextWithAccessibility.Companion;
                                        failure4 = new UIState.Failure("Failed getting screen content", new FailureMessageContent(companion7.empty(), companion7.empty(), companion7.empty()), exception16);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r29);
                                        this.L$1 = oVar2;
                                        this.L$2 = result2;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(exception16);
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.L$12 = null;
                                        this.L$13 = null;
                                        this.I$0 = i3;
                                        this.I$1 = i;
                                        this.I$2 = 0;
                                        this.I$3 = 0;
                                        this.label = 6;
                                        if (d0Var3.emit(failure4, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        result7 = result2;
                                        result2 = result7;
                                    }
                                    new Result.Success(result2);
                                } catch (Exception e2) {
                                    e = e2;
                                    r2 = oVar7;
                                    r2.recordHandledException(e);
                                    new Result.Failure(e);
                                }
                                return Unit.INSTANCE;
                            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                                i15 = this.I$1;
                                i14 = this.I$0;
                                result6 = (Result) this.L$3;
                                OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel11 = (OrionGeniePlusV2PurchaseRoutingViewModel) this.L$2;
                                oVar5 = (o) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                obj3 = coroutine_suspended;
                                orionGeniePlusV2PurchaseRoutingViewModel8 = orionGeniePlusV2PurchaseRoutingViewModel11;
                                r213 = r2;
                                int i2110 = i14;
                                i = i15;
                                i3 = i2110;
                                oVar2 = oVar5;
                                result2 = result6;
                                r212 = r213;
                                Object obj113 = obj3;
                                orionGeniePlusV2PurchaseRoutingViewModel = orionGeniePlusV2PurchaseRoutingViewModel8;
                                coroutine_suspended = obj113;
                                r29 = r212;
                                if (result2 instanceof Result.Failure) {
                                    Exception exception17 = ((Result.Failure) result2).getException();
                                    d0Var3 = orionGeniePlusV2PurchaseRoutingViewModel._state;
                                    TextWithAccessibility.Companion companion8 = TextWithAccessibility.Companion;
                                    failure4 = new UIState.Failure("Failed getting screen content", new FailureMessageContent(companion8.empty(), companion8.empty(), companion8.empty()), exception17);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object) r29);
                                    this.L$1 = oVar2;
                                    this.L$2 = result2;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(exception17);
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$12 = null;
                                    this.L$13 = null;
                                    this.I$0 = i3;
                                    this.I$1 = i;
                                    this.I$2 = 0;
                                    this.I$3 = 0;
                                    this.label = 6;
                                    if (d0Var3.emit(failure4, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    result7 = result2;
                                    result2 = result7;
                                }
                                new Result.Success(result2);
                                return Unit.INSTANCE;
                            case OppOrderState.CANCELLED /* 6 */:
                                result7 = (Result) this.L$2;
                                ResultKt.throwOnFailure(obj);
                                result2 = result7;
                                new Result.Success(result2);
                                return Unit.INSTANCE;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Exception e3) {
                        e = e3;
                        r2 = obj2;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Exception e5) {
                e = e5;
                r2 = r3;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionGeniePlusV2PurchaseRoutingViewModel(@NotNull o oVar, @NotNull OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase, @NotNull OrionGeniePlusAvailabilityUseCase orionGeniePlusAvailabilityUseCase, @NotNull OrionCommonScreenContentRepositoryV2 orionCommonScreenContentRepositoryV2, @NotNull OrionGeniePlusPurchaseRoutingNavOutputsV2 orionGeniePlusPurchaseRoutingNavOutputsV2, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionGetUserEligibilityUseCase, "getUserEligibilityUseCase");
        Intrinsics.checkNotNullParameter(orionGeniePlusAvailabilityUseCase, "geniePlusAvailabilityUseCase");
        Intrinsics.checkNotNullParameter(orionCommonScreenContentRepositoryV2, "contentRepository");
        Intrinsics.checkNotNullParameter(orionGeniePlusPurchaseRoutingNavOutputsV2, "orionGeniePlusPurchaseNavOutputs");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.crashHelper = oVar;
        this.getUserEligibilityUseCase = orionGetUserEligibilityUseCase;
        this.geniePlusAvailabilityUseCase = orionGeniePlusAvailabilityUseCase;
        this.contentRepository = orionCommonScreenContentRepositoryV2;
        this.orionGeniePlusPurchaseNavOutputs = orionGeniePlusPurchaseRoutingNavOutputsV2;
        this.time = xVar;
        this._state = s0.a((Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final <A, B> Object combineCancellingNext$$forInline(w0<? extends Result<? extends A>> w0Var, w0<? extends Result<? extends B>> w0Var2, Function1<? super A, Boolean> function1, Continuation<? super Result<? extends Pair<? extends A, ? extends B>>> continuation) throws NoWhenBranchMatchedException {
        InlineMarker.mark(0);
        Object objAwait = w0Var.await(continuation);
        InlineMarker.mark(1);
        Result.Success success = (Result) objAwait;
        boolean z = success instanceof Result.Failure;
        if (z || ((success instanceof Result.Success) && !((Boolean) function1.invoke(success.getData())).booleanValue())) {
            f2.a.b(w0Var2, (CancellationException) null, 1, (Object) null);
            if (success instanceof Result.Success) {
                return new Result.Failure(new Exception("Next deferred was cancelled"));
            }
            if (z) {
                return new Result.Failure(new Exception("First deferred failed"));
            }
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(success, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<A of com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel.combineCancellingNext>");
        Object data = success.getData();
        InlineMarker.mark(0);
        Object objAwait2 = w0Var2.await(continuation);
        InlineMarker.mark(1);
        Result.Success success2 = (Result) objAwait2;
        if (success2 instanceof Result.Success) {
            return new Result.Success(TuplesKt.to(data, success2.getData()));
        }
        if (success2 instanceof Result.Failure) {
            return new Result.Failure(new Exception("Next deferred failed"));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNavigationOnUserEligible(OrionGeniePlusAvailability geniePlusAvailability, String orderId, Set<String> onboardedIds, String completionDeepLink, OrionCommonScreenContentV2 orionCommonScreenContentV2, boolean cameFromIntroScreen) {
        Unit unit;
        LocalDate localDate;
        if (geniePlusAvailability.isMultiProducts()) {
            this.orionGeniePlusPurchaseNavOutputs.navigateUserEligibleToProductSelection(geniePlusAvailability, orderId, onboardedIds, completionDeepLink, cameFromIntroScreen);
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct = (OrionGeniePlusAvailabilityProduct) CollectionsKt.firstOrNull(geniePlusAvailability.getProducts());
        if (orionGeniePlusAvailabilityProduct != null) {
            OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent orionGenieCommonV2ProductOptionScreenContent = (OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent) orionCommonScreenContentV2.getGeniePlusProductOptions().get(orionGeniePlusAvailabilityProduct.getProductContentId());
            if (orionGenieCommonV2ProductOptionScreenContent != null) {
                OrionGeniePlusPurchaseRoutingNavOutputsV2 orionGeniePlusPurchaseRoutingNavOutputsV2 = this.orionGeniePlusPurchaseNavOutputs;
                String productId = orionGeniePlusAvailabilityProduct.getProductId();
                MAAssetType asset = orionGenieCommonV2ProductOptionScreenContent.getAsset();
                String productDisplayName = orionGeniePlusAvailabilityProduct.getProductDisplayName();
                LocalDateTime dateTime = geniePlusAvailability.getDateTime();
                if (dateTime == null || (localDate = dateTime.toLocalDate()) == null) {
                    localDate = TimeExtensionsKt.toLocalDate(this.time);
                }
                orionGeniePlusPurchaseRoutingNavOutputsV2.navigateUserEligibleToPartyScreen(productId, orderId, onboardedIds, completionDeepLink, new ProductHeaderDataRaw(asset, productDisplayName, localDate), cameFromIntroScreen, false);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new OrionGeniePlusV2PurchaseRoutingViewModel$handleNavigationOnUserEligible$2$1(this, orionCommonScreenContentV2, null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final <A, B> Object combineCancellingNext(@NotNull w0<? extends Result<? extends A>> w0Var, @NotNull w0<? extends Result<? extends B>> w0Var2, @NotNull Function1<? super A, Boolean> function1, @NotNull Continuation<? super Result<? extends Pair<? extends A, ? extends B>>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        w0<? extends Result<? extends B>> w0Var3;
        int i;
        Object obj;
        Result.Success success;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objAwait);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(w0Var);
            anonymousClass1.L$1 = w0Var2;
            anonymousClass1.L$2 = function1;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            Object objAwait2 = w0Var.await(anonymousClass1);
            if (objAwait2 != coroutine_suspended) {
                w0Var3 = w0Var2;
                i = 0;
                objAwait = objAwait2;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            int i4 = anonymousClass1.I$0;
            function1 = (Function1) anonymousClass1.L$2;
            w0<? extends Result<? extends B>> w0Var4 = (w0) anonymousClass1.L$1;
            w0<? extends Result<? extends A>> w0Var5 = (w0) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAwait);
            w0Var3 = w0Var4;
            i = i4;
            w0Var = w0Var5;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = anonymousClass1.L$4;
            ResultKt.throwOnFailure(objAwait);
        }
        success = (Result) objAwait;
        if (success instanceof Result.Success) {
            return new Result.Success(TuplesKt.to(obj, success.getData()));
        }
        if (success instanceof Result.Failure) {
            return new Result.Failure(new Exception("Next deferred failed"));
        }
        throw new NoWhenBranchMatchedException();
        Function1<? super A, Boolean> function2 = function1;
        w0<? extends Result<? extends B>> w0Var6 = w0Var3;
        Result.Success success2 = (Result) objAwait;
        boolean z = success2 instanceof Result.Failure;
        if (z || ((success2 instanceof Result.Success) && !((Boolean) function2.invoke(success2.getData())).booleanValue())) {
            f2.a.b(w0Var6, (CancellationException) null, 1, (Object) null);
            if (success2 instanceof Result.Success) {
                return new Result.Failure(new Exception("Next deferred was cancelled"));
            }
            if (z) {
                return new Result.Failure(new Exception("First deferred failed"));
            }
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(success2, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<A of com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel.combineCancellingNext>");
        Object data = success2.getData();
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(w0Var);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(w0Var6);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(function2);
        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(success2);
        anonymousClass1.L$4 = data;
        anonymousClass1.I$0 = i;
        anonymousClass1.label = 2;
        objAwait = w0Var6.await(anonymousClass1);
        if (objAwait != coroutine_suspended) {
            obj = data;
            success = (Result) objAwait;
            if (success instanceof Result.Success) {
                return new Result.Success(TuplesKt.to(obj, success.getData()));
            }
            if (success instanceof Result.Failure) {
                return new Result.Failure(new Exception("Next deferred failed"));
            }
            throw new NoWhenBranchMatchedException();
        }
        return coroutine_suspended;
    }

    @NotNull
    public final StateFlow<UIState> getState() {
        return k.c(this._state);
    }

    public final void initFlow(@NotNull OrionGeniePlusV2PurchaseRoutingFragmentNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01901(navData, null), 3, (Object) null);
    }
}
