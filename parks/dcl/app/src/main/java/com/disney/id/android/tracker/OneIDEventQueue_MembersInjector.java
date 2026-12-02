package com.disney.id.android.tracker;

import com.disney.id.android.Connectivity;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class OneIDEventQueue_MembersInjector implements MembersInjector<OneIDEventQueue> {
    public static void injectLogger(OneIDEventQueue oneIDEventQueue, Logger logger) {
        oneIDEventQueue.logger = logger;
    }

    public static void injectSender(OneIDEventQueue oneIDEventQueue, Sender sender) {
        oneIDEventQueue.sender = sender;
    }

    public static void injectConnectivity(OneIDEventQueue oneIDEventQueue, Connectivity connectivity) {
        oneIDEventQueue.connectivity = connectivity;
    }
}
