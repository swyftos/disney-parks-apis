package vj;

import androidx.view.u;
import androidx.view.x0;
import cj.c;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xi.b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R$\u0010\u001d\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lvj/a;", "Lxi/a;", "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "e", "()Z", "d", ResidentOffersDataFactory.EMPTY_STRING, "title", ResidentOffersDataFactory.EMPTY_STRING, "timestamp", ResidentOffersDataFactory.EMPTY_STRING, "customVariables", "isHeapPageView", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;JLjava/util/Map;Z)V", "Lxi/b$b;", "b", "()Lxi/b$b;", "c", "Lcj/c;", "Lcj/c;", "logger", "Lxi/b$b;", "getLastSavedHeapMetadata", "setLastSavedHeapMetadata", "(Lxi/b$b;)V", "lastSavedHeapMetadata", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class a implements xi.a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final c logger = new c("HeapBridge");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private static b.C0333b lastSavedHeapMetadata;

    private a() {
    }

    @Override // xi.a
    public void a(@NotNull String title, long timestamp, @NotNull Map<String, String> customVariables, boolean isHeapPageView) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(customVariables, "customVariables");
    }

    @Override // xi.a
    @Nullable
    public b.C0333b b() {
        return lastSavedHeapMetadata;
    }

    @Override // xi.a
    @Nullable
    public b.C0333b c() {
        if (!Intrinsics.areEqual(lastSavedHeapMetadata, (Object) null)) {
            c cVar = logger;
            StringBuilder sb = new StringBuilder("extendOrCreateSession: new session id: ");
            sb.append((Object) null);
            sb.append(", previous: ");
            b.C0333b c0333b = lastSavedHeapMetadata;
            sb.append(c0333b != null ? Long.valueOf(c0333b.getSessionId()) : null);
            cVar.f(sb.toString());
            lastSavedHeapMetadata = null;
        }
        return null;
    }

    @Override // xi.a
    public boolean d() {
        return x0.INSTANCE.a().getLifecycle().getCom.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String().isAtLeast(u.b.STARTED);
    }

    @Override // xi.a
    public boolean e() {
        return false;
    }
}
