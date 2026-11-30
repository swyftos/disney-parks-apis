package androidx.work;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface RunnableScheduler {
    void cancel(Runnable runnable);

    void scheduleWithDelay(long delayInMillis, Runnable runnable);
}
