package androidx.p000work.impl;

import android.content.Context;
import androidx.coroutines.f0;
import androidx.coroutines.x;
import androidx.p000work.b;
import androidx.p000work.impl.WorkDatabase;
import java.util.concurrent.Executor;
import k9.d;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l9.j;
import ln0.g;
import ln0.h;
import ln0.i;
import ln0.k;
import ln0.l;
import ln0.m;
import ln0.n;
import ln0.o;
import ln0.p;
import ln0.p0;
import ln0.u;
import na.b0;
import na.e;
import na.r;
import na.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lna/v;", "j", "()Lna/v;", "Lna/b;", "e", "()Lna/b;", "Lna/b0;", "k", "()Lna/b0;", "Lna/j;", "g", "()Lna/j;", "Lna/o;", "h", "()Lna/o;", "Lna/r;", "i", "()Lna/r;", "Lna/e;", "f", "()Lna/e;", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class WorkDatabase extends f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/work/impl/WorkDatabase$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "queryExecutor", "Landroidx/work/b;", "clock", "", "useTestDatabase", "Landroidx/work/impl/WorkDatabase;", "b", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/work/b;Z)Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final d c(Context context, d.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "configuration");
            d.b.a aVarA = d.b.INSTANCE.a(context);
            aVarA.d(bVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String).c(bVar.callback).e(true).a(true);
            return new j().a(aVarA.b());
        }

        @JvmStatic
        public final WorkDatabase b(final Context context, Executor queryExecutor, b clock, boolean useTestDatabase) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
            Intrinsics.checkNotNullParameter(clock, "clock");
            return (WorkDatabase) (useTestDatabase ? x.b(context, WorkDatabase.class).c() : x.a(context, WorkDatabase.class, "androidx.work.workdb").h(new d.c() { // from class: ga.g0
                @Override // k9.d.c
                public final d a(d.b bVar) {
                    return WorkDatabase.Companion.c(context, bVar);
                }
            })).i(queryExecutor).a(new ln0.d(clock)).b(k.a).b(new u(context, 2, 3)).b(l.a).b(m.a).b(new u(context, 5, 6)).b(n.a).b(o.a).b(p.a).b(new p0(context)).b(new u(context, 10, 11)).b(g.a).b(h.a).b(i.a).b(ln0.j.a).b(new u(context, 21, 22)).e().d();
        }

        private Companion() {
        }
    }

    public abstract na.b e();

    public abstract e f();

    public abstract na.j g();

    public abstract na.o h();

    public abstract r i();

    public abstract v j();

    public abstract b0 k();
}
