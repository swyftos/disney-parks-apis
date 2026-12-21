package p088g8;

import A7.PremierAccessAuthorizeRequestV5;
import A7.PremierAccessAvailableFacilityRequestV2;
import A7.PremierAccessAvailableHoursRequest;
import A7.PremierAccessAvailablePerformanceRequest;
import A7.PremierAccessCheckoutAuthorizeRequest;
import A7.PremierAccessEntertainmentOfferRequest;
import A7.PremierAccessOfferRequest;
import A7.PremierAccessSelectionRequest;
import D7.PremierAccessAuthorizeResponseV4;
import D7.PremierAccessAvailableHoursAndOfferResponseV2;
import D7.PremierAccessAvailablePerformanceResponse;
import D7.PremierAccessCheckoutAuthorizeResponseV3;
import D7.PremierAccessEntertainmentOfferResponse;
import D7.PremierAccessFacilityResponseV4;
import D7.PremierAccessOfferResponseV2;
import D7.PremierAccessSelectionTimeResponse;
import Ia.b;
import L7.EnumC1451l;
import L7.N;
import io.realm.M;
import io.realm.RealmQuery;
import java.io.IOException;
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
import jp.tokyodisneyresort.portalapp.utils.B0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5737p;
import p337za.G;
import retrofit2.Response;

