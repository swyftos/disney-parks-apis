package co.ujet.android.common.log;

import co.ujet.android.modulemanager.entrypoints.log.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/log/LoggerImpl;", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class LoggerImpl implements Logger {
    public static final LoggerImpl a = new LoggerImpl();

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void d(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        co.ujet.android.libs.logger.Logger.b(message, Arrays.copyOf(args, args.length));
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void e(Exception exception, String str, Object... args) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(args, "args");
        co.ujet.android.libs.logger.Logger.a(exception, str, args);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void i(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        co.ujet.android.libs.logger.Logger.d(message, Arrays.copyOf(args, args.length));
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void v(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        co.ujet.android.libs.logger.Logger.e(message, Arrays.copyOf(args, args.length));
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void w(Exception exception, String str, Object... args) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(args, "args");
        co.ujet.android.libs.logger.Logger.b(exception, str, args);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void e(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        co.ujet.android.libs.logger.Logger.c(message, Arrays.copyOf(args, args.length));
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void w(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        co.ujet.android.libs.logger.Logger.f(message, Arrays.copyOf(args, args.length));
    }
}
