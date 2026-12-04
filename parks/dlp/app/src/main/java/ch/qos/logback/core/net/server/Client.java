package ch.qos.logback.core.net.server;

import java.io.Closeable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface Client extends Runnable, Closeable {
    void close();
}
