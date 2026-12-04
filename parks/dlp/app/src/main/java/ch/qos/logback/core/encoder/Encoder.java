package ch.qos.logback.core.encoder;

import ch.qos.logback.core.spi.ContextAware;
import ch.qos.logback.core.spi.LifeCycle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface Encoder<E> extends ContextAware, LifeCycle {
    byte[] encode(E e);

    byte[] footerBytes();

    byte[] headerBytes();
}
