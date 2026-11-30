package com.disney.wdpro.mmdp.data.cache;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.di.MmdpPreferences;
import com.disney.wdpro.mmdp.services.models.check_for_passes.MmdpEligibilityResponse;
import gn0.a;
import gn0.g;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentInformationPreferencesCache;", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentInformationCache;", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Landroid/content/SharedPreferences;)V", "Lcom/disney/wdpro/mmdp/services/models/check_for_passes/MmdpEligibilityResponse;", "enrollmentInformation", "", "saveEnrollmentInformation", "(Lcom/disney/wdpro/mmdp/services/models/check_for_passes/MmdpEligibilityResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEnrollmentInformation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/SharedPreferences;", "Lgn0/a;", "mutex", "Lgn0/a;", "", "isCacheAvailable", "()Z", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpEnrollmentInformationCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpEnrollmentInformationCache.kt\ncom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentInformationPreferencesCache\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,52:1\n116#2,11:53\n116#2,11:64\n*S KotlinDebug\n*F\n+ 1 MmdpEnrollmentInformationCache.kt\ncom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentInformationPreferencesCache\n*L\n31#1:53,11\n40#1:64,11\n*E\n"})
public final class MmdpEnrollmentInformationPreferencesCache implements MmdpEnrollmentInformationCache {

    @NotNull
    public static final String GUEST_HAS_PASS_KEY = "GUEST_HAS_PASS";

    @NotNull
    public static final String GUEST_IS_ALLOWED_FOR_DIGITAL_PASS_KEY = "GUEST_IS_ALLOWED_FOR_DIGITAL_PASS";

    @NotNull
    private final a mutex;

    @NotNull
    private final SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationPreferencesCache$getEnrollmentInformation$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationPreferencesCache", f = "MmdpEnrollmentInformationCache.kt", i = {0, 0}, l = {58}, m = "getEnrollmentInformation", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MmdpEnrollmentInformationPreferencesCache.this.getEnrollmentInformation(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationPreferencesCache$saveEnrollmentInformation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationPreferencesCache", f = "MmdpEnrollmentInformationCache.kt", i = {0, 0, 0}, l = {58}, m = "saveEnrollmentInformation", n = {"enrollmentInformation", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C00021 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00021(Continuation<? super C00021> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MmdpEnrollmentInformationPreferencesCache.this.saveEnrollmentInformation(null, this);
        }
    }

    @Inject
    public MmdpEnrollmentInformationPreferencesCache(@MmdpPreferences @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
        this.mutex = g.b(false, 1, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationCache
    @Nullable
    public Object getEnrollmentInformation(@NotNull Continuation<? super MmdpEligibilityResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        a aVar;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar2 = this.mutex;
            anonymousClass1.L$0 = aVar2;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            if (aVar2.q((Object) null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return new MmdpEligibilityResponse(this.sharedPreferences.getBoolean(GUEST_HAS_PASS_KEY, false), this.sharedPreferences.getBoolean(GUEST_IS_ALLOWED_FOR_DIGITAL_PASS_KEY, false));
        } finally {
            aVar.u((Object) null);
        }
    }

    @Override // com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationCache
    public boolean isCacheAvailable() {
        return this.sharedPreferences.contains(GUEST_HAS_PASS_KEY) && this.sharedPreferences.contains(GUEST_IS_ALLOWED_FOR_DIGITAL_PASS_KEY);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationCache
    @SuppressLint({"ApplySharedPref"})
    @Nullable
    public Object saveEnrollmentInformation(@NotNull MmdpEligibilityResponse mmdpEligibilityResponse, @NotNull Continuation<? super Unit> continuation) {
        C00021 c00021;
        a aVar;
        if (continuation instanceof C00021) {
            c00021 = (C00021) continuation;
            int i = c00021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00021.label = i - Integer.MIN_VALUE;
            } else {
                c00021 = new C00021(continuation);
            }
        } else {
            c00021 = new C00021(continuation);
        }
        Object obj = c00021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00021.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.mutex;
            c00021.L$0 = mmdpEligibilityResponse;
            c00021.L$1 = aVar;
            c00021.I$0 = 0;
            c00021.label = 1;
            if (aVar.q((Object) null, c00021) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) c00021.L$1;
            MmdpEligibilityResponse mmdpEligibilityResponse2 = (MmdpEligibilityResponse) c00021.L$0;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            mmdpEligibilityResponse = mmdpEligibilityResponse2;
        }
        try {
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            editorEdit.putBoolean(GUEST_HAS_PASS_KEY, mmdpEligibilityResponse.getHasDigitalPass());
            editorEdit.putBoolean(GUEST_IS_ALLOWED_FOR_DIGITAL_PASS_KEY, mmdpEligibilityResponse.getAllowedForDigitalPass());
            editorEdit.commit();
            return Unit.INSTANCE;
        } finally {
            aVar.u((Object) null);
        }
    }
}
