package ab;

import apptentive.com.android.core.l;
import apptentive.com.android.core.m;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\u00072\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lab/f;", "Lab/e;", "", "name", "<init>", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "", "task", "a", "(Lkotlin/jvm/functions/Function0;)V", "", "Lapptentive/com/android/core/TimeInterval;", "delay", "c", "(DLkotlin/jvm/functions/Function0;)V", "Ljava/lang/String;", "b", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class f implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final f f641c;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: ab.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lab/f$a;", "", "<init>", "()V", "", "name", "Lab/f;", "d", "(Ljava/lang/String;)Lab/f;", "", "maxConcurrentTasks", "b", "(Ljava/lang/String;Ljava/lang/Integer;)Lab/f;", "Lapptentive/com/android/core/m;", "e", "()Lapptentive/com/android/core/m;", "executorFactory", "mainQueue", "Lab/f;", "f", "()Lab/f;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ f c(Companion companion, String str, Integer num, int i6, Object obj) {
            if ((i6 & 2) != 0) {
                num = null;
            }
            return companion.b(str, num);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final m e() throws p {
            s<?> sVar = l.f7805a.b().get(m.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return (m) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.ExecutorFactory");
            }
            throw new p("Provider is not registered: " + m.class, null, 2, null);
        }

        @NotNull
        public final f b(@NotNull String name, @Nullable Integer maxConcurrentTasks) {
            Intrinsics.checkNotNullParameter(name, "name");
            return e().a(name, maxConcurrentTasks);
        }

        @NotNull
        public final f d(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return e().b(name);
        }

        @NotNull
        public final f f() {
            return f.f641c;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f641c = companion.e().c();
    }

    public f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
    }

    @Override // ab.e
    public void a(@NotNull Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        c(0.0d, task);
    }

    public abstract void c(double delay, @NotNull Function0<Unit> task);
}
