package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesScreenState;
import com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2.OrionEligibleExperiencesRepositoryV2;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.analytics.OrionGeniePlusV2EligibleExperiencesAnalyticsHelper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.h0;
import po0.j0;
import po0.k;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002:;B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u001b\u0010\u001a\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010&R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020$008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020*008F¢\u0006\u0006\u001a\u0004\b4\u00102R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020-068F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/v2/OrionEligibleExperiencesRepositoryV2;", "eligibleExperiencesRepository", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesSortingProvider;", "experiencesSortingProvider", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/analytics/OrionGeniePlusV2EligibleExperiencesAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;", "errorMessageContentRepository", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory;Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/v2/OrionEligibleExperiencesRepositoryV2;Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesSortingProvider;Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/analytics/OrionGeniePlusV2EligibleExperiencesAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;)V", "", "fetchEligibleExperiences", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRetryCtaClicked", "()V", "onCloseCtaClicked", "", "", "parkIds", "initialize", "(Ljava/util/List;)V", "onModalDismissed", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewItemsFactory;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/v2/OrionEligibleExperiencesRepositoryV2;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesSortingProvider;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/analytics/OrionGeniePlusV2EligibleExperiencesAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesScreenState;", "_uiStateLiveData", "Landroidx/lifecycle/r0;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$ScreenContentError;", "_screenContentErrorLiveData", "Lpo0/c0;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$EligibleExperiencesScreenEvent;", "_eventsFlow", "Lpo0/c0;", "Landroidx/lifecycle/m0;", "getUiStateLiveData", "()Landroidx/lifecycle/m0;", "uiStateLiveData", "getScreenContentErrorLiveData", "screenContentErrorLiveData", "Lpo0/h0;", "getEventsFlow", "()Lpo0/h0;", "eventsFlow", "ScreenContentError", "EligibleExperiencesScreenEvent", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEligibleExperiencesModalViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final c0<EligibleExperiencesScreenEvent> _eventsFlow;

    @NotNull
    private final r0<ScreenContentError> _screenContentErrorLiveData;

    @NotNull
    private final r0<OrionEligibleExperiencesScreenState> _uiStateLiveData;

    @NotNull
    private final OrionGeniePlusV2EligibleExperiencesAnalyticsHelper analyticsHelper;

    @NotNull
    private final OrionEligibleExperiencesRepositoryV2 eligibleExperiencesRepository;

    @NotNull
    private final OrionErrorMessageContentRepository errorMessageContentRepository;

    @NotNull
    private final OrionEligibleExperiencesSortingProvider experiencesSortingProvider;
    private List<String> parkIds;
    private OrionEligibleExperiencesV2ScreenContent screenContent;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent> screenContentRepository;

    @NotNull
    private final OrionEligibleExperiencesModalViewItemsFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$EligibleExperiencesScreenEvent;", "", "<init>", "()V", "CloseModalEvent", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$EligibleExperiencesScreenEvent$CloseModalEvent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class EligibleExperiencesScreenEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$EligibleExperiencesScreenEvent$CloseModalEvent;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$EligibleExperiencesScreenEvent;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class CloseModalEvent extends EligibleExperiencesScreenEvent {
            public static final int $stable = 0;

            @NotNull
            public static final CloseModalEvent INSTANCE = new CloseModalEvent();

            private CloseModalEvent() {
                super(null);
            }
        }

        public /* synthetic */ EligibleExperiencesScreenEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private EligibleExperiencesScreenEvent() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalViewModel$ScreenContentError;", "", "bannerConfig", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;)V", "getBannerConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ScreenContentError {
        public static final int $stable = MABannerConfig.$stable;

        @NotNull
        private final MABannerConfig bannerConfig;

        public ScreenContentError(@NotNull MABannerConfig mABannerConfig) {
            Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
            this.bannerConfig = mABannerConfig;
        }

        public static /* synthetic */ ScreenContentError copy$default(ScreenContentError screenContentError, MABannerConfig mABannerConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mABannerConfig = screenContentError.bannerConfig;
            }
            return screenContentError.copy(mABannerConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MABannerConfig getBannerConfig() {
            return this.bannerConfig;
        }

        @NotNull
        public final ScreenContentError copy(@NotNull MABannerConfig bannerConfig) {
            Intrinsics.checkNotNullParameter(bannerConfig, "bannerConfig");
            return new ScreenContentError(bannerConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScreenContentError) && Intrinsics.areEqual(this.bannerConfig, ((ScreenContentError) other).bannerConfig);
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
            return "ScreenContentError(bannerConfig=" + this.bannerConfig + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$fetchEligibleExperiences$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel", f = "OrionEligibleExperiencesModalViewModel.kt", i = {}, l = {79}, m = "fetchEligibleExperiences", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionEligibleExperiencesModalViewModel.this.fetchEligibleExperiences(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$initialize$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$initialize$1", f = "OrionEligibleExperiencesModalViewModel.kt", i = {1}, l = {61, 64}, m = "invokeSuspend", n = {"contentResult"}, s = {"L$0"}, v = 1)
    static final class C00841 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$initialize$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C00071 extends FunctionReferenceImpl implements Function0<Unit> {
            C00071(Object obj) {
                super(0, obj, OrionEligibleExperiencesModalViewModel.class, "onCloseCtaClicked", "onCloseCtaClicked()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m752invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m752invoke() {
                ((OrionEligibleExperiencesModalViewModel) ((CallableReference) this).receiver).onCloseCtaClicked();
            }
        }

        C00841(Continuation<? super C00841> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionEligibleExperiencesModalViewModel.this.new C00841(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
        
            if (r1.fetchEligibleExperiences(r4) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws kotlin.NoWhenBranchMatchedException, com.disney.wdpro.ma.orion.ui.errors.OrionDocumentFieldsNotFoundException {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r4 = r4.L$0
                com.disney.wdpro.ma.support.core.result.Result r4 = (com.disney.wdpro.ma.support.core.result.Result) r4
                kotlin.ResultKt.throwOnFailure(r5)
                goto L81
            L16:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L34
            L22:
                kotlin.ResultKt.throwOnFailure(r5)
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel r5 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.this
                com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository r5 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.access$getScreenContentRepository$p(r5)
                r4.label = r3
                java.lang.Object r5 = r5.getScreenContent(r4)
                if (r5 != r0) goto L34
                goto L58
            L34:
                com.disney.wdpro.ma.support.core.result.Result r5 = (com.disney.wdpro.ma.support.core.result.Result) r5
                boolean r1 = r5 instanceof com.disney.wdpro.ma.support.core.result.Result.Success
                if (r1 == 0) goto L59
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel r1 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.this
                r3 = r5
                com.disney.wdpro.ma.support.core.result.Result$Success r3 = (com.disney.wdpro.ma.support.core.result.Result.Success) r3
                java.lang.Object r3 = r3.getData()
                com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContent r3 = (com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContent) r3
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.access$setScreenContent$p(r1, r3)
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel r1 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.this
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r4.L$0 = r5
                r4.label = r2
                java.lang.Object r4 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.access$fetchEligibleExperiences(r1, r4)
                if (r4 != r0) goto L81
            L58:
                return r0
            L59:
                boolean r5 = r5 instanceof com.disney.wdpro.ma.support.core.result.Result.Failure
                if (r5 == 0) goto L84
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel r5 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.this
                com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository r5 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.access$getErrorMessageContentRepository$p(r5)
                com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessage r5 = r5.getGeneralErrorContent()
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel r0 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.this
                androidx.lifecycle.r0 r0 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.access$get_screenContentErrorLiveData$p(r0)
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel r1 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.this
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewItemsFactory r1 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.access$getViewItemsFactory$p(r1)
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$initialize$1$1 r2 = new com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$initialize$1$1
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel r4 = com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.this
                r2.<init>(r4)
                com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$ScreenContentError r4 = r1.getContentErrorState(r5, r2)
                r0.setValue(r4)
            L81:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L84:
                kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                r4.<init>()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel.C00841.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$onCloseCtaClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$onCloseCtaClicked$1", f = "OrionEligibleExperiencesModalViewModel.kt", i = {}, l = {OppErrorCodes.SERVICES_UNAVAILABLE}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00851 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00851(Continuation<? super C00851> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionEligibleExperiencesModalViewModel.this.new C00851(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionEligibleExperiencesModalViewModel.this.onModalDismissed();
                c0 c0Var = OrionEligibleExperiencesModalViewModel.this._eventsFlow;
                EligibleExperiencesScreenEvent.CloseModalEvent closeModalEvent = EligibleExperiencesScreenEvent.CloseModalEvent.INSTANCE;
                this.label = 1;
                if (c0Var.emit(closeModalEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$onRetryCtaClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesModalViewModel$onRetryCtaClicked$1", f = "OrionEligibleExperiencesModalViewModel.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00861 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00861(Continuation<? super C00861> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionEligibleExperiencesModalViewModel.this.new C00861(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionEligibleExperiencesModalViewModel orionEligibleExperiencesModalViewModel = OrionEligibleExperiencesModalViewModel.this;
                this.label = 1;
                if (orionEligibleExperiencesModalViewModel.fetchEligibleExperiences(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionEligibleExperiencesModalViewModel(@NotNull OrionEligibleExperiencesModalViewItemsFactory orionEligibleExperiencesModalViewItemsFactory, @NotNull MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent> mAScreenContentSuspendRepository, @NotNull OrionEligibleExperiencesRepositoryV2 orionEligibleExperiencesRepositoryV2, @NotNull OrionEligibleExperiencesSortingProvider orionEligibleExperiencesSortingProvider, @NotNull OrionGeniePlusV2EligibleExperiencesAnalyticsHelper orionGeniePlusV2EligibleExperiencesAnalyticsHelper, @NotNull OrionErrorMessageContentRepository orionErrorMessageContentRepository) {
        Intrinsics.checkNotNullParameter(orionEligibleExperiencesModalViewItemsFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(orionEligibleExperiencesRepositoryV2, "eligibleExperiencesRepository");
        Intrinsics.checkNotNullParameter(orionEligibleExperiencesSortingProvider, "experiencesSortingProvider");
        Intrinsics.checkNotNullParameter(orionGeniePlusV2EligibleExperiencesAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionErrorMessageContentRepository, "errorMessageContentRepository");
        this.viewItemsFactory = orionEligibleExperiencesModalViewItemsFactory;
        this.screenContentRepository = mAScreenContentSuspendRepository;
        this.eligibleExperiencesRepository = orionEligibleExperiencesRepositoryV2;
        this.experiencesSortingProvider = orionEligibleExperiencesSortingProvider;
        this.analyticsHelper = orionGeniePlusV2EligibleExperiencesAnalyticsHelper;
        this.errorMessageContentRepository = orionErrorMessageContentRepository;
        this._uiStateLiveData = new r0<>();
        this._screenContentErrorLiveData = new r0<>();
        this._eventsFlow = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchEligibleExperiences(Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        OrionEligibleExperiencesModalViewItemsFactory.EligibleExperiencesRetrievalStates unableToDisplayExperiencesState;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object eligibleExperiences = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(eligibleExperiences);
            r0<OrionEligibleExperiencesScreenState> r0Var = this._uiStateLiveData;
            OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent2 = this.screenContent;
            if (orionEligibleExperiencesV2ScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                orionEligibleExperiencesV2ScreenContent2 = null;
            }
            r0Var.setValue(new OrionEligibleExperiencesScreenState.Loading(orionEligibleExperiencesV2ScreenContent2.getLoader().getTextWithAccessibility()));
            OrionEligibleExperiencesRepositoryV2 orionEligibleExperiencesRepositoryV2 = this.eligibleExperiencesRepository;
            List<String> list = this.parkIds;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkIds");
                list = null;
            }
            anonymousClass1.label = 1;
            eligibleExperiences = orionEligibleExperiencesRepositoryV2.getEligibleExperiences(list, anonymousClass1);
            if (eligibleExperiences == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(eligibleExperiences);
        }
        Result.Success success = (Result) eligibleExperiences;
        if (success instanceof Result.Success) {
            OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent3 = this.screenContent;
            if (orionEligibleExperiencesV2ScreenContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                orionEligibleExperiencesV2ScreenContent = orionEligibleExperiencesV2ScreenContent3;
            }
            unableToDisplayExperiencesState = new OrionEligibleExperiencesModalViewItemsFactory.EligibleExperiencesRetrievalStates.ExperiencesRetrieved(orionEligibleExperiencesV2ScreenContent, CollectionsKt.sortedWith((Iterable) success.getData(), this.experiencesSortingProvider.getSortingComparator()));
        } else {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionEligibleExperiencesV2ScreenContent orionEligibleExperiencesV2ScreenContent4 = this.screenContent;
            if (orionEligibleExperiencesV2ScreenContent4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                orionEligibleExperiencesV2ScreenContent = orionEligibleExperiencesV2ScreenContent4;
            }
            unableToDisplayExperiencesState = new OrionEligibleExperiencesModalViewItemsFactory.EligibleExperiencesRetrievalStates.UnableToDisplayExperiencesState(orionEligibleExperiencesV2ScreenContent, new OrionEligibleExperiencesModalViewModel$fetchEligibleExperiences$input$1(this), new OrionEligibleExperiencesModalViewModel$fetchEligibleExperiences$input$2(this));
        }
        this._uiStateLiveData.setValue(this.viewItemsFactory.getUIStateFor(unableToDisplayExperiencesState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCloseCtaClicked() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00851(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRetryCtaClicked() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00861(null), 3, (Object) null);
    }

    @NotNull
    public final h0<EligibleExperiencesScreenEvent> getEventsFlow() {
        return k.b(this._eventsFlow);
    }

    @NotNull
    public final m0<ScreenContentError> getScreenContentErrorLiveData() {
        return this._screenContentErrorLiveData;
    }

    @NotNull
    public final m0<OrionEligibleExperiencesScreenState> getUiStateLiveData() {
        return this._uiStateLiveData;
    }

    public final void initialize(@NotNull List<String> parkIds) {
        Intrinsics.checkNotNullParameter(parkIds, "parkIds");
        this.parkIds = parkIds;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00841(null), 3, (Object) null);
    }

    public final void onModalDismissed() {
        this.analyticsHelper.trackActionSwipeClose();
    }
}
