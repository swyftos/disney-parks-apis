package ak;

import com.contentsquare.BuildConfig;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class s4 implements Thread.UncaughtExceptionHandler {
    public static boolean b;

    @NotNull
    public static final cj.c c = new cj.c("CrashHandler");

    @Nullable
    public final Thread.UncaughtExceptionHandler a;

    public s4(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    @JvmStatic
    public static final void a() {
        zi.b configuration;
        JsonConfig.ProjectConfiguration projectConfigurationB;
        cj.c cVar = c;
        cVar.f("Trying to attach Crash reporter...");
        pi.a aVarA = pi.a.INSTANCE.a();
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
    public final void uncaughtException(@NotNull Thread thread, @NotNull Throwable th2) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(th2, "throwable");
        String strB = gj.g.b(th2, 0, 1, null);
        String message = th2.getMessage();
        if (message == null) {
            message = ResidentOffersDataFactory.EMPTY_STRING;
        }
        String str = message;
        if (StringsKt.contains$default(strB, BuildConfig.LIBRARY_PACKAGE_NAME, false, 2, (Object) null)) {
            vi.c.a.a(ub.a, str, strB, null, 4, null);
        }
        cj.c.Companion companion = cj.c.INSTANCE;
        cj.a aVarD = companion.d();
        if (aVarD != null) {
            aVarD.b("FATAL", "CSLIB", str, th2);
        }
        cj.a aVarD2 = companion.d();
        if (aVarD2 != null) {
            aVarD2.d();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }
}
