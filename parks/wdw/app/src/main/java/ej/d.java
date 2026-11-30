package ej;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0011\u0010\fR\u0011\u0010\u0013\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"Lej/d;", ResidentOffersDataFactory.EMPTY_STRING, "Ldj/d;", "preferencesStore", "<init>", "(Ldj/d;)V", ResidentOffersDataFactory.EMPTY_STRING, "e", "()V", ResidentOffersDataFactory.EMPTY_STRING, "sessionId", "d", "(I)V", "a", "Ldj/d;", "screenNumber", "()I", "c", "b", "sessionIdOrStoreDefault", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final dj.d preferencesStore;

    public d(dj.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.preferencesStore = dVar;
    }

    private final void e() {
        dj.d dVar = this.preferencesStore;
        dj.c cVar = dj.c.SESSION_ID;
        if (dVar.a(cVar)) {
            return;
        }
        this.preferencesStore.j(cVar, 1);
    }

    public final int a() {
        return this.preferencesStore.d(dj.c.SCREEN_NUMBER, 0);
    }

    public final int b() {
        e();
        return this.preferencesStore.d(dj.c.SESSION_ID, 1);
    }

    public final void c(int i) {
        this.preferencesStore.j(dj.c.SCREEN_NUMBER, i);
    }

    public final void d(int sessionId) {
        this.preferencesStore.j(dj.c.SESSION_ID, sessionId);
    }
}
