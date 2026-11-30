package ga0;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public abstract class j implements Runnable {
    private final TaskCompletionSource a;

    j() {
        this.a = null;
    }

    protected abstract void a();

    final TaskCompletionSource b() {
        return this.a;
    }

    public final void c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            c(e);
        }
    }

    public j(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }
}
