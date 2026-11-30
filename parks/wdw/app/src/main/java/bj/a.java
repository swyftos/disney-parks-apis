package bj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import po0.c0;
import po0.i;
import po0.j0;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\u0004\u0018\u00010\u0004*\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lbj/a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "endpoint", ResidentOffersDataFactory.EMPTY_STRING, "requestData", ResidentOffersDataFactory.EMPTY_STRING, "headers", "Lbj/d;", "e", "(Ljava/lang/String;[BLjava/util/Map;)Lbj/d;", ResidentOffersDataFactory.EMPTY_STRING, "exception", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "d", "(Ljava/lang/String;Ljava/util/Map;)Lbj/d;", "jsonString", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lbj/d;", "payload", "protoVersion", "h", "(Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;)Lbj/d;", "Lcj/c;", "a", "Lcj/c;", "logger", "b", "(Lbj/d;)Ljava/lang/String;", "eTag", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttpConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpConnection.kt\ncom/contentsquare/android/core/features/http/HttpConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static b c = new c();

    @NotNull
    private static final c0<d> d;

    @NotNull
    private static final i<d> e;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger = new cj.c("HttpConnection");

    /* JADX INFO: renamed from: bj.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lbj/a$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lpo0/i;", "Lbj/d;", "responseFlow", "Lpo0/i;", "a", "()Lpo0/i;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final i<d> a() {
            return a.e;
        }

        private Companion() {
        }
    }

    static {
        c0<d> c0VarB = j0.b(5, 0, (oo0.a) null, 6, (Object) null);
        d = c0VarB;
        e = c0VarB;
    }

    private final String b(d dVar) {
        List<String> list = dVar.e().get("ETag");
        if (list != null) {
            return (String) CollectionsKt.firstOrNull(list);
        }
        return null;
    }

    private final void c(String endpoint, Throwable exception) {
        this.logger.k("[ERROR] Contentsquare failed to execute request with endpoint [" + endpoint + "]: " + exception.getMessage() + ']');
    }

    private final d e(String endpoint, byte[] requestData, Map<String, String> headers) {
        this.logger.f("Prepare HTTP POST for " + endpoint);
        g gVar = new g(endpoint, headers, 0, 0, 12, null);
        d dVarB = c.b(gVar, requestData);
        this.logger.f("Response HTTP POST: status " + dVarB.getStatus() + " for " + gVar.getEndpoint());
        int status = dVarB.getStatus();
        if ((400 <= status && status < 600) || dVarB.getStatus() == -1) {
            if (dVarB.getException() == null) {
                dVarB.k(new UnsupportedOperationException("Exception while POST request: " + dVarB.getStatus()));
            }
            String endpoint2 = gVar.getEndpoint();
            Throwable exception = dVarB.getException();
            Intrinsics.checkNotNull(exception);
            c(endpoint2, exception);
        }
        d.h(dVarB);
        return dVarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ d g(a aVar, String str, String str2, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return aVar.f(str, str2, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ d i(a aVar, String str, byte[] bArr, String str2, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            map = MapsKt.emptyMap();
        }
        return aVar.h(str, bArr, str2, map);
    }

    @NotNull
    public final d d(String endpoint, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.logger.f("Prepare HTTP GET for " + endpoint);
        g gVar = new g(endpoint, headers, 0, 0, 12, null);
        d dVarA = c.a(gVar);
        String strB = b(dVarA);
        String strConcat = strB != null ? "\n Http-not-modified: cached response still valid with ETag ".concat(strB) : null;
        if (strConcat == null) {
            strConcat = ResidentOffersDataFactory.EMPTY_STRING;
        }
        this.logger.f(dVarA.getStatus() + " HTTP response for " + gVar.getEndpoint() + ' ' + strConcat);
        int status = dVarA.getStatus();
        if ((400 <= status && status < 600) || dVarA.getStatus() == -1) {
            if (dVarA.getException() == null) {
                dVarA.k(new UnsupportedOperationException("Exception while GET request: " + dVarA.getStatus()));
            }
            this.logger.i(dVarA.getException(), "Exception while processing Http GET request on $" + gVar.getEndpoint());
            String endpoint2 = gVar.getEndpoint();
            Throwable exception = dVarA.getException();
            Intrinsics.checkNotNull(exception);
            c(endpoint2, exception);
        }
        d.h(dVarA);
        return dVarA;
    }

    @NotNull
    public final d f(String endpoint, String jsonString, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Map<String, String> mutableMap = MapsKt.toMutableMap(headers);
        StringBuilder sb = new StringBuilder("application/json; charset=");
        Charset charset = Charsets.UTF_8;
        sb.append(charset.name());
        mutableMap.put("Content-Type", sb.toString());
        byte[] bytes = jsonString.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return e(endpoint, bytes, mutableMap);
    }

    @NotNull
    public final d h(String endpoint, byte[] payload, String protoVersion, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(protoVersion, "protoVersion");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Map<String, String> mutableMap = MapsKt.toMutableMap(headers);
        mutableMap.put("Content-Type", "application/x-protobuf");
        mutableMap.put("Content-Encoding", "gzip");
        mutableMap.put("X-Proto-Schema-Version", protoVersion);
        return e(endpoint, payload, mutableMap);
    }
}
