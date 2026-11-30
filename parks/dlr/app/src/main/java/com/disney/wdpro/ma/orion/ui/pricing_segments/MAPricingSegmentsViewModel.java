package com.disney.wdpro.ma.orion.ui.pricing_segments;

import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentProductType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentsScreenContentRepository;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.OrionGeniePlusPurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyActivityResult;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionFinishChangePartyActivityHelper;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.MAPricingSegmentsViewTypesFactory;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionViewType;
import com.disney.wdpro.ma.orion.ui.pricing_segments.navigation.MAPricingSegmentsNavOutputs;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001'B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContentRepository;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/MAPricingSegmentsViewTypesFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/navigation/MAPricingSegmentsNavOutputs;", "navOutputs", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionFinishChangePartyActivityHelper;", "finishChangePartyActivityHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/MAPricingSegmentsViewTypesFactory;Lcom/disney/wdpro/ma/orion/ui/pricing_segments/navigation/MAPricingSegmentsNavOutputs;Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionFinishChangePartyActivityHelper;)V", "", "style", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "getButtonStyleFromString", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsNavData;", "navData", "", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsNavData;)V", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", MooPath.PATH_GUESTS, "finishChangingSegmentedParty", "(Ljava/util/Set;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/MAPricingSegmentsViewTypesFactory;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/navigation/MAPricingSegmentsNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionFinishChangePartyActivityHelper;", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPricingSegmentsViewModel extends r1 implements d0 {
    public static final int $stable = 8;

    @NotNull
    private final OrionPricingSegmentsScreenContentRepository contentRepository;

    @NotNull
    private final OrionFinishChangePartyActivityHelper finishChangePartyActivityHelper;

    @NotNull
    private final MAPricingSegmentsNavOutputs navOutputs;

    @NotNull
    private final r0<UIState> stateLiveData;

    @NotNull
    private final MAPricingSegmentsViewTypesFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState;", "", "<init>", "()V", "Loading", "ScreenContentObtained", "Error", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState$ScreenContentObtained;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\u0015\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00150\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0017HÆ\u0003J\u008d\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u00105\u001a\u00020\u00172\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010)¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "segmentHeader", "segmentCTAText", "segmentCTAStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "purchaseButtonAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PricingSegmentSelectedAction;", "", "completionDeeplink", "", "ineligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "segments", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "isOnboarded", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/Set;Ljava/util/List;Z)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getViewTypes", "()Ljava/util/List;", "getSegmentHeader", "getSegmentCTAText", "getSegmentCTAStyle", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "getPurchaseButtonAction", "()Lkotlin/jvm/functions/Function1;", "getCompletionDeeplink", "()Ljava/lang/String;", "getIneligibleGuests", "()Ljava/util/Set;", "getSegments", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentObtained extends UIState {
            public static final int $stable = 8;

            @Nullable
            private final String completionDeeplink;

            @NotNull
            private final Set<OrionGuestModel> ineligibleGuests;
            private final boolean isOnboarded;

            @NotNull
            private final Function1<OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction, Unit> purchaseButtonAction;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final MAHyperionButton.Style segmentCTAStyle;

            @NotNull
            private final TextWithAccessibility segmentCTAText;

            @NotNull
            private final TextWithAccessibility segmentHeader;

            @NotNull
            private final List<MAPricingSegmentsSectionData> segments;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public ScreenContentObtained(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull MAHyperionButton.Style style, @NotNull Function1<? super OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction, Unit> function1, @Nullable String str, @NotNull Set<OrionGuestModel> set, @NotNull List<MAPricingSegmentsSectionData> list2, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "segmentHeader");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "segmentCTAText");
                Intrinsics.checkNotNullParameter(style, "segmentCTAStyle");
                Intrinsics.checkNotNullParameter(function1, "purchaseButtonAction");
                Intrinsics.checkNotNullParameter(set, "ineligibleGuests");
                Intrinsics.checkNotNullParameter(list2, "segments");
                this.screenTitle = textWithAccessibility;
                this.viewTypes = list;
                this.segmentHeader = textWithAccessibility2;
                this.segmentCTAText = textWithAccessibility3;
                this.segmentCTAStyle = style;
                this.purchaseButtonAction = function1;
                this.completionDeeplink = str;
                this.ineligibleGuests = set;
                this.segments = list2;
                this.isOnboarded = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ScreenContentObtained copy$default(ScreenContentObtained screenContentObtained, TextWithAccessibility textWithAccessibility, List list, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAHyperionButton.Style style, Function1 function1, String str, Set set, List list2, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentObtained.screenTitle;
                }
                if ((i & 2) != 0) {
                    list = screenContentObtained.viewTypes;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility2 = screenContentObtained.segmentHeader;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility3 = screenContentObtained.segmentCTAText;
                }
                if ((i & 16) != 0) {
                    style = screenContentObtained.segmentCTAStyle;
                }
                if ((i & 32) != 0) {
                    function1 = screenContentObtained.purchaseButtonAction;
                }
                if ((i & 64) != 0) {
                    str = screenContentObtained.completionDeeplink;
                }
                if ((i & 128) != 0) {
                    set = screenContentObtained.ineligibleGuests;
                }
                if ((i & 256) != 0) {
                    list2 = screenContentObtained.segments;
                }
                if ((i & 512) != 0) {
                    z = screenContentObtained.isOnboarded;
                }
                List list3 = list2;
                boolean z2 = z;
                String str2 = str;
                Set set2 = set;
                MAHyperionButton.Style style2 = style;
                Function1 function2 = function1;
                return screenContentObtained.copy(textWithAccessibility, list, textWithAccessibility2, textWithAccessibility3, style2, function2, str2, set2, list3, z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final boolean getIsOnboarded() {
                return this.isOnboarded;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getSegmentHeader() {
                return this.segmentHeader;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getSegmentCTAText() {
                return this.segmentCTAText;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final MAHyperionButton.Style getSegmentCTAStyle() {
                return this.segmentCTAStyle;
            }

            @NotNull
            public final Function1<OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction, Unit> component6() {
                return this.purchaseButtonAction;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            @NotNull
            public final Set<OrionGuestModel> component8() {
                return this.ineligibleGuests;
            }

            @NotNull
            public final List<MAPricingSegmentsSectionData> component9() {
                return this.segments;
            }

            @NotNull
            public final ScreenContentObtained copy(@NotNull TextWithAccessibility screenTitle, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull TextWithAccessibility segmentHeader, @NotNull TextWithAccessibility segmentCTAText, @NotNull MAHyperionButton.Style segmentCTAStyle, @NotNull Function1<? super OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction, Unit> purchaseButtonAction, @Nullable String completionDeeplink, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull List<MAPricingSegmentsSectionData> segments, boolean isOnboarded) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(segmentHeader, "segmentHeader");
                Intrinsics.checkNotNullParameter(segmentCTAText, "segmentCTAText");
                Intrinsics.checkNotNullParameter(segmentCTAStyle, "segmentCTAStyle");
                Intrinsics.checkNotNullParameter(purchaseButtonAction, "purchaseButtonAction");
                Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
                Intrinsics.checkNotNullParameter(segments, "segments");
                return new ScreenContentObtained(screenTitle, viewTypes, segmentHeader, segmentCTAText, segmentCTAStyle, purchaseButtonAction, completionDeeplink, ineligibleGuests, segments, isOnboarded);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentObtained)) {
                    return false;
                }
                ScreenContentObtained screenContentObtained = (ScreenContentObtained) other;
                return Intrinsics.areEqual(this.screenTitle, screenContentObtained.screenTitle) && Intrinsics.areEqual(this.viewTypes, screenContentObtained.viewTypes) && Intrinsics.areEqual(this.segmentHeader, screenContentObtained.segmentHeader) && Intrinsics.areEqual(this.segmentCTAText, screenContentObtained.segmentCTAText) && this.segmentCTAStyle == screenContentObtained.segmentCTAStyle && Intrinsics.areEqual(this.purchaseButtonAction, screenContentObtained.purchaseButtonAction) && Intrinsics.areEqual(this.completionDeeplink, screenContentObtained.completionDeeplink) && Intrinsics.areEqual(this.ineligibleGuests, screenContentObtained.ineligibleGuests) && Intrinsics.areEqual(this.segments, screenContentObtained.segments) && this.isOnboarded == screenContentObtained.isOnboarded;
            }

            @Nullable
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            @NotNull
            public final Set<OrionGuestModel> getIneligibleGuests() {
                return this.ineligibleGuests;
            }

            @NotNull
            public final Function1<OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction, Unit> getPurchaseButtonAction() {
                return this.purchaseButtonAction;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final MAHyperionButton.Style getSegmentCTAStyle() {
                return this.segmentCTAStyle;
            }

            @NotNull
            public final TextWithAccessibility getSegmentCTAText() {
                return this.segmentCTAText;
            }

            @NotNull
            public final TextWithAccessibility getSegmentHeader() {
                return this.segmentHeader;
            }

            @NotNull
            public final List<MAPricingSegmentsSectionData> getSegments() {
                return this.segments;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                int iHashCode = ((((((((((this.screenTitle.hashCode() * 31) + this.viewTypes.hashCode()) * 31) + this.segmentHeader.hashCode()) * 31) + this.segmentCTAText.hashCode()) * 31) + this.segmentCTAStyle.hashCode()) * 31) + this.purchaseButtonAction.hashCode()) * 31;
                String str = this.completionDeeplink;
                return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.segments.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded);
            }

            public final boolean isOnboarded() {
                return this.isOnboarded;
            }

            @NotNull
            public String toString() {
                return "ScreenContentObtained(screenTitle=" + this.screenTitle + ", viewTypes=" + this.viewTypes + ", segmentHeader=" + this.segmentHeader + ", segmentCTAText=" + this.segmentCTAText + ", segmentCTAStyle=" + this.segmentCTAStyle + ", purchaseButtonAction=" + this.purchaseButtonAction + ", completionDeeplink=" + this.completionDeeplink + ", ineligibleGuests=" + this.ineligibleGuests + ", segments=" + this.segments + ", isOnboarded=" + this.isOnboarded + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "goBackOnDismiss", "", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "throwable", "", "retryTask", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;ZLcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getGoBackOnDismiss", "()Z", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "getThrowable", "()Ljava/lang/Throwable;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionErrors error;
            private final boolean goBackOnDismiss;

            @Nullable
            private final OrionFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final Function0<Unit> retryTask;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull OrionErrors orionErrors, boolean z, @Nullable OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, @NotNull Throwable th, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(orionErrors, "error");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Intrinsics.checkNotNullParameter(function0, "retryTask");
                this.error = orionErrors;
                this.goBackOnDismiss = z;
                this.loaderConfig = orionFullScreenLoaderConfig;
                this.throwable = th;
                this.retryTask = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, OrionErrors orionErrors, boolean z, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Throwable th, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionErrors = error.error;
                }
                if ((i & 2) != 0) {
                    z = error.goBackOnDismiss;
                }
                if ((i & 4) != 0) {
                    orionFullScreenLoaderConfig = error.loaderConfig;
                }
                if ((i & 8) != 0) {
                    th = error.throwable;
                }
                if ((i & 16) != 0) {
                    function0 = error.retryTask;
                }
                Function0 function1 = function0;
                OrionFullScreenLoaderConfig orionFullScreenLoaderConfig2 = orionFullScreenLoaderConfig;
                return error.copy(orionErrors, z, orionFullScreenLoaderConfig2, th, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionErrors getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.retryTask;
            }

            @NotNull
            public final Error copy(@NotNull OrionErrors error, boolean goBackOnDismiss, @Nullable OrionFullScreenLoaderConfig loaderConfig, @NotNull Throwable throwable, @NotNull Function0<Unit> retryTask) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(retryTask, "retryTask");
                return new Error(error, goBackOnDismiss, loaderConfig, throwable, retryTask);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.error, error.error) && this.goBackOnDismiss == error.goBackOnDismiss && Intrinsics.areEqual(this.loaderConfig, error.loaderConfig) && Intrinsics.areEqual(this.throwable, error.throwable) && Intrinsics.areEqual(this.retryTask, error.retryTask);
            }

            @NotNull
            public final OrionErrors getError() {
                return this.error;
            }

            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @Nullable
            public final OrionFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Function0<Unit> getRetryTask() {
                return this.retryTask;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                int iHashCode = ((this.error.hashCode() * 31) + Boolean.hashCode(this.goBackOnDismiss)) * 31;
                OrionFullScreenLoaderConfig orionFullScreenLoaderConfig = this.loaderConfig;
                return ((((iHashCode + (orionFullScreenLoaderConfig == null ? 0 : orionFullScreenLoaderConfig.hashCode())) * 31) + this.throwable.hashCode()) * 31) + this.retryTask.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ", goBackOnDismiss=" + this.goBackOnDismiss + ", loaderConfig=" + this.loaderConfig + ", throwable=" + this.throwable + ", retryTask=" + this.retryTask + ")";
            }

            public /* synthetic */ Error(OrionErrors orionErrors, boolean z, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Throwable th, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : orionFullScreenLoaderConfig, th, (i & 16) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pricing_segments.d
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                } : function0);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pricing_segments.MAPricingSegmentsViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pricing_segments.MAPricingSegmentsViewModel$initFlow$1", f = "MAPricingSegmentsViewModel.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMAPricingSegmentsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPricingSegmentsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$initFlow$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1374#2:125\n1460#2,5:126\n*S KotlinDebug\n*F\n+ 1 MAPricingSegmentsViewModel.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$initFlow$1\n*L\n75#1:125\n75#1:126,5\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MAPricingSegmentsNavData $navData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MAPricingSegmentsNavData mAPricingSegmentsNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navData = mAPricingSegmentsNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MAPricingSegmentsViewModel.this.new AnonymousClass1(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object screenContent;
            OrionPricingSegmentScreenContent orionPricingSegmentScreenContent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPricingSegmentsScreenContentRepository orionPricingSegmentsScreenContentRepository = MAPricingSegmentsViewModel.this.contentRepository;
                this.label = 1;
                screenContent = orionPricingSegmentsScreenContentRepository.getScreenContent(this);
                if (screenContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                screenContent = obj;
            }
            Result.Success success = (Result) screenContent;
            if (success instanceof Result.Success) {
                Map product = ((OrionPricingSegmentsScreenContent) success.getData()).getProduct();
                if (product != null && (orionPricingSegmentScreenContent = (OrionPricingSegmentScreenContent) product.get(OrionPricingSegmentProductType.GENIE_PLUS)) != null) {
                    MAPricingSegmentsViewModel mAPricingSegmentsViewModel = MAPricingSegmentsViewModel.this;
                    MAPricingSegmentsNavData mAPricingSegmentsNavData = this.$navData;
                    List<MAPricingSegmentsSectionViewType> items = mAPricingSegmentsViewModel.viewTypeFactory.getItems(orionPricingSegmentScreenContent, mAPricingSegmentsNavData);
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = items.iterator();
                    while (it.hasNext()) {
                        CollectionsKt.addAll(arrayList, CollectionsKt.listOf(new MADiffUtilAdapterItem[]{mAPricingSegmentsViewModel.viewTypeFactory.getHorizontalLineViewType(), (MAPricingSegmentsSectionViewType) it.next()}));
                    }
                    mAPricingSegmentsViewModel.stateLiveData.setValue(new UIState.ScreenContentObtained(orionPricingSegmentScreenContent.getPageTitle(), CollectionsKt.plus(CollectionsKt.listOf(new MADisplayMessageDelegateAdapter.DisplayMessageViewType[]{mAPricingSegmentsViewModel.viewTypeFactory.getHeaderViewType(orionPricingSegmentScreenContent.getHeading()), mAPricingSegmentsViewModel.viewTypeFactory.getParagraphViewType(orionPricingSegmentScreenContent.getParagraph())}), arrayList), orionPricingSegmentScreenContent.getSegmentHeading(), orionPricingSegmentScreenContent.getSegmentCTACopy(), mAPricingSegmentsViewModel.getButtonStyleFromString(orionPricingSegmentScreenContent.getSegmentCTAStyle()), new MAPricingSegmentsViewModel$initFlow$1$1$1(mAPricingSegmentsViewModel.navOutputs), mAPricingSegmentsNavData.getCompletionDeeplink(), mAPricingSegmentsNavData.getIneligibleGuests(), mAPricingSegmentsNavData.getSegments(), mAPricingSegmentsNavData.isOnboarded()));
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                MAPricingSegmentsViewModel.this.stateLiveData.setValue(new UIState.Error(new OrionErrors.General(false), false, null, ((Result.Failure) success).getException(), null, 22, null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MAPricingSegmentsViewModel(@NotNull OrionPricingSegmentsScreenContentRepository orionPricingSegmentsScreenContentRepository, @NotNull MAPricingSegmentsViewTypesFactory mAPricingSegmentsViewTypesFactory, @NotNull MAPricingSegmentsNavOutputs mAPricingSegmentsNavOutputs, @NotNull OrionFinishChangePartyActivityHelper orionFinishChangePartyActivityHelper) {
        Intrinsics.checkNotNullParameter(orionPricingSegmentsScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(mAPricingSegmentsViewTypesFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(mAPricingSegmentsNavOutputs, "navOutputs");
        Intrinsics.checkNotNullParameter(orionFinishChangePartyActivityHelper, "finishChangePartyActivityHelper");
        this.contentRepository = orionPricingSegmentsScreenContentRepository;
        this.viewTypeFactory = mAPricingSegmentsViewTypesFactory;
        this.navOutputs = mAPricingSegmentsNavOutputs;
        this.finishChangePartyActivityHelper = orionFinishChangePartyActivityHelper;
        this.stateLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final MAHyperionButton.Style getButtonStyleFromString(String style) {
        String lowerCase = style.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1174796206:
                if (lowerCase.equals("tertiary")) {
                    return MAHyperionButton.Style.TERTIARY;
                }
                break;
            case -817598092:
                if (lowerCase.equals("secondary")) {
                    return MAHyperionButton.Style.SECONDARY;
                }
                break;
            case -314765822:
                if (lowerCase.equals("primary")) {
                    return MAHyperionButton.Style.PRIMARY;
                }
                break;
            case 448241545:
                if (lowerCase.equals("transactional")) {
                    return MAHyperionButton.Style.TRANSACTIONAL;
                }
                break;
        }
        return MAHyperionButton.Style.SECONDARY;
    }

    public final void finishChangingSegmentedParty(@NotNull Set<OrionGuestModel> guests) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        this.finishChangePartyActivityHelper.finishActivity(new OrionChangePartyActivityResult.ChangeParty(guests));
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull MAPricingSegmentsNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(navData, null), 3, (Object) null);
    }
}
