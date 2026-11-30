package com.disney.wdpro.ma.das.ui.detail.ui;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.detail.DasDetailScreenContent;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetail;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.detail.compose.DasDetailEvent;
import com.disney.wdpro.ma.das.ui.detail.compose.DasDetailUiState;
import com.disney.wdpro.ma.das.ui.detail.factory.DasDetailViewItemsFactory;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.c0;
import zm0.d0;
import zm0.h0;
import zm0.j0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010#\u001a\u00020\"2\n\u0010!\u001a\u00060\u001fj\u0002` H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u001a¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\"¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u001a¢\u0006\u0004\b+\u0010'J\r\u0010,\u001a\u00020\"¢\u0006\u0004\b,\u0010)J\r\u0010-\u001a\u00020\"¢\u0006\u0004\b-\u0010)R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010/R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00100R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00101R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00102R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00103R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00104R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00105R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000207068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u0002070:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020@0C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0018\u0010H\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006J"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/ui/DasDetailViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/detail/DasDetailScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepository;", "entitlementDetailRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;", "hkdlDasFacilityLookup", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepository;", "facilityDetailRepository", "Lcom/disney/wdpro/ma/das/ui/detail/factory/DasDetailViewItemsFactory;", "viewItemsFactory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "dasDestination", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;Lcom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepository;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepository;Lcom/disney/wdpro/ma/das/ui/detail/factory/DasDetailViewItemsFactory;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)V", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "entitlementDetail", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup$ResolvedFacility;", "resolveFacility", "(Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resolvedFacilityType", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetail;", "resolveFacilityDetail", "(Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "onFailure", "(Ljava/lang/Exception;)V", "entitlementId", "initFlow", "(Ljava/lang/String;)V", "onCancelClicked", "()V", "deeplink", "onMapClicked", "onCloseClicked", "retry", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepository;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetailRepository;", "Lcom/disney/wdpro/ma/das/ui/detail/factory/DasDetailViewItemsFactory;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "Lzm0/d0;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;", "_uiState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lzm0/c0;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailEvent;", "_events", "Lzm0/c0;", "Lzm0/h0;", "events", "Lzm0/h0;", "getEvents", "()Lzm0/h0;", "lastLoadedEntitlementId", "Ljava/lang/String;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDetailViewModel.kt\ncom/disney/wdpro/ma/das/ui/detail/ui/DasDetailViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
public final class DasDetailViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final c0<DasDetailEvent> _events;

    @NotNull
    private final d0<DasDetailUiState> _uiState;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DasDestination dasDestination;

    @NotNull
    private final DasEntitlementDetailRepository entitlementDetailRepository;

    @NotNull
    private final h0<DasDetailEvent> events;

    @NotNull
    private final DasFacilityDetailRepository facilityDetailRepository;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final HkdlDasFacilityLookup hkdlDasFacilityLookup;

    @Nullable
    private String lastLoadedEntitlementId;

    @NotNull
    private final MAScreenContentRepository<DasDetailScreenContent> screenContentRepository;

    @NotNull
    private final StateFlow<DasDetailUiState> uiState;

    @NotNull
    private final DasDetailViewItemsFactory viewItemsFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$initFlow$1", f = "DasDetailViewModel.kt", i = {0, BERTags.BOOLEAN, BERTags.BOOLEAN, BERTags.BOOLEAN, BERTags.BOOLEAN, BERTags.INTEGER, BERTags.INTEGER, BERTags.INTEGER, BERTags.INTEGER, BERTags.INTEGER, BERTags.INTEGER}, l = {70, 84, 86}, m = "invokeSuspend", n = {"screenContentResult", "screenContentResult", "detailResult", "screenContent", "entitlementDetail", "screenContentResult", "detailResult", "screenContent", "entitlementDetail", "resolvedFacility", "facility"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = BERTags.BOOLEAN)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $entitlementId;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$entitlementId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasDetailViewModel.this.new AnonymousClass1(this.$entitlementId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:31:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:40:0x010d  */
        /* JADX WARN: Code duplicated, block: B:43:0x0124  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result result;
            Result result2;
            DasEntitlementDetail dasEntitlementDetail;
            DasDetailScreenContent dasDetailScreenContent;
            HkdlDasFacilityLookup.ResolvedFacility resolvedFacility;
            MAFacility facility;
            String facilityType;
            Object objResolveFacilityDetail;
            MAFacility mAFacility;
            DasEntitlementDetail dasEntitlementDetail2;
            HkdlDasFacilityLookup.ResolvedFacility resolvedFacility2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result screenContent = DasDetailViewModel.this.screenContentRepository.getScreenContent();
                DasEntitlementDetailRepository dasEntitlementDetailRepository = DasDetailViewModel.this.entitlementDetailRepository;
                String str = this.$entitlementId;
                this.L$0 = screenContent;
                this.label = 1;
                Object entitlementDetail = dasEntitlementDetailRepository.getEntitlementDetail(str, this);
                if (entitlementDetail != coroutine_suspended) {
                    result = screenContent;
                    obj = entitlementDetail;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                Result result3 = (Result) this.L$0;
                ResultKt.throwOnFailure(obj);
                result = result3;
            } else {
                if (i == 2) {
                    dasEntitlementDetail = (DasEntitlementDetail) this.L$3;
                    dasDetailScreenContent = (DasDetailScreenContent) this.L$2;
                    result2 = (Result) this.L$1;
                    result = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    resolvedFacility = (HkdlDasFacilityLookup.ResolvedFacility) obj;
                    if (resolvedFacility != null) {
                        facility = resolvedFacility.getFacility();
                    } else {
                        facility = null;
                    }
                    DasDetailViewModel dasDetailViewModel = DasDetailViewModel.this;
                    if (resolvedFacility != null) {
                        facilityType = resolvedFacility.getFacilityType();
                    } else {
                        facilityType = null;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(result2);
                    this.L$2 = dasDetailScreenContent;
                    this.L$3 = dasEntitlementDetail;
                    this.L$4 = resolvedFacility;
                    this.L$5 = facility;
                    this.label = 3;
                    objResolveFacilityDetail = dasDetailViewModel.resolveFacilityDetail(dasEntitlementDetail, facilityType, this);
                    if (objResolveFacilityDetail != coroutine_suspended) {
                        mAFacility = facility;
                        dasEntitlementDetail2 = dasEntitlementDetail;
                        resolvedFacility2 = resolvedFacility;
                        obj = objResolveFacilityDetail;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MAFacility mAFacility2 = (MAFacility) this.L$5;
                resolvedFacility2 = (HkdlDasFacilityLookup.ResolvedFacility) this.L$4;
                DasEntitlementDetail dasEntitlementDetail3 = (DasEntitlementDetail) this.L$3;
                dasDetailScreenContent = (DasDetailScreenContent) this.L$2;
                ResultKt.throwOnFailure(obj);
                mAFacility = mAFacility2;
                dasEntitlementDetail2 = dasEntitlementDetail3;
            }
            DasDetailViewModel.this._uiState.setValue(DasDetailViewModel.this.viewItemsFactory.getViewTypes(dasEntitlementDetail2, dasDetailScreenContent, mAFacility, (DasFacilityDetail) obj, resolvedFacility2 != null ? resolvedFacility2.getFacilityType() : null));
            return Unit.INSTANCE;
            result2 = (Result) obj;
            if (result instanceof Result.Failure) {
                DasDetailViewModel.this.onFailure(((Result.Failure) result).getException());
                return Unit.INSTANCE;
            }
            if (result2 instanceof Result.Failure) {
                DasDetailViewModel.this.onFailure(((Result.Failure) result2).getException());
                return Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(result, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<com.disney.wdpro.ma.das.cms.dynamicdata.detail.DasDetailScreenContent>");
            DasDetailScreenContent dasDetailScreenContent2 = (DasDetailScreenContent) ((Result.Success) result).getData();
            Intrinsics.checkNotNull(result2, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail>");
            dasEntitlementDetail = (DasEntitlementDetail) ((Result.Success) result2).getData();
            DasDetailViewModel dasDetailViewModel2 = DasDetailViewModel.this;
            this.L$0 = SpillingKt.nullOutSpilledVariable(result);
            this.L$1 = SpillingKt.nullOutSpilledVariable(result2);
            this.L$2 = dasDetailScreenContent2;
            this.L$3 = dasEntitlementDetail;
            this.label = 2;
            Object objResolveFacility = dasDetailViewModel2.resolveFacility(dasEntitlementDetail, this);
            if (objResolveFacility != coroutine_suspended) {
                dasDetailScreenContent = dasDetailScreenContent2;
                obj = objResolveFacility;
                resolvedFacility = (HkdlDasFacilityLookup.ResolvedFacility) obj;
                if (resolvedFacility != null) {
                    facility = resolvedFacility.getFacility();
                } else {
                    facility = null;
                }
                DasDetailViewModel dasDetailViewModel3 = DasDetailViewModel.this;
                if (resolvedFacility != null) {
                    facilityType = resolvedFacility.getFacilityType();
                } else {
                    facilityType = null;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                this.L$1 = SpillingKt.nullOutSpilledVariable(result2);
                this.L$2 = dasDetailScreenContent;
                this.L$3 = dasEntitlementDetail;
                this.L$4 = resolvedFacility;
                this.L$5 = facility;
                this.label = 3;
                objResolveFacilityDetail = dasDetailViewModel3.resolveFacilityDetail(dasEntitlementDetail, facilityType, this);
                if (objResolveFacilityDetail != coroutine_suspended) {
                    mAFacility = facility;
                    dasEntitlementDetail2 = dasEntitlementDetail;
                    resolvedFacility2 = resolvedFacility;
                    obj = objResolveFacilityDetail;
                    DasDetailViewModel.this._uiState.setValue(DasDetailViewModel.this.viewItemsFactory.getViewTypes(dasEntitlementDetail2, dasDetailScreenContent, mAFacility, (DasFacilityDetail) obj, resolvedFacility2 != null ? resolvedFacility2.getFacilityType() : null));
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$onCancelClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$onCancelClicked$1", f = "DasDetailViewModel.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {}, v = BERTags.BOOLEAN)
    static final class C00481 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00481(Continuation<? super C00481> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasDetailViewModel.this.new C00481(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = DasDetailViewModel.this._events;
                DasDetailEvent.CancelRequested cancelRequested = DasDetailEvent.CancelRequested.INSTANCE;
                this.label = 1;
                if (c0Var.emit(cancelRequested, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$onCloseClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$onCloseClicked$1", f = "DasDetailViewModel.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {}, v = BERTags.BOOLEAN)
    static final class C00491 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00491(Continuation<? super C00491> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasDetailViewModel.this.new C00491(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = DasDetailViewModel.this._events;
                DasDetailEvent.CloseScreen closeScreen = DasDetailEvent.CloseScreen.INSTANCE;
                this.label = 1;
                if (c0Var.emit(closeScreen, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$onMapClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$onMapClicked$1", f = "DasDetailViewModel.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {}, v = BERTags.BOOLEAN)
    static final class C00501 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deeplink;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00501(String str, Continuation<? super C00501> continuation) {
            super(2, continuation);
            this.$deeplink = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasDetailViewModel.this.new C00501(this.$deeplink, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = DasDetailViewModel.this._events;
                DasDetailEvent.MapRequested mapRequested = new DasDetailEvent.MapRequested(this.$deeplink);
                this.label = 1;
                if (c0Var.emit(mapRequested, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$resolveFacility$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel", f = "DasDetailViewModel.kt", i = {0, BERTags.BOOLEAN, BERTags.BOOLEAN}, l = {127, 131}, m = "resolveFacility", n = {"entitlementDetail", "entitlementDetail", "dbId"}, s = {"L$0", "L$0", "L$1"}, v = BERTags.BOOLEAN)
    static final class C00511 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00511(Continuation<? super C00511> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasDetailViewModel.this.resolveFacility(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel$resolveFacilityDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.detail.ui.DasDetailViewModel", f = "DasDetailViewModel.kt", i = {0, 0, 0}, l = {149}, m = "resolveFacilityDetail", n = {"entitlementDetail", "resolvedFacilityType", "facilityType"}, s = {"L$0", "L$1", "L$2"}, v = BERTags.BOOLEAN)
    static final class C00521 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00521(Continuation<? super C00521> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasDetailViewModel.this.resolveFacilityDetail(null, null, this);
        }
    }

    @Inject
    public DasDetailViewModel(@NotNull MAScreenContentRepository<DasDetailScreenContent> mAScreenContentRepository, @NotNull DasEntitlementDetailRepository dasEntitlementDetailRepository, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull HkdlDasFacilityLookup hkdlDasFacilityLookup, @NotNull DasFacilityDetailRepository dasFacilityDetailRepository, @NotNull DasDetailViewItemsFactory dasDetailViewItemsFactory, @NotNull o oVar, @NotNull DasDestination dasDestination) {
        Intrinsics.checkNotNullParameter(mAScreenContentRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(dasEntitlementDetailRepository, "entitlementDetailRepository");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(hkdlDasFacilityLookup, "hkdlDasFacilityLookup");
        Intrinsics.checkNotNullParameter(dasFacilityDetailRepository, "facilityDetailRepository");
        Intrinsics.checkNotNullParameter(dasDetailViewItemsFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        this.screenContentRepository = mAScreenContentRepository;
        this.entitlementDetailRepository = dasEntitlementDetailRepository;
        this.facilityRepository = mAFacilityRepository;
        this.hkdlDasFacilityLookup = hkdlDasFacilityLookup;
        this.facilityDetailRepository = dasFacilityDetailRepository;
        this.viewItemsFactory = dasDetailViewItemsFactory;
        this.crashHelper = oVar;
        this.dasDestination = dasDestination;
        d0<DasDetailUiState> d0VarA = s0.a(DasDetailUiState.Loading.INSTANCE);
        this._uiState = d0VarA;
        this.uiState = k.c(d0VarA);
        c0<DasDetailEvent> c0VarB = j0.b(0, 1, (ym0.a) null, 4, (Object) null);
        this._events = c0VarB;
        this.events = k.b(c0VarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFailure(Exception exception) {
        this.crashHelper.recordHandledException(exception);
        this._uiState.setValue(new DasDetailUiState.Error(new DasErrors.General(true, null, 2, null), exception));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (r7 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resolveFacility(DasEntitlementDetail dasEntitlementDetail, Continuation<? super HkdlDasFacilityLookup.ResolvedFacility> continuation) throws NoWhenBranchMatchedException {
        C00511 c00511;
        if (continuation instanceof C00511) {
            c00511 = (C00511) continuation;
            int i = c00511.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00511.label = i - Integer.MIN_VALUE;
            } else {
                c00511 = new C00511(continuation);
            }
        } else {
            c00511 = new C00511(continuation);
        }
        Object objFindWithIdSuspend = c00511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00511.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFindWithIdSuspend);
            if (this.dasDestination == DasDestination.HKDL) {
                HkdlDasFacilityLookup hkdlDasFacilityLookup = this.hkdlDasFacilityLookup;
                String facilityId = dasEntitlementDetail.getFacilityId();
                c00511.L$0 = SpillingKt.nullOutSpilledVariable(dasEntitlementDetail);
                c00511.label = 1;
                Object objResolve = hkdlDasFacilityLookup.resolve(facilityId, c00511);
                if (objResolve != coroutine_suspended) {
                    return objResolve;
                }
            } else {
                String str = dasEntitlementDetail.getFacilityId() + ";entityType=" + dasEntitlementDetail.getFacilityType();
                MAFacilityRepository mAFacilityRepository = this.facilityRepository;
                c00511.L$0 = dasEntitlementDetail;
                c00511.L$1 = SpillingKt.nullOutSpilledVariable(str);
                c00511.label = 2;
                objFindWithIdSuspend = mAFacilityRepository.findWithIdSuspend(str, c00511);
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objFindWithIdSuspend);
            return objFindWithIdSuspend;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dasEntitlementDetail = (DasEntitlementDetail) c00511.L$0;
        ResultKt.throwOnFailure(objFindWithIdSuspend);
        Result.Success success = (Result) objFindWithIdSuspend;
        if (success instanceof Result.Success) {
            return new HkdlDasFacilityLookup.ResolvedFacility((MAFacility) success.getData(), dasEntitlementDetail.getFacilityType());
        }
        if (!(success instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(((Result.Failure) success).getException());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveFacilityDetail(DasEntitlementDetail dasEntitlementDetail, String str, Continuation<? super DasFacilityDetail> continuation) throws NoWhenBranchMatchedException {
        C00521 c00521;
        if (continuation instanceof C00521) {
            c00521 = (C00521) continuation;
            int i = c00521.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00521.label = i - Integer.MIN_VALUE;
            } else {
                c00521 = new C00521(continuation);
            }
        } else {
            c00521 = new C00521(continuation);
        }
        Object facilityDetail = c00521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00521.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(facilityDetail);
            String facilityType = str == null ? dasEntitlementDetail.getFacilityType() : str;
            DasFacilityDetailRepository dasFacilityDetailRepository = this.facilityDetailRepository;
            String facilityId = dasEntitlementDetail.getFacilityId();
            c00521.L$0 = SpillingKt.nullOutSpilledVariable(dasEntitlementDetail);
            c00521.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c00521.L$2 = SpillingKt.nullOutSpilledVariable(facilityType);
            c00521.label = 1;
            facilityDetail = dasFacilityDetailRepository.getFacilityDetail(facilityId, facilityType, c00521);
            if (facilityDetail == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(facilityDetail);
        }
        Result.Success success = (Result) facilityDetail;
        if (success instanceof Result.Success) {
            return (DasFacilityDetail) success.getData();
        }
        if (!(success instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(((Result.Failure) success).getException());
        return null;
    }

    @NotNull
    public final h0<DasDetailEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final StateFlow<DasDetailUiState> getUiState() {
        return this.uiState;
    }

    public final void initFlow(@NotNull String entitlementId) {
        Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
        this.lastLoadedEntitlementId = entitlementId;
        this._uiState.setValue(DasDetailUiState.Loading.INSTANCE);
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(entitlementId, null), 3, (Object) null);
    }

    public final void onCancelClicked() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00481(null), 3, (Object) null);
    }

    public final void onCloseClicked() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00491(null), 3, (Object) null);
    }

    public final void onMapClicked(@NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00501(deeplink, null), 3, (Object) null);
    }

    public final void retry() {
        String str = this.lastLoadedEntitlementId;
        if (str != null) {
            initFlow(str);
        }
    }
}
