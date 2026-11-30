package com.newrelic.agent.android.sessionReplay;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class NewRelicIdGenerator {
    private static final String TAG = "NewRelicIdGenerator";
    private static final int ID_OFFSET = 1000000;
    private static final AtomicInteger counter = new AtomicInteger(ID_OFFSET);

    public static int generateId() {
        return counter.getAndIncrement();
    }
}
