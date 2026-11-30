package co.ujet.android.libs.logger;

import co.ujet.android.commons.extensions.StringExtensionsKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/libs/logger/Logger;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\nco/ujet/android/libs/logger/Logger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n2632#2,3:190\n*S KotlinDebug\n*F\n+ 1 Logger.kt\nco/ujet/android/libs/logger/Logger\n*L\n182#1:190,3\n*E\n"})
public final class Logger {
    public static int a;
    public static UjetLogger c;
    public static LoggerPrinter b = new LoggerPrinter();
    public static final List d = CollectionsKt.listOf("ccaiplatform.com");

    public static final void a(String str, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        LoggerPrinter loggerPrinter = b;
        Object[] args2 = Arrays.copyOf(args, args.length);
        loggerPrinter.getClass();
        Intrinsics.checkNotNullParameter(args2, "args");
    }

    public static final void b(String str, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (a <= 3) {
            LoggerPrinter loggerPrinter = b;
            Object[] args2 = Arrays.copyOf(args, args.length);
            loggerPrinter.getClass();
            Intrinsics.checkNotNullParameter(args2, "args");
            loggerPrinter.a(3, (Throwable) null, str, Arrays.copyOf(args2, args2.length));
        }
        UjetLogger ujetLogger = c;
        if (ujetLogger != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            if (str == null) {
                return;
            }
            ujetLogger.a("debug", StringExtensionsKt.tryFormat(stringCompanionObject, str, Arrays.copyOf(args, args.length)), null);
        }
    }

    public static final void c(String str, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (a <= 6) {
            LoggerPrinter loggerPrinter = b;
            Object[] args2 = Arrays.copyOf(args, args.length);
            loggerPrinter.getClass();
            Intrinsics.checkNotNullParameter(args2, "args");
            loggerPrinter.a(6, (Throwable) null, str, Arrays.copyOf(args2, args2.length));
        }
        UjetLogger ujetLogger = c;
        if (ujetLogger != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            if (str == null) {
                return;
            }
            ujetLogger.a("error", StringExtensionsKt.tryFormat(stringCompanionObject, str, Arrays.copyOf(args, args.length)), null);
        }
    }

    public static final void d(String str, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (a <= 4) {
            LoggerPrinter loggerPrinter = b;
            Object[] args2 = Arrays.copyOf(args, args.length);
            loggerPrinter.getClass();
            Intrinsics.checkNotNullParameter(args2, "args");
            loggerPrinter.a(4, (Throwable) null, str, Arrays.copyOf(args2, args2.length));
        }
        UjetLogger ujetLogger = c;
        if (ujetLogger != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            if (str == null) {
                return;
            }
            ujetLogger.a("info", StringExtensionsKt.tryFormat(stringCompanionObject, str, Arrays.copyOf(args, args.length)), null);
        }
    }

    public static final void e(String str, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (a <= 2) {
            LoggerPrinter loggerPrinter = b;
            Object[] args2 = Arrays.copyOf(args, args.length);
            loggerPrinter.getClass();
            Intrinsics.checkNotNullParameter(args2, "args");
            loggerPrinter.a(2, (Throwable) null, str, Arrays.copyOf(args2, args2.length));
        }
        UjetLogger ujetLogger = c;
        if (ujetLogger != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            if (str == null) {
                return;
            }
            ujetLogger.a("verbose", StringExtensionsKt.tryFormat(stringCompanionObject, str, Arrays.copyOf(args, args.length)), null);
        }
    }

    public static final void f(String str, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (a <= 5) {
            LoggerPrinter loggerPrinter = b;
            Object[] args2 = Arrays.copyOf(args, args.length);
            loggerPrinter.getClass();
            Intrinsics.checkNotNullParameter(args2, "args");
            loggerPrinter.a(5, (Throwable) null, str, Arrays.copyOf(args2, args2.length));
        }
        UjetLogger ujetLogger = c;
        if (ujetLogger != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            if (str == null) {
                return;
            }
            ujetLogger.a("warning", StringExtensionsKt.tryFormat(stringCompanionObject, str, Arrays.copyOf(args, args.length)), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(String str) {
        if (a <= 3) {
            LoggerPrinter loggerPrinter = b;
            loggerPrinter.getClass();
            loggerPrinter.a(3, (Throwable) null, str.getClass().isArray() ? Arrays.deepToString((Object[]) str) : str.toString(), new Object[0]);
        }
        UjetLogger ujetLogger = c;
        if (ujetLogger != null) {
            ujetLogger.a("debug", StringExtensionsKt.tryFormat(StringCompanionObject.INSTANCE, "%s", str), null);
        }
    }

    public static final void b(Throwable th, String str, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (a <= 5) {
            LoggerPrinter loggerPrinter = b;
            Object[] args2 = Arrays.copyOf(args, args.length);
            loggerPrinter.getClass();
            Intrinsics.checkNotNullParameter(args2, "args");
            loggerPrinter.a(5, th, str, Arrays.copyOf(args2, args2.length));
        }
        UjetLogger ujetLogger = c;
        if (ujetLogger != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            if (str == null) {
                return;
            }
            ujetLogger.a("warning", StringExtensionsKt.tryFormat(stringCompanionObject, str, Arrays.copyOf(args, args.length)), th);
        }
    }

    public static final void a(Throwable th, String str, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (a <= 6) {
            LoggerPrinter loggerPrinter = b;
            Object[] args2 = Arrays.copyOf(args, args.length);
            loggerPrinter.getClass();
            Intrinsics.checkNotNullParameter(args2, "args");
            loggerPrinter.a(6, th, str, Arrays.copyOf(args2, args2.length));
        }
        UjetLogger ujetLogger = c;
        if (ujetLogger != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            if (str == null) {
                return;
            }
            ujetLogger.a("error", StringExtensionsKt.tryFormat(stringCompanionObject, str, Arrays.copyOf(args, args.length)), th);
        }
    }

    public static final void a(UjetLogger ujetLogger) {
        c = ujetLogger;
    }
}
