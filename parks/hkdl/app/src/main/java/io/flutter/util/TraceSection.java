package io.flutter.util;

import q9.a;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TraceSection implements AutoCloseable {
    private TraceSection(String str) {
        begin(str);
    }

    public static void begin(String str) {
        a.b(cropSectionName(str));
    }

    public static void beginAsyncSection(String str, int i) {
        a.a(cropSectionName(str), i);
    }

    private static String cropSectionName(String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    public static void end() throws RuntimeException {
        a.d();
    }

    public static void endAsyncSection(String str, int i) {
        a.c(cropSectionName(str), i);
    }

    public static TraceSection scoped(String str) {
        return new TraceSection(str);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        end();
    }
}
