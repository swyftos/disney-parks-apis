package androidx.p000work.impl;

import android.content.Context;
import androidx.coroutines.f0;
import androidx.coroutines.x;
import androidx.p000work.b;
import androidx.p000work.impl.WorkDatabase;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po0.g;
import po0.h;
import po0.i;
import po0.k;
import po0.l;
import po0.m;
import po0.n;
import po0.o;
import po0.p;
import po0.p0;
import po0.u;
import r9.d;
import s9.j;
import ua.b0;
import ua.e;
import ua.r;
import ua.v;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lua/v;", "j", "()Lua/v;", "Lua/b;", "e", "()Lua/b;", "Lua/b0;", "k", "()Lua/b0;", "Lua/j;", "g", "()Lua/j;", "Lua/o;", "h", "()Lua/o;", "Lua/r;", "i", "()Lua/r;", "Lua/e;", "f", "()Lua/e;", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class WorkDatabase extends f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/work/impl/WorkDatabase$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "queryExecutor", "Landroidx/work/b;", "clock", ResidentOffersDataFactory.EMPTY_STRING, "useTestDatabase", "Landroidx/work/impl/WorkDatabase;", "b", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/work/b;Z)Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final d c(Context context, d.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "configuration");
            d.b.a aVarA = d.b.INSTANCE.a(context);
            aVarA.d(bVar.name).c(bVar.callback).e(true).a(true);
            return new j().a(aVarA.b());
        }

        @JvmStatic
        @NotNull
        public final WorkDatabase b(@NotNull final Context context, @NotNull Executor queryExecutor, @NotNull b clock, boolean useTestDatabase) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
            Intrinsics.checkNotNullParameter(clock, "clock");
            return (WorkDatabase) (useTestDatabase ? x.b(context, WorkDatabase.class).d() : x.a(context, WorkDatabase.class, "androidx.work.workdb").i(new d.c() { // from class: na.g0
                @Override // r9.d.c
                public final d a(d.b bVar) {
                    return WorkDatabase.Companion.c(context, bVar);
                }
            })).j(queryExecutor).a(new po0.d(clock)).b(k.a).b(new u(context, 2, 3)).b(l.a).b(m.a).b(new u(context, 5, 6)).b(n.a).b(o.a).b(p.a).b(new p0(context)).b(new u(context, 10, 11)).b(g.a).b(h.a).b(i.a).b(po0.j.a).b(new u(context, 21, 22)).f().e();
        }

        private Companion() {
        }
    }

    @NotNull
    public abstract ua.b e();

    @NotNull
    public abstract e f();

    @NotNull
    public abstract ua.j g();

    @NotNull
    public abstract ua.o h();

    @NotNull
    public abstract r i();

    @NotNull
    public abstract v j();

    @NotNull
    public abstract b0 k();
}
