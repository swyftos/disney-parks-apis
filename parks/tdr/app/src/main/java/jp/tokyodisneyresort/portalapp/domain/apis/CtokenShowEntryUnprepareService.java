package jp.tokyodisneyresort.portalapp.domain.apis;

import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.Path;

/* JADX INFO: compiled from: CtokenShowEntryUnprepareService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;", "", "delete", "Lretrofit2/Call;", "Ljava/lang/Void;", "offerId", "", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenShowEntryUnprepareService {
    @DELETE("rest/v2/entry-request/offers/{offerId}")
    Call<Void> delete(@Path("offerId") String offerId);
}
