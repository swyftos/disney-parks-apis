package ca;

import android.content.Context;
import java.util.concurrent.Executor;
import kn0.j;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lca/c;", "Lba/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Lt4/b;", "Laa/j;", "callback", "", "a", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Lt4/b;)V", "b", "(Lt4/b;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c implements ba.a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(t4.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$callback");
        bVar.accept(new j(CollectionsKt.emptyList()));
    }

    @Override // ba.a
    public void a(Context context, Executor executor, final t4.b<j> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        executor.execute(new Runnable() { // from class: ca.b
            @Override // java.lang.Runnable
            public final void run() {
                c.d(callback);
            }
        });
    }

    @Override // ba.a
    public void b(t4.b<j> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
