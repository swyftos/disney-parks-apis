package hi;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import g3.f0;
import g3.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lhi/a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lg3/g0;", "semanticsReceiver", "Lsi/a;", "scrollWatcher", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lg3/g0;Lsi/a;)V", "Lg3/f0;", "Lg3/f0;", "a", "()Lg3/f0;", "ScrollWatcher", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final f0<si.a> ScrollWatcher = new f0<>("ScrollWatcher", (Function2) null, 2, (DefaultConstructorMarker) null);

    private a() {
    }

    @NotNull
    public final f0<si.a> a() {
        return ScrollWatcher;
    }

    public final void b(g0 semanticsReceiver, si.a scrollWatcher) {
        Intrinsics.checkNotNullParameter(semanticsReceiver, "semanticsReceiver");
        Intrinsics.checkNotNullParameter(scrollWatcher, "scrollWatcher");
        semanticsReceiver.d(ScrollWatcher, scrollWatcher);
    }
}
