package i8;

import D7.PriorityPassCancelEntitlementRequest;
import D7.PriorityPassFacilityRequest;
import D7.PriorityPassOffersRequestV2;
import D7.PriorityPassSelectionTimeRequest;
import G7.PriorityPassFacilityResponseV2;
import O7.N;
import io.realm.M;
import io.realm.RealmQuery;
import io.realm.W;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenPriorityPassService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassBookOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassOffersResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassCancelEntitlement;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.collections.U;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import retrofit2.Response;
import za.G;

/* JADX INFO: compiled from: PriorityPassLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006¢\u0006\u0004\b\u000e\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010#\u001a&\u0012\f\u0012\n \"*\u0004\u0018\u00010!0! \"*\u0012\u0012\f\u0012\n \"*\u0004\u0018\u00010!0!\u0018\u00010 0 2\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u00020\u00102\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0006¢\u0006\u0004\b-\u0010.J)\u00102\u001a\b\u0012\u0004\u0012\u0002010\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u00100\u001a\u00020/¢\u0006\u0004\b2\u00103J!\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020+0\u0006¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, d2 = {"Li8/h;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService;", "ctokenPriorityPassService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService;)V", "", "", "encryptTicketNoList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassSelectionTimeResponse;", "o", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassSelectionTimeResponse;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "m", "priorityPassSelectionTimeResponse", "Lza/G;", "r", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassSelectionTimeResponse;)V", "t", "LO7/N;", "parkType", "LG7/G;", "l", "(LO7/N;Ljava/util/List;)LG7/G;", "offerId", "requestId", "targetDateTime", "facilityCode", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassOffersResponse;", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassOffersResponse;", "Lretrofit2/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "g", "(Ljava/lang/String;)Lretrofit2/Response;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassBookOfferResponseV2;", "k", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassBookOfferResponseV2;", "response", "p", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassBookOfferResponseV2;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "cancelEntitlementList", "e", "(Ljava/util/List;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "Li8/k;", "j", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Ljava/util/List;", "entitlements", "Li8/b;", "h", "(Ljava/util/List;)Ljava/util/List;", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CtokenPriorityPassService ctokenPriorityPassService;

    /* JADX INFO: compiled from: PriorityPassLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    @p042o7.a
    public h(CtokenPriorityPassService ctokenPriorityPassService) {
        t.f(ctokenPriorityPassService, "ctokenPriorityPassService");
        this.ctokenPriorityPassService = ctokenPriorityPassService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(FastPassStandardV2 fastPassStandardV2, List list, M m) {
        Collection collectionK;
        W<FastPassStandardEntitlementV2> wBn;
        W<FastPassStandardEntitlementV2> wBn2;
        if (fastPassStandardV2 != null && (wBn2 = fastPassStandardV2.bn()) != null && wBn2.size() == list.size()) {
            fastPassStandardV2.Tm();
            return;
        }
        if (fastPassStandardV2 == null || (wBn = fastPassStandardV2.bn()) == null) {
            collectionK = q.k();
        } else {
            collectionK = new ArrayList();
            for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : wBn) {
                if (list.contains(fastPassStandardEntitlementV2)) {
                    collectionK.add(fastPassStandardEntitlementV2);
                }
            }
        }
        Iterator it = collectionK.iterator();
        while (it.hasNext()) {
            ((FastPassStandardEntitlementV2) it.next()).Tm();
        }
    }

    private static final PriorityPassSelectionTime i(M m, String str, Date date) {
        PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) m.x1(PriorityPassSelectionTime.class).t("ticketNo", str).z("nextSelectionTime", date).x();
        if (priorityPassSelectionTime != null) {
            return (PriorityPassSelectionTime) m.U0(priorityPassSelectionTime);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2, M m) {
        m.r1(priorityPassBookOfferResponseV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse, M m) {
        m.x1(PriorityPassSelectionTime.class).w().a();
        m.x1(PriorityPassSelectionTimeResponse.class).w().a();
        m.t1(priorityPassSelectionTimeResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(M m, W w, W w2, M m2) {
        PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse = (PriorityPassSelectionTimeResponse) m.x1(PriorityPassSelectionTimeResponse.class).x();
        if (priorityPassSelectionTimeResponse != null) {
            Set setJ = U.j(q.g1(((PriorityPassSelectionTimeResponse) m.U0(priorityPassSelectionTimeResponse)).Zm()), w);
            W w3 = new W();
            w3.addAll(setJ);
            w = w3;
        }
        PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse2 = (PriorityPassSelectionTimeResponse) m.x1(PriorityPassSelectionTimeResponse.class).x();
        if (priorityPassSelectionTimeResponse2 == null) {
            priorityPassSelectionTimeResponse2 = (PriorityPassSelectionTimeResponse) m.g1(PriorityPassSelectionTimeResponse.class);
        }
        priorityPassSelectionTimeResponse2.Zm().n();
        priorityPassSelectionTimeResponse2.Zm().addAll(w);
        Iterator<E> it = w2.iterator();
        while (it.hasNext()) {
            PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) it.next();
            PriorityPassSelectionTime priorityPassSelectionTime2 = (PriorityPassSelectionTime) m.x1(PriorityPassSelectionTime.class).t("ticketNo", priorityPassSelectionTime.eh()).x();
            if (priorityPassSelectionTime2 == null) {
                priorityPassSelectionTime2 = (PriorityPassSelectionTime) m.g1(PriorityPassSelectionTime.class);
            }
            priorityPassSelectionTime2.cn(priorityPassSelectionTime.Zm());
            priorityPassSelectionTime2.fn(priorityPassSelectionTime.z9());
            priorityPassSelectionTime2.dn(priorityPassSelectionTime.an());
            priorityPassSelectionTime2.en(priorityPassSelectionTime.bn());
            priorityPassSelectionTime2.gn(priorityPassSelectionTime.eh());
        }
    }

    public final void e(final List<? extends FastPassStandardEntitlementV2> cancelEntitlementList) {
        t.f(cancelEntitlementList, "cancelEntitlementList");
        M mC = z0.a.c();
        try {
            RealmQuery realmQueryX1 = mC.x1(FastPassStandardV2.class);
            ArrayList arrayList = new ArrayList(q.v(cancelEntitlementList, 10));
            Iterator<T> it = cancelEntitlementList.iterator();
            while (it.hasNext()) {
                arrayList.add(((FastPassStandardEntitlementV2) it.next()).getEntitlementId());
            }
            final FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) realmQueryX1.B("entitlements.entitlementId", (String[]) arrayList.toArray(new String[0])).x();
            ArrayList arrayList2 = new ArrayList(q.v(cancelEntitlementList, 10));
            for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : cancelEntitlementList) {
                arrayList2.add(new PriorityPassCancelEntitlement(fastPassStandardEntitlementV2.getTicketNo(), fastPassStandardEntitlementV2.getEntitlementId()));
            }
            this.ctokenPriorityPassService.cancelEntitlements(new PriorityPassCancelEntitlementRequest(arrayList2)).execute();
            mC.k1(new M.a() { // from class: i8.f
                @Override // io.realm.M.a
                public final void a(M m) {
                    h.f(fastPassStandardV2, cancelEntitlementList, m);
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

    public final Response<Void> g(String requestId) {
        t.f(requestId, "requestId");
        return this.ctokenPriorityPassService.cancelPriorityPassOffer(requestId).execute();
    }

    public final List<PriorityPassEntitlementInfo> h(List<? extends FastPassStandardEntitlementV2> entitlements) {
        Date dateZ9;
        t.f(entitlements, "entitlements");
        if (entitlements.isEmpty()) {
            return q.k();
        }
        ArrayList arrayList = new ArrayList();
        Date date = new Date();
        M mC = z0.a.c();
        try {
            Iterator<T> it = entitlements.iterator();
            while (true) {
                Date date2 = null;
                if (!it.hasNext()) {
                    G g = G.a;
                    Ia.b.a(mC, (Throwable) null);
                    return arrayList;
                }
                FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) it.next();
                PriorityPassSelectionTime priorityPassSelectionTimeI = i(mC, fastPassStandardEntitlementV2.getTicketNo(), date);
                PriorityPassEntitlementInfo.Companion aVar = PriorityPassEntitlementInfo.INSTANCE;
                boolean zZm = fastPassStandardEntitlementV2.Zm();
                if (priorityPassSelectionTimeI != null && (dateZ9 = priorityPassSelectionTimeI.z9()) != null && dateZ9.after(date)) {
                    date2 = dateZ9;
                }
                arrayList.add(aVar.a(fastPassStandardEntitlementV2, zZm, date2));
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

    public final List<PriorityPassTicket> j(List<? extends TicketGroupTicketV3> tickets, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type) {
        t.f(tickets, "tickets");
        t.f(type, "type");
        if (tickets.isEmpty()) {
            return q.k();
        }
        ArrayList arrayList = new ArrayList();
        M mC = z0.a.c();
        try {
            Iterator<T> it = tickets.iterator();
            while (true) {
                if (!it.hasNext()) {
                    G g = G.a;
                    Ia.b.a(mC, (Throwable) null);
                    return arrayList;
                }
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
                if (a.a[type.ordinal()] == 1) {
                    RealmQuery realmQueryX1 = mC.x1(PriorityPassSelectionTime.class);
                    TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
                    PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) realmQueryX1.t("ticketNo", ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null).x();
                    arrayList.add(new PriorityPassTicket(ticketGroupTicketV3, priorityPassSelectionTime != null ? (PriorityPassSelectionTime) mC.U0(priorityPassSelectionTime) : null));
                }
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

    public final PriorityPassBookOfferResponseV2 k(String offerId) throws ServerErrorException {
        t.f(offerId, "offerId");
        PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2 = (PriorityPassBookOfferResponseV2) this.ctokenPriorityPassService.requestPriorityPassBookOffer(offerId).execute().body();
        if (priorityPassBookOfferResponseV2 != null) {
            return priorityPassBookOfferResponseV2;
        }
        throw new ServerErrorException();
    }

    public final PriorityPassFacilityResponseV2 l(N parkType, List<String> encryptTicketNoList) throws ServerErrorException {
        t.f(parkType, "parkType");
        t.f(encryptTicketNoList, "encryptTicketNoList");
        PriorityPassFacilityResponseV2 g = (PriorityPassFacilityResponseV2) this.ctokenPriorityPassService.requestPriorityPassFacilities(parkType, new PriorityPassFacilityRequest(encryptTicketNoList)).execute().body();
        if (g != null) {
            return g;
        }
        throw new ServerErrorException();
    }

    public final PriorityPassSelectionTimeResponse m(List<? extends TicketGroupTicketV3> tickets) {
        t.f(tickets, "tickets");
        if (tickets.isEmpty()) {
            return null;
        }
        CtokenPriorityPassService ctokenPriorityPassService = this.ctokenPriorityPassService;
        ArrayList arrayList = new ArrayList(q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Zm());
        }
        return (PriorityPassSelectionTimeResponse) ctokenPriorityPassService.requestPriorityPassSelectionTime(new PriorityPassSelectionTimeRequest(arrayList)).execute().body();
    }

    public final PriorityPassOffersResponse n(String offerId, String requestId, String targetDateTime, List<String> encryptTicketNoList, String facilityCode) throws ServerErrorException {
        t.f(offerId, "offerId");
        t.f(requestId, "requestId");
        t.f(targetDateTime, "targetDateTime");
        t.f(encryptTicketNoList, "encryptTicketNoList");
        t.f(facilityCode, "facilityCode");
        PriorityPassOffersResponse priorityPassOffersResponse = (PriorityPassOffersResponse) this.ctokenPriorityPassService.requestPriorityPassOffer(new PriorityPassOffersRequestV2(offerId, requestId, targetDateTime, encryptTicketNoList, facilityCode)).execute().body();
        if (priorityPassOffersResponse != null) {
            return priorityPassOffersResponse;
        }
        throw new ServerErrorException();
    }

    public final PriorityPassSelectionTimeResponse o(List<String> encryptTicketNoList) throws ServerErrorException {
        t.f(encryptTicketNoList, "encryptTicketNoList");
        PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse = (PriorityPassSelectionTimeResponse) this.ctokenPriorityPassService.requestPriorityPassSelectionTime(new PriorityPassSelectionTimeRequest(encryptTicketNoList)).execute().body();
        if (priorityPassSelectionTimeResponse != null) {
            return priorityPassSelectionTimeResponse;
        }
        throw new ServerErrorException();
    }

    public final void p(final PriorityPassBookOfferResponseV2 response) {
        t.f(response, "response");
        M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: i8.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    h.q(response, m);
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

    public final void r(final PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse) {
        t.f(priorityPassSelectionTimeResponse, "priorityPassSelectionTimeResponse");
        M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: i8.g
                @Override // io.realm.M.a
                public final void a(M m) {
                    h.s(priorityPassSelectionTimeResponse, m);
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

    public final void t(PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse) {
        t.f(priorityPassSelectionTimeResponse, "priorityPassSelectionTimeResponse");
        final W<PriorityPassSelectionTime> wAn = priorityPassSelectionTimeResponse.an();
        final W<RealmString> wZm = priorityPassSelectionTimeResponse.Zm();
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: i8.e
                @Override // io.realm.M.a
                public final void a(M m) {
                    h.u(mC, wZm, wAn, m);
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
