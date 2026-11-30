package qi;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import dj.c;
import dj.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000fR\u0011\u0010\u0013\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Lqi/a;", ResidentOffersDataFactory.EMPTY_STRING, "Ldj/d;", "preferenceStore", "<init>", "(Ldj/d;)V", ResidentOffersDataFactory.EMPTY_STRING, "e", "()V", "a", "Ldj/d;", ResidentOffersDataFactory.EMPTY_STRING, "b", "I", "lastScreenNumber", "()I", "currentScreenNumber", ResidentOffersDataFactory.EMPTY_STRING, "()J", "currentScreenTimestamp", ResidentOffersDataFactory.EMPTY_STRING, "c", "()Z", "isScreenNumberChanged", "d", "isSentBeforeFirstScreen", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d preferenceStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int lastScreenNumber;

    public a(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferenceStore");
        this.preferenceStore = dVar;
    }

    public final int a() {
        return this.preferenceStore.d(c.SCREEN_NUMBER, 0);
    }

    public final long b() {
        return this.preferenceStore.e(c.SCREEN_TIMESTAMP, 0L);
    }

    public final boolean c() {
        return a() != this.lastScreenNumber;
    }

    public final boolean d() {
        return this.preferenceStore.d(c.SCREEN_NUMBER, 0) == 0;
    }

    public final void e() {
        this.lastScreenNumber = a();
    }
}
