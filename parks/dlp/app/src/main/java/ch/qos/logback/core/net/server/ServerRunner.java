package ch.qos.logback.core.net.server;

import ch.qos.logback.core.net.server.Client;
import ch.qos.logback.core.spi.ContextAware;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface ServerRunner<T extends Client> extends ContextAware, Runnable {
    void accept(ClientVisitor<T> clientVisitor);

    boolean isRunning();

    void stop() throws IOException;
}
