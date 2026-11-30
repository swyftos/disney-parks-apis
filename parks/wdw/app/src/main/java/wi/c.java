package wi;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 92\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0018J#\u0010\u001d\u001a\u00020\u00002\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u00020\u00002\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010\u0007J\u0017\u0010$\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b$\u0010\u0007J\u000f\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010)R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010*R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010*R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010+R\u0016\u0010-\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010,R\u0016\u0010.\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0016\u00100\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00101R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00101R$\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00102R$\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00102R$\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00102R$\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u00102R\u0018\u0010!\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010*R\u0018\u0010#\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010*R\u001c\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b7\u0010*\u0012\u0004\b8\u0010\u0003¨\u0006:"}, d2 = {"Lwi/c;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "url", "m", "(Ljava/lang/String;)Lwi/c;", "method", "d", "source", "i", ResidentOffersDataFactory.EMPTY_STRING, "code", "e", "(I)Lwi/c;", ResidentOffersDataFactory.EMPTY_STRING, "time", "g", "(J)Lwi/c;", "l", ResidentOffersDataFactory.EMPTY_STRING, "requestBody", "f", "([B)Lwi/c;", "responseBody", "h", ResidentOffersDataFactory.EMPTY_STRING, "standardRequestHeaders", "j", "(Ljava/util/Map;)Lwi/c;", "standardResponseHeaders", "k", "customRequestHeaders", "b", "customResponseHeaders", "c", "Lwi/b;", "a", "()Lwi/b;", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "I", "J", "requestStartTimeMillis", "timeToRequestCompletedMillis", "timeToResponseInitiatedMillis", "timeToResponseCompletedMillis", "[B", "Ljava/util/Map;", "requestHeaders", "responseHeaders", "n", "o", "p", "getSource$annotations", "q", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private String method;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int code;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long requestStartTimeMillis;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long timeToRequestCompletedMillis;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long timeToResponseInitiatedMillis;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long timeToResponseCompletedMillis;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private byte[] requestBody;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private byte[] responseBody;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private Map<String, String> requestHeaders;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private Map<String, String> responseHeaders;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private Map<String, String> standardRequestHeaders;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private Map<String, String> standardResponseHeaders;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private String customRequestHeaders;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    private String customResponseHeaders;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private String source = "native";

    /* JADX INFO: renamed from: wi.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lwi/c$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lwi/c;", "a", "()Lwi/c;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final c a() {
            return new c();
        }

        private Companion() {
        }
    }

    @Nullable
    public final b a() {
        byte[] bytes;
        String str = this.method;
        String str2 = this.url;
        if (str == null || str2 == null) {
            return null;
        }
        long j = this.requestStartTimeMillis;
        int i = this.code;
        long j2 = this.timeToResponseCompletedMillis;
        String str3 = this.source;
        byte[] bArr = this.requestBody;
        Integer numValueOf = bArr != null ? Integer.valueOf(bArr.length) : null;
        byte[] bArr2 = this.responseBody;
        Integer numValueOf2 = bArr2 != null ? Integer.valueOf(bArr2.length) : null;
        Map<String, String> map = this.requestHeaders;
        Map<String, String> map2 = this.responseHeaders;
        Map<String, String> map3 = this.standardRequestHeaders;
        Map<String, String> map4 = this.standardResponseHeaders;
        byte[] bArr3 = null;
        String str4 = this.customResponseHeaders;
        if (str4 != null) {
            bytes = str4.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        } else {
            bytes = null;
        }
        String str5 = this.customRequestHeaders;
        if (str5 != null) {
            byte[] bytes2 = str5.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            bArr3 = bytes2;
        }
        return new b(j, str, str2, i, j, j2, bArr, numValueOf, bArr2, numValueOf2, map3, map4, bArr3, bytes, null, null, null, null, map, map2, str3, null, null, null, null, null, null, null, 266584064, null);
    }

    @NotNull
    public final c b(String customRequestHeaders) {
        this.customRequestHeaders = customRequestHeaders;
        return this;
    }

    @NotNull
    public final c c(String customResponseHeaders) {
        this.customResponseHeaders = customResponseHeaders;
        return this;
    }

    @NotNull
    public final c d(String method) {
        this.method = method;
        return this;
    }

    @NotNull
    public final c e(int code) {
        this.code = code;
        return this;
    }

    @NotNull
    public final c f(byte[] requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.requestBody = requestBody;
        return this;
    }

    @NotNull
    public final c g(long time) {
        this.requestStartTimeMillis = time;
        return this;
    }

    @NotNull
    public final c h(byte[] responseBody) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        this.responseBody = responseBody;
        return this;
    }

    @NotNull
    public final c i(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        return this;
    }

    @NotNull
    public final c j(Map<String, String> standardRequestHeaders) {
        this.standardRequestHeaders = standardRequestHeaders;
        return this;
    }

    @NotNull
    public final c k(Map<String, String> standardResponseHeaders) {
        this.standardResponseHeaders = standardResponseHeaders;
        return this;
    }

    @NotNull
    public final c l(long time) {
        this.timeToResponseCompletedMillis = time;
        return this;
    }

    @NotNull
    public final c m(String url) {
        this.url = url;
        return this;
    }

    @NotNull
    public String toString() {
        return "NetworkEventBuilder{url='" + this.url + "', method='" + this.method + "', code=" + this.code + ", requestStartTimeMicros=" + this.requestStartTimeMillis + ", timeToRequestCompletedMicros=" + this.timeToRequestCompletedMillis + ", timeToResponseInitiatedMicros=" + this.timeToResponseInitiatedMillis + ", timeToResponseCompletedMicros=" + this.timeToResponseCompletedMillis + ", source=" + this.source + ", requestBody=" + this.requestBody + ", responseBody=" + this.responseBody + ", requestHeaders=" + this.requestHeaders + ", responseHeaders=" + this.responseHeaders + '}';
    }
}
