package org.picocontainer;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface Converters {
    boolean canConvert(Type type);

    Object convert(String str, Type type);
}
