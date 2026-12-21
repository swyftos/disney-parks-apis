package co.ujet.android.managers;

import android.content.Context;
import co.ujet.android.push.PushEventProviderImpl;
import co.ujet.android.push.generic.GenericPushEventProvider;
import co.ujet.android.push.generic.GenericPushEventProviderImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/managers/PushManager;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PushManager {
    public static final Lazy a = LazyKt.lazy(new Function0<GenericPushEventProvider>() { // from class: co.ujet.android.managers.PushManager$genericPushEventProvider$2
        public final Object invoke() {
            PushEventProviderImpl pushEventProviderImpl = PushEventProviderImpl.a;
            return new GenericPushEventProviderImpl();
        }
    });

    public static final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), (CoroutineContext) null, (CoroutineStart) null, new PushManager$init$1(context, null), 3, (Object) null);
    }
}