/* JADX INFO: compiled from: PremierAccessLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u0004\u0018\u00010\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J%\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\u0004\b+\u0010,J5\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b/\u00100J9\u00104\u001a&\u0012\f\u0012\n 3*\u0004\u0018\u00010202 3*\u0012\u0012\f\u0012\n 3*\u0004\u0018\u00010202\u0018\u000101012\u0006\u0010-\u001a\u00020\u0010¢\u0006\u0004\b4\u00105J\u0015\u00109\u001a\u0002082\u0006\u00107\u001a\u000206¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u000208¢\u0006\u0004\b=\u0010>J\u0015\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020<2\u0006\u0010;\u001a\u00020A¢\u0006\u0004\bD\u0010EJ\u001d\u0010G\u001a\u0004\u0018\u00010F2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u0004\u0018\u00010F2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\u0004\bJ\u0010HJ\u001b\u0010M\u001a\u00020<2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\b¢\u0006\u0004\bM\u0010NJ\u001b\u0010P\u001a\u00020<2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020K0\b¢\u0006\u0004\bP\u0010NJ+\u0010T\u001a\u00020S2\u0006\u0010)\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bT\u0010UJE\u0010Y\u001a\u00020X2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u00102\u0006\u0010W\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010R\u001a\u00020Q2\b\u0010-\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006_"}, d2 = {"Lg8/k;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService;", "ctokenPremierAccessService", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService;", "authorizationCtokenPremierAccessService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService;Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "j", "()Ljava/util/List;", "Ljava/util/Date;", "targetDate", "f", "(Ljava/util/Date;)Ljava/util/List;", "", "entitlementIds", "g", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "Lg8/n;", "i", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2;", "entitlements", "LL7/l;", "facilityCategory", "Lg8/c;", "h", "(Ljava/util/List;LL7/l;)Ljava/util/List;", "LL7/N;", "parkType", "LA7/G;", "premierAccessAvailableFacilityRequest", "LD7/D;", "p", "(LL7/N;Ljava/lang/String;LA7/G;)LD7/D;", "facilityCode", "LD7/z;", "l", "(Ljava/lang/String;Ljava/util/List;)LD7/z;", "requestId", "LD7/E;", "s", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/String;)LD7/E;", "Lretrofit2/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "e", "(Ljava/lang/String;)Lretrofit2/Response;", "LA7/F;", "premierAccessAuthorizeRequest", "LD7/y;", "k", "(LA7/F;)LD7/y;", "response", "Lza/G;", "t", "(LD7/y;)V", "LA7/J;", "premierAccessCheckoutAuthorizeRequest", "LD7/B;", "n", "(LA7/J;)LD7/B;", "v", "(LD7/B;)V", "LD7/F;", "q", "(Ljava/util/List;)LD7/F;", "encryptTicketNoList", "r", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "times", "x", "(Ljava/util/List;)V", "selectionTimeList", "z", "", "childNum", "LD7/A;", "m", "(Ljava/lang/String;Ljava/util/List;I)LD7/A;", "showNumber", "locationId", "LD7/C;", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)LD7/C;", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CtokenPremierAccessService ctokenPremierAccessService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AuthorizationCtokenPremierAccessService authorizationCtokenPremierAccessService;

    @a
    public k(CtokenPremierAccessService ctokenPremierAccessService, AuthorizationCtokenPremierAccessService authorizationCtokenPremierAccessService) {
        C4448t.f(ctokenPremierAccessService, "ctokenPremierAccessService");
        C4448t.f(authorizationCtokenPremierAccessService, "authorizationCtokenPremierAccessService");
        this.ctokenPremierAccessService = ctokenPremierAccessService;
        this.authorizationCtokenPremierAccessService = authorizationCtokenPremierAccessService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(List list, M m10, M m11) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PremierAccessSelectionTime premierAccessSelectionTime = (PremierAccessSelectionTime) it.next();
            PremierAccessSelectionTime premierAccessSelectionTime2 = (PremierAccessSelectionTime) m10.x1(PremierAccessSelectionTime.class).t("ticketNo", premierAccessSelectionTime.zh()).x();
            if (premierAccessSelectionTime2 == null) {
                premierAccessSelectionTime2 = (PremierAccessSelectionTime) m10.g1(PremierAccessSelectionTime.class);
            }
            premierAccessSelectionTime2.Hn(premierAccessSelectionTime.Fn());
            premierAccessSelectionTime2.Jn(premierAccessSelectionTime.Gn());
            premierAccessSelectionTime2.Kn(premierAccessSelectionTime.zh());
            premierAccessSelectionTime2.In(premierAccessSelectionTime.G9());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(PremierAccessAuthorizeResponseV4 premierAccessAuthorizeResponseV4, M m10) {
        PremierAccessContentV3 premierAccesses = premierAccessAuthorizeResponseV4.getPremierAccesses();
        if (premierAccesses != null) {
            m10.r1(premierAccesses);
        }
        m10.s1(premierAccessAuthorizeResponseV4.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(PremierAccessCheckoutAuthorizeResponseV3 b10, M m10) {
        PremierAccessContentV3 premierAccessContentV3A = b10.getPremierAccesses();
        if (premierAccessContentV3A != null) {
            m10.r1(premierAccessContentV3A);
        }
        m10.s1(b10.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(List list, M m10) {
        m10.x1(PremierAccessSelectionTime.class).w().a();
        m10.u1(list);
    }

    public final Response<Void> e(String requestId) {
        C4448t.f(requestId, "requestId");
        return this.ctokenPremierAccessService.cancelPremierAccessOffer(requestId).execute();
    }

    public final List<PremierAccessContentV3> f(Date targetDate) throws IOException {
        C4448t.f(targetDate, "targetDate");
        M mC = B0.f46809a.c();
        try {
            List<PremierAccessContentV3> listW0 = mC.W0(mC.x1(PremierAccessContentV3.class).I("startDateTime", C5737p.k(targetDate)).z("endDateTime", C5737p.j(targetDate)).w());
            b.a(mC, null);
            C4448t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final PremierAccessContentV3 g(List<String> entitlementIds) throws IOException {
        C4448t.f(entitlementIds, "entitlementIds");
        M mC = B0.f46809a.c();
        try {
            PremierAccessContentV3 premierAccessContentV3 = (PremierAccessContentV3) mC.x1(PremierAccessContentV3.class).B("entitlements.entitlementId", (String[]) entitlementIds.toArray(new String[0])).x();
            PremierAccessContentV3 premierAccessContentV4 = premierAccessContentV3 != null ? (PremierAccessContentV3) mC.N0(premierAccessContentV3) : null;
            b.a(mC, null);
            return premierAccessContentV4;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<PremierAccessEntitlementInfo> h(List<? extends PremierAccessEntitlementV2> entitlements, EnumC1451l facilityCategory) throws IOException {
        Date dateG9;
        C4448t.f(entitlements, "entitlements");
        C4448t.f(facilityCategory, "facilityCategory");
        if (entitlements.isEmpty()) {
            return C4423q.k();
        }
        ArrayList arrayList = new ArrayList();
        Date date = new Date();
        M mC = B0.f46809a.c();
        try {
            Iterator<T> it = entitlements.iterator();
            while (true) {
                Date dateG10 = null;
                if (!it.hasNext()) {
                    G g10 = G.f62060a;
                    b.a(mC, null);
                    return arrayList;
                }
                PremierAccessEntitlementV2 premierAccessEntitlementV2 = (PremierAccessEntitlementV2) it.next();
                PremierAccessSelectionTime premierAccessSelectionTime = (PremierAccessSelectionTime) mC.x1(PremierAccessSelectionTime.class).t("ticketNo", premierAccessEntitlementV2.getTicketNo()).t("facilityCategoryValue", facilityCategory.getValue()).z("nextSelectionTime", new Date()).x();
                PremierAccessEntitlementInfo.Companion aVar = PremierAccessEntitlementInfo.INSTANCE;
                if (premierAccessSelectionTime != null && (dateG9 = premierAccessSelectionTime.G9()) != null && dateG9.after(date)) {
                    dateG10 = premierAccessSelectionTime.G9();
                }
                arrayList.add(aVar.a(premierAccessEntitlementV2, facilityCategory, false, dateG10));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<PremierAccessTicket> i(List<? extends TicketGroupTicketV3> tickets, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type) throws IOException {
        C4448t.f(tickets, "tickets");
        C4448t.f(type, "type");
        M mC = B0.f46809a.c();
        try {
            ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
            Iterator<T> it = tickets.iterator();
            while (true) {
                String strZh = null;
                if (!it.hasNext()) {
                    b.a(mC, null);
                    return arrayList;
                }
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
                EnumC1451l enumC1451lA = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(type);
                RealmQuery realmQueryX1 = mC.x1(PremierAccessSelectionTime.class);
                TicketInfoV7 ticketInfoV7Hn = ticketGroupTicketV3.Hn();
                if (ticketInfoV7Hn != null) {
                    strZh = ticketInfoV7Hn.zh();
                }
                arrayList.add(new PremierAccessTicket(ticketGroupTicketV3, (PremierAccessSelectionTime) realmQueryX1.t("ticketNo", strZh).t("facilityCategoryValue", enumC1451lA.getValue()).x()));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<PremierAccessContentV3> j() {
        return f(new Date());
    }

    public final PremierAccessAuthorizeResponseV4 k(PremierAccessAuthorizeRequestV5 premierAccessAuthorizeRequest) throws ServerErrorException {
        C4448t.f(premierAccessAuthorizeRequest, "premierAccessAuthorizeRequest");
        PremierAccessAuthorizeResponseV4 premierAccessAuthorizeResponseV4Body = this.authorizationCtokenPremierAccessService.requestPremierAccessAuthorized(premierAccessAuthorizeRequest).execute().body();
        if (premierAccessAuthorizeResponseV4Body != null) {
            return premierAccessAuthorizeResponseV4Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PremierAccessAvailableHoursAndOfferResponseV2 l(String facilityCode, List<? extends TicketGroupTicketV3> tickets) throws ServerErrorException {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(tickets, "tickets");
        ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Fn());
        }
        PremierAccessAvailableHoursAndOfferResponseV2 zVarBody = this.ctokenPremierAccessService.requestPremierAccessAvailableHoursAndOffer(new PremierAccessAvailableHoursRequest(facilityCode, arrayList)).execute().body();
        if (zVarBody != null) {
            return zVarBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PremierAccessAvailablePerformanceResponse m(String facilityCode, List<? extends TicketGroupTicketV3> tickets, int childNum) throws ServerErrorException {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(tickets, "tickets");
        ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Fn());
        }
        PremierAccessAvailablePerformanceResponse premierAccessAvailablePerformanceResponseBody = this.ctokenPremierAccessService.requestPremierAccessAvailablePerformance(new PremierAccessAvailablePerformanceRequest(facilityCode, arrayList, childNum)).execute().body();
        if (premierAccessAvailablePerformanceResponseBody != null) {
            return premierAccessAvailablePerformanceResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PremierAccessCheckoutAuthorizeResponseV3 n(PremierAccessCheckoutAuthorizeRequest premierAccessCheckoutAuthorizeRequest) throws ServerErrorException {
        C4448t.f(premierAccessCheckoutAuthorizeRequest, "premierAccessCheckoutAuthorizeRequest");
        PremierAccessCheckoutAuthorizeResponseV3 bBody = this.ctokenPremierAccessService.requestPremierAccessCheckoutAuthorized(premierAccessCheckoutAuthorizeRequest).execute().body();
        if (bBody != null) {
            return bBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PremierAccessEntertainmentOfferResponse o(String facilityCode, String showNumber, String locationId, List<? extends TicketGroupTicketV3> tickets, int childNum, String requestId) throws ServerErrorException {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(showNumber, "showNumber");
        C4448t.f(locationId, "locationId");
        C4448t.f(tickets, "tickets");
        ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Fn());
        }
        PremierAccessEntertainmentOfferResponse premierAccessEntertainmentOfferResponseBody = this.ctokenPremierAccessService.requestPremierAccessEntertainmentOffer(new PremierAccessEntertainmentOfferRequest(facilityCode, showNumber, locationId, arrayList, childNum, requestId)).execute().body();
        if (premierAccessEntertainmentOfferResponseBody != null) {
            return premierAccessEntertainmentOfferResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PremierAccessFacilityResponseV4 p(N parkType, String facilityCategory, PremierAccessAvailableFacilityRequestV2 premierAccessAvailableFacilityRequest) throws ServerErrorException {
        C4448t.f(parkType, "parkType");
        C4448t.f(facilityCategory, "facilityCategory");
        C4448t.f(premierAccessAvailableFacilityRequest, "premierAccessAvailableFacilityRequest");
        PremierAccessFacilityResponseV4 premierAccessFacilityResponseV4Body = this.ctokenPremierAccessService.requestPremierAccessFacilities(parkType, facilityCategory, premierAccessAvailableFacilityRequest).execute().body();
        if (premierAccessFacilityResponseV4Body != null) {
            return premierAccessFacilityResponseV4Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PremierAccessSelectionTimeResponse q(List<? extends TicketGroupTicketV3> tickets) {
        C4448t.f(tickets, "tickets");
        if ((!tickets.isEmpty() ? tickets : null) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Fn());
        }
        return r(arrayList);
    }

    public final PremierAccessSelectionTimeResponse r(List<String> encryptTicketNoList) {
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        if ((!encryptTicketNoList.isEmpty() ? encryptTicketNoList : null) != null) {
            return this.ctokenPremierAccessService.requestTicketNextSelectionTime(new PremierAccessSelectionRequest(encryptTicketNoList)).execute().body();
        }
        return null;
    }

    public final PremierAccessOfferResponseV2 s(String facilityCode, List<? extends TicketGroupTicketV3> tickets, Date targetDate, String requestId) throws ServerErrorException {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(tickets, "tickets");
        C4448t.f(targetDate, "targetDate");
        ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Fn());
        }
        PremierAccessOfferResponseV2 eBody = this.ctokenPremierAccessService.requestPremierAccessOffer(new PremierAccessOfferRequest(facilityCode, arrayList, targetDate, requestId)).execute().body();
        if (eBody != null) {
            return eBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void t(final PremierAccessAuthorizeResponseV4 response) throws IOException {
        C4448t.f(response, "response");
        M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: g8.g
                @Override // io.realm.M.a
                public final void a(M m10) {
                    k.u(response, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void v(final PremierAccessCheckoutAuthorizeResponseV3 response) throws IOException {
        C4448t.f(response, "response");
        M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: g8.h
                @Override // io.realm.M.a
                public final void a(M m10) {
                    k.w(response, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void x(final List<? extends PremierAccessSelectionTime> times) throws IOException {
        C4448t.f(times, "times");
        M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: g8.j
                @Override // io.realm.M.a
                public final void a(M m10) {
                    k.y(times, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void z(final List<? extends PremierAccessSelectionTime> selectionTimeList) throws IOException {
        C4448t.f(selectionTimeList, "selectionTimeList");
        if (selectionTimeList.isEmpty()) {
            return;
        }
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: g8.i
                @Override // io.realm.M.a
                public final void a(M m10) {
                    k.A(selectionTimeList, mC, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }
}
