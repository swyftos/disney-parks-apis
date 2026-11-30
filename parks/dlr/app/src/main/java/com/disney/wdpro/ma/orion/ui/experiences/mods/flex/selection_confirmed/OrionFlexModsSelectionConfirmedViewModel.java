package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm.OrionFlexModsSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics.OrionSelectionConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.config.OrionFlexModsSelectionConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001/B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0018j\b\u0012\u0004\u0012\u00020\u0005`\u0019H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0013¢\u0006\u0004\b \u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020(0+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "legalDetailsScreenNavigator", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "orionGenieOnboarding", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;Lcom/disney/wdpro/commons/x;)V", "", "clicked", "", "onPartyContainerClicked", "(Z)V", "onSeeImportantDetailsClicked", "()V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "fetchScreenContentResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedNavData;)V", "onViewMyDayClicked", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/legal/navigation/OrionLegalDetailsScreenNavigator;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/commons/x;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel$UiState;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsSelectionConfirmedViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final OrionSelectionConfirmedAnalyticsHelper analyticsHelper;

    @NotNull
    private final OrionScreenContentRepository<OrionFlexModsSelectionConfirmedScreenContent> contentRepository;

    @NotNull
    private final OrionLegalDetailsScreenNavigator legalDetailsScreenNavigator;

    @NotNull
    private final OrionGenieOnboarding orionGenieOnboarding;

    @NotNull
    private final x time;

    @NotNull
    private final OrionFlexModsSelectionConfirmedViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel$UiState;", "", "<init>", "()V", "SelectionConfirmed", "Error", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel$UiState$SelectionConfirmed;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Error extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Error INSTANCE = new Error();

            private Error() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel$UiState$SelectionConfirmed;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel$UiState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewModel$fetchScreenContentResult$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewModel$fetchScreenContentResult$2", f = "OrionFlexModsSelectionConfirmedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionFlexModsSelectionConfirmedScreenContent>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsSelectionConfirmedViewModel.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return OrionFlexModsSelectionConfirmedViewModel.this.contentRepository.getScreenContent();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionFlexModsSelectionConfirmedScreenContent>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedViewModel$initFlow$1", f = "OrionFlexModsSelectionConfirmedViewModel.kt", i = {1, 1, 1}, l = {56, 79}, m = "invokeSuspend", n = {"result", "screenContent", "screenState"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionFlexModsSelectionConfirmedNavData $navData;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionFlexModsSelectionConfirmedNavData orionFlexModsSelectionConfirmedNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navData = orionFlexModsSelectionConfirmedNavData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(OrionFlexModsSelectionConfirmedViewModel orionFlexModsSelectionConfirmedViewModel, boolean z) {
            if (z) {
                orionFlexModsSelectionConfirmedViewModel.analyticsHelper.trackStateOrionPartyExpandAction();
            } else {
                orionFlexModsSelectionConfirmedViewModel.analyticsHelper.trackStateOrionPartyCloseAction();
            }
            orionFlexModsSelectionConfirmedViewModel.onPartyContainerClicked(z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(OrionFlexModsSelectionConfirmedViewModel orionFlexModsSelectionConfirmedViewModel) {
            orionFlexModsSelectionConfirmedViewModel.analyticsHelper.trackStateImportantDetailAction();
            orionFlexModsSelectionConfirmedViewModel.onSeeImportantDetailsClicked();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionFlexModsSelectionConfirmedViewModel.this.new AnonymousClass1(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:21:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:23:0x0117  */
        /* JADX WARN: Code duplicated, block: B:25:0x011b  */
        /* JADX WARN: Code duplicated, block: B:26:0x011e  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            Object objFetchScreenContentResult;
            Object selectionConfirmed;
            Object objInvoke;
            r0 r0Var2;
            OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent;
            Result.Success success;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0Var = OrionFlexModsSelectionConfirmedViewModel.this._state;
                OrionFlexModsSelectionConfirmedViewModel orionFlexModsSelectionConfirmedViewModel = OrionFlexModsSelectionConfirmedViewModel.this;
                this.L$0 = r0Var;
                this.label = 1;
                objFetchScreenContentResult = orionFlexModsSelectionConfirmedViewModel.fetchScreenContentResult(this);
                if (objFetchScreenContentResult != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
                objFetchScreenContentResult = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var2 = (r0) this.L$3;
                orionFlexModsSelectionConfirmedScreenContent = (OrionFlexModsSelectionConfirmedScreenContent) this.L$1;
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
            }
            success = (Result) objInvoke;
            if (success instanceof Result.Success) {
                OrionFlexModsSelectionConfirmedViewModel.this.analyticsHelper.trackStateConfirmationScreenLoad(this.$navData.getAttractionName(), this.$navData.getParkName(), TimeExtensionsKt.toLocalDate(OrionFlexModsSelectionConfirmedViewModel.this.time), this.$navData.getStartTime(), this.$navData.getEndTime(), this.$navData.getConfirmationNumber(), this.$navData.getParty(), this.$navData.getFacilityInfo(), this.$navData.getChangeIndicator(), this.$navData.getChangeDetail());
                selectionConfirmed = new UiState.SelectionConfirmed(orionFlexModsSelectionConfirmedScreenContent.getScreenTitle(), orionFlexModsSelectionConfirmedScreenContent.getContinueCta(), (List) success.getData());
            } else {
                if (success instanceof Result.Failure) {
                    throw new NoWhenBranchMatchedException();
                }
                selectionConfirmed = UiState.Error.INSTANCE;
            }
            r0Var = r0Var2;
            r0Var.setValue(selectionConfirmed);
            return Unit.INSTANCE;
            Result.Success success2 = (Result) objFetchScreenContentResult;
            if (success2 instanceof Result.Success) {
                OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent2 = (OrionFlexModsSelectionConfirmedScreenContent) success2.getData();
                OrionFacilityInfo facilityInfo = this.$navData.getFacilityInfo();
                LocalDate validOn = this.$navData.getValidOn();
                LocalTime startTime = this.$navData.getStartTime();
                LocalTime endTime = this.$navData.getEndTime();
                Set<OrionGuestModel> party = this.$navData.getParty();
                final OrionFlexModsSelectionConfirmedViewModel orionFlexModsSelectionConfirmedViewModel2 = OrionFlexModsSelectionConfirmedViewModel.this;
                Function1 function1 = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.i
                    public final Object invoke(Object obj2) {
                        return OrionFlexModsSelectionConfirmedViewModel.AnonymousClass1.invokeSuspend$lambda$0(orionFlexModsSelectionConfirmedViewModel2, ((Boolean) obj2).booleanValue());
                    }
                };
                final OrionFlexModsSelectionConfirmedViewModel orionFlexModsSelectionConfirmedViewModel3 = OrionFlexModsSelectionConfirmedViewModel.this;
                OrionFlexModsSelectionConfirmedViewTypeFactory.ScreenState.SelectionConfirmedScreenState selectionConfirmedScreenState = new OrionFlexModsSelectionConfirmedViewTypeFactory.ScreenState.SelectionConfirmedScreenState(orionFlexModsSelectionConfirmedScreenContent2, facilityInfo, validOn, startTime, endTime, party, function1, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.j
                    public final Object invoke() {
                        return OrionFlexModsSelectionConfirmedViewModel.AnonymousClass1.invokeSuspend$lambda$1(orionFlexModsSelectionConfirmedViewModel3);
                    }
                });
                OrionFlexModsSelectionConfirmedViewTypeFactory orionFlexModsSelectionConfirmedViewTypeFactory = OrionFlexModsSelectionConfirmedViewModel.this.viewTypeFactory;
                this.L$0 = SpillingKt.nullOutSpilledVariable(success2);
                this.L$1 = orionFlexModsSelectionConfirmedScreenContent2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(selectionConfirmedScreenState);
                this.L$3 = r0Var;
                this.label = 2;
                objInvoke = orionFlexModsSelectionConfirmedViewTypeFactory.invoke(selectionConfirmedScreenState, this);
                if (objInvoke != coroutine_suspended) {
                    r0Var2 = r0Var;
                    orionFlexModsSelectionConfirmedScreenContent = orionFlexModsSelectionConfirmedScreenContent2;
                    success = (Result) objInvoke;
                    if (success instanceof Result.Success) {
                        OrionFlexModsSelectionConfirmedViewModel.this.analyticsHelper.trackStateConfirmationScreenLoad(this.$navData.getAttractionName(), this.$navData.getParkName(), TimeExtensionsKt.toLocalDate(OrionFlexModsSelectionConfirmedViewModel.this.time), this.$navData.getStartTime(), this.$navData.getEndTime(), this.$navData.getConfirmationNumber(), this.$navData.getParty(), this.$navData.getFacilityInfo(), this.$navData.getChangeIndicator(), this.$navData.getChangeDetail());
                        selectionConfirmed = new UiState.SelectionConfirmed(orionFlexModsSelectionConfirmedScreenContent.getScreenTitle(), orionFlexModsSelectionConfirmedScreenContent.getContinueCta(), (List) success.getData());
                    } else {
                        if (success instanceof Result.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        selectionConfirmed = UiState.Error.INSTANCE;
                    }
                    r0Var = r0Var2;
                }
                return coroutine_suspended;
            }
            if (!(success2 instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            selectionConfirmed = UiState.Error.INSTANCE;
            r0Var.setValue(selectionConfirmed);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionFlexModsSelectionConfirmedViewModel(@NotNull OrionFlexModsSelectionConfirmedViewTypeFactory orionFlexModsSelectionConfirmedViewTypeFactory, @NotNull OrionScreenContentRepository<OrionFlexModsSelectionConfirmedScreenContent> orionScreenContentRepository, @NotNull OrionLegalDetailsScreenNavigator orionLegalDetailsScreenNavigator, @NotNull OrionSelectionConfirmedAnalyticsHelper orionSelectionConfirmedAnalyticsHelper, @NotNull OrionGenieOnboarding orionGenieOnboarding, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(orionFlexModsSelectionConfirmedViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionLegalDetailsScreenNavigator, "legalDetailsScreenNavigator");
        Intrinsics.checkNotNullParameter(orionSelectionConfirmedAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionGenieOnboarding, "orionGenieOnboarding");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.viewTypeFactory = orionFlexModsSelectionConfirmedViewTypeFactory;
        this.contentRepository = orionScreenContentRepository;
        this.legalDetailsScreenNavigator = orionLegalDetailsScreenNavigator;
        this.analyticsHelper = orionSelectionConfirmedAnalyticsHelper;
        this.orionGenieOnboarding = orionGenieOnboarding;
        this.time = xVar;
        this._state = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchScreenContentResult(Continuation<? super Result<OrionFlexModsSelectionConfirmedScreenContent>> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new AnonymousClass2(null), continuation);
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

    public final void initFlow(@NotNull OrionFlexModsSelectionConfirmedNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(navData, null), 3, (Object) null);
    }

    public final void onViewMyDayClicked() {
        this.analyticsHelper.trackActionViewMyDay();
    }
}
