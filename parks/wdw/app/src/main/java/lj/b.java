package lj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Llj/b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "T", ResidentOffersDataFactory.EMPTY_STRING, "collectionEnabled", "any", "b", "(Ljava/lang/Boolean;Ljava/lang/Object;)Ljava/lang/Object;", "Lwi/b;", "rawEvent", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;", "conf", "a", "(Lwi/b;Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;)Lwi/b;", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {
    private final <T> T b(Boolean collectionEnabled, T any) {
        if (Intrinsics.areEqual(collectionEnabled, Boolean.TRUE)) {
            return any;
        }
        return null;
    }

    @NotNull
    public final wi.b a(wi.b rawEvent, JsonConfig.ApiErrors conf) {
        byte[] bArrB;
        byte[] bArrB2;
        Intrinsics.checkNotNullParameter(rawEvent, "rawEvent");
        String url = rawEvent.getUrl();
        byte[] bArr = (byte[]) b(conf != null ? Boolean.valueOf(conf.getCollectRequestBody()) : null, rawEvent.getRequestBody());
        byte[] bArr2 = (byte[]) b(conf != null ? Boolean.valueOf(conf.getCollectResponseBody()) : null, rawEvent.getResponseBody());
        Boolean boolValueOf = conf != null ? Boolean.valueOf(conf.getCollectStandardHeaders()) : null;
        Map<String, String> mapS = rawEvent.s();
        Map map = (Map) b(boolValueOf, mapS != null ? rj.a.c(mapS, ij.a.a.c()) : null);
        Boolean boolValueOf2 = conf != null ? Boolean.valueOf(conf.getCollectStandardHeaders()) : null;
        Map<String, String> mapX = rawEvent.x();
        Map map2 = (Map) b(boolValueOf2, mapX != null ? rj.a.c(mapX, ij.a.a.c()) : null);
        List<String> listF = conf != null ? conf.f() : null;
        Boolean boolValueOf3 = Boolean.valueOf(!(listF == null || listF.isEmpty()));
        Map<String, String> mapS2 = rawEvent.s();
        if (mapS2 != null) {
            bArrB = rj.a.b(mapS2, conf != null ? conf.f() : null);
        } else {
            bArrB = null;
        }
        byte[] bArr3 = (byte[]) b(boolValueOf3, bArrB);
        List<String> listF2 = conf != null ? conf.f() : null;
        Boolean boolValueOf4 = Boolean.valueOf(!(listF2 == null || listF2.isEmpty()));
        Map<String, String> mapX2 = rawEvent.x();
        if (mapX2 != null) {
            bArrB2 = rj.a.b(mapX2, conf != null ? conf.f() : null);
        } else {
            bArrB2 = null;
        }
        return wi.b.b(rawEvent, 0L, null, url, 0, 0L, 0L, bArr, null, bArr2, null, map, map2, bArr3, (byte[]) b(boolValueOf4, bArrB2), (byte[]) b(conf != null ? Boolean.valueOf(conf.getCollectQueryParams()) : null, rawEvent.getQueryParameters()), null, null, null, null, null, null, null, null, null, null, null, null, null, 268403387, null);
    }
}
