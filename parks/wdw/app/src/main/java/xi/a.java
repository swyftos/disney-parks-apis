package xi;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Lxi/a;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "e", "()Z", "d", "Lxi/b$b;", "c", "()Lxi/b$b;", ResidentOffersDataFactory.EMPTY_STRING, "title", ResidentOffersDataFactory.EMPTY_STRING, "timestamp", ResidentOffersDataFactory.EMPTY_STRING, "customVariables", "isHeapPageView", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;JLjava/util/Map;Z)V", "b", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface a {
    void a(String title, long timestamp, Map<String, String> customVariables, boolean isHeapPageView);

    @Nullable
    b.C0333b b();

    @Nullable
    b.C0333b c();

    boolean d();

    boolean e();
}
