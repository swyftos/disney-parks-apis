package p311xa;

import O7.g;
import Pa.a;
import Pa.f;
import java.util.Calendar;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ShowExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0017\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u0012\u001a\u00020\u000f*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "LPa/a;", "Ljava/util/Date;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;)LPa/a;", "conflictDateRange", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "LO7/g;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;)LO7/g;", "entryRequestResultType", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2;", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2;)LO7/g;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestTicketStatusInfo;", "", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestTicketStatusInfo;)Z", "isEnabled", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class Y0 {
    public static final a<Date> a(EntryRequestFacilityStage entryRequestFacilityStage) {
        C4448t.f(entryRequestFacilityStage, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(entryRequestFacilityStage.In());
        calendar.add(10, -1);
        Date time = calendar.getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(entryRequestFacilityStage.In());
        calendar2.add(10, 1);
        Date time2 = calendar2.getTime();
        C4448t.c(time);
        C4448t.c(time2);
        return f.b(time, time2);
    }

    public static final g b(EntryRequestOfferResponseV2 entryRequestOfferResponseV2) {
        C4448t.f(entryRequestOfferResponseV2, "<this>");
        for (g gVar : g.values()) {
            if (C4448t.a(gVar.getValue(), entryRequestOfferResponseV2.Hn())) {
                return gVar;
            }
        }
        return null;
    }

    public static final g c(EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2) {
        C4448t.f(entryRequestOfferHistoryV2, "<this>");
        for (g gVar : g.values()) {
            if (C4448t.a(gVar.getValue(), entryRequestOfferHistoryV2.Pn())) {
                return gVar;
            }
        }
        return null;
    }

    public static final boolean d(EntryRequestTicketStatusInfo entryRequestTicketStatusInfo) {
        C4448t.f(entryRequestTicketStatusInfo, "<this>");
        return C4448t.a(entryRequestTicketStatusInfo.In(), "0");
    }
}
