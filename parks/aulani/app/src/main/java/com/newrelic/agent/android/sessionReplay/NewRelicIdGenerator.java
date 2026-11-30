package com.newrelic.agent.android.sessionReplay;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class NewRelicIdGenerator {
    private static final int ID_OFFSET = 1000000;
    private static final String TAG = "NewRelicIdGenerator";
    private static final AtomicInteger counter = new AtomicInteger(1000000);

    public static int generateId() {
        return counter.getAndIncrement();
    }
}
