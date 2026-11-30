package tj;

import aj.c;
import androidx.lifecycle.u;
import androidx.lifecycle.x0;
import com.baidu.mapsdkplatform.comapi.d;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import vi.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R$\u0010\u001d\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Ltj/a;", "Lvi/a;", "<init>", "()V", "", "e", "()Z", d.a, "", "title", "", "timestamp", "", "customVariables", "isHeapPageView", "", "a", "(Ljava/lang/String;JLjava/util/Map;Z)V", "Lvi/b$b;", "b", "()Lvi/b$b;", "c", "Laj/c;", "Laj/c;", "logger", "Lvi/b$b;", "getLastSavedHeapMetadata", "setLastSavedHeapMetadata", "(Lvi/b$b;)V", "lastSavedHeapMetadata", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class a implements vi.a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final c logger = new c("HeapBridge");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static b.C0257b lastSavedHeapMetadata;

    private a() {
    }

    @Override // vi.a
    public void a(String title, long timestamp, Map<String, String> customVariables, boolean isHeapPageView) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(customVariables, "customVariables");
    }

    @Override // vi.a
    public b.C0257b b() {
        return lastSavedHeapMetadata;
    }

    @Override // vi.a
    public b.C0257b c() {
        if (!Intrinsics.areEqual(lastSavedHeapMetadata, (Object) null)) {
            c cVar = logger;
            StringBuilder sb = new StringBuilder("extendOrCreateSession: new session id: ");
            sb.append((Object) null);
            sb.append(", previous: ");
            b.C0257b c0257b = lastSavedHeapMetadata;
            sb.append(c0257b != null ? Long.valueOf(c0257b.getSessionId()) : null);
            cVar.f(sb.toString());
            lastSavedHeapMetadata = null;
        }
        return null;
    }

    @Override // vi.a
    public boolean d() {
        return x0.i.a().getLifecycle().b().isAtLeast(u.b.STARTED);
    }

    @Override // vi.a
    public boolean e() {
        return false;
    }
}
