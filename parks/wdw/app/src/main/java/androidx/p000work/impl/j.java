package androidx.p000work.impl;

import android.content.Context;
import androidx.p000work.c;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import po0.m0;
import po0.o0;
import po0.t;
import po0.v;
import sa.n;
import wa.b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aá\u0001\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0097\u0001\b\u0002\u0010\u0012\u001a\u0090\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\fj\u0002`\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aE\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001a\u0010\u001b* \u0002\u0010\u001c\"\u008c\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\f2\u008c\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\f¨\u0006\u001d"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/work/c;", "configuration", "Lwa/b;", "workTaskExecutor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Lsa/n;", "trackers", "Lna/t;", "processor", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", ResidentOffersDataFactory.EMPTY_STRING, "Lna/v;", "Landroidx/work/impl/SchedulersCreator;", "schedulersCreator", "Lna/o0;", "d", "(Landroid/content/Context;Landroidx/work/c;Lwa/b;Landroidx/work/impl/WorkDatabase;Lsa/n;Lna/t;Lkotlin/jvm/functions/Function6;)Lna/o0;", "b", "(Landroid/content/Context;Landroidx/work/c;Lwa/b;Landroidx/work/impl/WorkDatabase;Lsa/n;Lna/t;)Ljava/util/List;", "taskExecutor", "Lkotlinx/coroutines/p0;", "f", "(Lwa/b;)Lkotlinx/coroutines/p0;", "SchedulersCreator", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class j {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function6<Context, c, b, WorkDatabase, n, t, List<? extends v>> {
        public static final a l = new a();

        a() {
            super(6, j.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<v> invoke(Context context, c cVar, b bVar, WorkDatabase workDatabase, n nVar, t tVar) {
            Intrinsics.checkNotNullParameter(context, "p0");
            Intrinsics.checkNotNullParameter(cVar, "p1");
            Intrinsics.checkNotNullParameter(bVar, "p2");
            Intrinsics.checkNotNullParameter(workDatabase, "p3");
            Intrinsics.checkNotNullParameter(nVar, "p4");
            Intrinsics.checkNotNullParameter(tVar, "p5");
            return j.b(context, cVar, bVar, workDatabase, nVar, tVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<v> b(Context context, c cVar, b bVar, WorkDatabase workDatabase, n nVar, t tVar) {
        v vVarC = androidx.p000work.impl.a.c(context, workDatabase, cVar);
        Intrinsics.checkNotNullExpressionValue(vVarC, "createBestAvailableBackg…kDatabase, configuration)");
        return CollectionsKt.listOf(new v[]{vVarC, new oa.b(context, cVar, nVar, tVar, new m0(tVar, bVar), bVar)});
    }

    @JvmOverloads
    @JvmName(name = "createWorkManager")
    @NotNull
    public static final o0 c(@NotNull Context context, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "configuration");
        return e(context, cVar, null, null, null, null, null, 124, null);
    }

    @JvmOverloads
    @JvmName(name = "createWorkManager")
    @NotNull
    public static final o0 d(@NotNull Context context, @NotNull c cVar, @NotNull b bVar, @NotNull WorkDatabase workDatabase, @NotNull n nVar, @NotNull t tVar, @NotNull Function6<? super Context, ? super c, ? super b, ? super WorkDatabase, ? super n, ? super t, ? extends List<? extends v>> function6) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "configuration");
        Intrinsics.checkNotNullParameter(bVar, "workTaskExecutor");
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(nVar, "trackers");
        Intrinsics.checkNotNullParameter(tVar, "processor");
        Intrinsics.checkNotNullParameter(function6, "schedulersCreator");
        return new o0(context.getApplicationContext(), cVar, bVar, workDatabase, (List) function6.invoke(context, cVar, bVar, workDatabase, nVar, tVar), tVar, nVar);
    }

    public static /* synthetic */ o0 e(Context context, c cVar, b bVar, WorkDatabase workDatabase, n nVar, t tVar, Function6 function6, int i, Object obj) {
        n nVar2;
        if ((i & 4) != 0) {
            bVar = new wa.c(cVar.getTaskExecutor());
        }
        b bVar2 = bVar;
        if ((i & 8) != 0) {
            WorkDatabase.Companion companion = WorkDatabase.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            wa.a aVarD = bVar2.d();
            Intrinsics.checkNotNullExpressionValue(aVarD, "workTaskExecutor.serialTaskExecutor");
            workDatabase = companion.b(applicationContext, aVarD, cVar.getClock(), context.getResources().getBoolean(androidx.p000work.m0.workmanager_test_configuration));
        }
        if ((i & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "context.applicationContext");
            nVar2 = new n(applicationContext2, bVar2, null, null, null, null, 60, null);
        } else {
            nVar2 = nVar;
        }
        return d(context, cVar, bVar2, workDatabase, nVar2, (i & 32) != 0 ? new t(context.getApplicationContext(), cVar, bVar2, workDatabase) : tVar, (i & 64) != 0 ? a.l : function6);
    }

    @JvmName(name = "createWorkManagerScope")
    @NotNull
    public static final p0 f(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskExecutor");
        l0 l0VarA = bVar.a();
        Intrinsics.checkNotNullExpressionValue(l0VarA, "taskExecutor.taskCoroutineDispatcher");
        return q0.a(l0VarA);
    }
}
