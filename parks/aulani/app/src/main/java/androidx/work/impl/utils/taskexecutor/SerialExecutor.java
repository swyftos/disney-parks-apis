package androidx.work.impl.utils.taskexecutor;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface SerialExecutor extends Executor {
    boolean hasPendingTasks();
}
