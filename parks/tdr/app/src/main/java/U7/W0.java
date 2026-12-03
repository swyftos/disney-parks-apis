package U7;

import Pa.a;
import Pa.f;
import R7.g;
import java.util.Calendar;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ShowExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0017\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u0012\u001a\u00020\u000f*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "LPa/a;", "Ljava/util/Date;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;)LPa/a;", "conflictDateRange", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "LR7/g;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;)LR7/g;", "entryRequestResultType", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2;", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2;)LR7/g;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestTicketStatusInfo;", "", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestTicketStatusInfo;)Z", "isEnabled", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class W0 {
    public static final a<Date> a(EntryRequestFacilityStage entryRequestFacilityStage) {
        C1346t.f(entryRequestFacilityStage, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(entryRequestFacilityStage.cn());
        calendar.add(10, -1);
        Date time = calendar.getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(entryRequestFacilityStage.cn());
        calendar2.add(10, 1);
        Date time2 = calendar2.getTime();
        C1346t.c(time);
        C1346t.c(time2);
        return f.b(time, time2);
    }

    public static final g b(EntryRequestOfferResponseV2 entryRequestOfferResponseV2) {
        C1346t.f(entryRequestOfferResponseV2, "<this>");
        for (g gVar : g.values()) {
            if (C1346t.a(gVar.b(), entryRequestOfferResponseV2.bn())) {
                return gVar;
            }
        }
        return null;
    }

    public static final g c(EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2) {
        C1346t.f(entryRequestOfferHistoryV2, "<this>");
        for (g gVar : g.values()) {
            if (C1346t.a(gVar.b(), entryRequestOfferHistoryV2.jn())) {
                return gVar;
            }
        }
        return null;
    }

    public static final boolean d(EntryRequestTicketStatusInfo entryRequestTicketStatusInfo) {
        C1346t.f(entryRequestTicketStatusInfo, "<this>");
        return C1346t.a(entryRequestTicketStatusInfo.cn(), "0");
    }
}
