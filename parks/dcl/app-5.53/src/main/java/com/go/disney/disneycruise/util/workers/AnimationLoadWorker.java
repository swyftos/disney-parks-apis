package com.go.disney.disneycruise.util.workers;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.airbnb.lottie.LottieCompositionFactory;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.AnimationConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimationLoadWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/util/workers/AnimationLoadWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "parameters", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAnimationsByState", "", "", "state", "Lcom/go/disney/disneycruise/app/state/AppVoyageState;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAnimationLoadWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationLoadWorker.kt\ncom/go/disney/disneycruise/util/workers/AnimationLoadWorker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1#2:53\n1863#3,2:54\n*S KotlinDebug\n*F\n+ 1 AnimationLoadWorker.kt\ncom/go/disney/disneycruise/util/workers/AnimationLoadWorker\n*L\n34#1:54,2\n*E\n"})
public final class AnimationLoadWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationLoadWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "parameters");
    }

    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        AppVoyageState appVoyageState;
        String string = getInputData().getString("onBoardStateName");
        AppVoyageState[] appVoyageStateArrValues = AppVoyageState.values();
        int length = appVoyageStateArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                appVoyageState = null;
                break;
            }
            appVoyageState = appVoyageStateArrValues[i];
            if (Intrinsics.areEqual(appVoyageState.name(), string)) {
                break;
            }
            i++;
        }
        if (appVoyageState != null) {
            Iterator<T> it = getAnimationsByState(appVoyageState).iterator();
            while (it.hasNext()) {
                LottieCompositionFactory.fromAsset(getApplicationContext(), (String) it.next());
            }
        }
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
        return resultSuccess;
    }

    private final List<String> getAnimationsByState(AppVoyageState state) {
        List<String> list = AnimationConstants.INSTANCE.getALL_ANIMATIONS().get(state);
        return list == null ? CollectionsKt.emptyList() : list;
    }
}
