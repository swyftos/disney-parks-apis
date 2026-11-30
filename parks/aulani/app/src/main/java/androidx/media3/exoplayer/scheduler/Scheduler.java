package androidx.media3.exoplayer.scheduler;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface Scheduler {
    boolean cancel();

    Requirements getSupportedRequirements(Requirements requirements);

    boolean schedule(Requirements requirements, String str, String str2);
}
