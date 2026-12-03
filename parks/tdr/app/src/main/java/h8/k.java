package h8;

import D7.PremierAccessAuthorizeRequestV5;
import D7.PremierAccessAvailableFacilityRequestV2;
import D7.PremierAccessAvailableHoursRequest;
import D7.PremierAccessAvailablePerformanceRequest;
import D7.PremierAccessCheckoutAuthorizeRequest;
import D7.PremierAccessEntertainmentOfferRequest;
import D7.PremierAccessOfferRequest;
import D7.PremierAccessSelectionRequest;
import G7.PremierAccessAuthorizeResponseV4;
import G7.PremierAccessAvailableHoursAndOfferResponseV2;
import G7.PremierAccessAvailablePerformanceResponse;
import G7.PremierAccessCheckoutAuthorizeResponseV3;
import G7.PremierAccessEntertainmentOfferResponse;
import G7.PremierAccessFacilityResponseV4;
import G7.PremierAccessOfferResponseV2;
import G7.PremierAccessSelectionTimeResponse;
import O7.EnumC0719l;
import O7.N;
import io.realm.M;
import io.realm.RealmQuery;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationCtokenPremierAccessService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPremierAccessService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import retrofit2.Response;
import ya.p;
import za.G;

/* JADX INFO: compiled from: PremierAccessLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u0004\u0018\u00010\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J%\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\u0004\b+\u0010,J5\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b/\u00100J9\u00104\u001a&\u0012\f\u0012\n 3*\u0004\u0018\u00010202 3*\u0012\u0012\f\u0012\n 3*\u0004\u0018\u00010202\u0018\u000101012\u0006\u0010-\u001a\u00020\u0010¢\u0006\u0004\b4\u00105J\u0015\u00109\u001a\u0002082\u0006\u00107\u001a\u000206¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u000208¢\u0006\u0004\b=\u0010>J\u0015\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020<2\u0006\u0010;\u001a\u00020A¢\u0006\u0004\bD\u0010EJ\u001d\u0010G\u001a\u0004\u0018\u00010F2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u0004\u0018\u00010F2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\u0004\bJ\u0010HJ\u001b\u0010M\u001a\u00020<2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\b¢\u0006\u0004\bM\u0010NJ\u001b\u0010P\u001a\u00020<2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020K0\b¢\u0006\u0004\bP\u0010NJ+\u0010T\u001a\u00020S2\u0006\u0010)\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bT\u0010UJE\u0010Y\u001a\u00020X2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u00102\u0006\u0010W\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010R\u001a\u00020Q2\b\u0010-\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006_"}, d2 = {"Lh8/k;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService;", "ctokenPremierAccessService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService;", "authorizationCtokenPremierAccessService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "j", "()Ljava/util/List;", "Ljava/util/Date;", "targetDate", "f", "(Ljava/util/Date;)Ljava/util/List;", "", "entitlementIds", "g", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "Lh8/n;", "i", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2;", "entitlements", "LO7/l;", "facilityCategory", "Lh8/c;", "h", "(Ljava/util/List;LO7/l;)Ljava/util/List;", "LO7/N;", "parkType", "LD7/G;", "premierAccessAvailableFacilityRequest", "LG7/D;", "p", "(LO7/N;Ljava/lang/String;LD7/G;)LG7/D;", "facilityCode", "LG7/z;", "l", "(Ljava/lang/String;Ljava/util/List;)LG7/z;", "requestId", "LG7/E;", "s", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/String;)LG7/E;", "Lretrofit2/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "e", "(Ljava/lang/String;)Lretrofit2/Response;", "LD7/F;", "premierAccessAuthorizeRequest", "LG7/y;", "k", "(LD7/F;)LG7/y;", "response", "Lza/G;", "t", "(LG7/y;)V", "LD7/J;", "premierAccessCheckoutAuthorizeRequest", "LG7/B;", "n", "(LD7/J;)LG7/B;", "v", "(LG7/B;)V", "LG7/F;", "q", "(Ljava/util/List;)LG7/F;", "encryptTicketNoList", "r", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "times", "x", "(Ljava/util/List;)V", "selectionTimeList", "z", "", "childNum", "LG7/A;", "m", "(Ljava/lang/String;Ljava/util/List;I)LG7/A;", "showNumber", "locationId", "LG7/C;", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)LG7/C;", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CtokenPremierAccessService ctokenPremierAccessService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AuthorizationCtokenPremierAccessService authorizationCtokenPremierAccessService;

    @p042o7.a
    public k(CtokenPremierAccessService ctokenPremierAccessService, AuthorizationCtokenPremierAccessService authorizationCtokenPremierAccessService) {
        t.f(ctokenPremierAccessService, "ctokenPremierAccessService");
        t.f(authorizationCtokenPremierAccessService, "authorizationCtokenPremierAccessService");
        this.ctokenPremierAccessService = ctokenPremierAccessService;
        this.authorizationCtokenPremierAccessService = authorizationCtokenPremierAccessService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(List list, M m, M m2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PremierAccessSelectionTime premierAccessSelectionTime = (PremierAccessSelectionTime) it.next();
            PremierAccessSelectionTime premierAccessSelectionTime2 = (PremierAccessSelectionTime) m.x1(PremierAccessSelectionTime.class).t("ticketNo", premierAccessSelectionTime.eh()).x();
            if (premierAccessSelectionTime2 == null) {
                premierAccessSelectionTime2 = (PremierAccessSelectionTime) m.g1(PremierAccessSelectionTime.class);
            }
            premierAccessSelectionTime2.bn(premierAccessSelectionTime.Zm());
            premierAccessSelectionTime2.dn(premierAccessSelectionTime.an());
            premierAccessSelectionTime2.en(premierAccessSelectionTime.eh());
            premierAccessSelectionTime2.cn(premierAccessSelectionTime.z9());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(PremierAccessAuthorizeResponseV4 premierAccessAuthorizeResponseV4, M m) {
        PremierAccessContentV3 premierAccesses = premierAccessAuthorizeResponseV4.getPremierAccesses();
        if (premierAccesses != null) {
            m.r1(premierAccesses);
        }
        m.s1(premierAccessAuthorizeResponseV4.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(PremierAccessCheckoutAuthorizeResponseV3 b, M m) {
        PremierAccessContentV3 premierAccessContentV3A = b.getPremierAccesses();
        if (premierAccessContentV3A != null) {
            m.r1(premierAccessContentV3A);
        }
        m.s1(b.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(List list, M m) {
        m.x1(PremierAccessSelectionTime.class).w().a();
        m.u1(list);
    }

    public final Response<Void> e(String requestId) {
        t.f(requestId, "requestId");
        return this.ctokenPremierAccessService.cancelPremierAccessOffer(requestId).execute();
    }

    public final List<PremierAccessContentV3> f(Date targetDate) {
        t.f(targetDate, "targetDate");
        M mC = z0.a.c();
        try {
            List<PremierAccessContentV3> listW0 = mC.W0(mC.x1(PremierAccessContentV3.class).I("startDateTime", p.k(targetDate)).z("endDateTime", p.j(targetDate)).w());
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

    public final PremierAccessContentV3 g(List<String> entitlementIds) {
        t.f(entitlementIds, "entitlementIds");
        M mC = z0.a.c();
        try {
            PremierAccessContentV3 premierAccessContentV3 = (PremierAccessContentV3) mC.x1(PremierAccessContentV3.class).B("entitlements.entitlementId", (String[]) entitlementIds.toArray(new String[0])).x();
            PremierAccessContentV3 premierAccessContentV4 = premierAccessContentV3 != null ? (PremierAccessContentV3) mC.U0(premierAccessContentV3) : null;
            Ia.b.a(mC, (Throwable) null);
            return premierAccessContentV4;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<PremierAccessEntitlementInfo> h(List<? extends PremierAccessEntitlementV2> entitlements, EnumC0719l facilityCategory) {
        Date dateZ9;
        t.f(entitlements, "entitlements");
        t.f(facilityCategory, "facilityCategory");
        if (entitlements.isEmpty()) {
            return q.k();
        }
        ArrayList arrayList = new ArrayList();
        Date date = new Date();
        M mC = z0.a.c();
        try {
            Iterator<T> it = entitlements.iterator();
            while (true) {
                Date dateZ10 = null;
                if (!it.hasNext()) {
                    G g = G.a;
                    Ia.b.a(mC, (Throwable) null);
                    return arrayList;
                }
                PremierAccessEntitlementV2 premierAccessEntitlementV2 = (PremierAccessEntitlementV2) it.next();
                PremierAccessSelectionTime premierAccessSelectionTime = (PremierAccessSelectionTime) mC.x1(PremierAccessSelectionTime.class).t("ticketNo", premierAccessEntitlementV2.getTicketNo()).t("facilityCategoryValue", facilityCategory.getValue()).z("nextSelectionTime", new Date()).x();
                PremierAccessEntitlementInfo.Companion aVar = PremierAccessEntitlementInfo.INSTANCE;
                if (premierAccessSelectionTime != null && (dateZ9 = premierAccessSelectionTime.z9()) != null && dateZ9.after(date)) {
                    dateZ10 = premierAccessSelectionTime.z9();
                }
                arrayList.add(aVar.a(premierAccessEntitlementV2, facilityCategory, false, dateZ10));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<PremierAccessTicket> i(List<? extends TicketGroupTicketV3> tickets, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type) {
        t.f(tickets, "tickets");
        t.f(type, "type");
        M mC = z0.a.c();
        try {
            ArrayList arrayList = new ArrayList(q.v(tickets, 10));
            Iterator<T> it = tickets.iterator();
            while (true) {
                String strEh = null;
                if (!it.hasNext()) {
                    Ia.b.a(mC, (Throwable) null);
                    return arrayList;
                }
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
                EnumC0719l enumC0719lA = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f.a(type);
                RealmQuery realmQueryX1 = mC.x1(PremierAccessSelectionTime.class);
                TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
                if (ticketInfoV7Bn != null) {
                    strEh = ticketInfoV7Bn.eh();
                }
                arrayList.add(new PremierAccessTicket(ticketGroupTicketV3, (PremierAccessSelectionTime) realmQueryX1.t("ticketNo", strEh).t("facilityCategoryValue", enumC0719lA.getValue()).x()));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<PremierAccessContentV3> j() {
        return f(new Date());
    }

    public final PremierAccessAuthorizeResponseV4 k(PremierAccessAuthorizeRequestV5 premierAccessAuthorizeRequest) throws ServerErrorException {
        t.f(premierAccessAuthorizeRequest, "premierAccessAuthorizeRequest");
        PremierAccessAuthorizeResponseV4 premierAccessAuthorizeResponseV4 = (PremierAccessAuthorizeResponseV4) this.authorizationCtokenPremierAccessService.requestPremierAccessAuthorized(premierAccessAuthorizeRequest).execute().body();
        if (premierAccessAuthorizeResponseV4 != null) {
            return premierAccessAuthorizeResponseV4;
        }
        throw new ServerErrorException();
    }

    public final PremierAccessAvailableHoursAndOfferResponseV2 l(String facilityCode, List<? extends TicketGroupTicketV3> tickets) throws ServerErrorException {
        t.f(facilityCode, "facilityCode");
        t.f(tickets, "tickets");
        ArrayList arrayList = new ArrayList(q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
        }
        PremierAccessAvailableHoursAndOfferResponseV2 premierAccessAvailableHoursAndOfferResponseV2 = (PremierAccessAvailableHoursAndOfferResponseV2) this.ctokenPremierAccessService.requestPremierAccessAvailableHoursAndOffer(new PremierAccessAvailableHoursRequest(facilityCode, arrayList)).execute().body();
        if (premierAccessAvailableHoursAndOfferResponseV2 != null) {
            return premierAccessAvailableHoursAndOfferResponseV2;
        }
        throw new ServerErrorException();
    }

    public final PremierAccessAvailablePerformanceResponse m(String facilityCode, List<? extends TicketGroupTicketV3> tickets, int childNum) throws ServerErrorException {
        t.f(facilityCode, "facilityCode");
        t.f(tickets, "tickets");
        ArrayList arrayList = new ArrayList(q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
        }
        PremierAccessAvailablePerformanceResponse premierAccessAvailablePerformanceResponse = (PremierAccessAvailablePerformanceResponse) this.ctokenPremierAccessService.requestPremierAccessAvailablePerformance(new PremierAccessAvailablePerformanceRequest(facilityCode, arrayList, childNum)).execute().body();
        if (premierAccessAvailablePerformanceResponse != null) {
            return premierAccessAvailablePerformanceResponse;
        }
        throw new ServerErrorException();
    }

    public final PremierAccessCheckoutAuthorizeResponseV3 n(PremierAccessCheckoutAuthorizeRequest premierAccessCheckoutAuthorizeRequest) throws ServerErrorException {
        t.f(premierAccessCheckoutAuthorizeRequest, "premierAccessCheckoutAuthorizeRequest");
        PremierAccessCheckoutAuthorizeResponseV3 b = (PremierAccessCheckoutAuthorizeResponseV3) this.ctokenPremierAccessService.requestPremierAccessCheckoutAuthorized(premierAccessCheckoutAuthorizeRequest).execute().body();
        if (b != null) {
            return b;
        }
        throw new ServerErrorException();
    }

    public final PremierAccessEntertainmentOfferResponse o(String facilityCode, String showNumber, String locationId, List<? extends TicketGroupTicketV3> tickets, int childNum, String requestId) throws ServerErrorException {
        t.f(facilityCode, "facilityCode");
        t.f(showNumber, "showNumber");
        t.f(locationId, "locationId");
        t.f(tickets, "tickets");
        ArrayList arrayList = new ArrayList(q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
        }
        PremierAccessEntertainmentOfferResponse premierAccessEntertainmentOfferResponse = (PremierAccessEntertainmentOfferResponse) this.ctokenPremierAccessService.requestPremierAccessEntertainmentOffer(new PremierAccessEntertainmentOfferRequest(facilityCode, showNumber, locationId, arrayList, childNum, requestId)).execute().body();
        if (premierAccessEntertainmentOfferResponse != null) {
            return premierAccessEntertainmentOfferResponse;
        }
        throw new ServerErrorException();
    }

    public final PremierAccessFacilityResponseV4 p(N parkType, String facilityCategory, PremierAccessAvailableFacilityRequestV2 premierAccessAvailableFacilityRequest) throws ServerErrorException {
        t.f(parkType, "parkType");
        t.f(facilityCategory, "facilityCategory");
        t.f(premierAccessAvailableFacilityRequest, "premierAccessAvailableFacilityRequest");
        PremierAccessFacilityResponseV4 premierAccessFacilityResponseV4 = (PremierAccessFacilityResponseV4) this.ctokenPremierAccessService.requestPremierAccessFacilities(parkType, facilityCategory, premierAccessAvailableFacilityRequest).execute().body();
        if (premierAccessFacilityResponseV4 != null) {
            return premierAccessFacilityResponseV4;
        }
        throw new ServerErrorException();
    }

    public final PremierAccessSelectionTimeResponse q(List<? extends TicketGroupTicketV3> tickets) {
        t.f(tickets, "tickets");
        if ((!tickets.isEmpty() ? tickets : null) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
        }
        return r(arrayList);
    }

    public final PremierAccessSelectionTimeResponse r(List<String> encryptTicketNoList) {
        t.f(encryptTicketNoList, "encryptTicketNoList");
        if ((!encryptTicketNoList.isEmpty() ? encryptTicketNoList : null) != null) {
            return (PremierAccessSelectionTimeResponse) this.ctokenPremierAccessService.requestTicketNextSelectionTime(new PremierAccessSelectionRequest(encryptTicketNoList)).execute().body();
        }
        return null;
    }

    public final PremierAccessOfferResponseV2 s(String facilityCode, List<? extends TicketGroupTicketV3> tickets, Date targetDate, String requestId) throws ServerErrorException {
        t.f(facilityCode, "facilityCode");
        t.f(tickets, "tickets");
        t.f(targetDate, "targetDate");
        ArrayList arrayList = new ArrayList(q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
        }
        PremierAccessOfferResponseV2 premierAccessOfferResponseV2 = (PremierAccessOfferResponseV2) this.ctokenPremierAccessService.requestPremierAccessOffer(new PremierAccessOfferRequest(facilityCode, arrayList, targetDate, requestId)).execute().body();
        if (premierAccessOfferResponseV2 != null) {
            return premierAccessOfferResponseV2;
        }
        throw new ServerErrorException();
    }

    public final void t(final PremierAccessAuthorizeResponseV4 response) {
        t.f(response, "response");
        M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: h8.g
                @Override // io.realm.M.a
                public final void a(M m) {
                    k.u(response, m);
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

    public final void v(final PremierAccessCheckoutAuthorizeResponseV3 response) {
        t.f(response, "response");
        M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: h8.h
                @Override // io.realm.M.a
                public final void a(M m) {
                    k.w(response, m);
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

    public final void x(final List<? extends PremierAccessSelectionTime> times) {
        t.f(times, "times");
        M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: h8.j
                @Override // io.realm.M.a
                public final void a(M m) {
                    k.y(times, m);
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

    public final void z(final List<? extends PremierAccessSelectionTime> selectionTimeList) {
        t.f(selectionTimeList, "selectionTimeList");
        if (selectionTimeList.isEmpty()) {
            return;
        }
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: h8.i
                @Override // io.realm.M.a
                public final void a(M m) {
                    k.A(selectionTimeList, mC, m);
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
