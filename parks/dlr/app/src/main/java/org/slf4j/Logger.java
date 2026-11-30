package org.slf4j;

import hq0.b;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface Logger {
    boolean a();

    boolean b();

    default boolean c(b bVar) {
        int i = bVar.toInt();
        if (i == 0) {
            return f();
        }
        if (i == 10) {
            return a();
        }
        if (i == 20) {
            return b();
        }
        if (i == 30) {
            return e();
        }
        if (i == 40) {
            return d();
        }
        throw new IllegalArgumentException("Level [" + bVar + "] not recognized.");
    }

    boolean d();

    void debug(String str);

    void debug(String str, Object obj);

    void debug(String str, Object obj, Object obj2);

    void debug(String str, Throwable th);

    void debug(String str, Object... objArr);

    boolean e();

    void error(String str, Object obj);

    void error(String str, Object obj, Object obj2);

    void error(String str, Throwable th);

    void error(String str, Object... objArr);

    boolean f();

    String getName();

    void info(String str);

    void info(String str, Object obj);

    void info(String str, Object obj, Object obj2);

    void trace(String str);

    void trace(String str, Object obj);

    void trace(String str, Object obj, Object obj2);

    void warn(String str);

    void warn(String str, Object obj);

    void warn(String str, Object obj, Object obj2);

    void warn(String str, Throwable th);

    void warn(String str, Object... objArr);
}
