package com.disney.wdpro.ma.support.facility;

import android.annotation.SuppressLint;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.facility.transformer.FacilityToMAFacilityTransformer;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import js.m;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00110\fj\b\u0012\u0004\u0012\u00020\u0011`\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0014\u0010\u0013J(\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0015\u0010\u0013J:\u0010\u0018\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00160\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0016`\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0016H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Ljs/m;", "facilityRepository", "Lcom/disney/wdpro/ma/support/facility/transformer/FacilityToMAFacilityTransformer;", "facilityTransformer", "Lqm/n;", "crashHelper", "<init>", "(Ljs/m;Lcom/disney/wdpro/ma/support/facility/transformer/FacilityToMAFacilityTransformer;Lqm/n;)V", "", DistributedTracing.NR_ID_ATTRIBUTE, "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "findWithId", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAThemePark;", "getMAThemeParkFromFacilityId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findWithIdAndNoEntityType", "findWithIdSuspend", "", "ids", "findWithIdListSuspend", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljs/m;", "Lcom/disney/wdpro/ma/support/facility/transformer/FacilityToMAFacilityTransformer;", "Lqm/n;", "Companion", "ma-facility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"VisibleForTests"})
@SourceDebugExtension({"SMAP\nMAFacilityRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAFacilityRepositoryImpl.kt\ncom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n27#2,5:127\n27#2,5:132\n27#2,5:137\n27#2,2:142\n29#2,3:157\n1617#3,9:144\n1869#3:153\n1870#3:155\n1626#3:156\n1#4:154\n*S KotlinDebug\n*F\n+ 1 MAFacilityRepositoryImpl.kt\ncom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl\n*L\n31#1:127,5\n76#1:132,5\n100#1:137,5\n107#1:142,2\n107#1:157,3\n110#1:144,9\n110#1:153\n110#1:155\n110#1:156\n110#1:154\n*E\n"})
public final class MAFacilityRepositoryImpl implements MAFacilityRepository {
    private static final String ATTRACTION = "Attraction";
    private static final String ENTERTAINMENT = "Entertainment";
    private final n crashHelper;
    private final m facilityRepository;
    private final FacilityToMAFacilityTransformer facilityTransformer;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl$findWithIdAndNoEntityType$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl", f = "MAFacilityRepositoryImpl.kt", i = {0, 0, 0, 0, 0}, l = {77}, m = "findWithIdAndNoEntityType", n = {DistributedTracing.NR_ID_ATTRIBUTE, "idBase", "crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MAFacilityRepositoryImpl.this.findWithIdAndNoEntityType(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl$getMAThemeParkFromFacilityId$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl", f = "MAFacilityRepositoryImpl.kt", i = {0}, l = {38}, m = "getMAThemeParkFromFacilityId", n = {DistributedTracing.NR_ID_ATTRIBUTE}, s = {"L$0"}, v = 1)
    static final class C00071 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00071(Continuation<? super C00071> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MAFacilityRepositoryImpl.this.getMAThemeParkFromFacilityId(null, this);
        }
    }

    @Inject
    public MAFacilityRepositoryImpl(m mVar, FacilityToMAFacilityTransformer facilityToMAFacilityTransformer, n nVar) {
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(facilityToMAFacilityTransformer, "facilityTransformer");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.facilityRepository = mVar;
        this.facilityTransformer = facilityToMAFacilityTransformer;
        this.crashHelper = nVar;
    }

