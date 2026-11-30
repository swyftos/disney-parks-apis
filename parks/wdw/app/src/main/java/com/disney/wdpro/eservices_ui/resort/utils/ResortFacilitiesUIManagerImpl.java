package com.disney.wdpro.eservices_ui.resort.utils;

import android.annotation.SuppressLint;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.event.g;
import com.google.common.collect.y0;
import gp.q;
import gp.v;
import gp.w;
import gp.x;
import gp.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oo.e0;
import oo.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\t\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00132\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00132\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\\\u0010%\u001a:\u00126\u00124\u0012\u0006\u0012\u0004\u0018\u00010 \u0012(\u0012&\u0012\f\u0012\n $*\u0004\u0018\u00010\u000f0\u000f $*\u0012\u0012\f\u0012\n $*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010\u00130#0\"0\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0096@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManagerImpl;", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManager;", "Loo/m;", "facilityRepository", "Loo/e0;", "schedulesRepository", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "Lgp/y;", "finderItemSorter", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "executor", "<init>", "(Loo/m;Loo/e0;Lcom/disney/wdpro/facilityui/manager/m;Lgp/y;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "", "Lgp/x;", "original", "Lgp/q;", "filter", "", "filterFinderItems", "(Ljava/lang/Iterable;Lgp/q;)Ljava/util/List;", "Lcom/disney/wdpro/facility/model/Facility;", "facilities", "transformFacilities", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/facilityui/event/g;", "lookupSchedules", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resortFacilityId", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityType", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "fetchRelatedFacilities", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loo/m;", "Loo/e0;", "Lcom/disney/wdpro/facilityui/manager/m;", "Lgp/y;", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortFacilitiesUIManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortFacilitiesUIManagerImpl.kt\ncom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1617#2,9:82\n1869#2:91\n1870#2:93\n1626#2:94\n1#3:92\n*S KotlinDebug\n*F\n+ 1 ResortFacilitiesUIManagerImpl.kt\ncom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManagerImpl\n*L\n68#1:82,9\n68#1:91\n68#1:93\n68#1:94\n68#1:92\n*E\n"})
public final class ResortFacilitiesUIManagerImpl implements ResortFacilitiesUIManager {

    @NotNull
    private final Executor executor;

    @NotNull
    private final m facilityRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @NotNull
    private final y finderItemSorter;

    @NotNull
    private final e0 schedulesRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.manager.ResortFacilitiesUIManagerImpl$fetchRelatedFacilities$2, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0007\u001a:\u00126\u00124\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012(\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lkotlin/Pair;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "", "Lgp/x;", "kotlin.jvm.PlatformType", "", "<anonymous>", "()Lcom/disney/wdpro/eservices_ui/commons/utils/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.manager.ResortFacilitiesUIManagerImpl$fetchRelatedFacilities$2", f = "ResortFacilitiesUIManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class Result extends SuspendLambda implements Function1<Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends Pair<? extends Facility.FacilityDataType, ? extends List<x>>>>, Object> {
        final /* synthetic */ Facility.FacilityDataType $facilityType;
        final /* synthetic */ String $resortFacilityId;
        int label;
        final /* synthetic */ ResortFacilitiesUIManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        Result(String str, ResortFacilitiesUIManagerImpl resortFacilitiesUIManagerImpl, Facility.FacilityDataType facilityDataType, Continuation<? super Result> continuation) {
            super(1, continuation);
            this.$resortFacilityId = str;
            this.this$0 = resortFacilitiesUIManagerImpl;
            this.$facilityType = facilityDataType;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new Result(this.$resortFacilityId, this.this$0, this.$facilityType, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                q qVarH = new q.a().i(CollectionsKt.listOf(this.$resortFacilityId)).h();
                ResortFacilitiesUIManagerImpl resortFacilitiesUIManagerImpl = this.this$0;
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Success(new Pair(this.$facilityType, this.this$0.finderItemSorter.sort(this.this$0.filterFinderItems(resortFacilitiesUIManagerImpl.transformFacilities(resortFacilitiesUIManagerImpl.facilityRepository.a(this.$facilityType)), qVarH))));
            } catch (IOException e) {
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends Pair<? extends Facility.FacilityDataType, ? extends List<x>>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.manager.ResortFacilitiesUIManagerImpl$lookupSchedules$2, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/facilityui/event/g;", "<anonymous>", "()Lcom/disney/wdpro/eservices_ui/commons/utils/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.manager.ResortFacilitiesUIManagerImpl$lookupSchedules$2", f = "ResortFacilitiesUIManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02412 extends SuspendLambda implements Function1<Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends g>>, Object> {
        int label;

        C02412(Continuation<? super C02412> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ResortFacilitiesUIManagerImpl.this.new C02412(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Success(new g(ResortFacilitiesUIManagerImpl.this.schedulesRepository.a()));
            } catch (IOException e) {
                return new com.disney.wdpro.eservices_ui.commons.utils.Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends g>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ResortFacilitiesUIManagerImpl(@NotNull m mVar, @NotNull e0 e0Var, @NotNull com.disney.wdpro.facilityui.manager.m mVar2, @NotNull y yVar, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(e0Var, "schedulesRepository");
        Intrinsics.checkNotNullParameter(mVar2, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(yVar, "finderItemSorter");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.facilityRepository = mVar;
        this.schedulesRepository = e0Var;
        this.facilityTypeContainer = mVar2;
        this.finderItemSorter = yVar;
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<x> filterFinderItems(Iterable<? extends x> original, q filter) {
        if (original == null) {
            return CollectionsKt.emptyList();
        }
        if (filter == null) {
            y0 y0VarR = y0.r(original);
            Intrinsics.checkNotNullExpressionValue(y0VarR, "copyOf(...)");
            return y0VarR;
        }
        y0 y0VarR2 = y0.r(filter.h(original, this.facilityRepository));
        Intrinsics.checkNotNullExpressionValue(y0VarR2, "copyOf(...)");
        return y0VarR2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"VisibleForTests"})
    public final List<x> transformFacilities(List<? extends Facility> facilities) {
        v vVar;
        w wVarD;
        if (facilities == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Facility facility : facilities) {
            if (facility == null || (wVarD = this.facilityTypeContainer.d(facility)) == null) {
                vVar = null;
            } else {
                List<FacilityFacet> facets = facility.getFacets();
                if (facets == null) {
                    facets = CollectionsKt.emptyList();
                }
                vVar = new v(facility, facets, wVarD);
            }
            if (vVar != null) {
                arrayList.add(vVar);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager
    @Nullable
    public Object fetchRelatedFacilities(@Nullable String str, @Nullable Facility.FacilityDataType facilityDataType, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends Pair<? extends Facility.FacilityDataType, ? extends List<x>>>> continuation) {
        return this.executor.launchInNetWorkThread(new Result(str, this, facilityDataType, null), continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager
    @Nullable
    public Object lookupSchedules(@NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends g>> continuation) {
        return this.executor.launchInNetWorkThread(new C02412(null), continuation);
    }
}
