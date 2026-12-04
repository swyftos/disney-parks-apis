package ch.qos.logback.core.spi;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface PreSerializationTransformer<E> {
    Serializable transform(E e);
}
