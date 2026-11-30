package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/room/g1;", "Landroidx/room/r$b;", "Landroidx/room/r;", "tracker", "delegate", "<init>", "(Landroidx/room/r;Landroidx/room/r$b;)V", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tables", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Ljava/util/Set;)V", "b", "Landroidx/room/r;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "delegateRef", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g1 extends r.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final r tracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<r.b> delegateRef;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(@NotNull r rVar, @NotNull r.b bVar) {
        super(bVar.getTables());
        Intrinsics.checkNotNullParameter(rVar, "tracker");
        Intrinsics.checkNotNullParameter(bVar, "delegate");
        this.tracker = rVar;
        this.delegateRef = new WeakReference<>(bVar);
    }

    @Override // androidx.room.r.b
    public void c(@NotNull Set<String> tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        r.b bVar = this.delegateRef.get();
        if (bVar == null) {
            this.tracker.B(this);
        } else {
            bVar.c(tables);
        }
    }
}
