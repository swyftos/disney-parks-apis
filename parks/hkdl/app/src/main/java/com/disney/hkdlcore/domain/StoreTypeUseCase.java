package com.disney.hkdlcore.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.model.PoiLocationConfig;
import com.disney.hkdlcore.data.model.SalesConfig;
import com.disney.hkdlcore.data.repository.PoiLocationConfigRepository;
import com.disney.hkdlcore.domain.entity.StoreType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlcore/domain/StoreTypeUseCase;", C4Constants.LogDomain.DEFAULT, "poiLocationConfigRepository", "Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;", "<init>", "(Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;)V", "getStoreTypeFromPoiLocation", "Lcom/disney/hkdlcore/domain/entity/StoreType;", "url", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class StoreTypeUseCase {
    public static final int $stable = 8;
    private final PoiLocationConfigRepository poiLocationConfigRepository;

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.StoreTypeUseCase$getStoreTypeFromPoiLocation$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.StoreTypeUseCase", f = "StoreTypeUseCase.kt", i = {0}, l = {15}, m = "getStoreTypeFromPoiLocation", n = {"url"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StoreTypeUseCase.this.getStoreTypeFromPoiLocation(null, this);
        }
    }

    @Inject
    public StoreTypeUseCase(PoiLocationConfigRepository poiLocationConfigRepository) {
        Intrinsics.checkNotNullParameter(poiLocationConfigRepository, "poiLocationConfigRepository");
        this.poiLocationConfigRepository = poiLocationConfigRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getStoreTypeFromPoiLocation(String str, Continuation<? super StoreType> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object localPoiLocationConfigWithException = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(localPoiLocationConfigWithException);
            if (str == null || str.length() == 0) {
                return null;
            }
            PoiLocationConfigRepository poiLocationConfigRepository = this.poiLocationConfigRepository;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            localPoiLocationConfigWithException = poiLocationConfigRepository.getLocalPoiLocationConfigWithException(str, anonymousClass1);
            if (localPoiLocationConfigWithException == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(localPoiLocationConfigWithException);
        }
        SalesConfig salesConfig = ((PoiLocationConfig) localPoiLocationConfigWithException).getSalesConfig();
        return StoreType.INSTANCE.findByCode(salesConfig != null ? salesConfig.getOrderFlow() : null);
    }
}
