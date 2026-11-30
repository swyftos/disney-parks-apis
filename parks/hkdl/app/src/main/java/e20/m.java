package e20;

import com.couchbase.lite.LogLevel;
import java.util.AbstractMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class m {
    public static final Function<String, LogLevel> parseLogLevel = new Function() { // from class: e20.l
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return m.a((String) obj);
        }
    };

    public static /* synthetic */ LogLevel a(String str) {
        return (LogLevel) com.disney.wdpro.park.activities.n.a(new Map.Entry[]{new AbstractMap.SimpleEntry("V", LogLevel.VERBOSE), new AbstractMap.SimpleEntry("D", LogLevel.DEBUG), new AbstractMap.SimpleEntry("I", LogLevel.INFO), new AbstractMap.SimpleEntry("E", LogLevel.ERROR), new AbstractMap.SimpleEntry("", LogLevel.NONE)}).getOrDefault(str, LogLevel.WARNING);
    }
}
