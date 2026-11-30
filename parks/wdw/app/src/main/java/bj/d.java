package bj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR4\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\t\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\rR$\u0010(\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010$\u001a\u0004\b\u001f\u0010%\"\u0004\b&\u0010'R\"\u0010/\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00101\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010*\u001a\u0004\b\u0011\u0010,\"\u0004\b0\u0010.R\u0011\u00102\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b\b\u0010,¨\u00063"}, d2 = {"Lbj/d;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "p", "()Z", ResidentOffersDataFactory.EMPTY_STRING, "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "endpoint", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "b", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "l", "(Ljava/util/Map;)V", "headers", ResidentOffersDataFactory.EMPTY_STRING, "I", "f", "()I", "m", "(I)V", "status", "d", "g", "n", "stringResponse", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "k", "(Ljava/lang/Throwable;)V", "exception", ResidentOffersDataFactory.EMPTY_STRING, "J", "h", "()J", "o", "(J)V", "timeSpentMsec", "i", "dataSentBytes", "dataReceivedBytes", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private String endpoint = ResidentOffersDataFactory.EMPTY_STRING;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private Map<String, ? extends List<String>> headers = MapsKt.emptyMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int status = -1;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private String stringResponse;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private Throwable exception;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long timeSpentMsec;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long dataSentBytes;

    public final long a() {
        String str = this.stringResponse;
        if (str == null) {
            return 0L;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        if (bytes != null) {
            return bytes.length;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getDataSentBytes() {
        return this.dataSentBytes;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Throwable getException() {
        return this.exception;
    }

    @NotNull
    public final Map<String, List<String>> e() {
        return this.headers;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getStringResponse() {
        return this.stringResponse;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getTimeSpentMsec() {
        return this.timeSpentMsec;
    }

    public final void i(long j) {
        this.dataSentBytes = j;
    }

    public final void j(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endpoint = str;
    }

    public final void k(Throwable th2) {
        this.exception = th2;
    }

    public final void l(Map<String, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.headers = map;
    }

    public final void m(int i) {
        this.status = i;
    }

    public final void n(String str) {
        this.stringResponse = str;
    }

    public final void o(long j) {
        this.timeSpentMsec = j;
    }

    public final boolean p() {
        return e.a.a(this.status) == f.SUCCESS;
    }
}
