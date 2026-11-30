package x4;

import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.s0;
import androidx.p000work.x;
import com.google.common.util.concurrent.p;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import ua.u;
import ua.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a;\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Lwa/b;", "executor", "Ljava/util/UUID;", "id", "Lcom/google/common/util/concurrent/p;", "Landroidx/work/s0;", "a", "(Landroidx/work/impl/WorkDatabase;Lwa/b;Ljava/util/UUID;)Lcom/google/common/util/concurrent/p;", "", "name", "", "b", "(Landroidx/work/impl/WorkDatabase;Lwa/b;Ljava/lang/String;)Lcom/google/common/util/concurrent/p;", "T", "Lkotlin/Function1;", "block", "c", "(Landroidx/work/impl/WorkDatabase;Lwa/b;Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/p;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "StatusRunnable")
public final class y {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "db", "Landroidx/work/s0;", "a", "(Landroidx/work/impl/WorkDatabase;)Landroidx/work/s0;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<WorkDatabase, s0> {
        final /* synthetic */ UUID l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(UUID uuid) {
            super(1);
            this.l = uuid;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s0 invoke(WorkDatabase workDatabase) {
            Intrinsics.checkNotNullParameter(workDatabase, "db");
            v vVarJ = workDatabase.j();
            String string = this.l.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            u.WorkInfoPojo workInfoPojoT = vVarJ.t(string);
            if (workInfoPojoT != null) {
                return workInfoPojoT.e();
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "db", "", "Landroidx/work/s0;", "a", "(Landroidx/work/impl/WorkDatabase;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<WorkDatabase, List<? extends s0>> {
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.l = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<s0> invoke(WorkDatabase workDatabase) {
            Intrinsics.checkNotNullParameter(workDatabase, "db");
            Object objApply = u.A.apply(workDatabase.j().g(this.l));
            Intrinsics.checkNotNullExpressionValue(objApply, "WORK_INFO_MAPPER.apply(d…kStatusPojoForName(name))");
            return (List) objApply;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class c<T> extends Lambda implements Function0<T> {
        final /* synthetic */ Function1<WorkDatabase, T> l;
        final /* synthetic */ WorkDatabase p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super WorkDatabase, ? extends T> function1, WorkDatabase workDatabase) {
            super(0);
            this.l = function1;
            this.p = workDatabase;
        }

        public final T invoke() {
            return (T) this.l.invoke(this.p);
        }
    }

    @NotNull
    public static final p<s0> a(@NotNull WorkDatabase workDatabase, @NotNull wa.b bVar, @NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(workDatabase, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "executor");
        Intrinsics.checkNotNullParameter(uuid, "id");
        return c(workDatabase, bVar, new a(uuid));
    }

    @NotNull
    public static final p<List<s0>> b(@NotNull WorkDatabase workDatabase, @NotNull wa.b bVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(workDatabase, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "executor");
        Intrinsics.checkNotNullParameter(str, "name");
        return c(workDatabase, bVar, new b(str));
    }

    private static final <T> p<T> c(WorkDatabase workDatabase, wa.b bVar, Function1<? super WorkDatabase, ? extends T> function1) {
        wa.a aVarD = bVar.d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "executor.serialTaskExecutor");
        return x.f(aVarD, "loadStatusFuture", new c(function1, workDatabase));
    }
}
