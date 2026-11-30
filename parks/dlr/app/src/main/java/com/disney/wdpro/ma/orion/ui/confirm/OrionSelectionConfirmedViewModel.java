package com.disney.wdpro.ma.orion.ui.confirm;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.confirm.OrionSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.confirm.analytics.OrionSelectionConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001,B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0016j\b\u0012\u0004\u0012\u00020\u0005`\u0017H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020%0(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "legalDetailsScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/confirm/analytics/OrionSelectionConfirmedAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/confirm/analytics/OrionSelectionConfirmedAnalyticsHelper;Lcom/disney/wdpro/commons/x;)V", "", "clicked", "", "onPartyContainerClicked", "(Z)V", "onSeeImportantDetailsClicked", "()V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "fetchScreenContentResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedNavData;)V", "onViewMyDayClicked", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/confirm/analytics/OrionSelectionConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel$UiState;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectionConfirmedViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final OrionSelectionConfirmedAnalyticsHelper analyticsHelper;

    @NotNull
    private final OrionScreenContentRepository<OrionSelectionConfirmedScreenContent> contentRepository;

    @NotNull
    private final OrionLegalDetailsScreenNavigator legalDetailsScreenNavigator;

    @NotNull
    private final x time;

    @NotNull
    private final OrionSelectionConfirmedViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel$UiState;", "", "<init>", "()V", "SelectionConfirmed", "Error", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel$UiState$SelectionConfirmed;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Error extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Error INSTANCE = new Error();

            private Error() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel$UiState$SelectionConfirmed;", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SelectionConfirmed extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility cta;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectionConfirmed(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "cta");
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                this.title = textWithAccessibility;
                this.cta = textWithAccessibility2;
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectionConfirmed copy$default(SelectionConfirmed selectionConfirmed, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = selectionConfirmed.title;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = selectionConfirmed.cta;
                }
                if ((i & 4) != 0) {
                    list = selectionConfirmed.items;
                }
                return selectionConfirmed.copy(textWithAccessibility, textWithAccessibility2, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getCta() {
                return this.cta;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component3() {
                return this.items;
            }

            @NotNull
            public final SelectionConfirmed copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility cta, @NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(cta, "cta");
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                return new SelectionConfirmed(title, cta, items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectionConfirmed)) {
                    return false;
                }
                SelectionConfirmed selectionConfirmed = (SelectionConfirmed) other;
                return Intrinsics.areEqual(this.title, selectionConfirmed.title) && Intrinsics.areEqual(this.cta, selectionConfirmed.cta) && Intrinsics.areEqual(this.items, selectionConfirmed.items);
            }

            @NotNull
            public final TextWithAccessibility getCta() {
                return this.cta;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (((this.title.hashCode() * 31) + this.cta.hashCode()) * 31) + this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "SelectionConfirmed(title=" + this.title + ", cta=" + this.cta + ", items=" + this.items + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.confirm.OrionSelectionConfirmedViewModel$fetchScreenContentResult$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.confirm.OrionSelectionConfirmedViewModel$fetchScreenContentResult$2", f = "OrionSelectionConfirmedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionSelectionConfirmedScreenContent>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectionConfirmedViewModel.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return OrionSelectionConfirmedViewModel.this.contentRepository.getScreenContent();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionSelectionConfirmedScreenContent>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.confirm.OrionSelectionConfirmedViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.confirm.OrionSelectionConfirmedViewModel$initFlow$1", f = "OrionSelectionConfirmedViewModel.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionSelectionConfirmedNavData $navData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionSelectionConfirmedNavData orionSelectionConfirmedNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navData = orionSelectionConfirmedNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionSelectionConfirmedViewModel.this.new AnonymousClass1(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object selectionConfirmed;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = OrionSelectionConfirmedViewModel.this._state;
                OrionSelectionConfirmedViewModel orionSelectionConfirmedViewModel = OrionSelectionConfirmedViewModel.this;
                this.L$0 = r0Var2;
                this.label = 1;
                Object objFetchScreenContentResult = orionSelectionConfirmedViewModel.fetchScreenContentResult(this);
                if (objFetchScreenContentResult == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = r0Var2;
                obj = objFetchScreenContentResult;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                OrionSelectionConfirmedScreenContent orionSelectionConfirmedScreenContent = (OrionSelectionConfirmedScreenContent) success.getData();
                Result.Success successInvoke = OrionSelectionConfirmedViewModel.this.viewTypeFactory.invoke(new OrionSelectionConfirmedViewTypeFactory.ScreenState.SelectionConfirmedScreenState(orionSelectionConfirmedScreenContent, this.$navData.getFacilityInfo(), this.$navData.getValidOn(), this.$navData.getStartTime(), this.$navData.getEndTime(), this.$navData.getParty(), new OrionSelectionConfirmedViewModel$initFlow$1$screenState$1(OrionSelectionConfirmedViewModel.this), new OrionSelectionConfirmedViewModel$initFlow$1$screenState$2(OrionSelectionConfirmedViewModel.this)));
                if (successInvoke instanceof Result.Success) {
                    OrionSelectionConfirmedViewModel.this.analyticsHelper.trackStateConfirmationScreenLoad(this.$navData.getAttractionName(), this.$navData.getParkName(), this.$navData.isOnboarded(), TimeExtensionsKt.toLocalDate(OrionSelectionConfirmedViewModel.this.time), this.$navData.getStartTime(), this.$navData.getEndTime(), this.$navData.getConfirmationNumber(), this.$navData.getParty(), this.$navData.getFacilityInfo());
                    selectionConfirmed = new UiState.SelectionConfirmed(orionSelectionConfirmedScreenContent.getScreenTitle(), orionSelectionConfirmedScreenContent.getCta(), (List) successInvoke.getData());
                } else {
                    if (!(successInvoke instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    selectionConfirmed = UiState.Error.INSTANCE;
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                selectionConfirmed = UiState.Error.INSTANCE;
            }
            r0Var.setValue(selectionConfirmed);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionSelectionConfirmedViewModel(@NotNull OrionSelectionConfirmedViewTypeFactory orionSelectionConfirmedViewTypeFactory, @NotNull OrionScreenContentRepository<OrionSelectionConfirmedScreenContent> orionScreenContentRepository, @NotNull OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, @NotNull OrionSelectionConfirmedAnalyticsHelper orionSelectionConfirmedAnalyticsHelper, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(orionSelectionConfirmedViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionLegalDetailsScreenNavigator, "legalDetailsScreenNavigator");
        Intrinsics.checkNotNullParameter(orionSelectionConfirmedAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.viewTypeFactory = orionSelectionConfirmedViewTypeFactory;
        this.contentRepository = orionScreenContentRepository;
        this.legalDetailsScreenNavigator = orionLegalDetailsScreenNavigator;
        this.analyticsHelper = orionSelectionConfirmedAnalyticsHelper;
        this.time = xVar;
        this._state = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchScreenContentResult(Continuation<? super Result<OrionSelectionConfirmedScreenContent>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPartyContainerClicked(boolean clicked) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSeeImportantDetailsClicked() {
        this.legalDetailsScreenNavigator.navigateToLegalDetails("FLEX", OrionAnalyticsProductType.FLEX);
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void initFlow(@NotNull OrionSelectionConfirmedNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(navData, null), 3, (Object) null);
    }

    public final void onViewMyDayClicked() {
        this.analyticsHelper.trackActionViewMyDay();
    }
}
