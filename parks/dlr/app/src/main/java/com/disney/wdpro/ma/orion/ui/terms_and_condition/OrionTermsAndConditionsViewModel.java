package com.disney.wdpro.ma.orion.ui.terms_and_condition;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentV2;
import com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions.OrionTermsAndConditionsUiState;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.config.OrionTermsAndConditionsNavData;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.factory.OrionTermsAndConditionViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.helper.EventWrapper;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001.B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0 0&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0019\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "flowTypeRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2;", "screenContentRepository2", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2;)V", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$ScreenState$OrionTermsAndConditionsSuccessfulV2;", "screenState", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;", "getConfirmedState", "(Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory$ScreenState$OrionTermsAndConditionsSuccessfulV2;)Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;", "", "handleCtaAction", "()V", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData;", "data", "Lkotlinx/coroutines/f2;", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/factory/OrionTermsAndConditionViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2;", "navData", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData;", "", "initialized", "Z", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/helper/EventWrapper;", "_modalDismissed", "Landroidx/lifecycle/r0;", "Lzm0/d0;", "_uiState", "Lzm0/d0;", "Landroidx/lifecycle/m0;", "getModalDismissed", "()Landroidx/lifecycle/m0;", "modalDismissed", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "uiStateFlow", "TermsAndConditionsTitleDisplayState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTermsAndConditionsViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<EventWrapper<Unit>> _modalDismissed;

    @NotNull
    private final d0<OrionTermsAndConditionsUiState> _uiState;

    @NotNull
    private final PamFlowTypeRepository flowTypeRepository;
    private boolean initialized;
    private OrionTermsAndConditionsNavData navData;

    @NotNull
    private final OrionGenieLegalDetailsScreenContentRepositoryV2 screenContentRepository2;

    @NotNull
    private final OrionTermsAndConditionViewTypeFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsViewModel$TermsAndConditionsTitleDisplayState;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TermsAndConditionsTitleDisplayState {
        public static final int $stable = 0;

        @NotNull
        private final TextWithAccessibility title;

        public TermsAndConditionsTitleDisplayState(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ TermsAndConditionsTitleDisplayState copy$default(TermsAndConditionsTitleDisplayState termsAndConditionsTitleDisplayState, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = termsAndConditionsTitleDisplayState.title;
            }
            return termsAndConditionsTitleDisplayState.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final TermsAndConditionsTitleDisplayState copy(@NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new TermsAndConditionsTitleDisplayState(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TermsAndConditionsTitleDisplayState) && Intrinsics.areEqual(this.title, ((TermsAndConditionsTitleDisplayState) other).title);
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
            return "TermsAndConditionsTitleDisplayState(title=" + this.title + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsViewModel$initFlow$1", f = "OrionTermsAndConditionsViewModel.kt", i = {0, 0, 0}, l = {70}, m = "invokeSuspend", n = {"res", "values", "screenState"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionTermsAndConditionsNavData $data;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionTermsAndConditionsNavData orionTermsAndConditionsNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$data = orionTermsAndConditionsNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionTermsAndConditionsViewModel.this.new AnonymousClass1(this.$data, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (OrionTermsAndConditionsViewModel.this.initialized) {
                    return Unit.INSTANCE;
                }
                OrionTermsAndConditionsViewModel.this.navData = this.$data;
                Result.Success screenContent = OrionTermsAndConditionsViewModel.this.screenContentRepository2.getScreenContent();
                if (!(screenContent instanceof Result.Failure)) {
                    if (!(screenContent instanceof Result.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Result.Success success = screenContent;
                    Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("OTHER", ((OrionGenieLegalDetailsScreenContentV2) success.getData()).getTermsAndConditions()), TuplesKt.to("ONTARIO", ((OrionGenieLegalDetailsScreenContentV2) success.getData()).getTermsAndConditionsForOntario())});
                    OrionTermsAndConditionsNavData orionTermsAndConditionsNavData = OrionTermsAndConditionsViewModel.this.navData;
                    if (orionTermsAndConditionsNavData == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("navData");
                        orionTermsAndConditionsNavData = null;
                    }
                    OrionTermsAndConditionViewTypeFactory.ScreenState.OrionTermsAndConditionsSuccessfulV2 orionTermsAndConditionsSuccessfulV2 = new OrionTermsAndConditionViewTypeFactory.ScreenState.OrionTermsAndConditionsSuccessfulV2(mapMapOf, orionTermsAndConditionsNavData.getLocation(), new OrionTermsAndConditionsViewModel$initFlow$1$screenState$1(OrionTermsAndConditionsViewModel.this));
                    d0 d0Var = OrionTermsAndConditionsViewModel.this._uiState;
                    OrionTermsAndConditionsUiState confirmedState = OrionTermsAndConditionsViewModel.this.getConfirmedState(orionTermsAndConditionsSuccessfulV2);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(screenContent);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(mapMapOf);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(orionTermsAndConditionsSuccessfulV2);
                    this.label = 1;
                    if (d0Var.emit(confirmedState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    public OrionTermsAndConditionsViewModel(@NotNull OrionTermsAndConditionViewTypeFactory orionTermsAndConditionViewTypeFactory, @NotNull PamFlowTypeRepository pamFlowTypeRepository, @NotNull OrionGenieLegalDetailsScreenContentRepositoryV2 orionGenieLegalDetailsScreenContentRepositoryV2) {
        Intrinsics.checkNotNullParameter(orionTermsAndConditionViewTypeFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "flowTypeRepository");
        Intrinsics.checkNotNullParameter(orionGenieLegalDetailsScreenContentRepositoryV2, "screenContentRepository2");
        this.viewItemsFactory = orionTermsAndConditionViewTypeFactory;
        this.flowTypeRepository = pamFlowTypeRepository;
        this.screenContentRepository2 = orionGenieLegalDetailsScreenContentRepositoryV2;
        this._modalDismissed = new r0<>();
        this._uiState = s0.a((Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final OrionTermsAndConditionsUiState getConfirmedState(OrionTermsAndConditionViewTypeFactory.ScreenState.OrionTermsAndConditionsSuccessfulV2 screenState) throws Exception {
        Result.Success successInvoke = this.viewItemsFactory.invoke(screenState);
        if (successInvoke instanceof Result.Success) {
            return (OrionTermsAndConditionsUiState) successInvoke.getData();
        }
        if (successInvoke instanceof Result.Failure) {
            throw ((Result.Failure) successInvoke).getException();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCtaAction() {
        this._modalDismissed.setValue(new EventWrapper(Unit.INSTANCE));
    }

    @NotNull
    public final m0<EventWrapper<Unit>> getModalDismissed() {
        return this._modalDismissed;
    }

    @NotNull
    public final StateFlow<OrionTermsAndConditionsUiState> getUiStateFlow() {
        return k.c(this._uiState);
    }

    @NotNull
    public final f2 initFlow(@NotNull OrionTermsAndConditionsNavData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(data, null), 3, (Object) null);
    }
}
