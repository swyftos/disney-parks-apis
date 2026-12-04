package ch.qos.logback.core.net.server;

import ch.qos.logback.core.net.server.Client;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface ClientVisitor<T extends Client> {
    void visit(T t);
}
