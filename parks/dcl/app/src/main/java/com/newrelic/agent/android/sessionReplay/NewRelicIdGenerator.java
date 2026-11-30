package com.newrelic.agent.android.sessionReplay;

/* JADX INFO: loaded from: classes6.dex */
public class NewRelicIdGenerator {
    private static final String TAG = "NewRelicIdGenerator";
    static int counter;

    static int generateId() {
        int i = counter;
        counter = i + 1;
        return i;
    }
}
