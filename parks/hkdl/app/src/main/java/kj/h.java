package kj;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\r\u001a\u0004\u0018\u00010\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\u0010¨\u0006\u0013"}, d2 = {"Lkj/h;", "", "Lui/b;", "event", "Lkj/d;", "telemetrySender", "<init>", "(Lui/b;Lkj/d;)V", "", "a", "Lkotlin/Lazy;", "c", "()Ljava/lang/String;", "responseBodyString", "Lpj/b;", "b", "()Lpj/b;", "responseBodyJSON", "requestBodyJSON", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy responseBodyString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy responseBodyJSON;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy requestBodyJSON;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpj/b;", "a", "()Lpj/b;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function0<pj.b> {
        final /* synthetic */ ui.b a;
        final /* synthetic */ d b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ui.b bVar, d dVar) {
            super(0);
            this.a = bVar;
            this.b = dVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final pj.b invoke() {
            byte[] requestBody = this.a.getRequestBody();
            if (requestBody != null) {
                ui.b bVar = this.a;
                d dVar = this.b;
                if (requestBody.length < 64000) {
                    byte[] requestBody2 = bVar.getRequestBody();
                    return new pj.b(requestBody2 != null ? new String(requestBody2, Charsets.UTF_8) : null);
                }
                Integer requestBodySize = bVar.getRequestBodySize();
                dVar.c("request_body_attribute_max_size_exceeded", requestBodySize != null ? requestBodySize.intValue() : requestBody.length, 64000L);
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpj/b;", "a", "()Lpj/b;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function0<pj.b> {
        final /* synthetic */ ui.b a;
        final /* synthetic */ h b;
        final /* synthetic */ d c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ui.b bVar, h hVar, d dVar) {
            super(0);
            this.a = bVar;
            this.b = hVar;
            this.c = dVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final pj.b invoke() {
            byte[] responseBody = this.a.getResponseBody();
            if (responseBody != null) {
                h hVar = this.b;
                d dVar = this.c;
                ui.b bVar = this.a;
                if (responseBody.length < 64000) {
                    return new pj.b(hVar.c());
                }
                Integer requestBodySize = bVar.getRequestBodySize();
                dVar.c("response_body_attribute_max_size_exceeded", requestBodySize != null ? requestBodySize.intValue() : responseBody.length, 64000L);
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ ui.b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ui.b bVar) {
            super(0);
            this.a = bVar;
        }

        public final String invoke() {
            byte[] responseBody = this.a.getResponseBody();
            if (responseBody != null) {
                return new String(responseBody, Charsets.UTF_8);
            }
            return null;
        }
    }

    public h(ui.b bVar, d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "event");
        Intrinsics.checkNotNullParameter(dVar, "telemetrySender");
        this.responseBodyString = LazyKt.lazy(new c(bVar));
        this.responseBodyJSON = LazyKt.lazy(new b(bVar, this, dVar));
        this.requestBodyJSON = LazyKt.lazy(new a(bVar, dVar));
    }

    public final pj.b a() {
        return (pj.b) this.requestBodyJSON.getValue();
    }

    public final pj.b b() {
        return (pj.b) this.responseBodyJSON.getValue();
    }

    public final String c() {
        return (String) this.responseBodyString.getValue();
    }
}
