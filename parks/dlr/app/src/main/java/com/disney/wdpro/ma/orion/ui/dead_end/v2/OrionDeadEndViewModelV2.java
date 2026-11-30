package com.disney.wdpro.ma.orion.ui.dead_end.v2;

import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.result.Result;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001aB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;", "contentRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;Lcom/disney/wdpro/analytics/o;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndNavDataV2;", "navData", "", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndNavDataV2;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2;", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDeadEndViewModelV2 extends r1 implements d0 {
    public static final int $stable = 8;

    @NotNull
    private final OrionCommonScreenContentRepositoryV2 contentRepository;

    @NotNull
    private final o crashHelper;
    private OrionCommonScreenContentV2 screenContent;

    @NotNull
    private final r0<UIState> stateLiveData;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2$UIState;", "", "<init>", "()V", "ScreenContentObtained", "GeneralError", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2$UIState$GeneralError;", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2$UIState$ScreenContentObtained;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2$UIState;", "gateData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGateErrorContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGateErrorContent;)V", "getGateData", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGateErrorContent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentObtained extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final OrionCommonScreenContentV2.OrionGateErrorContent gateData;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentObtained(@NotNull OrionCommonScreenContentV2.OrionGateErrorContent orionGateErrorContent) {
                super(null);
                Intrinsics.checkNotNullParameter(orionGateErrorContent, "gateData");
                this.gateData = orionGateErrorContent;
            }

            public static /* synthetic */ ScreenContentObtained copy$default(ScreenContentObtained screenContentObtained, OrionCommonScreenContentV2.OrionGateErrorContent orionGateErrorContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGateErrorContent = screenContentObtained.gateData;
                }
                return screenContentObtained.copy(orionGateErrorContent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionCommonScreenContentV2.OrionGateErrorContent getGateData() {
                return this.gateData;
            }

            @NotNull
            public final ScreenContentObtained copy(@NotNull OrionCommonScreenContentV2.OrionGateErrorContent gateData) {
                Intrinsics.checkNotNullParameter(gateData, "gateData");
                return new ScreenContentObtained(gateData);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ScreenContentObtained) && Intrinsics.areEqual(this.gateData, ((ScreenContentObtained) other).gateData);
            }

            @NotNull
            public final OrionCommonScreenContentV2.OrionGateErrorContent getGateData() {
                return this.gateData;
            }

            public int hashCode() {
                return this.gateData.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentObtained(gateData=" + this.gateData + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\fHÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2$UIState$GeneralError;", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2$UIState;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "goBackOnDismiss", "", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "retryTask", "Lkotlin/Function0;", "", "throwable", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;ZLcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)V", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getGoBackOnDismiss", "()Z", "getLoaderConfig", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeneralError extends UIState {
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
            public GeneralError(@NotNull OrionErrors orionErrors, boolean z, @Nullable OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, @NotNull Function0<Unit> function0, @NotNull Throwable th) {
                super(null);
                Intrinsics.checkNotNullParameter(orionErrors, "error");
                Intrinsics.checkNotNullParameter(function0, "retryTask");
                Intrinsics.checkNotNullParameter(th, "throwable");
                this.error = orionErrors;
                this.goBackOnDismiss = z;
                this.loaderConfig = orionFullScreenLoaderConfig;
                this.retryTask = function0;
                this.throwable = th;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GeneralError copy$default(GeneralError generalError, OrionErrors orionErrors, boolean z, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Function0 function0, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionErrors = generalError.error;
                }
                if ((i & 2) != 0) {
                    z = generalError.goBackOnDismiss;
                }
                if ((i & 4) != 0) {
                    orionFullScreenLoaderConfig = generalError.loaderConfig;
                }
                if ((i & 8) != 0) {
                    function0 = generalError.retryTask;
                }
                if ((i & 16) != 0) {
                    th = generalError.throwable;
                }
                Throwable th2 = th;
                OrionFullScreenLoaderConfig orionFullScreenLoaderConfig2 = orionFullScreenLoaderConfig;
                return generalError.copy(orionErrors, z, orionFullScreenLoaderConfig2, function0, th2);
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
            public final Function0<Unit> component4() {
                return this.retryTask;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final GeneralError copy(@NotNull OrionErrors error, boolean goBackOnDismiss, @Nullable OrionFullScreenLoaderConfig loaderConfig, @NotNull Function0<Unit> retryTask, @NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(retryTask, "retryTask");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new GeneralError(error, goBackOnDismiss, loaderConfig, retryTask, throwable);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GeneralError)) {
                    return false;
                }
                GeneralError generalError = (GeneralError) other;
                return Intrinsics.areEqual(this.error, generalError.error) && this.goBackOnDismiss == generalError.goBackOnDismiss && Intrinsics.areEqual(this.loaderConfig, generalError.loaderConfig) && Intrinsics.areEqual(this.retryTask, generalError.retryTask) && Intrinsics.areEqual(this.throwable, generalError.throwable);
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
                return ((((iHashCode + (orionFullScreenLoaderConfig == null ? 0 : orionFullScreenLoaderConfig.hashCode())) * 31) + this.retryTask.hashCode()) * 31) + this.throwable.hashCode();
            }

            @NotNull
            public String toString() {
                return "GeneralError(error=" + this.error + ", goBackOnDismiss=" + this.goBackOnDismiss + ", loaderConfig=" + this.loaderConfig + ", retryTask=" + this.retryTask + ", throwable=" + this.throwable + ")";
            }

            public /* synthetic */ GeneralError(OrionErrors orionErrors, boolean z, OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Function0 function0, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : orionFullScreenLoaderConfig, (i & 8) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.orion.ui.dead_end.v2.c
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                } : function0, th);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.dead_end.v2.OrionDeadEndViewModelV2$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.dead_end.v2.OrionDeadEndViewModelV2$initFlow$1", f = "OrionDeadEndViewModelV2.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionDeadEndNavDataV2 $navData;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.dead_end.v2.OrionDeadEndViewModelV2$initFlow$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[OrionUserEligibility.Type.values().length];
                try {
                    iArr[OrionUserEligibility.Type.UNDERAGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OrionUserEligibility.Type.OUT_OF_COUNTRY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[OrionUserEligibility.Type.ELIGIBLE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionDeadEndNavDataV2 orionDeadEndNavDataV2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navData = orionDeadEndNavDataV2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionDeadEndViewModelV2.this.new AnonymousClass1(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            UIState.ScreenContentObtained screenContentObtained;
            Object generalError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionCommonScreenContentRepositoryV2 orionCommonScreenContentRepositoryV2 = OrionDeadEndViewModelV2.this.contentRepository;
                this.label = 1;
                obj = orionCommonScreenContentRepositoryV2.getScreenContent(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Failure failure = (Result) obj;
            if (failure instanceof Result.Failure) {
                OrionDeadEndViewModelV2.this.stateLiveData.setValue(new UIState.GeneralError(new OrionErrors.General(false), false, null, null, failure.getException(), 14, null));
            } else {
                if (!(failure instanceof Result.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionDeadEndViewModelV2.this.screenContent = (OrionCommonScreenContentV2) ((Result.Success) failure).getData();
                r0 r0Var = OrionDeadEndViewModelV2.this.stateLiveData;
                int i2 = WhenMappings.$EnumSwitchMapping$0[this.$navData.getUserEligibilityType().ordinal()];
                OrionCommonScreenContentV2 orionCommonScreenContentV2 = null;
                if (i2 != 1) {
                    if (i2 == 2) {
                        OrionCommonScreenContentV2 orionCommonScreenContentV3 = OrionDeadEndViewModelV2.this.screenContent;
                        if (orionCommonScreenContentV3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        } else {
                            orionCommonScreenContentV2 = orionCommonScreenContentV3;
                        }
                        screenContentObtained = new UIState.ScreenContentObtained(orionCommonScreenContentV2.getGateErrors().getUserIsInWrongCountry());
                    } else {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        OrionDeadEndViewModelV2.this.crashHelper.recordHandledException(new Exception("Incorrect eligibility type " + this.$navData.getUserEligibilityType()));
                        generalError = new UIState.GeneralError(new OrionErrors.General(false), false, null, null, MAStackTraceAtCurrentLocation.Companion.getThrowable(), 14, null);
                    }
                    r0Var.setValue(generalError);
                } else {
                    OrionCommonScreenContentV2 orionCommonScreenContentV4 = OrionDeadEndViewModelV2.this.screenContent;
                    if (orionCommonScreenContentV4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        orionCommonScreenContentV2 = orionCommonScreenContentV4;
                    }
                    screenContentObtained = new UIState.ScreenContentObtained(orionCommonScreenContentV2.getGateErrors().getUserIsUnderAge());
                }
                generalError = screenContentObtained;
                r0Var.setValue(generalError);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionDeadEndViewModelV2(@NotNull OrionCommonScreenContentRepositoryV2 orionCommonScreenContentRepositoryV2, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionCommonScreenContentRepositoryV2, "contentRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.contentRepository = orionCommonScreenContentRepositoryV2;
        this.crashHelper = oVar;
        this.stateLiveData = new r0<>();
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull OrionDeadEndNavDataV2 navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(navData, null), 3, (Object) null);
    }
}
