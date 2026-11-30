package androidx.p000work;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/work/w0;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroid/content/Context;", "appContext", ResidentOffersDataFactory.EMPTY_STRING, "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", "Landroidx/work/z;", "a", "(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/z;", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class w0 {
    private static final z c(Context context, String str, WorkerParameters workerParameters) {
        try {
            z zVarNewInstance = d(str).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            Intrinsics.checkNotNullExpressionValue(zVarNewInstance, "{\n                val co…Parameters)\n            }");
            return zVarNewInstance;
        } catch (Throwable th2) {
            a0.e().d(x0.a, "Could not instantiate " + str, th2);
            throw th2;
        }
    }

    private static final Class<? extends z> d(String str) {
        try {
            Class clsAsSubclass = Class.forName(str).asSubclass(z.class);
            Intrinsics.checkNotNullExpressionValue(clsAsSubclass, "{\n                Class.…class.java)\n            }");
            return clsAsSubclass;
        } catch (Throwable th2) {
            a0.e().d(x0.a, "Invalid class: " + str, th2);
            throw th2;
        }
    }

    @Nullable
    public abstract z a(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters);

    @NotNull
    public final z b(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        z zVarA = a(appContext, workerClassName, workerParameters);
        if (zVarA == null) {
            zVarA = c(appContext, workerClassName, workerParameters);
        }
        if (!zVarA.isUsed()) {
            return zVarA;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
