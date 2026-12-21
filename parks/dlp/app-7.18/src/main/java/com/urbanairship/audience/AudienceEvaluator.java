package com.urbanairship.audience;

import androidx.annotation.RestrictTo;
import com.urbanairship.cache.AirshipCache;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/urbanairship/audience/AudienceEvaluator;", "", "cache", "Lcom/urbanairship/cache/AirshipCache;", "(Lcom/urbanairship/cache/AirshipCache;)V", "hashChecker", "Lcom/urbanairship/audience/HashChecker;", "evaluate", "Lcom/urbanairship/audience/AirshipDeviceAudienceResult;", "compoundAudience", "Lcom/urbanairship/audience/CompoundAudienceSelector;", "newEvaluationDate", "", "infoProvider", "Lcom/urbanairship/audience/DeviceInfoProvider;", "(Lcom/urbanairship/audience/CompoundAudienceSelector;JLcom/urbanairship/audience/DeviceInfoProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class AudienceEvaluator {
    private final HashChecker hashChecker;

    /* JADX INFO: renamed from: com.urbanairship.audience.AudienceEvaluator$evaluate$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AudienceEvaluator.this.evaluate(null, 0L, null, this);
        }
    }

    public AudienceEvaluator(@NotNull AirshipCache cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        CoroutineDispatcher coroutineDispatcher = null;
        this.hashChecker = new HashChecker(cache, coroutineDispatcher, 2, coroutineDispatcher);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object evaluate(@Nullable CompoundAudienceSelector compoundAudienceSelector, long j, @NotNull DeviceInfoProvider deviceInfoProvider, @NotNull Continuation<? super AirshipDeviceAudienceResult> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objEvaluate = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objEvaluate);
            if (compoundAudienceSelector != null) {
                HashChecker hashChecker = this.hashChecker;
                anonymousClass2.label = 1;
                objEvaluate = compoundAudienceSelector.evaluate(j, deviceInfoProvider, hashChecker, anonymousClass2);
                if (objEvaluate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return AirshipDeviceAudienceResult.INSTANCE.getMatch();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objEvaluate);
        AirshipDeviceAudienceResult airshipDeviceAudienceResult = (AirshipDeviceAudienceResult) objEvaluate;
        if (airshipDeviceAudienceResult != null) {
            return airshipDeviceAudienceResult;
        }
        return AirshipDeviceAudienceResult.INSTANCE.getMatch();
    }
}
