package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: SingleCoroutineJobManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0012J!\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\bJJ\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052'\u0010\r\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\u0002\b\u0010H&¢\u0006\u0002\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/SingleCoroutineJobManager;", "", "initialize", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "debounceTime", "", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/Long;)V", "launchWithId", "Lkotlinx/coroutines/Job;", "tag", "", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "HawkeyeNoCoroutineScopeFound", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface SingleCoroutineJobManager {
    void initialize(CoroutineScope coroutineScope, Long debounceTime);

    Job launchWithId(String tag, CoroutineScope coroutineScope, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) throws HawkeyeNoCoroutineScopeFound;

    static /* synthetic */ Job launchWithId$default(SingleCoroutineJobManager singleCoroutineJobManager, String str, CoroutineScope coroutineScope, Function2 function2, int i, Object obj) throws HawkeyeNoCoroutineScopeFound {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWithId");
        }
        if ((i & 2) != 0) {
            coroutineScope = null;
        }
        return singleCoroutineJobManager.launchWithId(str, coroutineScope, function2);
    }

    /* JADX INFO: compiled from: SingleCoroutineJobManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/SingleCoroutineJobManager$HawkeyeNoCoroutineScopeFound;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class HawkeyeNoCoroutineScopeFound extends Exception {
        public HawkeyeNoCoroutineScopeFound() {
            super("Please call initialize method or pass a coroutineScope as parameter");
        }
    }
}
