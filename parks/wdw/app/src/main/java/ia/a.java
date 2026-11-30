package ia;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import oo0.j;
import org.jetbrains.annotations.NotNull;
import x4.b;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lia/a;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Lx4/b;", "Lha/j;", "callback", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Lx4/b;)V", "a", "(Lx4/b;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface a {
    void a(@NotNull b<j> callback);

    void b(@NotNull Context context, @NotNull Executor executor, @NotNull b<j> callback);
}
