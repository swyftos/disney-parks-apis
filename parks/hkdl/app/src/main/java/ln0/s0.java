package ln0;

import androidx.p000work.c;
import androidx.p000work.e0;
import androidx.p000work.i0;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.m;
import androidx.p000work.p0;
import androidx.p000work.t0;
import androidx.p000work.u0;
import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import na.b0;
import na.u;
import na.v;
import t4.f;
import t4.g;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0016\u001a\u00020\u0015*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lga/t;", "processor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/c;", "configuration", "", "Lga/v;", "schedulers", "Lna/u;", "newWorkSpec", "", "", "tags", "Landroidx/work/t0$b;", d.a, "(Lga/t;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Ljava/util/List;Lna/u;Ljava/util/Set;)Landroidx/work/t0$b;", "Lga/o0;", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "Landroidx/work/u0;", "workRequest", "Landroidx/work/e0;", "c", "(Lga/o0;Ljava/lang/String;Landroidx/work/u0;)Landroidx/work/e0;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "WorkerUpdater")
@SourceDebugExtension({"SMAP\nWorkerUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerUpdater.kt\nandroidx/work/impl/WorkerUpdater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,165:1\n1855#2,2:166\n*S KotlinDebug\n*F\n+ 1 WorkerUpdater.kt\nandroidx/work/impl/WorkerUpdater\n*L\n56#1:166,2\n*E\n"})
public final class s0 {

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ o0 a;
        final /* synthetic */ String b;
        final /* synthetic */ u0 c;

        /* JADX INFO: renamed from: ga.s0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class C0179a extends Lambda implements Function0<Unit> {
            final /* synthetic */ u0 a;
            final /* synthetic */ o0 b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0179a(u0 u0Var, o0 o0Var, String str) {
                super(0);
                this.a = u0Var;
                this.b = o0Var;
                this.c = str;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m40invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m40invoke() {
                f.b(new f0(this.b, this.c, m.KEEP, CollectionsKt.listOf(this.a)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o0 o0Var, String str, u0 u0Var) {
            super(0);
            this.a = o0Var;
            this.b = str;
            this.c = u0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m39invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m39invoke() {
            C0179a c0179a = new C0179a(this.c, this.a, this.b);
            v vVarJ = this.a.w().j();
            List<u.IdAndState> listX = vVarJ.x(this.b);
            if (listX.size() > 1) {
                throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
            }
            u.IdAndState idAndState = (u.IdAndState) CollectionsKt.firstOrNull(listX);
            if (idAndState == null) {
                c0179a.invoke();
                return;
            }
            u uVarT = vVarJ.t(idAndState.id);
            if (uVarT == null) {
                throw new IllegalStateException("WorkSpec with " + idAndState.id + ", that matches a name \"" + this.b + "\", wasn't found");
            }
            if (!uVarT.n()) {
                throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
            }
            if (idAndState.state == androidx.work.s0.c.CANCELLED) {
                vVarJ.delete(idAndState.id);
                c0179a.invoke();
                return;
            }
            u uVarE = u.e(this.c.getWorkSpec(), idAndState.id, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777214, null);
            t tVarT = this.a.t();
            Intrinsics.checkNotNullExpressionValue(tVarT, "processor");
            WorkDatabase workDatabaseW = this.a.w();
            Intrinsics.checkNotNullExpressionValue(workDatabaseW, "workDatabase");
            c cVarP = this.a.p();
            Intrinsics.checkNotNullExpressionValue(cVarP, "configuration");
            List<v> listU = this.a.u();
            Intrinsics.checkNotNullExpressionValue(listU, "schedulers");
            s0.d(tVarT, workDatabaseW, cVarP, listU, uVarE, this.c.c());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna/u;", "spec", "", "a", "(Lna/u;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<u, String> {
        public static final b a = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(u uVar) {
            Intrinsics.checkNotNullParameter(uVar, "spec");
            return uVar.n() ? "Periodic" : "OneTime";
        }
    }

    public static final e0 c(o0 o0Var, String str, u0 u0Var) {
        Intrinsics.checkNotNullParameter(o0Var, "<this>");
        Intrinsics.checkNotNullParameter(str, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
        Intrinsics.checkNotNullParameter(u0Var, "workRequest");
        p0 tracer = o0Var.p().getTracer();
        String str2 = "enqueueUniquePeriodic_" + str;
        pa.a aVarD = o0Var.x().d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "workTaskExecutor.serialTaskExecutor");
        return i0.c(tracer, str2, aVarD, new a(o0Var, str, u0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0.b d(t tVar, final WorkDatabase workDatabase, c cVar, final List<? extends v> list, final u uVar, final Set<String> set) {
        final String str = uVar.id;
        final u uVarT = workDatabase.j().t(str);
        if (uVarT == null) {
            throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
        }
        if (uVarT.state.isFinished()) {
            return t0.b.NOT_APPLIED;
        }
        if (uVarT.n() ^ uVar.n()) {
            b bVar = b.a;
            throw new UnsupportedOperationException("Can't update " + ((String) bVar.invoke(uVarT)) + " Worker to " + ((String) bVar.invoke(uVar)) + " Worker. Update operation must preserve worker's type.");
        }
        final boolean zK = tVar.k(str);
        if (!zK) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((v) it.next()).c(str);
            }
        }
        workDatabase.runInTransaction(new Runnable() { // from class: ga.r0
            @Override // java.lang.Runnable
            public final void run() {
                s0.e(workDatabase, uVarT, uVar, list, str, set, zK);
            }
        });
        if (!zK) {
            androidx.p000work.impl.a.f(cVar, workDatabase, list);
        }
        return zK ? t0.b.APPLIED_FOR_NEXT_RUN : t0.b.APPLIED_IMMEDIATELY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(WorkDatabase workDatabase, u uVar, u uVar2, List list, String str, Set set, boolean z) {
        v vVarJ = workDatabase.j();
        b0 b0VarK = workDatabase.k();
        u uVarE = u.e(uVar2, null, uVar.state, null, null, null, null, 0L, 0L, 0L, null, uVar.runAttemptCount, null, 0L, uVar.lastEnqueueTime, 0L, 0L, false, null, uVar.getPeriodCount(), uVar.getGeneration() + 1, uVar.getNextScheduleTimeOverride(), uVar.getNextScheduleTimeOverrideGeneration(), 0, null, 12835837, null);
        if (uVar2.getNextScheduleTimeOverrideGeneration() == 1) {
            uVarE.p(uVar2.getNextScheduleTimeOverride());
            uVarE.q(uVarE.getNextScheduleTimeOverrideGeneration() + 1);
        }
        vVarJ.p(g.c(list, uVarE));
        b0VarK.b(str);
        b0VarK.c(str, set);
        if (z) {
            return;
        }
        vVarJ.w(str, -1L);
        workDatabase.i().delete(str);
    }
}
