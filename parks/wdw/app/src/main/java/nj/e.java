package nj;

import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lwi/b;", "Lmj/a;", "aggregatedRules", "Ljj/b;", "symmetricCryptor", "Lmj/d;", "telemetryBuilder", "a", "(Lwi/b;Lmj/a;Ljj/b;Lmj/d;)Lwi/b;", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class e {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "size", ResidentOffersDataFactory.EMPTY_STRING, "a", "(I)V"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ mj.d l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(mj.d dVar) {
            super(1);
            this.l = dVar;
        }

        public final void a(int i) {
            this.l.c("query_params_max_size_exceeded", i, AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final wi.b a(wi.b bVar, mj.a aVar, jj.b bVar2, mj.d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aggregatedRules");
        Intrinsics.checkNotNullParameter(bVar2, "symmetricCryptor");
        Intrinsics.checkNotNullParameter(dVar, "telemetryBuilder");
        Object objB = null;
        if (aVar.getShouldCollectQueryParams()) {
            byte[] queryParameters = bVar.getQueryParameters();
            byte[] queryParameters2 = bVar.getQueryParameters();
            objB = bVar2.b(queryParameters, true, queryParameters2 != null ? Integer.valueOf(queryParameters2.length) : null, Long.valueOf(AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME), new a(dVar));
        }
        return wi.b.b(bVar, 0L, null, null, 0, 0L, 0L, null, null, null, null, null, null, null, null, objB, null, null, null, null, null, null, null, null, null, null, null, null, null, 268419071, null);
    }
}
