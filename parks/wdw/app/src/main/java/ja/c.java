package ja;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import oo0.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lja/c;", "Lia/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Lx4/b;", "Lha/j;", "callback", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Lx4/b;)V", "a", "(Lx4/b;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c implements ia.a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(x4.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$callback");
        bVar.accept(new j(CollectionsKt.emptyList()));
    }

    @Override // ia.a
    public void a(@NotNull x4.b<j> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // ia.a
    public void b(@NotNull Context context, @NotNull Executor executor, @NotNull final x4.b<j> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        executor.execute(new Runnable() { // from class: ja.b
            @Override // java.lang.Runnable
            public final void run() {
                c.d(callback);
            }
        });
    }
}
