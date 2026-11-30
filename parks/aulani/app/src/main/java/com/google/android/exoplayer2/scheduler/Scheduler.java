package com.google.android.exoplayer2.scheduler;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public interface Scheduler {
    boolean cancel();

    Requirements getSupportedRequirements(Requirements requirements);

    boolean schedule(Requirements requirements, String str, String str2);
}
