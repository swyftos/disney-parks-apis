package ga;

import android.app.Activity;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oo0.f;
import oo0.j;
import org.jetbrains.annotations.NotNull;
import po0.i;
import x4.b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, d2 = {"Lga/a;", "Lha/f;", "tracker", "Lfa/a;", "callbackToFlowAdapter", "<init>", "(Lha/f;Lfa/a;)V", "(Lha/f;)V", "Landroid/app/Activity;", "activity", "Lpo0/i;", "Lha/j;", "a", "(Landroid/app/Activity;)Lpo0/i;", "Ljava/util/concurrent/Executor;", "executor", "Lx4/b;", "consumer", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Lx4/b;)V", "c", "(Lx4/b;)V", "Lha/f;", "Lfa/a;", "window-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final f tracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final fa.a callbackToFlowAdapter;

    private a(f fVar, fa.a aVar) {
        this.tracker = fVar;
        this.callbackToFlowAdapter = aVar;
    }

    @Override // oo0.f
    @NotNull
    public i<j> a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.tracker.a(activity);
    }

    public final void b(@NotNull Activity activity, @NotNull Executor executor, @NotNull b<j> consumer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.callbackToFlowAdapter.a(executor, consumer, this.tracker.a(activity));
    }

    public final void c(@NotNull b<j> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.callbackToFlowAdapter.b(consumer);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull f fVar) {
        this(fVar, new fa.a());
        Intrinsics.checkNotNullParameter(fVar, "tracker");
    }
}
