package ta;

import apptentive.com.android.core.l;
import apptentive.com.android.core.m;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\u00072\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lta/f;", "Lta/e;", "", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "<init>", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "", "task", "a", "(Lkotlin/jvm/functions/Function0;)V", "", "Lapptentive/com/android/core/TimeInterval;", "delay", "c", "(DLkotlin/jvm/functions/Function0;)V", "Ljava/lang/String;", "b", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class f implements e {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final f c;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: ta.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lta/f$a;", "", "<init>", "()V", "", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "Lta/f;", com.baidu.mapsdkplatform.comapi.d.a, "(Ljava/lang/String;)Lta/f;", "", "maxConcurrentTasks", "b", "(Ljava/lang/String;Ljava/lang/Integer;)Lta/f;", "Lapptentive/com/android/core/m;", "e", "()Lapptentive/com/android/core/m;", "executorFactory", "mainQueue", "Lta/f;", "f", "()Lta/f;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ f c(Companion companion, String str, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            return companion.b(str, num);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final m e() throws p {
            s<?> sVar = l.a.b().get(m.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return (m) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.ExecutorFactory");
            }
            throw new p("Provider is not registered: " + m.class, null, 2, null);
        }

        public final f b(String name, Integer maxConcurrentTasks) {
            Intrinsics.checkNotNullParameter(name, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
            return e().a(name, maxConcurrentTasks);
        }

        public final f d(String name) {
            Intrinsics.checkNotNullParameter(name, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
            return e().b(name);
        }

        public final f f() {
            return f.c;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        c = companion.e().c();
    }

    public f(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
        this.name = str;
    }

    @Override // ta.e
    public void a(Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        c(0.0d, task);
    }

    public abstract void c(double delay, Function0<Unit> task);
}
