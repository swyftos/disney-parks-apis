package yj;

import com.contentsquare.BuildConfig;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s4 implements Thread.UncaughtExceptionHandler {
    public static boolean b;
    public static final aj.c c = new aj.c("CrashHandler");
    public final Thread.UncaughtExceptionHandler a;

    public s4(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    @JvmStatic
    public static final void a() {
        xi.b configuration;
        JsonConfig.ProjectConfiguration projectConfigurationB;
        aj.c cVar = c;
        cVar.f("Trying to attach Crash reporter...");
        ni.a aVarA = ni.a.INSTANCE.a();
        if (!((aVarA == null || (configuration = aVarA.getConfiguration()) == null || (projectConfigurationB = configuration.b()) == null) ? false : projectConfigurationB.getCrashHandler())) {
            cVar.f("The Crash reporter could not be attached because it was disabled from Project Config");
        } else {
            if (b) {
                cVar.f("The Crash reporter is already attached, aborting");
                return;
            }
            Thread.setDefaultUncaughtExceptionHandler(new s4(Thread.getDefaultUncaughtExceptionHandler()));
            b = true;
            cVar.f("The Crash reporter has been successfully attached");
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(th2, "throwable");
        String strB = ej.g.b(th2, 0, 1, null);
        String message = th2.getMessage();
        if (message == null) {
            message = "";
        }
        String str = message;
        if (StringsKt.contains$default(strB, BuildConfig.LIBRARY_PACKAGE_NAME, false, 2, (Object) null)) {
            ti.c.a.a(ub.a, str, strB, null, 4, null);
        }
        aj.c.Companion companion = aj.c.INSTANCE;
        aj.a aVarD = companion.d();
        if (aVarD != null) {
            aVarD.b("FATAL", "CSLIB", str, th2);
        }
        aj.a aVarD2 = companion.d();
        if (aVarD2 != null) {
            aVarD2.d();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }
}
