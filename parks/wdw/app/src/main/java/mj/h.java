package mj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\r\u001a\u0004\u0018\u00010\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\u0010¨\u0006\u0013"}, d2 = {"Lmj/h;", ResidentOffersDataFactory.EMPTY_STRING, "Lwi/b;", "event", "Lmj/d;", "telemetrySender", "<init>", "(Lwi/b;Lmj/d;)V", ResidentOffersDataFactory.EMPTY_STRING, "a", "Lkotlin/Lazy;", "c", "()Ljava/lang/String;", "responseBodyString", "Lrj/b;", "b", "()Lrj/b;", "responseBodyJSON", "requestBodyJSON", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Lazy responseBodyString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Lazy responseBodyJSON;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Lazy requestBodyJSON;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lrj/b;", "f", "()Lrj/b;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function0<rj.b> {
        final /* synthetic */ wi.b l;
        final /* synthetic */ d p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(wi.b bVar, d dVar) {
            super(0);
            this.l = bVar;
            this.p = dVar;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final rj.b invoke() {
            byte[] requestBody = this.l.getRequestBody();
            if (requestBody != null) {
                wi.b bVar = this.l;
                d dVar = this.p;
                if (requestBody.length < 64000) {
                    byte[] requestBody2 = bVar.getRequestBody();
                    return new rj.b(requestBody2 != null ? new String(requestBody2, Charsets.UTF_8) : null);
                }
                Integer requestBodySize = bVar.getRequestBodySize();
                dVar.c("request_body_attribute_max_size_exceeded", requestBodySize != null ? requestBodySize.intValue() : requestBody.length, 64000L);
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lrj/b;", "f", "()Lrj/b;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function0<rj.b> {
        final /* synthetic */ wi.b l;
        final /* synthetic */ h p;
        final /* synthetic */ d q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(wi.b bVar, h hVar, d dVar) {
            super(0);
            this.l = bVar;
            this.p = hVar;
            this.q = dVar;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final rj.b invoke() {
            byte[] responseBody = this.l.getResponseBody();
            if (responseBody != null) {
                h hVar = this.p;
                d dVar = this.q;
                wi.b bVar = this.l;
                if (responseBody.length < 64000) {
                    return new rj.b(hVar.c());
                }
                Integer requestBodySize = bVar.getRequestBodySize();
                dVar.c("response_body_attribute_max_size_exceeded", requestBodySize != null ? requestBodySize.intValue() : responseBody.length, 64000L);
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ wi.b l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(wi.b bVar) {
            super(0);
            this.l = bVar;
        }

        @Nullable
        public final String invoke() {
            byte[] responseBody = this.l.getResponseBody();
            if (responseBody != null) {
                return new String(responseBody, Charsets.UTF_8);
            }
            return null;
        }
    }

    public h(wi.b bVar, d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "event");
        Intrinsics.checkNotNullParameter(dVar, "telemetrySender");
        this.responseBodyString = LazyKt.lazy(new c(bVar));
        this.responseBodyJSON = LazyKt.lazy(new b(bVar, this, dVar));
        this.requestBodyJSON = LazyKt.lazy(new a(bVar, dVar));
    }

    @Nullable
    public final rj.b a() {
        return (rj.b) this.requestBodyJSON.getValue();
    }

    @Nullable
    public final rj.b b() {
        return (rj.b) this.responseBodyJSON.getValue();
    }

    @Nullable
    public final String c() {
        return (String) this.responseBodyString.getValue();
    }
}
