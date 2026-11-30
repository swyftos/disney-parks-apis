package cj;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR0\u0010%\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\u001e\u0012\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcj/b;", "Lcj/c;", "Landroid/content/Context;", "context", "Lpi/b;", "eventPipeline", "Lpi/c;", "eventProvider", "Lbj/a;", "eventsStatusPrefsHelper", "Lbj/d;", "preferencesStore", "Lvi/a;", "heapBridge", "Lti/c;", "logMonitor", "<init>", "(Landroid/content/Context;Lpi/b;Lpi/c;Lbj/a;Lbj/d;Lvi/a;Lti/c;)V", "", "a", "()Ljava/lang/String;", "", "getSessionId", "()I", "b", "Lcj/e;", "Lcj/e;", "userIdHelper", "Lcj/d;", "value", "Lcj/d;", "getSessionStorage", "()Lcj/d;", "setSessionStorage", "(Lcj/d;)V", "getSessionStorage$annotations", "()V", "sessionStorage", "Lcj/a;", "c", "Lcj/a;", "session", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e userIdHelper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private d sessionStorage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final a session;

    public b(Context context, pi.b bVar, pi.c cVar, bj.a aVar, bj.d dVar, vi.a aVar2, ti.c cVar2) {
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
        ni.a.Companion companion = ni.a.INSTANCE;
        this.session = new a(dVar2, eVar, bVar, cVar, companion.c(context).getConfiguration(), companion.c(context).e().getBuildInformation(), aVar, dVar, aVar2);
    }

    @Override // cj.c
    public String a() {
        return this.userIdHelper.b();
    }

    public int b() {
        return this.session.getScreenNumber();
    }

    @Override // cj.c
    public int getSessionId() {
        return this.session.getSessionId();
    }
}
