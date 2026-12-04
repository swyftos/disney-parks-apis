package ch.qos.logback.core.pattern;

import ch.qos.logback.core.Context;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface PostCompileProcessor<E> {
    void process(Context context, Converter<E> converter);
}
