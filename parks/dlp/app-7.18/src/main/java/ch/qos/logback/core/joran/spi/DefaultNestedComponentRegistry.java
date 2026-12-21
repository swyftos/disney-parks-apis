package ch.qos.logback.core.joran.spi;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class DefaultNestedComponentRegistry {
    Map defaultComponentMap = new HashMap();

    private Class oneShotFind(Class cls, String str) {
        return (Class) this.defaultComponentMap.get(new HostClassAndPropertyDouble(cls, str));
    }

    public void add(Class<?> cls, String str, Class<?> cls2) {
        this.defaultComponentMap.put(new HostClassAndPropertyDouble(cls, str.toLowerCase(Locale.US)), cls2);
    }

    public Class<?> findDefaultComponentType(Class<?> cls, String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        while (cls != null) {
            Class<?> clsOneShotFind = oneShotFind(cls, lowerCase);
            if (clsOneShotFind != null) {
                return clsOneShotFind;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }
}
