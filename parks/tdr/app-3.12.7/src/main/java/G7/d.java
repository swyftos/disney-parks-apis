package G7;

import Ua.s;
import io.realm.M;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.ApplicationService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV9;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.HolidayMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.data.ApplicationAssetsMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignMaster;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignPromotionNotification;
import jp.tokyodisneyresort.portalapp.domain.data.MapMaster;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4;
import jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.TakeoverMaster;
import jp.tokyodisneyresort.portalapp.domain.data.Url;
import jp.tokyodisneyresort.portalapp.domain.data.VeritransMaster;
import jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p337za.G;
import retrofit2.Response;

/* JADX INFO: compiled from: ApplicationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b \u0010\u001dJ\r\u0010!\u001a\u00020\u0018¢\u0006\u0004\b!\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"LG7/d;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;", "ctokenApplicationService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV9;", "response", "Lza/G;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV9;)V", "f", "()V", "h", "p", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV9;", "s", "i", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "l", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "j", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "", "m", "()Z", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/HolidayMasterResponse;", "o", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/HolidayMasterResponse;", "q", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/HolidayMasterResponse;)V", "k", "n", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;", "getCtokenApplicationService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ApplicationService ctokenApplicationService;

    @p139k7.a
    public d(ApplicationService ctokenApplicationService) {
        C4448t.f(ctokenApplicationService, "ctokenApplicationService");
        this.ctokenApplicationService = ctokenApplicationService;
    }

    private final void d(ApplicationGeneralMasterResponseV9 response) throws IOException {
        p230r7.c cVar = p230r7.c.f51053a;
        if (response == null) {
            M mC = B0.f46809a.c();
            try {
                ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = (ApplicationGeneralMasterResponseV9) mC.x1(ApplicationGeneralMasterResponseV9.class).x();
                ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV10 = applicationGeneralMasterResponseV9 != null ? (ApplicationGeneralMasterResponseV9) mC.N0(applicationGeneralMasterResponseV9) : null;
                Ia.b.a(mC, null);
                response = applicationGeneralMasterResponseV10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(mC, th);
                    throw th2;
                }
            }
        }
        cVar.p(response);
    }

    static /* synthetic */ void e(d dVar, ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            applicationGeneralMasterResponseV9 = null;
        }
        dVar.d(applicationGeneralMasterResponseV9);
    }

    private final void f() throws IOException {
        final String str = "https://api-portal.tokyodisneyresort.jp/rest/v9/applications/master";
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: G7.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    d.g(mC, str, m10);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M m10, String str, M m11) {
        ETagRealmObject eTagRealmObject = (ETagRealmObject) m10.x1(ETagRealmObject.class).t("url", str).x();
        if (eTagRealmObject != null) {
            eTagRealmObject.zn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(M m10, HolidayMasterResponse holidayMasterResponse, M m11) {
        m10.x1(HolidayMasterResponse.class).w().a();
        m10.r1(holidayMasterResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(M m10, ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9, M m11) {
        m10.x1(StandbyPassCategory.class).w().a();
        m10.x1(StandbyPassMasterV2.class).w().a();
        m10.x1(MeasureMasterByCategory.class).w().a();
        m10.x1(MeasureMasterV4.class).w().a();
        m10.x1(EntryRequestMasterV2.class).w().a();
        m10.x1(PremierAccessOfferOption.class).w().a();
        m10.x1(PremierAccessCheckBeforeRequest.class).w().a();
        m10.x1(PremierAccessMasterByCategoryV2.class).w().a();
        m10.x1(PremierAccessMasterV3.class).w().a();
        m10.x1(ApplicationGeneralMasterResponseV9.class).w().a();
        m10.x1(PriorityPassMasterByCategory.class).w().a();
        m10.x1(PriorityPassMasterV2.class).w().a();
        m10.x1(FutureMultiAssignPromotionNotification.class).w().a();
        m10.x1(FutureMultiAssignMaster.class).w().a();
        m10.x1(TakeoverMaster.class).w().a();
        m10.x1(MapMaster.class).w().a();
        m10.x1(ApplicationAssetsMaster.class).w().a();
        m10.x1(VeritransMaster.class).w().a();
        m10.r1(applicationGeneralMasterResponseV9);
    }

    public final void h() throws ServerErrorException, IOException {
        e(this, null, 1, null);
        Response<ApplicationGeneralMasterResponseV9> responseExecute = this.ctokenApplicationService.requestMaster().execute();
        if (responseExecute.code() == 304) {
            if (m()) {
                return;
            }
            f();
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
        if (responseExecute.code() != 200) {
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9Body = responseExecute.body();
        if (applicationGeneralMasterResponseV9Body != null) {
            s(applicationGeneralMasterResponseV9Body);
        } else {
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
    }

    public final ApplicationGeneralMasterResponseV9 i() throws IOException {
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9P;
        if (!m() && (applicationGeneralMasterResponseV9P = p()) != null) {
            s(applicationGeneralMasterResponseV9P);
        }
        M mC = B0.f46809a.c();
        try {
            ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = (ApplicationGeneralMasterResponseV9) mC.x1(ApplicationGeneralMasterResponseV9.class).x();
            ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV10 = applicationGeneralMasterResponseV9 != null ? (ApplicationGeneralMasterResponseV9) mC.N0(applicationGeneralMasterResponseV9) : null;
            Ia.b.a(mC, null);
            return applicationGeneralMasterResponseV10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final EntryRequestMasterV2 j() throws IOException {
        M mC = B0.f46809a.c();
        try {
            EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) mC.x1(EntryRequestMasterV2.class).x();
            EntryRequestMasterV2 entryRequestMasterV3 = entryRequestMasterV2 != null ? (EntryRequestMasterV2) mC.N0(entryRequestMasterV2) : null;
            Ia.b.a(mC, null);
            return entryRequestMasterV3;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final HolidayMasterResponse k() throws IOException {
        M mC = B0.f46809a.c();
        try {
            HolidayMasterResponse holidayMasterResponse = (HolidayMasterResponse) mC.x1(HolidayMasterResponse.class).x();
            HolidayMasterResponse holidayMasterResponse2 = holidayMasterResponse != null ? (HolidayMasterResponse) mC.N0(holidayMasterResponse) : null;
            Ia.b.a(mC, null);
            return holidayMasterResponse2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final PriorityPassMasterByCategory l() throws IOException {
        M mC = B0.f46809a.c();
        try {
            PriorityPassMasterByCategory priorityPassMasterByCategory = (PriorityPassMasterByCategory) mC.x1(PriorityPassMasterByCategory.class).x();
            PriorityPassMasterByCategory priorityPassMasterByCategory2 = priorityPassMasterByCategory != null ? (PriorityPassMasterByCategory) mC.N0(priorityPassMasterByCategory) : null;
            Ia.b.a(mC, null);
            return priorityPassMasterByCategory2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final boolean m() throws IOException {
        M mC = B0.f46809a.c();
        try {
            boolean z10 = mC.x1(ApplicationGeneralMasterResponseV9.class).g() > 0;
            Ia.b.a(mC, null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final boolean n() throws IOException {
        M mC = B0.f46809a.c();
        try {
            boolean z10 = mC.x1(Url.class).g() > 0 && mC.x1(ParkAreaCoordinateV2.class).g() > 0 && mC.x1(FacilityFilterGroup.class).g() > 0 && mC.x1(FacilitiesResponseV4.class).g() > 0 && mC.x1(ApplicationGeneralMasterResponseV9.class).g() > 0 && mC.x1(ApplicationUpdateResponse.class).g() > 0;
            Ia.b.a(mC, null);
            return z10 && !s.i0(g.f51057a.V());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final HolidayMasterResponse o() {
        return this.ctokenApplicationService.requestHoliday().execute().body();
    }

    public final ApplicationGeneralMasterResponseV9 p() {
        return this.ctokenApplicationService.requestMaster().execute().body();
    }

    public final void q(final HolidayMasterResponse response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: G7.c
                @Override // io.realm.M.a
                public final void a(M m10) {
                    d.r(mC, response, m10);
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

    public final void s(final ApplicationGeneralMasterResponseV9 response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: G7.b
                @Override // io.realm.M.a
                public final void a(M m10) {
                    d.t(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
            d(response);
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
