package com.michaelflisar.lumberjack.formatter;

import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public interface ILogFormatter {
    String combineTagAndGroup(String str, String str2);

    String extractGroupFromTag(String str);

    <T> Object format(T t, HashMap<Class, ILogClassFormatter> map, boolean z);

    <T> String format(Collection<T> collection, HashMap<Class, ILogClassFormatter> map);

    <T> String format(T[] tArr, HashMap<Class, ILogClassFormatter> map);

    String formatLine(String str, String str2);
}
