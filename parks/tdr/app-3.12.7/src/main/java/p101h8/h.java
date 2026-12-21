package p101h8;

import A7.PriorityPassCancelEntitlementRequest;
import A7.PriorityPassFacilityRequest;
import A7.PriorityPassOffersRequestV2;
import A7.PriorityPassSelectionTimeRequest;
import D7.PriorityPassFacilityResponseV2;
import L7.N;
import io.realm.M;
import io.realm.RealmQuery;
import io.realm.W;
import java.io.IOException;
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
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import retrofit2.Response;

/* JADX INFO: compiled from: PriorityPassLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006¢\u0006\u0004\b\u000e\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010#\u001a&\u0012\f\u0012\n \"*\u0004\u0018\u00010!0! \"*\u0012\u0012\f\u0012\n \"*\u0004\u0018\u00010!0!\u0018\u00010 0 2\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u00020\u00102\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0006¢\u0006\u0004\b-\u0010.J)\u00102\u001a\b\u0012\u0004\u0012\u0002010\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u00100\u001a\u00020/¢\u0006\u0004\b2\u00103J!\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020+0\u0006¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, d2 = {"Lh8/h;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService;", "ctokenPriorityPassService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService;)V", "", "", "encryptTicketNoList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassSelectionTimeResponse;", "o", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassSelectionTimeResponse;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "m", "priorityPassSelectionTimeResponse", "Lza/G;", "r", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassSelectionTimeResponse;)V", "t", "LL7/N;", "parkType", "LD7/G;", "l", "(LL7/N;Ljava/util/List;)LD7/G;", "offerId", "requestId", "targetDateTime", "facilityCode", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassOffersResponse;", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassOffersResponse;", "Lretrofit2/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "g", "(Ljava/lang/String;)Lretrofit2/Response;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassBookOfferResponseV2;", "k", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassBookOfferResponseV2;", "response", "p", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassBookOfferResponseV2;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "cancelEntitlementList", "e", "(Ljava/util/List;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "Lh8/k;", "j", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Ljava/util/List;", "entitlements", "Lh8/b;", "h", "(Ljava/util/List;)Ljava/util/List;", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CtokenPriorityPassService ctokenPriorityPassService;

    /* JADX INFO: compiled from: PriorityPassLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34095a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.f44173g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f34095a = iArr;
        }
    }

    @p139k7.a
    public h(CtokenPriorityPassService ctokenPriorityPassService) {
        C4448t.f(ctokenPriorityPassService, "ctokenPriorityPassService");
        this.ctokenPriorityPassService = ctokenPriorityPassService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(FastPassStandardV2 fastPassStandardV2, List list, M m10) {
        Collection collectionK;
        W<FastPassStandardEntitlementV2> wHn;
        W<FastPassStandardEntitlementV2> wHn2;
        if (fastPassStandardV2 != null && (wHn2 = fastPassStandardV2.Hn()) != null && wHn2.size() == list.size()) {
            fastPassStandardV2.zn();
            return;
        }
        if (fastPassStandardV2 == null || (wHn = fastPassStandardV2.Hn()) == null) {
            collectionK = C4423q.k();
        } else {
            collectionK = new ArrayList();
            for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : wHn) {
                if (list.contains(fastPassStandardEntitlementV2)) {
                    collectionK.add(fastPassStandardEntitlementV2);
                }
            }
        }
        Iterator it = collectionK.iterator();
        while (it.hasNext()) {
            ((FastPassStandardEntitlementV2) it.next()).zn();
        }
    }

    private static final PriorityPassSelectionTime i(M m10, String str, Date date) {
        PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) m10.x1(PriorityPassSelectionTime.class).t("ticketNo", str).z("nextSelectionTime", date).x();
        if (priorityPassSelectionTime != null) {
            return (PriorityPassSelectionTime) m10.N0(priorityPassSelectionTime);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2, M m10) {
        m10.r1(priorityPassBookOfferResponseV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse, M m10) {
        m10.x1(PriorityPassSelectionTime.class).w().a();
        m10.x1(PriorityPassSelectionTimeResponse.class).w().a();
        m10.t1(priorityPassSelectionTimeResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(M m10, W w10, W w11, M m11) {
        PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse = (PriorityPassSelectionTimeResponse) m10.x1(PriorityPassSelectionTimeResponse.class).x();
        if (priorityPassSelectionTimeResponse != null) {
            Set setJ = U.j(C4423q.g1(((PriorityPassSelectionTimeResponse) m10.N0(priorityPassSelectionTimeResponse)).Fn()), w10);
            W w12 = new W();
            w12.addAll(setJ);
            w10 = w12;
        }
        PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse2 = (PriorityPassSelectionTimeResponse) m10.x1(PriorityPassSelectionTimeResponse.class).x();
        if (priorityPassSelectionTimeResponse2 == null) {
            priorityPassSelectionTimeResponse2 = (PriorityPassSelectionTimeResponse) m10.g1(PriorityPassSelectionTimeResponse.class);
        }
        priorityPassSelectionTimeResponse2.Fn().n();
        priorityPassSelectionTimeResponse2.Fn().addAll(w10);
        Iterator<E> it = w11.iterator();
        while (it.hasNext()) {
            PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) it.next();
            PriorityPassSelectionTime priorityPassSelectionTime2 = (PriorityPassSelectionTime) m10.x1(PriorityPassSelectionTime.class).t("ticketNo", priorityPassSelectionTime.zh()).x();
            if (priorityPassSelectionTime2 == null) {
                priorityPassSelectionTime2 = (PriorityPassSelectionTime) m10.g1(PriorityPassSelectionTime.class);
            }
            priorityPassSelectionTime2.In(priorityPassSelectionTime.Fn());
            priorityPassSelectionTime2.Ln(priorityPassSelectionTime.G9());
            priorityPassSelectionTime2.Jn(priorityPassSelectionTime.Gn());
            priorityPassSelectionTime2.Kn(priorityPassSelectionTime.Hn());
            priorityPassSelectionTime2.Mn(priorityPassSelectionTime.zh());
        }
    }

    public final void e(final List<? extends FastPassStandardEntitlementV2> cancelEntitlementList) throws IOException {
        C4448t.f(cancelEntitlementList, "cancelEntitlementList");
        M mC = B0.f46809a.c();
        try {
            RealmQuery realmQueryX1 = mC.x1(FastPassStandardV2.class);
            ArrayList arrayList = new ArrayList(C4423q.v(cancelEntitlementList, 10));
            Iterator<T> it = cancelEntitlementList.iterator();
            while (it.hasNext()) {
                arrayList.add(((FastPassStandardEntitlementV2) it.next()).getEntitlementId());
            }
            final FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) realmQueryX1.B("entitlements.entitlementId", (String[]) arrayList.toArray(new String[0])).x();
            ArrayList arrayList2 = new ArrayList(C4423q.v(cancelEntitlementList, 10));
            for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 : cancelEntitlementList) {
                arrayList2.add(new PriorityPassCancelEntitlement(fastPassStandardEntitlementV2.getTicketNo(), fastPassStandardEntitlementV2.getEntitlementId()));
            }
            this.ctokenPriorityPassService.cancelEntitlements(new PriorityPassCancelEntitlementRequest(arrayList2)).execute();
            mC.k1(new M.a() { // from class: h8.f
                @Override // io.realm.M.a
                public final void a(M m10) {
                    h.f(fastPassStandardV2, cancelEntitlementList, m10);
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

    public final Response<Void> g(String requestId) {
        C4448t.f(requestId, "requestId");
        return this.ctokenPriorityPassService.cancelPriorityPassOffer(requestId).execute();
    }

    public final List<PriorityPassEntitlementInfo> h(List<? extends FastPassStandardEntitlementV2> entitlements) throws IOException {
        Date dateG9;
        C4448t.f(entitlements, "entitlements");
        if (entitlements.isEmpty()) {
            return C4423q.k();
        }
        ArrayList arrayList = new ArrayList();
        Date date = new Date();
        M mC = B0.f46809a.c();
        try {
            Iterator<T> it = entitlements.iterator();
            while (true) {
                Date date2 = null;
                if (!it.hasNext()) {
                    G g10 = G.f62060a;
                    Ia.b.a(mC, null);
                    return arrayList;
                }
                FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) it.next();
                PriorityPassSelectionTime priorityPassSelectionTimeI = i(mC, fastPassStandardEntitlementV2.getTicketNo(), date);
                PriorityPassEntitlementInfo.Companion aVar = PriorityPassEntitlementInfo.INSTANCE;
                boolean zFn = fastPassStandardEntitlementV2.Fn();
                if (priorityPassSelectionTimeI != null && (dateG9 = priorityPassSelectionTimeI.G9()) != null && dateG9.after(date)) {
                    date2 = dateG9;
                }
                arrayList.add(aVar.a(fastPassStandardEntitlementV2, zFn, date2));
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

    public final List<PriorityPassTicket> j(List<? extends TicketGroupTicketV3> tickets, b type) throws IOException {
        C4448t.f(tickets, "tickets");
        C4448t.f(type, "type");
        if (tickets.isEmpty()) {
            return C4423q.k();
        }
        ArrayList arrayList = new ArrayList();
        M mC = B0.f46809a.c();
        try {
            Iterator<T> it = tickets.iterator();
            while (true) {
                if (!it.hasNext()) {
                    G g10 = G.f62060a;
                    Ia.b.a(mC, null);
                    return arrayList;
                }
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
                if (a.f34095a[type.ordinal()] == 1) {
                    RealmQuery realmQueryX1 = mC.x1(PriorityPassSelectionTime.class);
                    TicketInfoV7 ticketInfoV7Hn = ticketGroupTicketV3.Hn();
                    PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) realmQueryX1.t("ticketNo", ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null).x();
                    arrayList.add(new PriorityPassTicket(ticketGroupTicketV3, priorityPassSelectionTime != null ? (PriorityPassSelectionTime) mC.N0(priorityPassSelectionTime) : null));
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
        C4448t.f(offerId, "offerId");
        PriorityPassBookOfferResponseV2 priorityPassBookOfferResponseV2Body = this.ctokenPriorityPassService.requestPriorityPassBookOffer(offerId).execute().body();
        if (priorityPassBookOfferResponseV2Body != null) {
            return priorityPassBookOfferResponseV2Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PriorityPassFacilityResponseV2 l(N parkType, List<String> encryptTicketNoList) throws ServerErrorException {
        C4448t.f(parkType, "parkType");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        PriorityPassFacilityResponseV2 gBody = this.ctokenPriorityPassService.requestPriorityPassFacilities(parkType, new PriorityPassFacilityRequest(encryptTicketNoList)).execute().body();
        if (gBody != null) {
            return gBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PriorityPassSelectionTimeResponse m(List<? extends TicketGroupTicketV3> tickets) {
        C4448t.f(tickets, "tickets");
        if (tickets.isEmpty()) {
            return null;
        }
        CtokenPriorityPassService ctokenPriorityPassService = this.ctokenPriorityPassService;
        ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
        Iterator<T> it = tickets.iterator();
        while (it.hasNext()) {
            arrayList.add(((TicketGroupTicketV3) it.next()).Fn());
        }
        return ctokenPriorityPassService.requestPriorityPassSelectionTime(new PriorityPassSelectionTimeRequest(arrayList)).execute().body();
    }

    public final PriorityPassOffersResponse n(String offerId, String requestId, String targetDateTime, List<String> encryptTicketNoList, String facilityCode) throws ServerErrorException {
        C4448t.f(offerId, "offerId");
        C4448t.f(requestId, "requestId");
        C4448t.f(targetDateTime, "targetDateTime");
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        C4448t.f(facilityCode, "facilityCode");
        PriorityPassOffersResponse priorityPassOffersResponseBody = this.ctokenPriorityPassService.requestPriorityPassOffer(new PriorityPassOffersRequestV2(offerId, requestId, targetDateTime, encryptTicketNoList, facilityCode)).execute().body();
        if (priorityPassOffersResponseBody != null) {
            return priorityPassOffersResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PriorityPassSelectionTimeResponse o(List<String> encryptTicketNoList) throws ServerErrorException {
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponseBody = this.ctokenPriorityPassService.requestPriorityPassSelectionTime(new PriorityPassSelectionTimeRequest(encryptTicketNoList)).execute().body();
        if (priorityPassSelectionTimeResponseBody != null) {
            return priorityPassSelectionTimeResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void p(final PriorityPassBookOfferResponseV2 response) throws IOException {
        C4448t.f(response, "response");
        M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: h8.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    h.q(response, m10);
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

    public final void r(final PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse) throws IOException {
        C4448t.f(priorityPassSelectionTimeResponse, "priorityPassSelectionTimeResponse");
        M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: h8.g
                @Override // io.realm.M.a
                public final void a(M m10) {
                    h.s(priorityPassSelectionTimeResponse, m10);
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

    public final void t(PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse) throws IOException {
        C4448t.f(priorityPassSelectionTimeResponse, "priorityPassSelectionTimeResponse");
        final W<PriorityPassSelectionTime> wGn = priorityPassSelectionTimeResponse.Gn();
        final W<RealmString> wFn = priorityPassSelectionTimeResponse.Fn();
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: h8.e
                @Override // io.realm.M.a
                public final void a(M m10) {
                    h.u(mC, wFn, wGn, m10);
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
