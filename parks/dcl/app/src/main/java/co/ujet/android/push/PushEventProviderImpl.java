package co.ujet.android.push;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/push/PushEventProviderImpl;", "Lco/ujet/android/push/PushEventProvider;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PushEventProviderImpl implements PushEventProvider {
    public static final PushEventProviderImpl a = new PushEventProviderImpl();
    public static final MutableSharedFlow b;
    public static final SharedFlow c;

    static {
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        b = mutableSharedFlowMutableSharedFlow$default;
        c = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public final void a(Map pushData) {
        Intrinsics.checkNotNullParameter(pushData, "pushData");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault())), null, null, new PushEventProviderImpl$onPushMessage$1(pushData, null), 3, null);
    }
}
