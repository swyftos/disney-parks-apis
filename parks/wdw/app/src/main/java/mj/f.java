package mj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a+\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lwi/b;", "Lmj/a;", "aggregatedRules", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lwi/b;Lmj/a;)Z", "c", "Ljj/b;", "symmetricCryptor", "Lmj/d;", "telemetrySender", "a", "(Lwi/b;Lmj/a;Ljj/b;Lmj/d;)Lwi/b;", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class f {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "size", ResidentOffersDataFactory.EMPTY_STRING, "a", "(I)V"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ d l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar) {
            super(1);
            this.l = dVar;
        }

        public final void a(int i) {
            this.l.c("request_body_max_size_exceeded", i, 64000L);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "size", ResidentOffersDataFactory.EMPTY_STRING, "a", "(I)V"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ d l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar) {
            super(1);
            this.l = dVar;
        }

        public final void a(int i) {
            this.l.c("response_body_max_size_exceeded", i, 5000L);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public static final wi.b a(wi.b bVar, mj.a aVar, jj.b bVar2, d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aggregatedRules");
        Intrinsics.checkNotNullParameter(bVar2, "symmetricCryptor");
        Intrinsics.checkNotNullParameter(dVar, "telemetrySender");
        return wi.b.b(bVar, 0L, null, null, 0, 0L, 0L, b(bVar, aVar) ? bVar2.b(bVar.getRequestBody(), true, bVar.getRequestBodySize(), 64000L, new a(dVar)) : null, null, c(bVar, aVar) ? bVar2.b(bVar.getResponseBody(), true, bVar.getResponseBodySize(), 5000L, new b(dVar)) : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435135, null);
    }

    public static final boolean b(wi.b bVar, mj.a aVar) {
        byte[] requestBody;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aggregatedRules");
        if (aVar.getShouldCollectRequestBody() && (requestBody = bVar.getRequestBody()) != null) {
            if (!(requestBody.length == 0)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean c(wi.b bVar, mj.a aVar) {
        byte[] responseBody;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aggregatedRules");
        if (aVar.getShouldCollectResponseBody() && (responseBody = bVar.getResponseBody()) != null) {
            if (!(responseBody.length == 0)) {
                return true;
            }
        }
        return false;
    }
}