    @Override // com.disney.wdpro.ma.support.facility.MAFacilityRepository
    @Deprecated(message = "Use the suspend function instead.")
    public Result<MAFacility> findWithId(String id) {
        Intrinsics.checkNotNullParameter(id, DistributedTracing.NR_ID_ATTRIBUTE);
        n nVar = this.crashHelper;
        try {
            Facility facilityFindWithId = this.facilityRepository.findWithId(id);
            FacilityToMAFacilityTransformer facilityToMAFacilityTransformer = this.facilityTransformer;
            Intrinsics.checkNotNull(facilityFindWithId);
            return new Result.Success(facilityToMAFacilityTransformer.invoke(facilityFindWithId));
        } catch (Exception e) {
            nVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.support.facility.MAFacilityRepository
    public Object findWithIdAndNoEntityType(String str, Continuation<? super Result<? extends MAFacility>> continuation) {
        AnonymousClass1 anonymousClass1;
        n nVar;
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
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            String str2 = str + ";entityType=";
            n nVar2 = this.crashHelper;
            try {
                l0 l0VarB = g1.b();
                MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1 mAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1 = new MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1(this, str2, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.L$2 = nVar2;
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, mAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                nVar = nVar2;
            } catch (Exception e) {
                e = e;
                nVar = nVar2;
                nVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nVar = (n) anonymousClass1.L$2;
            try {
                ResultKt.throwOnFailure(objG);
            } catch (Exception e2) {
                e = e2;
                nVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }
        return new Result.Success((MAFacility) objG);
    }

    @Override // com.disney.wdpro.ma.support.facility.MAFacilityRepository
    public Object findWithIdListSuspend(List<String> list, Continuation<? super Result<? extends List<? extends MAFacility>>> continuation) {
        MAFacility mAFacilityInvoke;
        n nVar = this.crashHelper;
        try {
            List<Facility> listL = this.facilityRepository.l(list);
            Intrinsics.checkNotNullExpressionValue(listL, "findWithIdList(...)");
            ArrayList arrayList = new ArrayList();
            for (Facility facility : listL) {
                try {
                    FacilityToMAFacilityTransformer facilityToMAFacilityTransformer = this.facilityTransformer;
                    Intrinsics.checkNotNull(facility);
                    mAFacilityInvoke = facilityToMAFacilityTransformer.invoke(facility);
                } catch (Exception e) {
                    this.crashHelper.recordHandledException(e);
                    mAFacilityInvoke = null;
                }
                if (mAFacilityInvoke != null) {
                    arrayList.add(mAFacilityInvoke);
                }
            }
            return new Result.Success(arrayList);
        } catch (Exception e2) {
            nVar.recordHandledException(e2);
            return new Result.Failure(e2);
        }
    }

    @Override // com.disney.wdpro.ma.support.facility.MAFacilityRepository
    public Object findWithIdSuspend(String str, Continuation<? super Result<? extends MAFacility>> continuation) {
        n nVar = this.crashHelper;
        try {
            Facility facilityFindWithId = this.facilityRepository.findWithId(str);
            FacilityToMAFacilityTransformer facilityToMAFacilityTransformer = this.facilityTransformer;
            Intrinsics.checkNotNull(facilityFindWithId);
            return new Result.Success(facilityToMAFacilityTransformer.invoke(facilityFindWithId));
        } catch (Exception e) {
            nVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.support.facility.MAFacilityRepository
    public Object getMAThemeParkFromFacilityId(String str, Continuation<? super Result<MAFacility.MAThemePark>> continuation) throws NoWhenBranchMatchedException {
        C00071 c00071;
        if (continuation instanceof C00071) {
            c00071 = (C00071) continuation;
            int i = c00071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00071.label = i - Integer.MIN_VALUE;
            } else {
                c00071 = new C00071(continuation);
            }
        } else {
            c00071 = new C00071(continuation);
        }
        Object objFindWithIdSuspend = c00071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00071.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFindWithIdSuspend);
            c00071.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c00071.label = 1;
            objFindWithIdSuspend = findWithIdSuspend(str, c00071);
            if (objFindWithIdSuspend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFindWithIdSuspend);
        }
        Result.Success success = (Result) objFindWithIdSuspend;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return success;
            }
            throw new NoWhenBranchMatchedException();
        }
        MAFacility mAFacility = (MAFacility) success.getData();
        if (mAFacility instanceof MAFacility.MAAttraction) {
            MAFacility.MAAttraction mAAttraction = (MAFacility.MAAttraction) mAFacility;
            String parkId = mAAttraction.getParkId();
            String parkName = mAAttraction.getParkName();
            String str2 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(mAAttraction.getParkId(), new String[]{";"}, false, 0, 6, (Object) null));
            return new Result.Success(new MAFacility.MAThemePark(parkId, parkName, str2 != null ? str2 : ""));
        }
        if (mAFacility instanceof MAFacility.MAEntertainment) {
            MAFacility.MAEntertainment mAEntertainment = (MAFacility.MAEntertainment) mAFacility;
            String parkId2 = mAEntertainment.getParkId();
            String parkName2 = mAEntertainment.getParkName();
            String str3 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(mAEntertainment.getParkId(), new String[]{";"}, false, 0, 6, (Object) null));
            return new Result.Success(new MAFacility.MAThemePark(parkId2, parkName2, str3 != null ? str3 : ""));
        }
        if (mAFacility instanceof MAFacility.MAThemePark) {
            return new Result.Success(mAFacility);
        }
        if (!(mAFacility instanceof MAFacility.MAPointOfInterest)) {
            throw new NoWhenBranchMatchedException();
        }
        MAFacility.MAPointOfInterest mAPointOfInterest = (MAFacility.MAPointOfInterest) mAFacility;
        return new Result.Success(new MAFacility.MAThemePark(mAPointOfInterest.getDbId(), mAPointOfInterest.getName(), mAPointOfInterest.getOneSourceId()));
    }
}
