package androidx.tracing;

/* JADX INFO: loaded from: classes.dex */
public final class Trace {
    public static boolean isEnabled() {
        return TraceApi29Impl.isEnabled();
    }

    public static void beginSection(String str) {
        TraceApi18Impl.beginSection(truncatedTraceSectionLabel(str));
    }

    public static void endSection() {
        TraceApi18Impl.endSection();
    }

    public static void beginAsyncSection(String str, int i) {
        TraceApi29Impl.beginAsyncSection(truncatedTraceSectionLabel(str), i);
    }

    public static void endAsyncSection(String str, int i) {
        TraceApi29Impl.endAsyncSection(truncatedTraceSectionLabel(str), i);
    }

    private static String truncatedTraceSectionLabel(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    private Trace() {
    }
}
