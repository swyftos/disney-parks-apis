package com.disney.wdpro.ma.detail.ui.detail.standard;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentRepository;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsScreenContent;
import com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepository;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetailModelsKt;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementTypeModel;
import com.disney.wdpro.ma.detail.ui.detail.standard.analytics.MAParkPassDetailsAnalyticsHelper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.time.LocalDateTime;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00018B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u001d¢\u0006\u0004\b$\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)R0\u0010-\u001a\b\u0012\u0004\u0012\u00020+0*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u0010018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u0010048F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepository;", "contentRepository", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepository;", "entitlementRepository", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAParkPassDetailsViewTypeFactory;", "viewTypesFactory", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/analytics/MAParkPassDetailsAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepository;Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepository;Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAParkPassDetailsViewTypeFactory;Lcom/disney/wdpro/ma/detail/ui/detail/standard/analytics/MAParkPassDetailsAnalyticsHelper;Lcom/disney/wdpro/analytics/o;)V", "", "entitlementId", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState;", "getPassDetails", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "result", "getEntitlementDetails", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/result/Result$Success;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "entitlementDetails", "screenContent", "onGetEntitlementDetailsSuccess", "(Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;)Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState;", "", "trackParkPassDetailsRetrieval", "(Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;)V", "setLoading", "()V", "getDetails", "(Ljava/lang/String;)V", "onCancelParkPass", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepository;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/DetailsEntitlementRepository;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAParkPassDetailsViewTypeFactory;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/analytics/MAParkPassDetailsAnalyticsHelper;", "Lcom/disney/wdpro/analytics/o;", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "value", "entitlementGuestDetailsList", "Ljava/util/List;", "getEntitlementGuestDetailsList", "()Ljava/util/List;", "Landroidx/lifecycle/r0;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MAStandardParkPassDetailsViewModel extends r1 {

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final MAParkPassDetailsAnalyticsHelper analyticsHelper;

    @NotNull
    private final PassDetailsContentRepository contentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private List<EntitlementGuestDetails> entitlementGuestDetailsList;

    @NotNull
    private final DetailsEntitlementRepository entitlementRepository;

    @NotNull
    private final MAParkPassDetailsViewTypeFactory viewTypesFactory;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState;", "", "<init>", "()V", "Loading", "EntitlementInformationOutdated", "Error", "DetailsRetrieved", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState$DetailsRetrieved;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState$EntitlementInformationOutdated;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState$Loading;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static abstract class UiState {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState$DetailsRetrieved;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState;", "title", "", "items", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final /* data */ class DetailsRetrieved extends UiState {

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DetailsRetrieved(@NotNull String str, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(list, "items");
                this.title = str;
                this.items = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DetailsRetrieved copy$default(DetailsRetrieved detailsRetrieved, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = detailsRetrieved.title;
                }
                if ((i & 2) != 0) {
                    list = detailsRetrieved.items;
                }
                return detailsRetrieved.copy(str, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.items;
            }

            @NotNull
            public final DetailsRetrieved copy(@NotNull String title, @NotNull List<? extends MADiffUtilAdapterItem> items) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(items, "items");
                return new DetailsRetrieved(title, items);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DetailsRetrieved)) {
                    return false;
                }
                DetailsRetrieved detailsRetrieved = (DetailsRetrieved) other;
                return Intrinsics.areEqual(this.title, detailsRetrieved.title) && Intrinsics.areEqual(this.items, detailsRetrieved.items);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "DetailsRetrieved(title=" + this.title + ", items=" + this.items + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState$EntitlementInformationOutdated;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final class EntitlementInformationOutdated extends UiState {

            @NotNull
            public static final EntitlementInformationOutdated INSTANCE = new EntitlementInformationOutdated();

            private EntitlementInformationOutdated() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final class Error extends UiState {

            @NotNull
            public static final Error INSTANCE = new Error();

            private Error() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
        public static final class Loading extends UiState {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.standard.MAStandardParkPassDetailsViewModel$getDetails$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.detail.standard.MAStandardParkPassDetailsViewModel$getDetails$1", f = "MAStandardParkPassDetailsViewModel.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $entitlementId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$entitlementId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MAStandardParkPassDetailsViewModel.this.new AnonymousClass1(this.$entitlementId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MAStandardParkPassDetailsViewModel.this.setLoading();
                r0 r0Var2 = MAStandardParkPassDetailsViewModel.this._state;
                MAStandardParkPassDetailsViewModel mAStandardParkPassDetailsViewModel = MAStandardParkPassDetailsViewModel.this;
                String str = this.$entitlementId;
                this.L$0 = r0Var2;
                this.label = 1;
                Object passDetails = mAStandardParkPassDetailsViewModel.getPassDetails(str, this);
                if (passDetails == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = passDetails;
                r0Var = r0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            r0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.standard.MAStandardParkPassDetailsViewModel$getEntitlementDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.detail.standard.MAStandardParkPassDetailsViewModel", f = "MAStandardParkPassDetailsViewModel.kt", i = {o0.UNKNOWN_PREFIX_VALUE, o0.UNKNOWN_PREFIX_VALUE}, l = {79}, m = "getEntitlementDetails", n = {"entitlementId", "result"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00211(Continuation<? super C00211> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MAStandardParkPassDetailsViewModel.this.getEntitlementDetails(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.standard.MAStandardParkPassDetailsViewModel$getPassDetails$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel$UiState;"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.detail.ui.detail.standard.MAStandardParkPassDetailsViewModel$getPassDetails$2", f = "MAStandardParkPassDetailsViewModel.kt", i = {o0.UNKNOWN_PREFIX_VALUE}, l = {68}, m = "invokeSuspend", n = {"result"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super UiState>, Object> {
        final /* synthetic */ String $entitlementId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entitlementId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MAStandardParkPassDetailsViewModel.this.new AnonymousClass2(this.$entitlementId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Success screenContent = MAStandardParkPassDetailsViewModel.this.contentRepository.getScreenContent();
                if (!(screenContent instanceof Result.Success)) {
                    if (!(screenContent instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MAStandardParkPassDetailsViewModel.this.crashHelper.recordHandledException(new Exception("Failed to fetch entitlement Details for id " + this.$entitlementId, ((Result.Failure) screenContent).getException()));
                    return UiState.Error.INSTANCE;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(screenContent);
                this.label = 1;
                obj = MAStandardParkPassDetailsViewModel.this.getEntitlementDetails(this.$entitlementId, screenContent, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (UiState) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super UiState> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MAStandardParkPassDetailsViewModel(@NotNull PassDetailsContentRepository passDetailsContentRepository, @NotNull DetailsEntitlementRepository detailsEntitlementRepository, @NotNull MAParkPassDetailsViewTypeFactory mAParkPassDetailsViewTypeFactory, @NotNull MAParkPassDetailsAnalyticsHelper mAParkPassDetailsAnalyticsHelper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(passDetailsContentRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(detailsEntitlementRepository, "entitlementRepository");
        Intrinsics.checkNotNullParameter(mAParkPassDetailsViewTypeFactory, "viewTypesFactory");
        Intrinsics.checkNotNullParameter(mAParkPassDetailsAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.contentRepository = passDetailsContentRepository;
        this.entitlementRepository = detailsEntitlementRepository;
        this.viewTypesFactory = mAParkPassDetailsViewTypeFactory;
        this.analyticsHelper = mAParkPassDetailsAnalyticsHelper;
        this.crashHelper = oVar;
        this.entitlementGuestDetailsList = CollectionsKt.emptyList();
        this._state = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getEntitlementDetails(String str, Result.Success<PassDetailsScreenContent> success, Continuation<? super UiState> continuation) throws NoWhenBranchMatchedException {
        C00211 c00211;
        if (continuation instanceof C00211) {
            c00211 = (C00211) continuation;
            int i = c00211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00211.label = i - Integer.MIN_VALUE;
            } else {
                c00211 = new C00211(continuation);
            }
        } else {
            c00211 = new C00211(continuation);
        }
        Object entitlementDetails = c00211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00211.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(entitlementDetails);
            DetailsEntitlementRepository detailsEntitlementRepository = this.entitlementRepository;
            c00211.L$0 = str;
            c00211.L$1 = success;
            c00211.label = 1;
            entitlementDetails = detailsEntitlementRepository.getEntitlementDetails(str, c00211);
            if (entitlementDetails == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            success = (Result.Success) c00211.L$1;
            str = (String) c00211.L$0;
            ResultKt.throwOnFailure(entitlementDetails);
        }
        Result.Success success2 = (Result) entitlementDetails;
        if (success2 instanceof Result.Success) {
            EntitlementDetails entitlementDetails2 = (EntitlementDetails) success2.getData();
            return EntitlementDetailModelsKt.hasEntitlement(entitlementDetails2.getGuests(), str) ? onGetEntitlementDetailsSuccess(entitlementDetails2, (PassDetailsScreenContent) success.getData()) : UiState.EntitlementInformationOutdated.INSTANCE;
        }
        if (!(success2 instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(new Exception("Failed to fetch entitlement Details for id " + str, ((Result.Failure) success2).getException()));
        return UiState.Error.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getPassDetails(String str, Continuation<? super UiState> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }

    private final UiState onGetEntitlementDetailsSuccess(EntitlementDetails entitlementDetails, PassDetailsScreenContent screenContent) {
        this.entitlementGuestDetailsList = entitlementDetails.getGuests();
        List<EntitlementGuestDetails> guests = entitlementDetails.getGuests();
        trackParkPassDetailsRetrieval(entitlementDetails);
        return new UiState.DetailsRetrieved(screenContent.getParkPass().getTitle().getText(), this.viewTypesFactory.getViewTypes(guests, entitlementDetails.getExperienceFacility(), entitlementDetails.getDisplayTimes(), entitlementDetails.getStartDateTime(), entitlementDetails.getEndDateTime(), entitlementDetails.getReturnStartDate(), entitlementDetails.getShowStartTime(), entitlementDetails.getShowEndTime(), screenContent, entitlementDetails.getType() == EntitlementTypeModel.STANDARD));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLoading() {
        this._state.setValue(UiState.Loading.INSTANCE);
    }

    private final void trackParkPassDetailsRetrieval(EntitlementDetails entitlementDetails) {
        String name;
        String ancestorThemePark;
        String id;
        MAParkPassDetailsAnalyticsHelper mAParkPassDetailsAnalyticsHelper = this.analyticsHelper;
        int size = entitlementDetails.getGuests().size();
        LocalDateTime startDateTime = entitlementDetails.getStartDateTime();
        LocalDateTime endDateTime = entitlementDetails.getEndDateTime();
        Facility experienceFacility = entitlementDetails.getExperienceFacility();
        if (experienceFacility == null || (name = experienceFacility.getName()) == null) {
            name = "";
        }
        Facility experienceFacility2 = entitlementDetails.getExperienceFacility();
        if (experienceFacility2 == null || (ancestorThemePark = experienceFacility2.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        Facility experienceFacility3 = entitlementDetails.getExperienceFacility();
        mAParkPassDetailsAnalyticsHelper.trackSelectedParkPassDetails(size, startDateTime, endDateTime, name, ancestorThemePark, (experienceFacility3 == null || (id = experienceFacility3.getId()) == null) ? "" : id);
    }

    public final void getDetails(@NotNull String entitlementId) {
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(entitlementId, null), 3, (Object) null);
    }

    @NotNull
    public final List<EntitlementGuestDetails> getEntitlementGuestDetailsList() {
        return this.entitlementGuestDetailsList;
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void onCancelParkPass() {
        this.analyticsHelper.trackCancelParkPassAction();
    }
}
