package com.disney.wdpro.ma.orion.ui.pam.jam;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.Visibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.JamPurchaseUiState;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import com.disney.wdpro.ma.orion.ui.pam.jam.analytics.OrionPamJamAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.pam.jam.config.OrionPamJamPurchaseNavData;
import com.disney.wdpro.ma.orion.ui.pam.jam.factory.OrionPamJamPurchaseViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.pam.jam.navigation.OrionPamJamPurchaseScreenNavigator;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import j3.g3;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001IBO\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020,2\u0006\u0010\u0016\u001a\u00020+¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010/R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00100R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00101R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00102R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00103R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00104R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00105R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00106R\u0016\u00107\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010AR\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020?0C8F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0019\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0C8F¢\u0006\u0006\u001a\u0004\bG\u0010E¨\u0006J"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/navigation/OrionPamJamPurchaseScreenNavigator;", "pamJamPurchaseScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "orionInternalDeepLinks", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepository", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/analytics/OrionPamJamAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/pam/jam/navigation/OrionPamJamPurchaseScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;Lcom/disney/wdpro/ma/orion/ui/pam/jam/analytics/OrionPamJamAnalyticsHelper;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "data", "", "onModifyGuestHandlerClicked", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;)V", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifySinglePass;", "navigateToModifySinglePassFlow", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifySinglePass;)V", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleProduct;", "navigateToModifyBundleProductFlow", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleProduct;)V", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyPremier;", "navigateToModifyPremierFlow", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyPremier;)V", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory$ScreenState$OrderDetailFetchSuccessful;", "screenState", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", "getConfirmedState", "(Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory$ScreenState$OrderDetailFetchSuccessful;)Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$Loading;", "getLoadingState", "()Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/config/OrionPamJamPurchaseNavData;", "Lkotlinx/coroutines/f2;", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/pam/jam/config/OrionPamJamPurchaseNavData;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/factory/OrionPamJamPurchaseViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/navigation/OrionPamJamPurchaseScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/analytics/OrionPamJamAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "navData", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/config/OrionPamJamPurchaseNavData;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "", "initialized", "Z", "Lzm0/d0;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseViewModel$JamPurchaseTitleDisplayState;", "_screenTitleFlow", "Lzm0/d0;", "_uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getScreenTitleFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "screenTitleFlow", "getUiStateFlow", "uiStateFlow", "JamPurchaseTitleDisplayState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamJamPurchaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamJamPurchaseViewModel.kt\ncom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseViewModel\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,206:1\n27#2,5:207\n*S KotlinDebug\n*F\n+ 1 OrionPamJamPurchaseViewModel.kt\ncom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseViewModel\n*L\n110#1:207,5\n*E\n"})
public final class OrionPamJamPurchaseViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<JamPurchaseTitleDisplayState> _screenTitleFlow;

    @NotNull
    private final d0<JamPurchaseUiState> _uiState;

    @NotNull
    private final OrionPamJamAnalyticsHelper analyticsHelper;

    @NotNull
    private final o crashHelper;
    private boolean initialized;
    private OrionPamJamPurchaseNavData navData;

    @NotNull
    private final OrionInternalDeepLinks orionInternalDeepLinks;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepository;

    @NotNull
    private OrionPamJamPurchaseScreenNavigator pamJamPurchaseScreenNavigator;
    private OrionJamPurchaseModalScreenContent screenContent;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionJamPurchaseModalScreenContent> screenContentRepository;

    @NotNull
    private final x time;

    @NotNull
    private final OrionPamJamPurchaseViewTypeFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/OrionPamJamPurchaseViewModel$JamPurchaseTitleDisplayState;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamPurchaseTitleDisplayState {
        public static final int $stable = 0;

        @NotNull
        private final TextWithAccessibility title;

        public JamPurchaseTitleDisplayState(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ JamPurchaseTitleDisplayState copy$default(JamPurchaseTitleDisplayState jamPurchaseTitleDisplayState, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = jamPurchaseTitleDisplayState.title;
            }
            return jamPurchaseTitleDisplayState.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final JamPurchaseTitleDisplayState copy(@NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new JamPurchaseTitleDisplayState(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JamPurchaseTitleDisplayState) && Intrinsics.areEqual(this.title, ((JamPurchaseTitleDisplayState) other).title);
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "JamPurchaseTitleDisplayState(title=" + this.title + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModifyState.values().length];
            try {
                iArr[ModifyState.MULTI_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModifyState.SINGLE_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModifyState.PREMIER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseViewModel$initFlow$1", f = "OrionPamJamPurchaseViewModel.kt", i = {1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {78, 96, 98, 100}, m = "invokeSuspend", n = {"result", "screenState", "screenHeading", "result", "screenState", "screenHeading", "result", "screenState", "screenHeading"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionPamJamPurchaseNavData $data;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseViewModel$initFlow$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ModifyState.values().length];
                try {
                    iArr[ModifyState.PREMIER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ModifyState.MULTI_PASS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionPamJamPurchaseNavData orionPamJamPurchaseNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$data = orionPamJamPurchaseNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamJamPurchaseViewModel.this.new AnonymousClass1(this.$data, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:61:0x0184  */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x01aa, code lost:
        
            if (r14.emit(r5, r13) == r0) goto L64;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result result;
            TextWithAccessibility heading;
            OrionPamJamPurchaseViewTypeFactory.ScreenState.OrderDetailFetchSuccessful orderDetailFetchSuccessful;
            d0 d0Var;
            JamPurchaseUiState.Loading loadingState;
            OrionPamJamPurchaseViewTypeFactory.ScreenState.OrderDetailFetchSuccessful orderDetailFetchSuccessful2;
            Result result2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (OrionPamJamPurchaseViewModel.this.initialized) {
                    return Unit.INSTANCE;
                }
                OrionPamJamPurchaseViewModel.this.navData = this.$data;
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = OrionPamJamPurchaseViewModel.this.screenContentRepository;
                this.label = 1;
                obj = mAScreenContentSuspendRepository.getScreenContent(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    heading = (TextWithAccessibility) this.L$2;
                    orderDetailFetchSuccessful = (OrionPamJamPurchaseViewTypeFactory.ScreenState.OrderDetailFetchSuccessful) this.L$1;
                    Result result3 = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    result = result3;
                    d0Var = OrionPamJamPurchaseViewModel.this._uiState;
                    loadingState = OrionPamJamPurchaseViewModel.this.getLoadingState();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = orderDetailFetchSuccessful;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(heading);
                    this.label = 3;
                    if (d0Var.emit(loadingState, this) != coroutine_suspended) {
                        orderDetailFetchSuccessful2 = orderDetailFetchSuccessful;
                        result2 = result;
                        d0 d0Var2 = OrionPamJamPurchaseViewModel.this._uiState;
                        JamPurchaseUiState confirmedState = OrionPamJamPurchaseViewModel.this.getConfirmedState(orderDetailFetchSuccessful2);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(orderDetailFetchSuccessful2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(heading);
                        this.label = 4;
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    heading = (TextWithAccessibility) this.L$2;
                    orderDetailFetchSuccessful2 = (OrionPamJamPurchaseViewTypeFactory.ScreenState.OrderDetailFetchSuccessful) this.L$1;
                    result2 = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    d0 d0Var3 = OrionPamJamPurchaseViewModel.this._uiState;
                    JamPurchaseUiState confirmedState2 = OrionPamJamPurchaseViewModel.this.getConfirmedState(orderDetailFetchSuccessful2);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(orderDetailFetchSuccessful2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(heading);
                    this.label = 4;
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            return Unit.INSTANCE;
            result = (Result) obj;
            if (result instanceof Result.Success) {
                OrionPamJamPurchaseViewModel.this.screenContent = (OrionJamPurchaseModalScreenContent) ((Result.Success) result).getData();
                OrionPamJamPurchaseNavData orionPamJamPurchaseNavData = OrionPamJamPurchaseViewModel.this.navData;
                OrionPamJamPurchaseNavData orionPamJamPurchaseNavData2 = null;
                if (orionPamJamPurchaseNavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamJamPurchaseNavData = null;
                }
                List<OrderDetails> modifiableOrders = orionPamJamPurchaseNavData.getModifiableOrders();
                OrionPamJamPurchaseViewModel$initFlow$1$screenState$1 orionPamJamPurchaseViewModel$initFlow$1$screenState$1 = new OrionPamJamPurchaseViewModel$initFlow$1$screenState$1(OrionPamJamPurchaseViewModel.this);
                OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent = OrionPamJamPurchaseViewModel.this.screenContent;
                if (orionJamPurchaseModalScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionJamPurchaseModalScreenContent = null;
                }
                OrionPamJamPurchaseNavData orionPamJamPurchaseNavData3 = OrionPamJamPurchaseViewModel.this.navData;
                if (orionPamJamPurchaseNavData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamJamPurchaseNavData3 = null;
                }
                OrionPamJamPurchaseViewTypeFactory.ScreenState.OrderDetailFetchSuccessful orderDetailFetchSuccessful3 = new OrionPamJamPurchaseViewTypeFactory.ScreenState.OrderDetailFetchSuccessful(orionJamPurchaseModalScreenContent, modifiableOrders, orionPamJamPurchaseNavData3.getModifyState(), orionPamJamPurchaseViewModel$initFlow$1$screenState$1);
                OrionPamJamPurchaseNavData orionPamJamPurchaseNavData4 = OrionPamJamPurchaseViewModel.this.navData;
                if (orionPamJamPurchaseNavData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionPamJamPurchaseNavData4 = null;
                }
                int i2 = WhenMappings.$EnumSwitchMapping$0[orionPamJamPurchaseNavData4.getModifyState().ordinal()];
                if (i2 == 1) {
                    OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent2 = OrionPamJamPurchaseViewModel.this.screenContent;
                    if (orionJamPurchaseModalScreenContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionJamPurchaseModalScreenContent2 = null;
                    }
                    heading = orionJamPurchaseModalScreenContent2.getPremiumContent().getHeading();
                } else if (i2 != 2) {
                    OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent3 = OrionPamJamPurchaseViewModel.this.screenContent;
                    if (orionJamPurchaseModalScreenContent3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionJamPurchaseModalScreenContent3 = null;
                    }
                    heading = orionJamPurchaseModalScreenContent3.getMultiPassContent().getHeading();
                } else {
                    OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent4 = OrionPamJamPurchaseViewModel.this.screenContent;
                    if (orionJamPurchaseModalScreenContent4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionJamPurchaseModalScreenContent4 = null;
                    }
                    heading = orionJamPurchaseModalScreenContent4.getMultiPassContent().getHeading();
                }
                OrionPamJamAnalyticsHelper orionPamJamAnalyticsHelper = OrionPamJamPurchaseViewModel.this.analyticsHelper;
                OrionPamJamPurchaseNavData orionPamJamPurchaseNavData5 = OrionPamJamPurchaseViewModel.this.navData;
                if (orionPamJamPurchaseNavData5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                } else {
                    orionPamJamPurchaseNavData2 = orionPamJamPurchaseNavData5;
                }
                orionPamJamAnalyticsHelper.trackStateJamScreenLoad(orionPamJamPurchaseNavData2.getModifyState());
                d0 d0Var4 = OrionPamJamPurchaseViewModel.this._screenTitleFlow;
                JamPurchaseTitleDisplayState jamPurchaseTitleDisplayState = new JamPurchaseTitleDisplayState(heading);
                this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                this.L$1 = orderDetailFetchSuccessful3;
                this.L$2 = SpillingKt.nullOutSpilledVariable(heading);
                this.label = 2;
                if (d0Var4.emit(jamPurchaseTitleDisplayState, this) != coroutine_suspended) {
                    orderDetailFetchSuccessful = orderDetailFetchSuccessful3;
                    d0Var = OrionPamJamPurchaseViewModel.this._uiState;
                    loadingState = OrionPamJamPurchaseViewModel.this.getLoadingState();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = orderDetailFetchSuccessful;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(heading);
                    this.label = 3;
                    if (d0Var.emit(loadingState, this) != coroutine_suspended) {
                        orderDetailFetchSuccessful2 = orderDetailFetchSuccessful;
                        result2 = result;
                        d0 d0Var5 = OrionPamJamPurchaseViewModel.this._uiState;
                        JamPurchaseUiState confirmedState3 = OrionPamJamPurchaseViewModel.this.getConfirmedState(orderDetailFetchSuccessful2);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(orderDetailFetchSuccessful2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(heading);
                        this.label = 4;
                    }
                }
                return coroutine_suspended;
            }
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionPamJamPurchaseViewModel.this.crashHelper.recordHandledException(((Result.Failure) result).getException());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionPamJamPurchaseViewModel(@NotNull MAScreenContentSuspendRepository<OrionJamPurchaseModalScreenContent> mAScreenContentSuspendRepository, @NotNull OrionPamJamPurchaseViewTypeFactory orionPamJamPurchaseViewTypeFactory, @NotNull OrionPamJamPurchaseScreenNavigator orionPamJamPurchaseScreenNavigator, @NotNull OrionInternalDeepLinks orionInternalDeepLinks, @NotNull o oVar, @NotNull PamFlowTypeRepository pamFlowTypeRepository, @NotNull OrionPamJamAnalyticsHelper orionPamJamAnalyticsHelper, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(orionPamJamPurchaseViewTypeFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(orionPamJamPurchaseScreenNavigator, "pamJamPurchaseScreenNavigator");
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "orionInternalDeepLinks");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        Intrinsics.checkNotNullParameter(orionPamJamAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.screenContentRepository = mAScreenContentSuspendRepository;
        this.viewItemsFactory = orionPamJamPurchaseViewTypeFactory;
        this.pamJamPurchaseScreenNavigator = orionPamJamPurchaseScreenNavigator;
        this.orionInternalDeepLinks = orionInternalDeepLinks;
        this.crashHelper = oVar;
        this.pamFlowTypeRepository = pamFlowTypeRepository;
        this.analyticsHelper = orionPamJamAnalyticsHelper;
        this.time = xVar;
        this._screenTitleFlow = s0.a(new JamPurchaseTitleDisplayState(TextWithAccessibility.Companion.empty()));
        this._uiState = s0.a((Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JamPurchaseUiState getConfirmedState(OrionPamJamPurchaseViewTypeFactory.ScreenState.OrderDetailFetchSuccessful screenState) throws NoWhenBranchMatchedException {
        Result.Success successInvoke = this.viewItemsFactory.invoke(screenState);
        if (successInvoke instanceof Result.Success) {
            return (JamPurchaseUiState) successInvoke.getData();
        }
        if (!(successInvoke instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(((Result.Failure) successInvoke).getException());
        OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent = this.screenContent;
        OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent2 = null;
        if (orionJamPurchaseModalScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionJamPurchaseModalScreenContent = null;
        }
        String errorBannerTitle = orionJamPurchaseModalScreenContent.getErrorBannerTitle();
        OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent3 = this.screenContent;
        if (orionJamPurchaseModalScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionJamPurchaseModalScreenContent3 = null;
        }
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility(errorBannerTitle, orionJamPurchaseModalScreenContent3.getErrorBannerTitle()), 0, (g3) null, (MAPadding) null, 14, (DefaultConstructorMarker) null);
        OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent4 = this.screenContent;
        if (orionJamPurchaseModalScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionJamPurchaseModalScreenContent4 = null;
        }
        String errorBannerMessage = orionJamPurchaseModalScreenContent4.getErrorBannerMessage();
        OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent5 = this.screenContent;
        if (orionJamPurchaseModalScreenContent5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            orionJamPurchaseModalScreenContent2 = orionJamPurchaseModalScreenContent5;
        }
        return new JamPurchaseUiState.Error(new MABannerConfig.BannerMessage(mATextStyleConfig, new MATextStyleConfig(new TextWithAccessibility(errorBannerMessage, orionJamPurchaseModalScreenContent2.getErrorBannerMessage()), 0, (g3) null, (MAPadding) null, 14, (DefaultConstructorMarker) null), new Visibility(true), false, (Function0) null, 24, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JamPurchaseUiState.Loading getLoadingState() {
        OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent = this.screenContent;
        if (orionJamPurchaseModalScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionJamPurchaseModalScreenContent = null;
        }
        return new JamPurchaseUiState.Loading(orionJamPurchaseModalScreenContent.getLoaderText());
    }

    private final void navigateToModifyBundleProductFlow(OrionInternalDeepLinks.Links.Pam.ModifyBundleProduct data) {
        String string = this.orionInternalDeepLinks.getString(data);
        this.pamFlowTypeRepository.setInitialRoute(string);
        this.pamJamPurchaseScreenNavigator.navigateToPamModifyBundleProductFlow(new OrionFlutterActivityConfig(string, null, null, 6, null));
    }

    private final void navigateToModifyPremierFlow(OrionInternalDeepLinks.Links.Pam.ModifyPremier data) {
        String string = this.orionInternalDeepLinks.getString(data);
        this.pamFlowTypeRepository.setInitialRoute(string);
        this.pamJamPurchaseScreenNavigator.navigateToPremierModifyFlow(new OrionFlutterActivityConfig(string, null, null, 6, null));
    }

    private final void navigateToModifySinglePassFlow(OrionInternalDeepLinks.Links.Pam.ModifySinglePass data) {
        String string = this.orionInternalDeepLinks.getString(data);
        this.pamFlowTypeRepository.setInitialRoute(string);
        this.pamJamPurchaseScreenNavigator.navigateToPamModifySinglePassFlow(new OrionFlutterActivityConfig(string, null, null, 6, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onModifyGuestHandlerClicked(OrderDetails data) throws NoWhenBranchMatchedException {
        o oVar = this.crashHelper;
        try {
            this.analyticsHelper.trackStateJamModifyGuestClicked(data.getModifyState());
            int i = WhenMappings.$EnumSwitchMapping$0[data.getModifyState().ordinal()];
            String str = "";
            if (i == 1) {
                String orderId = data.getOrderId();
                if (orderId == null) {
                    orderId = "";
                }
                String orderItemId = data.getOrderItemId();
                navigateToModifyBundleProductFlow(new OrionInternalDeepLinks.Links.Pam.ModifyBundleProduct(orderId, orderItemId == null ? "" : orderItemId, null, 4, null));
            } else if (i == 2) {
                String orderId2 = data.getOrderId();
                if (orderId2 == null) {
                    orderId2 = "";
                }
                String orderItemId2 = data.getOrderItemId();
                if (orderItemId2 == null) {
                    orderItemId2 = "";
                }
                String facilityId = data.getFacilityId();
                String str2 = facilityId == null ? "" : facilityId;
                String string = TimeExtensionsKt.toLocalDate(this.time).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                navigateToModifySinglePassFlow(new OrionInternalDeepLinks.Links.Pam.ModifySinglePass(orderId2, orderItemId2, str2, string, null, 16, null));
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                String orderId3 = data.getOrderId();
                if (orderId3 == null) {
                    orderId3 = "";
                }
                String orderItemId3 = data.getOrderItemId();
                if (orderItemId3 != null) {
                    str = orderItemId3;
                }
                navigateToModifyPremierFlow(new OrionInternalDeepLinks.Links.Pam.ModifyPremier(orderId3, str));
            }
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    @NotNull
    public final StateFlow<JamPurchaseTitleDisplayState> getScreenTitleFlow() {
        return k.c(this._screenTitleFlow);
    }

    @NotNull
    public final StateFlow<JamPurchaseUiState> getUiStateFlow() {
        return k.c(this._uiState);
    }

    @NotNull
    public final f2 initFlow(@NotNull OrionPamJamPurchaseNavData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(data, null), 3, (Object) null);
    }
}
