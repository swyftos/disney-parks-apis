package p070x8;

import A8.l0;
import D8.WinningEntryRequestDetail;
import Ka.a;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;
import p8.q;

/* JADX INFO: compiled from: WinningEntryRequestDetailActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lx8/r4;", "", "Lp8/q;", "ticketLogic", "<init>", "(Lp8/q;)V", "", "showId", "", "stageId", "areaId", "entryGroupId", "Lkotlin/Function0;", "Lw8/h;", "LD8/Q;", "b", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)LKa/a;", "a", "Lp8/q;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class r4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final q ticketLogic;

    public r4(q ticketLogic) {
        C1346t.f(ticketLogic, "ticketLogic");
        this.ticketLogic = ticketLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h c(r4 r4Var, long j, String str, String str2, String str3) {
        Object next;
        Iterator it = r4Var.ticketLogic.R().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            R7.h hVar = (R7.h) next;
            if (hVar.l() == j && C1346t.a(hVar.n(), str) && C1346t.a(hVar.b(), str2)) {
                if (C1346t.a(hVar.e(), str3)) {
                    break;
                }
            }
        }
        R7.h hVar2 = (R7.h) next;
        if (hVar2 == null) {
            hVar2 = new R7.h(0L, (String) null, (String) null, (String) null, (Entertainment) null, (String) null, (Date) null, (Date) null, (String) null, 0, 0, 0, (String) null, (List) null, (String) null, (String) null, (List) null, (String) null, (EntryRequestFacilityMaster) null, 524287, (C1338k) null);
        }
        return new h(new WinningEntryRequestDetail(hVar2), l0.UPDATE);
    }

    public final a<h<WinningEntryRequestDetail>> b(final long showId, final String stageId, final String areaId, final String entryGroupId) {
        C1346t.f(stageId, "stageId");
        C1346t.f(areaId, "areaId");
        C1346t.f(entryGroupId, "entryGroupId");
        return new a() { // from class: x8.q4
            @Override // Ka.a
            public final Object invoke() {
                return r4.c(this.a, showId, stageId, areaId, entryGroupId);
            }
        };
    }
}
