package R7;

import G7.C0169d;
import io.realm.C1508f0;
import io.realm.M;
import io.realm.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenEntryRequestFacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryPrepareService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryRequestService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenShowEntryUnprepareService;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: EntryRequestLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"LR7/e;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;", "showEntryPrepareService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;", "showEntryRequestService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;", "showEntryUnprepareService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "entryRequestFacilitiesService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;)V", "", "showId", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "g", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferPreparationResponse;", "h", "()Ljava/util/List;", "LG7/d;", "response", "Lza/G;", "n", "(LG7/d;)V", "l", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferPreparationResponse;)V", "d", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;", "i", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;", "j", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;", "k", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "f", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CtokenShowEntryPrepareService showEntryPrepareService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CtokenShowEntryRequestService showEntryRequestService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CtokenShowEntryUnprepareService showEntryUnprepareService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CtokenEntryRequestFacilitiesService entryRequestFacilitiesService;

    @p042o7.a
    public e(CtokenShowEntryPrepareService ctokenShowEntryPrepareService, CtokenShowEntryRequestService ctokenShowEntryRequestService, CtokenShowEntryUnprepareService ctokenShowEntryUnprepareService, CtokenEntryRequestFacilitiesService ctokenEntryRequestFacilitiesService) {
        t.f(ctokenShowEntryPrepareService, "showEntryPrepareService");
        t.f(ctokenShowEntryRequestService, "showEntryRequestService");
        t.f(ctokenShowEntryUnprepareService, "showEntryUnprepareService");
        t.f(ctokenEntryRequestFacilitiesService, "entryRequestFacilitiesService");
        this.showEntryPrepareService = ctokenShowEntryPrepareService;
        this.showEntryRequestService = ctokenShowEntryRequestService;
        this.showEntryUnprepareService = ctokenShowEntryUnprepareService;
        this.entryRequestFacilitiesService = ctokenEntryRequestFacilitiesService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(M m, EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse, M m2) {
        EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse2 = (EntryRequestOfferPreparationResponse) m.x1(EntryRequestOfferPreparationResponse.class).t("offerId", entryRequestOfferPreparationResponse.Zm()).x();
        if (entryRequestOfferPreparationResponse2 != null) {
            entryRequestOfferPreparationResponse2.an().n();
            entryRequestOfferPreparationResponse2.Tm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M m, EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse, M m2) {
        m.r1(entryRequestOfferPreparationResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(C0169d c0169d, M m, M m2) {
        Object next;
        W<EntertainmentOperatingV7> wCn;
        ArrayList arrayList = new ArrayList();
        Iterator<EntryRequestFacilityV2> it = c0169d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Entertainment entertainmentFn = it.next().fn();
            Long lValueOf = entertainmentFn != null ? Long.valueOf(entertainmentFn.getId()) : null;
            if (lValueOf != null) {
                arrayList.add(lValueOf);
            }
        }
        List listW0 = m.W0(m.x1(Entertainment.class).A("id", (Long[]) arrayList.toArray(new Long[0])).w());
        m.x1(EntryRequestAreaInfo.class).w().a();
        m.x1(EntryRequestFacilityStage.class).w().a();
        C1508f0<EntryRequestFacilityV2> c1508f0W = m.x1(EntryRequestFacilityV2.class).w();
        t.c(c1508f0W);
        for (EntryRequestFacilityV2 entryRequestFacilityV2 : c1508f0W) {
            entryRequestFacilityV2.kn().n();
            W<EntryRequestSeatTypeInfo> wLn = entryRequestFacilityV2.ln();
            Iterator<EntryRequestSeatTypeInfo> it2 = wLn.iterator();
            while (it2.hasNext()) {
                it2.next().cn().n();
            }
            wLn.n();
            Entertainment entertainmentFn2 = entryRequestFacilityV2.fn();
            if (entertainmentFn2 != null) {
                entertainmentFn2.Hm().n();
                entertainmentFn2.getFilters().n();
                entertainmentFn2.rn().n();
                EntertainmentConditionV7 entertainmentConditionV7An = entertainmentFn2.an();
                if (entertainmentConditionV7An != null && (wCn = entertainmentConditionV7An.cn()) != null) {
                    wCn.n();
                }
                EntertainmentSchedule entertainmentScheduleNn = entertainmentFn2.nn();
                if (entertainmentScheduleNn != null) {
                    entertainmentScheduleNn.Zm().n();
                    entertainmentScheduleNn.cn().n();
                }
            }
            ServiceSpot serviceSpotGn = entryRequestFacilityV2.gn();
            if (serviceSpotGn != null) {
                serviceSpotGn.Hm().n();
                serviceSpotGn.getFilters().n();
            }
        }
        c1508f0W.a();
        Iterator<EntryRequestFacilityV2> it3 = c0169d.iterator();
        while (it3.hasNext()) {
            Entertainment entertainmentFn3 = it3.next().fn();
            if (entertainmentFn3 != null) {
                t.c(listW0);
                Iterator it4 = listW0.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (((Entertainment) next).getId() != entertainmentFn3.getId());
                Entertainment entertainment = (Entertainment) next;
                entertainmentFn3.sn(entertainment != null ? entertainment.an() : null);
                entertainmentFn3.tn(entertainment != null ? entertainment.nn() : null);
            }
        }
        m.u1(c0169d);
    }

    public final void d(final EntryRequestOfferPreparationResponse response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: R7.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    e.e(mC, response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final CtokenEntryRequestFacilitiesService getEntryRequestFacilitiesService() {
        return this.entryRequestFacilitiesService;
    }

    public final EntryRequestFacilityV2 g(long showId) {
        M mC = z0.a.c();
        try {
            EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) mC.x1(EntryRequestFacilityV2.class).s("showId", Long.valueOf(showId)).x();
            EntryRequestFacilityV2 entryRequestFacilityV3 = entryRequestFacilityV2 != null ? (EntryRequestFacilityV2) mC.U0(entryRequestFacilityV2) : null;
            Ia.b.a(mC, (Throwable) null);
            return entryRequestFacilityV3;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<EntryRequestOfferPreparationResponse> h() {
        M mC = z0.a.c();
        try {
            List<EntryRequestOfferPreparationResponse> listW0 = mC.W0(mC.x1(EntryRequestOfferPreparationResponse.class).w());
            Ia.b.a(mC, (Throwable) null);
            t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final CtokenShowEntryPrepareService getShowEntryPrepareService() {
        return this.showEntryPrepareService;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final CtokenShowEntryRequestService getShowEntryRequestService() {
        return this.showEntryRequestService;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final CtokenShowEntryUnprepareService getShowEntryUnprepareService() {
        return this.showEntryUnprepareService;
    }

    public final void l(final EntryRequestOfferPreparationResponse response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: R7.b
                @Override // io.realm.M.a
                public final void a(M m) {
                    e.m(mC, response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void n(final C0169d response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: R7.c
                @Override // io.realm.M.a
                public final void a(M m) {
                    e.o(response, mC, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }
}
