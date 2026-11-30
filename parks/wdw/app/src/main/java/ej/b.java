package ej;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR0\u0010&\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lej/b;", "Lej/c;", "Landroid/content/Context;", "context", "Lri/b;", "eventPipeline", "Lri/c;", "eventProvider", "Ldj/a;", "eventsStatusPrefsHelper", "Ldj/d;", "preferencesStore", "Lxi/a;", "heapBridge", "Lvi/c;", "logMonitor", "<init>", "(Landroid/content/Context;Lri/b;Lri/c;Ldj/a;Ldj/d;Lxi/a;Lvi/c;)V", ResidentOffersDataFactory.EMPTY_STRING, "getUserId", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "getSessionId", "()I", "a", "Lej/e;", "Lej/e;", "userIdHelper", "Lej/d;", "value", "b", "Lej/d;", "getSessionStorage", "()Lej/d;", "setSessionStorage", "(Lej/d;)V", "getSessionStorage$annotations", "()V", "sessionStorage", "Lej/a;", "c", "Lej/a;", "session", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final e userIdHelper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private d sessionStorage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final a session;

    public b(Context context, ri.b bVar, ri.c cVar, dj.a aVar, dj.d dVar, xi.a aVar2, vi.c cVar2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "eventPipeline");
        Intrinsics.checkNotNullParameter(cVar, "eventProvider");
        Intrinsics.checkNotNullParameter(aVar, "eventsStatusPrefsHelper");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(aVar2, "heapBridge");
        Intrinsics.checkNotNullParameter(cVar2, "logMonitor");
        e eVar = new e(dVar, cVar2);
        this.userIdHelper = eVar;
        this.sessionStorage = new d(dVar);
        d dVar2 = this.sessionStorage;
        pi.a.Companion companion = pi.a.INSTANCE;
        this.session = new a(dVar2, eVar, bVar, cVar, companion.c(context).getConfiguration(), companion.c(context).e().getBuildInformation(), aVar, dVar, aVar2);
    }

    public int a() {
        return this.session.getScreenNumber();
    }

    @Override // ej.c
    public int getSessionId() {
        return this.session.getSessionId();
    }

    @Override // ej.c
    @Nullable
    public String getUserId() {
        return this.userIdHelper.b();
    }
}
