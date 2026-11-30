package com.disney.wdpro.mmdp.data.cache;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.di.MmdpPreferences;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0097@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionPreferenceCache;", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "preferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "markCompleted", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCompleted", "", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpEnrollmentFlowCompletionPreferenceCache implements MmdpEnrollmentFlowCompletionCache {

    @NotNull
    private static final String IS_ENROLLMENT_COMPLETED_KEY = "IS_ENROLLMENT_COMPLETED";

    @NotNull
    private final SharedPreferences preferences;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionPreferenceCache$markCompleted$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionPreferenceCache$markCompleted$2", f = "MmdpEnrollmentFlowCompletionCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpEnrollmentFlowCompletionPreferenceCache.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(MmdpEnrollmentFlowCompletionPreferenceCache.this.preferences.edit().putBoolean(MmdpEnrollmentFlowCompletionPreferenceCache.IS_ENROLLMENT_COMPLETED_KEY, true).commit());
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MmdpEnrollmentFlowCompletionPreferenceCache(@MmdpPreferences @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "preferences");
        this.preferences = sharedPreferences;
    }

    @Override // com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache
    public boolean isCompleted() {
        return this.preferences.getBoolean(IS_ENROLLMENT_COMPLETED_KEY, false);
    }

    @Override // com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache
    @SuppressLint({"ApplySharedPref"})
    @Nullable
    public Object markCompleted(@NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.b(), new AnonymousClass2(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }
}
