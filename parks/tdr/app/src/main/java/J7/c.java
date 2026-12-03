package J7;

import Ua.s;
import io.realm.M;
import jp.tokyodisneyresort.portalapp.domain.apis.ApplicationService;
import jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.HolidayMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4;
import jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMaster;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.domain.data.Url;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p065v7.f;
import za.G;

/* JADX INFO: compiled from: ApplicationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"LJ7/c;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;", "ctokenApplicationService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV8;", "k", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV8;", "response", "Lza/G;", "n", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV8;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "e", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "", "h", "()Z", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/HolidayMasterResponse;", "j", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/HolidayMasterResponse;", "l", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/HolidayMasterResponse;)V", "f", "i", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;", "d", "()Ljp/tokyodisneyresort/portalapp/domain/apis/ApplicationService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ApplicationService ctokenApplicationService;

    @p042o7.a
    public c(ApplicationService applicationService) {
        t.f(applicationService, "ctokenApplicationService");
        this.ctokenApplicationService = applicationService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M m, HolidayMasterResponse holidayMasterResponse, M m2) {
        m.x1(HolidayMasterResponse.class).w().a();
        m.r1(holidayMasterResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(M m, ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8, M m2) {
        m.x1(StandbyPassCategory.class).w().a();
        m.x1(StandbyPassMaster.class).w().a();
        m.x1(MeasureMasterByCategory.class).w().a();
        m.x1(MeasureMasterV4.class).w().a();
        m.x1(EntryRequestMasterV2.class).w().a();
        m.x1(PremierAccessOfferOption.class).w().a();
        m.x1(PremierAccessCheckBeforeRequest.class).w().a();
        m.x1(PremierAccessMasterByCategoryV2.class).w().a();
        m.x1(PremierAccessMasterV3.class).w().a();
        m.x1(ApplicationGeneralMasterResponseV8.class).w().a();
        m.x1(PriorityPassMasterByCategory.class).w().a();
        m.x1(PriorityPassMaster.class).w().a();
        m.r1(applicationGeneralMasterResponseV8);
    }

    public final ApplicationGeneralMasterResponseV8 c() {
        ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8K;
        if (!h() && (applicationGeneralMasterResponseV8K = k()) != null) {
            n(applicationGeneralMasterResponseV8K);
        }
        M mC = z0.a.c();
        try {
            ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8 = (ApplicationGeneralMasterResponseV8) mC.x1(ApplicationGeneralMasterResponseV8.class).x();
            ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV9 = applicationGeneralMasterResponseV8 != null ? (ApplicationGeneralMasterResponseV8) mC.U0(applicationGeneralMasterResponseV8) : null;
            Ia.b.a(mC, (Throwable) null);
            return applicationGeneralMasterResponseV9;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ApplicationService getCtokenApplicationService() {
        return this.ctokenApplicationService;
    }

    public final EntryRequestMasterV2 e() {
        M mC = z0.a.c();
        try {
            EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) mC.x1(EntryRequestMasterV2.class).x();
            EntryRequestMasterV2 entryRequestMasterV3 = entryRequestMasterV2 != null ? (EntryRequestMasterV2) mC.U0(entryRequestMasterV2) : null;
            Ia.b.a(mC, (Throwable) null);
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

    public final HolidayMasterResponse f() {
        M mC = z0.a.c();
        try {
            HolidayMasterResponse holidayMasterResponse = (HolidayMasterResponse) mC.x1(HolidayMasterResponse.class).x();
            HolidayMasterResponse holidayMasterResponse2 = holidayMasterResponse != null ? (HolidayMasterResponse) mC.U0(holidayMasterResponse) : null;
            Ia.b.a(mC, (Throwable) null);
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

    public final PriorityPassMasterByCategory g() {
        M mC = z0.a.c();
        try {
            PriorityPassMasterByCategory priorityPassMasterByCategory = (PriorityPassMasterByCategory) mC.x1(PriorityPassMasterByCategory.class).x();
            PriorityPassMasterByCategory priorityPassMasterByCategory2 = priorityPassMasterByCategory != null ? (PriorityPassMasterByCategory) mC.U0(priorityPassMasterByCategory) : null;
            Ia.b.a(mC, (Throwable) null);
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

    public final boolean h() {
        M mC = z0.a.c();
        try {
            boolean z = mC.x1(ApplicationGeneralMasterResponseV8.class).g() > 0;
            Ia.b.a(mC, (Throwable) null);
            return z;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final boolean i() {
        M mC = z0.a.c();
        try {
            boolean z = mC.x1(Url.class).g() > 0 && mC.x1(ParkAreaCoordinateV2.class).g() > 0 && mC.x1(FacilityFilterGroup.class).g() > 0 && mC.x1(FacilitiesResponseV4.class).g() > 0 && mC.x1(ApplicationGeneralMasterResponseV8.class).g() > 0 && mC.x1(ApplicationUpdateResponse.class).g() > 0;
            Ia.b.a(mC, (Throwable) null);
            return z && !s.i0(f.a.V());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final HolidayMasterResponse j() {
        return (HolidayMasterResponse) this.ctokenApplicationService.requestHoliday().execute().body();
    }

    public final ApplicationGeneralMasterResponseV8 k() {
        return (ApplicationGeneralMasterResponseV8) this.ctokenApplicationService.requestMaster().execute().body();
    }

    public final void l(final HolidayMasterResponse response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: J7.b
                @Override // io.realm.M.a
                public final void a(M m) {
                    c.m(mC, response, m);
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

    public final void n(final ApplicationGeneralMasterResponseV8 response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: J7.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    c.o(mC, response, m);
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
