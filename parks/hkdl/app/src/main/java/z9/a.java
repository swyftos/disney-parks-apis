package z9;

import android.app.Activity;
import java.util.concurrent.Executor;
import kn0.f;
import kn0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln0.i;
import t4.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, d2 = {"Lz9/a;", "Laa/f;", "tracker", "Ly9/a;", "callbackToFlowAdapter", "<init>", "(Laa/f;Ly9/a;)V", "(Laa/f;)V", "Landroid/app/Activity;", "activity", "Lln0/i;", "Laa/j;", "a", "(Landroid/app/Activity;)Lln0/i;", "Ljava/util/concurrent/Executor;", "executor", "Lt4/b;", "consumer", "", "b", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Lt4/b;)V", "c", "(Lt4/b;)V", "Laa/f;", "Ly9/a;", "window-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final f tracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final y9.a callbackToFlowAdapter;

    private a(f fVar, y9.a aVar) {
        this.tracker = fVar;
        this.callbackToFlowAdapter = aVar;
    }

    @Override // kn0.f
    public i<j> a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.tracker.a(activity);
    }

    public final void b(Activity activity, Executor executor, b<j> consumer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.callbackToFlowAdapter.a(executor, consumer, this.tracker.a(activity));
    }

    public final void c(b<j> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.callbackToFlowAdapter.b(consumer);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(f fVar) {
        this(fVar, new y9.a());
        Intrinsics.checkNotNullParameter(fVar, "tracker");
    }
}
