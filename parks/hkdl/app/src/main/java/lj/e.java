package lj;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lui/b;", "Lkj/a;", "aggregatedRules", "Lhj/b;", "symmetricCryptor", "Lkj/d;", "telemetryBuilder", "a", "(Lui/b;Lkj/a;Lhj/b;Lkj/d;)Lui/b;", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class e {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "a", "(I)V"}, k = 3, mv = {1, 8, 0})
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ kj.d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kj.d dVar) {
            super(1);
            this.a = dVar;
        }

        public final void a(int i) {
            this.a.c("query_params_max_size_exceeded", i, 2000L);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ui.b a(ui.b bVar, kj.a aVar, hj.b bVar2, kj.d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aggregatedRules");
        Intrinsics.checkNotNullParameter(bVar2, "symmetricCryptor");
        Intrinsics.checkNotNullParameter(dVar, "telemetryBuilder");
        Object objB = null;
        if (aVar.getShouldCollectQueryParams()) {
            byte[] queryParameters = bVar.getQueryParameters();
            byte[] queryParameters2 = bVar.getQueryParameters();
            objB = bVar2.b(queryParameters, true, queryParameters2 != null ? Integer.valueOf(queryParameters2.length) : null, 2000L, new a(dVar));
        }
        return ui.b.b(bVar, 0L, null, null, 0, 0L, 0L, null, null, null, null, null, null, null, null, objB, null, null, null, null, null, null, null, null, null, null, null, null, null, 268419071, null);
    }
}
