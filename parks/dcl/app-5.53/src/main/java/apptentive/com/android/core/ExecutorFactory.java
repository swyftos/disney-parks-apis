package apptentive.com.android.core;

import apptentive.com.android.concurrent.ExecutorQueue;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExecutorFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/core/ExecutorFactory;", "", "createConcurrentQueue", "Lapptentive/com/android/concurrent/ExecutorQueue;", "name", "", "maxConcurrentTasks", "", "(Ljava/lang/String;Ljava/lang/Integer;)Lapptentive/com/android/concurrent/ExecutorQueue;", "createMainQueue", "createSerialQueue", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ExecutorFactory {
    ExecutorQueue createConcurrentQueue(String name, Integer maxConcurrentTasks);

    ExecutorQueue createMainQueue();

    ExecutorQueue createSerialQueue(String name);
}
