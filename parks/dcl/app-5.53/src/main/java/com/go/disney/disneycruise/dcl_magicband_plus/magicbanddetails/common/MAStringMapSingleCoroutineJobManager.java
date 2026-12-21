package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: SingleCoroutineJobManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u0012JH\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0016¢\u0006\u0002\b\u0019H\u0016¢\u0006\u0002\u0010\u001aR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/MAStringMapSingleCoroutineJobManager;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/SingleCoroutineJobManager;", "<init>", "()V", "jobMap", "", "", "Lkotlinx/coroutines/Job;", "removeJobOnCompletion", "Lkotlin/Function1;", "internalScope", "Lkotlinx/coroutines/CoroutineScope;", "debounceTime", "", "Ljava/lang/Long;", "initialize", "", "coroutineScope", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/Long;)V", "launchWithId", "tag", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nSingleCoroutineJobManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleCoroutineJobManager.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/MAStringMapSingleCoroutineJobManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
public final class MAStringMapSingleCoroutineJobManager implements SingleCoroutineJobManager {
    private Long debounceTime;
    private CoroutineScope internalScope;
    private final Map<String, Job> jobMap = new LinkedHashMap();
    private final Function1<String, Job> removeJobOnCompletion = new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.MAStringMapSingleCoroutineJobManager$$ExternalSyntheticLambda0
        public final Object invoke(Object obj) {
            return MAStringMapSingleCoroutineJobManager.removeJobOnCompletion$lambda$1(this.f$0, (String) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job removeJobOnCompletion$lambda$1(MAStringMapSingleCoroutineJobManager mAStringMapSingleCoroutineJobManager, String str) {
        Job jobRemove;
        Intrinsics.checkNotNullParameter(str, "tag");
        synchronized (mAStringMapSingleCoroutineJobManager.jobMap) {
            jobRemove = mAStringMapSingleCoroutineJobManager.jobMap.remove(str);
        }
        return jobRemove;
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.SingleCoroutineJobManager
    public void initialize(CoroutineScope coroutineScope, Long debounceTime) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.internalScope = coroutineScope;
        this.debounceTime = debounceTime;
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.SingleCoroutineJobManager
    public Job launchWithId(final String tag, CoroutineScope coroutineScope, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Job jobLaunch$default;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this.jobMap) {
            try {
                Job job = this.jobMap.get(tag);
                if (job != null && job.isActive()) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                if (coroutineScope == null) {
                    coroutineScope = this.internalScope;
                }
                if (coroutineScope != null) {
                    jobLaunch$default = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new MAStringMapSingleCoroutineJobManager$launchWithId$1$2(this, block, null), 3, (Object) null);
                    if (jobLaunch$default != null) {
                        this.jobMap.put(tag, jobLaunch$default);
                        jobLaunch$default.invokeOnCompletion(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.MAStringMapSingleCoroutineJobManager$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return MAStringMapSingleCoroutineJobManager.launchWithId$lambda$5$lambda$4$lambda$3(this.f$0, tag, (Throwable) obj);
                            }
                        });
                    }
                }
                throw new SingleCoroutineJobManager.HawkeyeNoCoroutineScopeFound();
            } catch (Throwable th) {
                throw th;
            }
        }
        return jobLaunch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchWithId$lambda$5$lambda$4$lambda$3(MAStringMapSingleCoroutineJobManager mAStringMapSingleCoroutineJobManager, String str, Throwable th) {
        mAStringMapSingleCoroutineJobManager.removeJobOnCompletion.invoke(str);
        return Unit.INSTANCE;
    }
}
