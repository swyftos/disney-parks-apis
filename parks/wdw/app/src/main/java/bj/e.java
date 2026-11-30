package bj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lbj/e;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "statusCode", "Lbj/f;", "a", "(I)Lbj/f;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e {

    @NotNull
    public static final e a = new e();

    private e() {
    }

    @NotNull
    public final f a(int statusCode) {
        if (100 <= statusCode && statusCode < 200) {
            return f.INFORMATIONAL;
        }
        if (200 <= statusCode && statusCode < 300) {
            return f.SUCCESS;
        }
        if (300 <= statusCode && statusCode < 400) {
            return f.REDIRECTION;
        }
        if (400 > statusCode || statusCode >= 500) {
            return (500 > statusCode || statusCode >= 600) ? f.UNDEFINED : f.SERVER_ERROR;
        }
        return f.CLIENT_ERROR;
    }
}
