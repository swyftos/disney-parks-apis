package x4;

import androidx.p000work.c;
import androidx.p000work.f;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.u0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import po0.f0;
import po0.v;
import ua.u;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/c;", "configuration", "Lna/f0;", "continuation", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Lna/f0;)V", "Lua/u;", "workSpec", "b", "(Lua/u;)Lua/u;", ResidentOffersDataFactory.EMPTY_STRING, "Lna/v;", "schedulers", "c", "(Ljava/util/List;Lua/u;)Lua/u;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnqueueUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnqueueUtils.kt\nandroidx/work/impl/utils/EnqueueUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Data_.kt\nandroidx/work/Data\n*L\n1#1,168:1\n1774#2,4:169\n1747#2,3:177\n1#3:173\n229#4:174\n229#4:175\n229#4:176\n*S KotlinDebug\n*F\n+ 1 EnqueueUtils.kt\nandroidx/work/impl/utils/EnqueueUtilsKt\n*L\n45#1:169,4\n140#1:177,3\n71#1:174\n72#1:175\n73#1:176\n*E\n"})
public final class h {
    public static final void a(@NotNull WorkDatabase workDatabase, @NotNull c cVar, @NotNull f0 f0Var) {
        int i;
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(cVar, "configuration");
        Intrinsics.checkNotNullParameter(f0Var, "continuation");
        List listMutableListOf = CollectionsKt.mutableListOf(new f0[]{f0Var});
        int i2 = 0;
        while (!listMutableListOf.isEmpty()) {
            f0 f0Var2 = (f0) CollectionsKt.removeLast(listMutableListOf);
            List<? extends u0> listG = f0Var2.g();
            Intrinsics.checkNotNullExpressionValue(listG, "current.work");
            List<? extends u0> list = listG;
            if ((list instanceof Collection) && list.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((u0) it.next()).getWorkSpec().constraints.g() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i2 += i;
            List<f0> listF = f0Var2.f();
            if (listF != null) {
                listMutableListOf.addAll(listF);
            }
        }
        if (i2 == 0) {
            return;
        }
        int iP = workDatabase.j().p();
        int contentUriTriggerWorkersLimit = cVar.getContentUriTriggerWorkersLimit();
        if (iP + i2 <= contentUriTriggerWorkersLimit) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + contentUriTriggerWorkersLimit + ";\nalready enqueued count: " + iP + ";\ncurrent enqueue operation count: " + i2 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    @NotNull
    public static final u b(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "workSpec");
        boolean zI = uVar.input.i("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean zI2 = uVar.input.i("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean zI3 = uVar.input.i("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (zI || !zI2 || !zI3) {
            return uVar;
        }
        return u.e(uVar, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", null, new f.a().c(uVar.input).i("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", uVar.workerClassName).a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
    }

    @NotNull
    public static final u c(@NotNull List<? extends v> list, @NotNull u uVar) {
        Intrinsics.checkNotNullParameter(list, "schedulers");
        Intrinsics.checkNotNullParameter(uVar, "workSpec");
        return b(uVar);
    }
}
