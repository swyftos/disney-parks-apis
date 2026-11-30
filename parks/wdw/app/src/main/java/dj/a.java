package dj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Ldj/a;", ResidentOffersDataFactory.EMPTY_STRING, "Ldj/d;", "preferencesStore", "<init>", "(Ldj/d;)V", ResidentOffersDataFactory.EMPTY_STRING, "c", "()V", ResidentOffersDataFactory.EMPTY_STRING, "timestamp", "i", "(J)V", "b", "()J", ResidentOffersDataFactory.EMPTY_STRING, "serializedJson", "f", "(Ljava/lang/String;)V", "g", "()Ljava/lang/String;", "d", "e", "a", "Ldj/d;", ResidentOffersDataFactory.EMPTY_STRING, "wasSent", "()Z", "h", "(Z)V", "isHideEventPending", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d preferencesStore;

    public a(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.preferencesStore = dVar;
    }

    public final boolean a() {
        return this.preferencesStore.b(c.IS_HIDE_EVENT_PENDING, false);
    }

    public final long b() {
        return this.preferencesStore.e(c.LAST_EVENT_TIMESTAMP, 0L);
    }

    public final void c() {
        this.preferencesStore.o(c.IS_HIDE_EVENT_PENDING);
    }

    public final void d() {
        this.preferencesStore.o(c.SCHEDULED_APP_HIDE_EVENT);
    }

    public final void e() {
        this.preferencesStore.o(c.SCHEDULED_APP_HIDE_EVENT, c.LAST_EVENT_TIMESTAMP, c.IS_HIDE_EVENT_PENDING);
    }

    public final void f(String serializedJson) {
        Intrinsics.checkNotNullParameter(serializedJson, "serializedJson");
        this.preferencesStore.l(c.SCHEDULED_APP_HIDE_EVENT, serializedJson);
    }

    @Nullable
    public final String g() {
        return this.preferencesStore.f(c.SCHEDULED_APP_HIDE_EVENT, null);
    }

    public final void h(boolean z) {
        this.preferencesStore.h(c.IS_HIDE_EVENT_PENDING, z);
    }

    public final void i(long timestamp) {
        this.preferencesStore.k(c.LAST_EVENT_TIMESTAMP, timestamp);
    }
}
