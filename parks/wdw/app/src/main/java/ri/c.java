package ri;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\n\u0010\u0006J#\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH¦@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lri/c;", ResidentOffersDataFactory.EMPTY_STRING, "Lti/a$a;", "builder", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lti/a$a;)Z", "shouldStartNewSession", "d", "(Z)Lti/a$a;", "a", "Lxi/a;", "heapBridge", "Lti/a;", "actionEvent", "b", "(Lxi/a;Lti/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface c {
    boolean a(ti.a.AbstractC0313a<?> builder);

    @Nullable
    Object b(xi.a aVar, ti.a aVar2, Continuation<? super ti.a> continuation);

    boolean c(ti.a.AbstractC0313a<?> builder);

    @Nullable
    ti.a.AbstractC0313a<?> d(boolean shouldStartNewSession);
}
