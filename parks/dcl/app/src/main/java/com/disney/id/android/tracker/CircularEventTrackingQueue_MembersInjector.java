package com.disney.id.android.tracker;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class CircularEventTrackingQueue_MembersInjector implements MembersInjector<CircularEventTrackingQueue> {
    public static void injectLogger(CircularEventTrackingQueue circularEventTrackingQueue, Logger logger) {
        circularEventTrackingQueue.logger = logger;
    }
}
