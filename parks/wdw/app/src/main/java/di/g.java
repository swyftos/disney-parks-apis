package di;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Ldi/g;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "a", "()Z", "Lcj/c;", "b", "Lcj/c;", "logger", ResidentOffersDataFactory.EMPTY_STRING, "c", "I", "maskedViewsCount", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g {

    @NotNull
    public static final g a = new g();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final cj.c logger = new cj.c("XpfMasker");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static int maskedViewsCount;

    private g() {
    }

    public final synchronized boolean a() {
        return maskedViewsCount > 0;
    }
}
