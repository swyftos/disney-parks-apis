package apptentive.com.android.core;

import android.os.Looper;
import apptentive.com.android.concurrent.ConcurrentExecutorQueue;
import apptentive.com.android.concurrent.ExecutorQueue;
import apptentive.com.android.concurrent.SerialExecutorQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExecutorFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"Lapptentive/com/android/core/AndroidExecutorFactory;", "Lapptentive/com/android/core/ExecutorFactory;", "()V", "createConcurrentQueue", "Lapptentive/com/android/concurrent/ExecutorQueue;", "name", "", "maxConcurrentTasks", "", "(Ljava/lang/String;Ljava/lang/Integer;)Lapptentive/com/android/concurrent/ExecutorQueue;", "createMainQueue", "createSerialQueue", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class AndroidExecutorFactory implements ExecutorFactory {
    @Override // apptentive.com.android.core.ExecutorFactory
    public ExecutorQueue createMainQueue() {
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper()");
        return new SerialExecutorQueue(mainLooper, "main");
    }

    @Override // apptentive.com.android.core.ExecutorFactory
    public ExecutorQueue createSerialQueue(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SerialExecutorQueue(name);
    }

    @Override // apptentive.com.android.core.ExecutorFactory
    public ExecutorQueue createConcurrentQueue(String name, Integer maxConcurrentTasks) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ConcurrentExecutorQueue(name, maxConcurrentTasks);
    }
}
