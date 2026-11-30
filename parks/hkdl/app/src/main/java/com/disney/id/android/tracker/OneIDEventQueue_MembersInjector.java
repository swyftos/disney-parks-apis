package com.disney.id.android.tracker;

import bl0.b;
import com.disney.id.android.Connectivity;
import com.disney.id.android.logging.Logger;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDEventQueue_MembersInjector implements b<OneIDEventQueue> {
    private final Provider<Connectivity> connectivityProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<Sender> senderProvider;

    public OneIDEventQueue_MembersInjector(Provider<Logger> provider, Provider<Sender> provider2, Provider<Connectivity> provider3) {
        this.loggerProvider = provider;
        this.senderProvider = provider2;
        this.connectivityProvider = provider3;
    }

    public static b<OneIDEventQueue> create(Provider<Logger> provider, Provider<Sender> provider2, Provider<Connectivity> provider3) {
        return new OneIDEventQueue_MembersInjector(provider, provider2, provider3);
    }

    public static void injectConnectivity(OneIDEventQueue oneIDEventQueue, Connectivity connectivity) {
        oneIDEventQueue.connectivity = connectivity;
    }

    public static void injectLogger(OneIDEventQueue oneIDEventQueue, Logger logger) {
        oneIDEventQueue.logger = logger;
    }

    public static void injectSender(OneIDEventQueue oneIDEventQueue, Sender sender) {
        oneIDEventQueue.sender = sender;
    }

    public void injectMembers(OneIDEventQueue oneIDEventQueue) {
        injectLogger(oneIDEventQueue, (Logger) this.loggerProvider.get());
        injectSender(oneIDEventQueue, (Sender) this.senderProvider.get());
        injectConnectivity(oneIDEventQueue, (Connectivity) this.connectivityProvider.get());
    }
}
