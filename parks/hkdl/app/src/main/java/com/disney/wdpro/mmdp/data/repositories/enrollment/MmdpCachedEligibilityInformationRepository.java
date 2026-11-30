package com.disney.wdpro.mmdp.data.repositories.enrollment;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationCache;
import com.disney.wdpro.mmdp.data.endpoints.MmdpEnrollmentInformationService;
import com.disney.wdpro.mmdp.data.model.eligibility.MmdpGuestEligibilityInformation;
import com.disney.wdpro.mmdp.data.task.delegate.EnrollmentStatusRefreshTimeStampDelegate;
import com.disney.wdpro.mmdp.services.models.check_for_passes.MmdpEligibilityResponse;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.util.List;
import javax.inject.Inject;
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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import rn0.a;
import rn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R+\u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpCachedEligibilityInformationRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository;", "Lcom/disney/wdpro/mmdp/data/endpoints/MmdpEnrollmentInformationService;", "enrollmentInformationService", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentInformationCache;", "enrollmentInformationCache", "Lcom/disney/wdpro/mmdp/data/task/delegate/EnrollmentStatusRefreshTimeStampDelegate;", "lastCacheRefreshDelegate", "<init>", "(Lcom/disney/wdpro/mmdp/data/endpoints/MmdpEnrollmentInformationService;Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentInformationCache;Lcom/disney/wdpro/mmdp/data/task/delegate/EnrollmentStatusRefreshTimeStampDelegate;)V", "", "swid", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/model/eligibility/MmdpGuestEligibilityInformation;", "callEnrollmentInformationService", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior;", "cacheBehavior", "getGuestEligibilityInformation", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/mmdp/data/endpoints/MmdpEnrollmentInformationService;", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentInformationCache;", "Lrn0/a;", "eligibilityGetMutex", "Lrn0/a;", "", "<set-?>", "_lastCacheRefreshInMillis$delegate", "Lcom/disney/wdpro/mmdp/data/task/delegate/EnrollmentStatusRefreshTimeStampDelegate;", "get_lastCacheRefreshInMillis", "()J", "set_lastCacheRefreshInMillis", "(J)V", "_lastCacheRefreshInMillis", "getLastCacheRefreshInMillis", "lastCacheRefreshInMillis", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpEligibilityInformationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpEligibilityInformationRepository.kt\ncom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpCachedEligibilityInformationRepository\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,78:1\n116#2,11:79\n*S KotlinDebug\n*F\n+ 1 MmdpEligibilityInformationRepository.kt\ncom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpCachedEligibilityInformationRepository\n*L\n47#1:79,11\n*E\n"})
public final class MmdpCachedEligibilityInformationRepository implements MmdpEligibilityInformationRepository {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MmdpCachedEligibilityInformationRepository.class, "_lastCacheRefreshInMillis", "get_lastCacheRefreshInMillis()J", 0))};

    /* JADX INFO: renamed from: _lastCacheRefreshInMillis$delegate, reason: from kotlin metadata */
    private final EnrollmentStatusRefreshTimeStampDelegate _lastCacheRefreshInMillis;
    private final a eligibilityGetMutex;
    private final MmdpEnrollmentInformationCache enrollmentInformationCache;
    private final MmdpEnrollmentInformationService enrollmentInformationService;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpCachedEligibilityInformationRepository$callEnrollmentInformationService$1, reason: invalid class name */
    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpCachedEligibilityInformationRepository", f = "MmdpEligibilityInformationRepository.kt", i = {0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {66, 68}, m = "callEnrollmentInformationService", n = {"swid", "swid", "result"}, s = {"L$0", "L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MmdpCachedEligibilityInformationRepository.this.callEnrollmentInformationService(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpCachedEligibilityInformationRepository$getGuestEligibilityInformation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpCachedEligibilityInformationRepository", f = "MmdpEligibilityInformationRepository.kt", i = {0, 0, 0, 0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, 2, 2, 2, 2, 2, ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION}, l = {84, 51, 53, 59}, m = "getGuestEligibilityInformation", n = {"swid", "cacheBehavior", "$this$withLock_u24default$iv", "$i$f$withLock", "swid", "cacheBehavior", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-MmdpCachedEligibilityInformationRepository$getGuestEligibilityInformation$2", "swid", "cacheBehavior", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-MmdpCachedEligibilityInformationRepository$getGuestEligibilityInformation$2", "swid", "cacheBehavior", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-MmdpCachedEligibilityInformationRepository$getGuestEligibilityInformation$2"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C00991 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00991(Continuation<? super C00991> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MmdpCachedEligibilityInformationRepository.this.getGuestEligibilityInformation(null, null, this);
        }
    }

    @Inject
    public MmdpCachedEligibilityInformationRepository(MmdpEnrollmentInformationService mmdpEnrollmentInformationService, MmdpEnrollmentInformationCache mmdpEnrollmentInformationCache, EnrollmentStatusRefreshTimeStampDelegate enrollmentStatusRefreshTimeStampDelegate) {
        Intrinsics.checkNotNullParameter(mmdpEnrollmentInformationService, "enrollmentInformationService");
        Intrinsics.checkNotNullParameter(mmdpEnrollmentInformationCache, "enrollmentInformationCache");
        Intrinsics.checkNotNullParameter(enrollmentStatusRefreshTimeStampDelegate, "lastCacheRefreshDelegate");
        this.enrollmentInformationService = mmdpEnrollmentInformationService;
        this.enrollmentInformationCache = mmdpEnrollmentInformationCache;
        this.eligibilityGetMutex = g.b(false, 1, (Object) null);
        this._lastCacheRefreshInMillis = enrollmentStatusRefreshTimeStampDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object callEnrollmentInformationService(String str, Continuation<? super Result<MmdpGuestEligibilityInformation>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Result result;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            MmdpEnrollmentInformationService mmdpEnrollmentInformationService = this.enrollmentInformationService;
            List<String> listListOf = CollectionsKt.listOf(str);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            objInvoke = mmdpEnrollmentInformationService.invoke(listListOf, anonymousClass1);
            if (objInvoke != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            result = (Result) anonymousClass1.L$1;
            ResultKt.throwOnFailure(objInvoke);
        }
        set_lastCacheRefreshInMillis(x.n().getTime());
        Result.Success success = (Result.Success) result;
        return new Result.Success(new MmdpGuestEligibilityInformation(((MmdpEligibilityResponse) success.getData()).getHasDigitalPass(), ((MmdpEligibilityResponse) success.getData()).getAllowedForDigitalPass()));
        Result result2 = (Result) objInvoke;
        if (!(result2 instanceof Result.Success)) {
            if (result2 instanceof Result.Failure) {
                return result2;
            }
            throw new NoWhenBranchMatchedException();
        }
        MmdpEnrollmentInformationCache mmdpEnrollmentInformationCache = this.enrollmentInformationCache;
        MmdpEligibilityResponse mmdpEligibilityResponse = (MmdpEligibilityResponse) ((Result.Success) result2).getData();
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        anonymousClass1.L$1 = result2;
        anonymousClass1.label = 2;
        if (mmdpEnrollmentInformationCache.saveEnrollmentInformation(mmdpEligibilityResponse, anonymousClass1) != coroutine_suspended) {
            result = result2;
            set_lastCacheRefreshInMillis(x.n().getTime());
            Result.Success success2 = (Result.Success) result;
            return new Result.Success(new MmdpGuestEligibilityInformation(((MmdpEligibilityResponse) success2.getData()).getHasDigitalPass(), ((MmdpEligibilityResponse) success2.getData()).getAllowedForDigitalPass()));
        }
        return coroutine_suspended;
    }

    private final long get_lastCacheRefreshInMillis() {
        return this._lastCacheRefreshInMillis.getValue(this, $$delegatedProperties[0]);
    }

    private final void set_lastCacheRefreshInMillis(long j) {
        this._lastCacheRefreshInMillis.setValue(this, $$delegatedProperties[0], j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpEligibilityInformationRepository
    public Object getGuestEligibilityInformation(String str, MmdpEligibilityInformationRepository.CacheBehavior cacheBehavior, Continuation<? super Result<MmdpGuestEligibilityInformation>> continuation) throws Throwable {
        C00991 c00991;
        MmdpEligibilityInformationRepository.CacheBehavior cacheBehavior2;
        MmdpCachedEligibilityInformationRepository mmdpCachedEligibilityInformationRepository;
        int i;
        MmdpCachedEligibilityInformationRepository mmdpCachedEligibilityInformationRepository2;
        Result success;
        if (continuation instanceof C00991) {
            c00991 = (C00991) continuation;
            int i2 = c00991.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00991.label = i2 - Integer.MIN_VALUE;
            } else {
                c00991 = new C00991(continuation);
            }
        } else {
            c00991 = new C00991(continuation);
        }
        Object objCallEnrollmentInformationService = c00991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c00991.label;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(objCallEnrollmentInformationService);
                    MmdpCachedEligibilityInformationRepository mmdpCachedEligibilityInformationRepository3 = this.eligibilityGetMutex;
                    c00991.L$0 = str;
                    c00991.L$1 = cacheBehavior;
                    c00991.L$2 = mmdpCachedEligibilityInformationRepository3;
                    c00991.I$0 = 0;
                    c00991.label = 1;
                    if (mmdpCachedEligibilityInformationRepository3.i((Object) null, c00991) != coroutine_suspended) {
                        cacheBehavior2 = cacheBehavior;
                        mmdpCachedEligibilityInformationRepository = mmdpCachedEligibilityInformationRepository3;
                        i = 0;
                    }
                    return coroutine_suspended;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        mmdpCachedEligibilityInformationRepository2 = (a) c00991.L$2;
                        ResultKt.throwOnFailure(objCallEnrollmentInformationService);
                        success = (Result) objCallEnrollmentInformationService;
                        mmdpCachedEligibilityInformationRepository2.k((Object) null);
                        return success;
                    }
                    if (i3 == 3) {
                        mmdpCachedEligibilityInformationRepository2 = (a) c00991.L$2;
                        ResultKt.throwOnFailure(objCallEnrollmentInformationService);
                        MmdpEligibilityResponse mmdpEligibilityResponse = (MmdpEligibilityResponse) objCallEnrollmentInformationService;
                        success = new Result.Success(new MmdpGuestEligibilityInformation(mmdpEligibilityResponse.getHasDigitalPass(), mmdpEligibilityResponse.getAllowedForDigitalPass()));
                        mmdpCachedEligibilityInformationRepository2.k((Object) null);
                        return success;
                    }
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mmdpCachedEligibilityInformationRepository2 = (a) c00991.L$2;
                    ResultKt.throwOnFailure(objCallEnrollmentInformationService);
                    success = (Result) objCallEnrollmentInformationService;
                    mmdpCachedEligibilityInformationRepository2.k((Object) null);
                    return success;
                }
                int i4 = c00991.I$0;
                mmdpCachedEligibilityInformationRepository = (a) c00991.L$2;
                cacheBehavior2 = (MmdpEligibilityInformationRepository.CacheBehavior) c00991.L$1;
                String str2 = (String) c00991.L$0;
                ResultKt.throwOnFailure(objCallEnrollmentInformationService);
                i = i4;
                str = str2;
                if (cacheBehavior2 instanceof MmdpEligibilityInformationRepository.CacheBehavior.UseCacheIfAvailable) {
                    if (this.enrollmentInformationCache.isCacheAvailable()) {
                        MmdpEnrollmentInformationCache mmdpEnrollmentInformationCache = this.enrollmentInformationCache;
                        c00991.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        c00991.L$1 = SpillingKt.nullOutSpilledVariable(cacheBehavior2);
                        c00991.L$2 = mmdpCachedEligibilityInformationRepository;
                        c00991.I$0 = i;
                        c00991.I$1 = 0;
                        c00991.label = 3;
                        objCallEnrollmentInformationService = mmdpEnrollmentInformationCache.getEnrollmentInformation(c00991);
                        if (objCallEnrollmentInformationService != coroutine_suspended) {
                            mmdpCachedEligibilityInformationRepository2 = mmdpCachedEligibilityInformationRepository;
                            MmdpEligibilityResponse mmdpEligibilityResponse2 = (MmdpEligibilityResponse) objCallEnrollmentInformationService;
                            success = new Result.Success(new MmdpGuestEligibilityInformation(mmdpEligibilityResponse2.getHasDigitalPass(), mmdpEligibilityResponse2.getAllowedForDigitalPass()));
                            mmdpCachedEligibilityInformationRepository2.k((Object) null);
                            return success;
                        }
                    } else {
                        c00991.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        c00991.L$1 = SpillingKt.nullOutSpilledVariable(cacheBehavior2);
                        c00991.L$2 = mmdpCachedEligibilityInformationRepository;
                        c00991.I$0 = i;
                        c00991.I$1 = 0;
                        c00991.label = 2;
                        objCallEnrollmentInformationService = callEnrollmentInformationService(str, c00991);
                        if (objCallEnrollmentInformationService != coroutine_suspended) {
                            mmdpCachedEligibilityInformationRepository2 = mmdpCachedEligibilityInformationRepository;
                            success = (Result) objCallEnrollmentInformationService;
                            mmdpCachedEligibilityInformationRepository2.k((Object) null);
                            return success;
                        }
                    }
                } else {
                    if (!(cacheBehavior2 instanceof MmdpEligibilityInformationRepository.CacheBehavior.ForceCacheRefresh)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c00991.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    c00991.L$1 = SpillingKt.nullOutSpilledVariable(cacheBehavior2);
                    c00991.L$2 = mmdpCachedEligibilityInformationRepository;
                    c00991.I$0 = i;
                    c00991.I$1 = 0;
                    c00991.label = 4;
                    objCallEnrollmentInformationService = callEnrollmentInformationService(str, c00991);
                    if (objCallEnrollmentInformationService != coroutine_suspended) {
                        mmdpCachedEligibilityInformationRepository2 = mmdpCachedEligibilityInformationRepository;
                        success = (Result) objCallEnrollmentInformationService;
                        mmdpCachedEligibilityInformationRepository2.k((Object) null);
                        return success;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                th = th;
                this = mmdpCachedEligibilityInformationRepository;
                this.k((Object) null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpEligibilityInformationRepository
    public long getLastCacheRefreshInMillis() {
        return get_lastCacheRefreshInMillis();
    }
}
