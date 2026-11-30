package com.disney.wdpro.mmdp.allset;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.allset.adapter.MmdpAllSetViewTypeFactory;
import com.disney.wdpro.mmdp.allset.analytics.MmdpAllSetAnalyticsHelper;
import com.disney.wdpro.mmdp.common.adapter.MmdpCtaDA;
import com.disney.wdpro.mmdp.common.analytics.model.MmdpAnalyticsPass;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationContent;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.content.MmdpAllSetScreenContent;
import com.disney.wdpro.mmdp.data.repositories.content.allset.MmdpAllSetContentRepository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001'B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001b\u0010\u0017\u001a\u00020\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020 0#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/mmdp/data/repositories/content/allset/MmdpAllSetContentRepository;", "allSetRepository", "Lcom/disney/wdpro/mmdp/allset/adapter/MmdpAllSetViewTypeFactory;", "allSetViewTypeFactory", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "themesCache", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "flowCompletionCache", "Lcom/disney/wdpro/mmdp/allset/analytics/MmdpAllSetAnalyticsHelper;", "allSetAnalyticsHelper", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "screenNavigationHelper", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/allset/MmdpAllSetContentRepository;Lcom/disney/wdpro/mmdp/allset/adapter/MmdpAllSetViewTypeFactory;Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;Lcom/disney/wdpro/mmdp/allset/analytics/MmdpAllSetAnalyticsHelper;Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;)V", "", "onAddPassesSelected", "()V", "onDoneSelected", "", "Lcom/disney/wdpro/mmdp/common/analytics/model/MmdpAnalyticsPass;", "analyticsPasses", "startFlow", "(Ljava/util/List;)V", "Lcom/disney/wdpro/mmdp/data/repositories/content/allset/MmdpAllSetContentRepository;", "Lcom/disney/wdpro/mmdp/allset/adapter/MmdpAllSetViewTypeFactory;", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "Lcom/disney/wdpro/mmdp/allset/analytics/MmdpAllSetAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState;", "_uiState", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getUiState", "()Landroidx/lifecycle/m0;", "uiState", "UiState", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpAllSetViewModel extends r1 {

    @NotNull
    private final r0<UiState> _uiState;

    @NotNull
    private final MmdpAllSetAnalyticsHelper allSetAnalyticsHelper;

    @NotNull
    private final MmdpAllSetContentRepository allSetRepository;

    @NotNull
    private final MmdpAllSetViewTypeFactory allSetViewTypeFactory;

    @NotNull
    private final MmdpEnrollmentFlowCompletionCache flowCompletionCache;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @NotNull
    private final MmdpThemesCache themesCache;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState;", "", "<init>", "()V", "ScreenInfoRetrieved", "ErrorRetrievingCMS", "Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState$ErrorRetrievingCMS;", "Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState$ScreenInfoRetrieved;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState$ErrorRetrievingCMS;", "Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorRetrievingCMS extends UiState {

            @NotNull
            public static final ErrorRetrievingCMS INSTANCE = new ErrorRetrievingCMS();

            private ErrorRetrievingCMS() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0010¨\u0006$"}, d2 = {"Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState$ScreenInfoRetrieved;", "Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "title", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "animationAsset", "", "Lcom/disney/wdpro/commons/adapter/g;", "viewTypes", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;Ljava/util/List;)V", "component1", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "component2", "()Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "component3", "()Ljava/util/List;", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;Ljava/util/List;)Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState$ScreenInfoRetrieved;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getTitle", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationContent;", "getAnimationAsset", "Ljava/util/List;", "getViewTypes", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenInfoRetrieved extends UiState {

            @Nullable
            private final MmdpAnimationContent animationAsset;

            @NotNull
            private final MmdpAccessibilityText title;

            @NotNull
            private final List<g> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenInfoRetrieved(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @Nullable MmdpAnimationContent mmdpAnimationContent, @NotNull List<? extends g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "title");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.title = mmdpAccessibilityText;
                this.animationAsset = mmdpAnimationContent;
                this.viewTypes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ScreenInfoRetrieved copy$default(ScreenInfoRetrieved screenInfoRetrieved, MmdpAccessibilityText mmdpAccessibilityText, MmdpAnimationContent mmdpAnimationContent, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    mmdpAccessibilityText = screenInfoRetrieved.title;
                }
                if ((i & 2) != 0) {
                    mmdpAnimationContent = screenInfoRetrieved.animationAsset;
                }
                if ((i & 4) != 0) {
                    list = screenInfoRetrieved.viewTypes;
                }
                return screenInfoRetrieved.copy(mmdpAccessibilityText, mmdpAnimationContent, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MmdpAccessibilityText getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MmdpAnimationContent getAnimationAsset() {
                return this.animationAsset;
            }

            @NotNull
            public final List<g> component3() {
                return this.viewTypes;
            }

            @NotNull
            public final ScreenInfoRetrieved copy(@NotNull MmdpAccessibilityText title, @Nullable MmdpAnimationContent animationAsset, @NotNull List<? extends g> viewTypes) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new ScreenInfoRetrieved(title, animationAsset, viewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenInfoRetrieved)) {
                    return false;
                }
                ScreenInfoRetrieved screenInfoRetrieved = (ScreenInfoRetrieved) other;
                return Intrinsics.areEqual(this.title, screenInfoRetrieved.title) && Intrinsics.areEqual(this.animationAsset, screenInfoRetrieved.animationAsset) && Intrinsics.areEqual(this.viewTypes, screenInfoRetrieved.viewTypes);
            }

            @Nullable
            public final MmdpAnimationContent getAnimationAsset() {
                return this.animationAsset;
            }

            @NotNull
            public final MmdpAccessibilityText getTitle() {
                return this.title;
            }

            @NotNull
            public final List<g> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                int iHashCode = this.title.hashCode() * 31;
                MmdpAnimationContent mmdpAnimationContent = this.animationAsset;
                return ((iHashCode + (mmdpAnimationContent == null ? 0 : mmdpAnimationContent.hashCode())) * 31) + this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenInfoRetrieved(title=" + this.title + ", animationAsset=" + this.animationAsset + ", viewTypes=" + this.viewTypes + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.allset.MmdpAllSetViewModel$startFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.allset.MmdpAllSetViewModel$startFlow$1", f = "MmdpAllSetViewModel.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<MmdpAnalyticsPass> $analyticsPasses;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<MmdpAnalyticsPass> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$analyticsPasses = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MmdpAllSetViewModel mmdpAllSetViewModel, MmdpCtaDA.Model model) {
            mmdpAllSetViewModel.onAddPassesSelected();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(MmdpAllSetViewModel mmdpAllSetViewModel, List list, MmdpCtaDA.Model model) {
            mmdpAllSetViewModel.onDoneSelected();
            mmdpAllSetViewModel.allSetAnalyticsHelper.trackActionDone(list);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpAllSetViewModel.this.new AnonymousClass1(this.$analyticsPasses, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object screenInfoRetrieved;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache = MmdpAllSetViewModel.this.flowCompletionCache;
                this.label = 1;
                if (mmdpEnrollmentFlowCompletionCache.markCompleted(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            r0 r0Var = MmdpAllSetViewModel.this._uiState;
            Result.Success allSetScreenContent = MmdpAllSetViewModel.this.allSetRepository.getAllSetScreenContent();
            if (allSetScreenContent instanceof Result.Success) {
                Result.Success success = allSetScreenContent;
                MmdpAllSetScreenContent mmdpAllSetScreenContent = (MmdpAllSetScreenContent) success.getData();
                MmdpAllSetViewModel.this.allSetAnalyticsHelper.trackState(this.$analyticsPasses);
                MmdpAccessibilityText screenTitle = ((MmdpAllSetScreenContent) success.getData()).getScreenTitle();
                MmdpAnimationContent animationContent = ((MmdpAllSetScreenContent) success.getData()).getAnimationContent();
                MmdpAllSetViewTypeFactory mmdpAllSetViewTypeFactory = MmdpAllSetViewModel.this.allSetViewTypeFactory;
                final MmdpAllSetViewModel mmdpAllSetViewModel = MmdpAllSetViewModel.this;
                Function1<? super MmdpCtaDA.Model, Unit> function1 = new Function1() { // from class: com.disney.wdpro.mmdp.allset.b
                    public final Object invoke(Object obj2) {
                        return MmdpAllSetViewModel.AnonymousClass1.invokeSuspend$lambda$0(mmdpAllSetViewModel, (MmdpCtaDA.Model) obj2);
                    }
                };
                final MmdpAllSetViewModel mmdpAllSetViewModel2 = MmdpAllSetViewModel.this;
                final List<MmdpAnalyticsPass> list = this.$analyticsPasses;
                screenInfoRetrieved = new UiState.ScreenInfoRetrieved(screenTitle, animationContent, mmdpAllSetViewTypeFactory.getViewTypes$mmdp_lib_release(mmdpAllSetScreenContent, function1, new Function1() { // from class: com.disney.wdpro.mmdp.allset.c
                    public final Object invoke(Object obj2) {
                        return MmdpAllSetViewModel.AnonymousClass1.invokeSuspend$lambda$1(mmdpAllSetViewModel2, list, (MmdpCtaDA.Model) obj2);
                    }
                }));
            } else {
                if (!(allSetScreenContent instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                screenInfoRetrieved = UiState.ErrorRetrievingCMS.INSTANCE;
            }
            r0Var.setValue(screenInfoRetrieved);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MmdpAllSetViewModel(@NotNull MmdpAllSetContentRepository mmdpAllSetContentRepository, @NotNull MmdpAllSetViewTypeFactory mmdpAllSetViewTypeFactory, @NotNull MmdpThemesCache mmdpThemesCache, @NotNull MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache, @NotNull MmdpAllSetAnalyticsHelper mmdpAllSetAnalyticsHelper, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(mmdpAllSetContentRepository, "allSetRepository");
        Intrinsics.checkNotNullParameter(mmdpAllSetViewTypeFactory, "allSetViewTypeFactory");
        Intrinsics.checkNotNullParameter(mmdpThemesCache, "themesCache");
        Intrinsics.checkNotNullParameter(mmdpEnrollmentFlowCompletionCache, "flowCompletionCache");
        Intrinsics.checkNotNullParameter(mmdpAllSetAnalyticsHelper, "allSetAnalyticsHelper");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        this.allSetRepository = mmdpAllSetContentRepository;
        this.allSetViewTypeFactory = mmdpAllSetViewTypeFactory;
        this.themesCache = mmdpThemesCache;
        this.flowCompletionCache = mmdpEnrollmentFlowCompletionCache;
        this.allSetAnalyticsHelper = mmdpAllSetAnalyticsHelper;
        this.screenNavigationHelper = screenNavigationHelper;
        this._uiState = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAddPassesSelected() {
        this.screenNavigationHelper.navigateOneStepBack();
        this.allSetAnalyticsHelper.trackSetupNewPasses();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDoneSelected() {
        this.screenNavigationHelper.setResultOkAndFinishContainingActivity();
    }

    @NotNull
    public final m0<UiState> getUiState() {
        return this._uiState;
    }

    public final void startFlow(@NotNull List<MmdpAnalyticsPass> analyticsPasses) {
        Intrinsics.checkNotNullParameter(analyticsPasses, "analyticsPasses");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(analyticsPasses, null), 3, (Object) null);
    }
}
