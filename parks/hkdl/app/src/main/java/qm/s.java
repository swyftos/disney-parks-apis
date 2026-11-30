package qm;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lqm/s;", "", "", "isTimeTrackingEnabled", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getThresholdMillis", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface s {
    Object getThresholdMillis(Continuation<? super Integer> continuation);

    Object isTimeTrackingEnabled(Continuation<? super Boolean> continuation);
}
