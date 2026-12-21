package O7;

import D7.C0775d;
import io.realm.C3483f0;
import io.realm.M;
import io.realm.W;
import java.io.IOException;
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
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: EntryRequestLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"LO7/e;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;", "showEntryPrepareService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;", "showEntryRequestService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;", "showEntryUnprepareService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "entryRequestFacilitiesService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;)V", "", "showId", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "g", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferPreparationResponse;", "h", "()Ljava/util/List;", "LD7/d;", "response", "Lza/G;", "n", "(LD7/d;)V", "l", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferPreparationResponse;)V", "d", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;", "i", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;", "j", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;", "k", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "f", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CtokenShowEntryPrepareService showEntryPrepareService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CtokenShowEntryRequestService showEntryRequestService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CtokenShowEntryUnprepareService showEntryUnprepareService;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final CtokenEntryRequestFacilitiesService entryRequestFacilitiesService;

    @p139k7.a
    public e(CtokenShowEntryPrepareService showEntryPrepareService, CtokenShowEntryRequestService showEntryRequestService, CtokenShowEntryUnprepareService showEntryUnprepareService, CtokenEntryRequestFacilitiesService entryRequestFacilitiesService) {
        C4448t.f(showEntryPrepareService, "showEntryPrepareService");
        C4448t.f(showEntryRequestService, "showEntryRequestService");
        C4448t.f(showEntryUnprepareService, "showEntryUnprepareService");
        C4448t.f(entryRequestFacilitiesService, "entryRequestFacilitiesService");
        this.showEntryPrepareService = showEntryPrepareService;
        this.showEntryRequestService = showEntryRequestService;
        this.showEntryUnprepareService = showEntryUnprepareService;
        this.entryRequestFacilitiesService = entryRequestFacilitiesService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(M m10, EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse, M m11) {
        EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse2 = (EntryRequestOfferPreparationResponse) m10.x1(EntryRequestOfferPreparationResponse.class).t("offerId", entryRequestOfferPreparationResponse.Fn()).x();
        if (entryRequestOfferPreparationResponse2 != null) {
            entryRequestOfferPreparationResponse2.Gn().n();
            entryRequestOfferPreparationResponse2.zn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M m10, EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse, M m11) {
        m10.r1(entryRequestOfferPreparationResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(C0775d c0775d, M m10, M m11) {
        Object next;
        W<EntertainmentOperatingV7> wIn;
        ArrayList arrayList = new ArrayList();
        Iterator<EntryRequestFacilityV2> it = c0775d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Entertainment entertainmentLn = it.next().Ln();
            Long lValueOf = entertainmentLn != null ? Long.valueOf(entertainmentLn.getId()) : null;
            if (lValueOf != null) {
                arrayList.add(lValueOf);
            }
        }
        List listW0 = m10.W0(m10.x1(Entertainment.class).A("id", (Long[]) arrayList.toArray(new Long[0])).w());
        m10.x1(EntryRequestAreaInfo.class).w().a();
        m10.x1(EntryRequestFacilityStage.class).w().a();
        C3483f0<EntryRequestFacilityV2> c3483f0W = m10.x1(EntryRequestFacilityV2.class).w();
        C4448t.c(c3483f0W);
        for (EntryRequestFacilityV2 entryRequestFacilityV2 : c3483f0W) {
            entryRequestFacilityV2.Qn().n();
            W<EntryRequestSeatTypeInfo> wRn = entryRequestFacilityV2.Rn();
            Iterator<EntryRequestSeatTypeInfo> it2 = wRn.iterator();
            while (it2.hasNext()) {
                it2.next().In().n();
            }
            wRn.n();
            Entertainment entertainmentLn2 = entryRequestFacilityV2.Ln();
            if (entertainmentLn2 != null) {
                entertainmentLn2.mn().n();
                entertainmentLn2.getFilters().n();
                entertainmentLn2.Xn().n();
                EntertainmentConditionV7 entertainmentConditionV7Gn = entertainmentLn2.Gn();
                if (entertainmentConditionV7Gn != null && (wIn = entertainmentConditionV7Gn.In()) != null) {
                    wIn.n();
                }
                EntertainmentSchedule entertainmentScheduleTn = entertainmentLn2.Tn();
                if (entertainmentScheduleTn != null) {
                    entertainmentScheduleTn.Fn().n();
                    entertainmentScheduleTn.In().n();
                }
            }
            ServiceSpot serviceSpotMn = entryRequestFacilityV2.Mn();
            if (serviceSpotMn != null) {
                serviceSpotMn.mn().n();
                serviceSpotMn.getFilters().n();
            }
        }
        c3483f0W.a();
        Iterator<EntryRequestFacilityV2> it3 = c0775d.iterator();
        while (it3.hasNext()) {
            Entertainment entertainmentLn3 = it3.next().Ln();
            if (entertainmentLn3 != null) {
                C4448t.c(listW0);
                Iterator it4 = listW0.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (((Entertainment) next).getId() != entertainmentLn3.getId());
                Entertainment entertainment = (Entertainment) next;
                entertainmentLn3.Yn(entertainment != null ? entertainment.Gn() : null);
                entertainmentLn3.Zn(entertainment != null ? entertainment.Tn() : null);
            }
        }
        m10.u1(c0775d);
    }

    public final void d(final EntryRequestOfferPreparationResponse response) {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: O7.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    e.e(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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
        M mC = B0.f46809a.c();
        try {
            EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) mC.x1(EntryRequestFacilityV2.class).s("showId", Long.valueOf(showId)).x();
            EntryRequestFacilityV2 entryRequestFacilityV3 = entryRequestFacilityV2 != null ? (EntryRequestFacilityV2) mC.N0(entryRequestFacilityV2) : null;
            Ia.b.a(mC, null);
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

    public final List<EntryRequestOfferPreparationResponse> h() throws IOException {
        M mC = B0.f46809a.c();
        try {
            List<EntryRequestOfferPreparationResponse> listW0 = mC.W0(mC.x1(EntryRequestOfferPreparationResponse.class).w());
            Ia.b.a(mC, null);
            C4448t.e(listW0, "use(...)");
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

    public final void l(final EntryRequestOfferPreparationResponse response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: O7.b
                @Override // io.realm.M.a
                public final void a(M m10) {
                    e.m(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void n(final C0775d response) {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: O7.c
                @Override // io.realm.M.a
                public final void a(M m10) {
                    e.o(response, mC, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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
