package co.ujet.android.common.log;

import co.ujet.android.modulemanager.entrypoints.log.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/log/LoggerImpl;", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class LoggerImpl implements Logger {
    public static final LoggerImpl a = new LoggerImpl();

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void d(String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(objArr, "args");
        co.ujet.android.libs.logger.Logger.b(str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void e(Exception exc, String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        Intrinsics.checkNotNullParameter(objArr, "args");
        co.ujet.android.libs.logger.Logger.a(exc, str, objArr);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void i(String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(objArr, "args");
        co.ujet.android.libs.logger.Logger.d(str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void v(String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(objArr, "args");
        co.ujet.android.libs.logger.Logger.e(str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void w(Exception exc, String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        Intrinsics.checkNotNullParameter(objArr, "args");
        co.ujet.android.libs.logger.Logger.b(exc, str, objArr);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void e(String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(objArr, "args");
        co.ujet.android.libs.logger.Logger.c(str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // co.ujet.android.modulemanager.entrypoints.log.Logger
    public final void w(String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(objArr, "args");
        co.ujet.android.libs.logger.Logger.f(str, Arrays.copyOf(objArr, objArr.length));
    }
}
