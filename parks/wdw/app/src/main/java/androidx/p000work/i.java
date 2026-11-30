package androidx.p000work;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/work/i;", "Landroidx/work/w0;", "<init>", "()V", "workerFactory", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Landroidx/work/w0;)V", "Landroid/content/Context;", "appContext", ResidentOffersDataFactory.EMPTY_STRING, "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", "Landroidx/work/z;", "a", "(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/z;", ResidentOffersDataFactory.EMPTY_STRING, "factories", "Ljava/util/List;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class i extends w0 {

    @NotNull
    private final List<w0> factories = new CopyOnWriteArrayList();

    @Override // androidx.p000work.w0
    @Nullable
    public final z a(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        Iterator<T> it = this.factories.iterator();
        while (it.hasNext()) {
            try {
                z zVarA = ((w0) it.next()).a(appContext, workerClassName, workerParameters);
                if (zVarA != null) {
                    return zVarA;
                }
            } catch (Throwable th2) {
                a0.e().d(j.a, "Unable to instantiate a ListenableWorker (" + workerClassName + ')', th2);
                throw th2;
            }
        }
        return null;
    }

    public final void e(@NotNull w0 workerFactory) {
        Intrinsics.checkNotNullParameter(workerFactory, "workerFactory");
        this.factories.add(workerFactory);
    }
}
