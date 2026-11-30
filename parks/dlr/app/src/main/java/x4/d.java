package x4;

import androidx.p000work.e0;
import androidx.p000work.i0;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.p0;
import androidx.p000work.s0;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import zm0.o0;
import zm0.t;
import zm0.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lna/o0;", "workManagerImpl", "", "workSpecId", "", "d", "(Lna/o0;Ljava/lang/String;)V", "j", "(Lna/o0;)V", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "i", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V", "Ljava/util/UUID;", "id", "Landroidx/work/e0;", "e", "(Ljava/util/UUID;Lna/o0;)Landroidx/work/e0;", "name", "f", "(Ljava/lang/String;Lna/o0;)Landroidx/work/e0;", "g", "(Ljava/lang/String;Lna/o0;)V", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "CancelWorkRunnable")
public final class d {

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ o0 l;
        final /* synthetic */ UUID p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o0 o0Var, UUID uuid) {
            super(0);
            this.l = o0Var;
            this.p = uuid;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(o0 o0Var, UUID uuid) {
            String string = uuid.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            d.d(o0Var, string);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m33invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m33invoke() {
            WorkDatabase workDatabaseZ = this.l.z();
            Intrinsics.checkNotNullExpressionValue(workDatabaseZ, "workManagerImpl.workDatabase");
            final o0 o0Var = this.l;
            final UUID uuid = this.p;
            workDatabaseZ.runInTransaction(new Runnable() { // from class: va.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.a.b(o0Var, uuid);
                }
            });
            d.j(this.l);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ String l;
        final /* synthetic */ o0 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, o0 o0Var) {
            super(0);
            this.l = str;
            this.p = o0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m34invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m34invoke() {
            d.g(this.l, this.p);
            d.j(this.p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(o0 o0Var, String str) {
        WorkDatabase workDatabaseZ = o0Var.z();
        Intrinsics.checkNotNullExpressionValue(workDatabaseZ, "workManagerImpl.workDatabase");
        i(workDatabaseZ, str);
        t tVarW = o0Var.w();
        Intrinsics.checkNotNullExpressionValue(tVarW, "workManagerImpl.processor");
        tVarW.q(str, 1);
        Iterator<v> it = o0Var.x().iterator();
        while (it.hasNext()) {
            it.next().d(str);
        }
    }

    @NotNull
    public static final e0 e(@NotNull UUID uuid, @NotNull o0 o0Var) {
        Intrinsics.checkNotNullParameter(uuid, "id");
        Intrinsics.checkNotNullParameter(o0Var, "workManagerImpl");
        p0 tracer = o0Var.s().getTracer();
        wa.a aVarD = o0Var.A().d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return i0.c(tracer, "CancelWorkById", aVarD, new a(o0Var, uuid));
    }

    @NotNull
    public static final e0 f(@NotNull String str, @NotNull o0 o0Var) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(o0Var, "workManagerImpl");
        p0 tracer = o0Var.s().getTracer();
        String str2 = "CancelWorkByName_" + str;
        wa.a aVarD = o0Var.A().d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return i0.c(tracer, str2, aVarD, new b(str, o0Var));
    }

    public static final void g(@NotNull final String str, @NotNull final o0 o0Var) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(o0Var, "workManagerImpl");
        final WorkDatabase workDatabaseZ = o0Var.z();
        Intrinsics.checkNotNullExpressionValue(workDatabaseZ, "workManagerImpl.workDatabase");
        workDatabaseZ.runInTransaction(new Runnable() { // from class: va.b
            @Override // java.lang.Runnable
            public final void run() {
                d.h(workDatabaseZ, str, o0Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(WorkDatabase workDatabase, String str, o0 o0Var) {
        Iterator<String> it = workDatabase.j().b(str).iterator();
        while (it.hasNext()) {
            d(o0Var, it.next());
        }
    }

    private static final void i(WorkDatabase workDatabase, String str) {
        ua.v vVarJ = workDatabase.j();
        ua.b bVarE = workDatabase.e();
        List listMutableListOf = CollectionsKt.mutableListOf(new String[]{str});
        while (!listMutableListOf.isEmpty()) {
            String str2 = (String) CollectionsKt.removeLast(listMutableListOf);
            s0.c cVarC = vVarJ.c(str2);
            if (cVarC != s0.c.SUCCEEDED && cVarC != s0.c.FAILED) {
                vVarJ.e(str2);
            }
            listMutableListOf.addAll(bVarE.a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(o0 o0Var) {
        androidx.p000work.impl.a.f(o0Var.s(), o0Var.z(), o0Var.x());
    }
}
