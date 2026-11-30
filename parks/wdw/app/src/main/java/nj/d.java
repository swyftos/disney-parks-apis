package nj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B=\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR%\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000fR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lnj/d;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "plainHeaders", ResidentOffersDataFactory.EMPTY_STRING, "encryptedHeaders", "standardHeaders", "<init>", "(Ljava/util/Map;[BLjava/util/Map;)V", "a", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "[B", "()[B", "c", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> plainHeaders;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final byte[] encryptedHeaders;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> standardHeaders;

    public d(Map<String, String> map, byte[] bArr, Map<String, String> map2) {
        this.plainHeaders = map;
        this.encryptedHeaders = bArr;
        this.standardHeaders = map2;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final byte[] getEncryptedHeaders() {
        return this.encryptedHeaders;
    }

    @Nullable
    public final Map<String, String> b() {
        return this.plainHeaders;
    }

    @Nullable
    public final Map<String, String> c() {
        return this.standardHeaders;
    }
}
