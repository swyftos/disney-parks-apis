package p070x8;

import A8.A;
import D8.LoadingScreen;
import G7.O;
import G7.m;
import J7.c;
import K7.b;
import O7.I0;
import R7.e;
import T7.f;
import U7.e1;
import U7.l;
import Ua.s;
import V7.a;
import Y8.C0577c;
import Z7.g;
import android.content.Context;
import e8.n;
import io.realm.M;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityFilterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import jp.tokyodisneyresort.portalapp.utils.z0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p051r9.EnumC1573b;
import p051r9.IgnoredLoadingError;
import p066w8.h;
import p079za.G;
import p8.q;
import retrofit2.Response;
import s8.d;
import w7.U;

/* JADX INFO: renamed from: x8.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LoadingScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b,\u0018\u0000 g2\u00020\u0001:\u0001@B§\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J)\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020201002\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020.¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020.¢\u0006\u0004\b7\u00106J\u0019\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020100¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020100¢\u0006\u0004\b:\u00109J'\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020201002\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010f¨\u0006h"}, d2 = {"Lx8/l1;", "", "Landroid/content/Context;", "context", "LJ7/c;", "applicationLogic", "LK7/b;", "appVersionLogic", "LR7/e;", "entryRequestLogic", "LT7/f;", "facilityLogic", "Lp8/q;", "ticketLogic", "Lg8/f;", "parkLogic", "Ls8/d;", "urlLogic", "Ln8/e;", "reservationLogic", "LV7/a;", "deviceTokenLogic", "LU7/l;", "fastPassLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "Lu8/b;", "videoDownloadLogic", "Le8/n;", "onlineCheckInLogic", "Lq8/a;", "ticketAndHistoryLogic", "LS7/b;", "experienceShareLogic", "Lo8/b;", "spotlightLogic", "Lb8/f;", "mobileOrderLogic", "Lt8/f;", "userInformationLogic", "Lw7/U;", "gaTracker", "<init>", "(Landroid/content/Context;LJ7/c;LK7/b;LR7/e;LT7/f;Lp8/q;Lg8/f;Ls8/d;Ln8/e;LV7/a;LU7/l;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Lu8/b;Le8/n;Lq8/a;LS7/b;Lo8/b;Lb8/f;Lt8/f;Lw7/U;)V", "LZ7/g;", "loginSession", "", "needsUserRelatedRequest", "Lkotlin/Function0;", "Lw8/h;", "LD8/s;", "t", "(LZ7/g;Z)LKa/a;", "O", "()Z", "P", "K", "()LKa/a;", "M", "", "Lr9/a;", "ignoredLoadingError", "Q", "(Ljava/util/List;)LKa/a;", "a", "Landroid/content/Context;", "b", "LJ7/c;", "c", "LK7/b;", "d", "LR7/e;", "e", "LT7/f;", "f", "Lp8/q;", "g", "Lg8/f;", "h", "Ls8/d;", "i", "Ln8/e;", "j", "LV7/a;", "k", "LU7/l;", "l", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "m", "Lu8/b;", "n", "Le8/n;", "o", "Lq8/a;", "p", "LS7/b;", "q", "Lo8/b;", "r", "Lb8/f;", "s", "Lt8/f;", "Lw7/U;", "u", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1785l1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final c applicationLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final b appVersionLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final e entryRequestLogic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final g8.f parkLogic;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final d urlLogic;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final n8.e reservationLogic;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final a deviceTokenLogic;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final OnlinePhotoLogic photoLogic;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final u8.b videoDownloadLogic;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final n onlineCheckInLogic;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final q8.a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final S7.b experienceShareLogic;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final o8.b spotlightLogic;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final b8.f mobileOrderLogic;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final t8.f userInformationLogic;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final U gaTracker;

    public C1785l1(Context context, c applicationLogic, b appVersionLogic, e entryRequestLogic, f facilityLogic, q ticketLogic, g8.f parkLogic, d urlLogic, n8.e reservationLogic, a deviceTokenLogic, l fastPassLogic, OnlinePhotoLogic photoLogic, u8.b videoDownloadLogic, n onlineCheckInLogic, q8.a ticketAndHistoryLogic, S7.b experienceShareLogic, o8.b spotlightLogic, b8.f mobileOrderLogic, t8.f userInformationLogic, U gaTracker) {
        C1346t.f(context, "context");
        C1346t.f(applicationLogic, "applicationLogic");
        C1346t.f(appVersionLogic, "appVersionLogic");
        C1346t.f(entryRequestLogic, "entryRequestLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(parkLogic, "parkLogic");
        C1346t.f(urlLogic, "urlLogic");
        C1346t.f(reservationLogic, "reservationLogic");
        C1346t.f(deviceTokenLogic, "deviceTokenLogic");
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(photoLogic, "photoLogic");
        C1346t.f(videoDownloadLogic, "videoDownloadLogic");
        C1346t.f(onlineCheckInLogic, "onlineCheckInLogic");
        C1346t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C1346t.f(experienceShareLogic, "experienceShareLogic");
        C1346t.f(spotlightLogic, "spotlightLogic");
        C1346t.f(mobileOrderLogic, "mobileOrderLogic");
        C1346t.f(userInformationLogic, "userInformationLogic");
        C1346t.f(gaTracker, "gaTracker");
        this.context = context;
        this.applicationLogic = applicationLogic;
        this.appVersionLogic = appVersionLogic;
        this.entryRequestLogic = entryRequestLogic;
        this.facilityLogic = facilityLogic;
        this.ticketLogic = ticketLogic;
        this.parkLogic = parkLogic;
        this.urlLogic = urlLogic;
        this.reservationLogic = reservationLogic;
        this.deviceTokenLogic = deviceTokenLogic;
        this.fastPassLogic = fastPassLogic;
        this.photoLogic = photoLogic;
        this.videoDownloadLogic = videoDownloadLogic;
        this.onlineCheckInLogic = onlineCheckInLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
        this.experienceShareLogic = experienceShareLogic;
        this.spotlightLogic = spotlightLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.userInformationLogic = userInformationLogic;
        this.gaTracker = gaTracker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A(g gVar, C1785l1 c1785l1) {
        if (gVar.f()) {
            c1785l1.fastPassLogic.O(c1785l1.fastPassLogic.z());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B(C1785l1 c1785l1) {
        c1785l1.photoLogic.M(c1785l1.photoLogic.D());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(C1785l1 c1785l1) {
        c1785l1.mobileOrderLogic.q(c1785l1.mobileOrderLogic.n());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(M m, M m2) {
        m.x1(ETagRealmObject.class).K("language", C1274c0.a.b()).w().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(C1785l1 c1785l1) {
        OnlinePhotoLogic onlinePhotoLogic = c1785l1.photoLogic;
        onlinePhotoLogic.G(onlinePhotoLogic.x());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(C1785l1 c1785l1) {
        O o = (O) c1785l1.userInformationLogic.l().requestUserProfile().execute().body();
        if (o == null) {
            return G.a;
        }
        c1785l1.userInformationLogic.p(o);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(C1785l1 c1785l1) {
        String strJ = v7.f.a.j();
        if (strJ != null) {
            c1785l1.deviceTokenLogic.a().postDeviceToken(new D7.U(strJ)).execute().body();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(C1785l1 c1785l1) {
        String strZm;
        UserInfoRealmObject userInfoRealmObjectM = c1785l1.userInformationLogic.m();
        if (userInfoRealmObjectM != null && (strZm = userInfoRealmObjectM.Zm()) != null) {
            t8.f.j(c1785l1.userInformationLogic, c1785l1.context, strZm, (Ka.a) null, 4, (Object) null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(C1785l1 c1785l1) {
        List<String> listK = c1785l1.urlLogic.b().requestCookies().execute().headers().k("set-cookie");
        String str = (String) s.I0(listK.get(0), new String[]{";"}, false, 0, 6, null).get(0);
        String str2 = (String) s.I0(listK.get(1), new String[]{";"}, false, 0, 6, null).get(0);
        String str3 = (String) s.I0(listK.get(2), new String[]{";"}, false, 0, 6, null).get(0);
        v7.f.a.o1(str + "; " + str2 + "; " + str3);
        X8.a.a.b(C0577c.a);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(C1785l1 c1785l1) {
        c1785l1.videoDownloadLogic.h();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h L() {
        return new h(new LoadingScreen(null, null, null, null, null, null, null, null, null, null, 1023, null), A.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h N(C1785l1 c1785l1) {
        return new h(new LoadingScreen(null, null, null, null, null, null, null, null, c1785l1.ticketAndHistoryLogic.a(), null, 767, null), A.UPDATE_EXPERIENCE_ALL_TICKET_ENTRY_HISTORIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h R(List list) {
        return new h(new LoadingScreen(null, null, list, null, null, null, null, null, null, null, 1019, null), A.UPDATE_IGNORED_EXCEPTIONS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
    public static final h u(final C1785l1 c1785l1, boolean z, final g gVar) throws Exception {
        z0 z0Var = z0.a;
        final M mC = z0Var.c();
        try {
            mC.k1(new M.a() { // from class: x8.S0
                public final void a(M m) {
                    C1785l1.v(mC, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, null);
            final M mC2 = z0Var.c();
            try {
                mC2.k1(new M.a() { // from class: x8.h1
                    public final void a(M m) {
                        C1785l1.D(mC2, m);
                    }
                });
                Ia.b.a(mC2, null);
                Exception excD = jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.i1
                    @Override // Ka.a
                    public final Object invoke() {
                        return C1785l1.I(this.a);
                    }
                });
                if (excD != null && s.i0(v7.f.a.V())) {
                    throw excD;
                }
                jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.j1
                    @Override // Ka.a
                    public final Object invoke() {
                        return C1785l1.J(this.a);
                    }
                });
                ArrayList arrayList = new ArrayList();
                Response responseExecute = c1785l1.applicationLogic.d().requestMaster().execute();
                if (responseExecute.code() != 200) {
                    responseExecute = null;
                }
                if (responseExecute != null) {
                    ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8 = (ApplicationGeneralMasterResponseV8) responseExecute.body();
                    if (applicationGeneralMasterResponseV8 == null) {
                        throw new ServerErrorException();
                    }
                    c1785l1.applicationLogic.n(applicationGeneralMasterResponseV8);
                }
                Response responseExecute2 = c1785l1.facilityLogic.r().get().execute();
                if (responseExecute2.code() != 200) {
                    responseExecute2 = null;
                }
                if (responseExecute2 != null) {
                    FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) responseExecute2.body();
                    if (facilitiesResponseV4 == null) {
                        throw new ServerErrorException();
                    }
                    c1785l1.facilityLogic.V(facilitiesResponseV4);
                }
                FacilityFilterResponse facilityFilterResponse = (FacilityFilterResponse) c1785l1.facilityLogic.u().requestFacilityFilters().execute().body();
                if (facilityFilterResponse == null) {
                    throw new ServerErrorException();
                }
                c1785l1.facilityLogic.b0(facilityFilterResponse);
                G7.q qVar = (G7.q) c1785l1.parkLogic.h().requestParkAreas().execute().body();
                if (qVar == null) {
                    throw new ServerErrorException();
                }
                c1785l1.parkLogic.k(qVar);
                g8.f fVar = c1785l1.parkLogic;
                fVar.o(fVar.j());
                X8.a.a.b(C0577c.a);
                if (z) {
                    jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.k1
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.w(this.a);
                        }
                    });
                    arrayList.add(new IgnoredLoadingError(jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.T0
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.x(gVar, c1785l1);
                        }
                    }), EnumC1573b.RESERVED_DATA_ERROR));
                    arrayList.add(new IgnoredLoadingError(jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.U0
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.y(this.a, gVar);
                        }
                    }), EnumC1573b.TICKETS_ERROR));
                }
                List listL = c1785l1.ticketLogic.L();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listL.iterator();
                while (it.hasNext()) {
                    C1321q.B(arrayList2, e1.m((TicketGroupV3) it.next()));
                }
                List listB0 = C1321q.b0(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = listL.iterator();
                while (it2.hasNext()) {
                    C1321q.B(arrayList3, e1.l((TicketGroupV3) it2.next()));
                }
                List listB1 = C1321q.b0(arrayList3);
                c1785l1.ticketLogic.t0(listL, gVar.f());
                if (z && gVar.f()) {
                    arrayList.add(new IgnoredLoadingError(jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.V0
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.z(this.a);
                        }
                    }), EnumC1573b.ENTRY_REQUEST_ERROR));
                    arrayList.add(new IgnoredLoadingError(jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.W0
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.A(gVar, c1785l1);
                        }
                    }), EnumC1573b.STANDBY_PASS_ERROR));
                    arrayList.add(new IgnoredLoadingError(jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.X0
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.B(this.a);
                        }
                    }), EnumC1573b.ONLINE_PHOTO_ERROR));
                    arrayList.add(new IgnoredLoadingError(jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.c1
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.C(this.a);
                        }
                    }), EnumC1573b.MOBILE_ORDER_ERROR));
                }
                v7.f.a.M0(new Date().getTime());
                Response responseExecute3 = c1785l1.facilityLogic.o().requestFacilityConditions().execute();
                Response response = responseExecute3.code() == 200 ? responseExecute3 : null;
                if (response != null) {
                    FacilityConditionResponseV7 facilityConditionResponseV7 = (FacilityConditionResponseV7) response.body();
                    if (facilityConditionResponseV7 == null) {
                        throw new ServerErrorException();
                    }
                    c1785l1.facilityLogic.X(facilityConditionResponseV7);
                }
                FacilityScheduleResponse facilityScheduleResponse = (FacilityScheduleResponse) c1785l1.facilityLogic.u().requestFacilitySchedules().execute().body();
                if (facilityScheduleResponse == null) {
                    throw new ServerErrorException();
                }
                c1785l1.facilityLogic.Z(facilityScheduleResponse);
                SpotlightResponse spotlightResponseC = c1785l1.spotlightLogic.c();
                if (spotlightResponseC != null) {
                    c1785l1.spotlightLogic.d(spotlightResponseC);
                }
                if (gVar.f()) {
                    jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.d1
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.E(this.a);
                        }
                    });
                }
                if (z && gVar.f()) {
                    jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.e1
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.F(this.a);
                        }
                    });
                }
                if (gVar.f()) {
                    jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.f1
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.G(this.a);
                        }
                    });
                }
                if (gVar.f()) {
                    jp.tokyodisneyresort.portalapp.utils.O.d("SplashActionCreator", new Ka.a() { // from class: x8.g1
                        @Override // Ka.a
                        public final Object invoke() {
                            return C1785l1.H(this.a);
                        }
                    });
                }
                c1785l1.onlineCheckInLogic.W(c1785l1.context);
                return new h(new LoadingScreen(null, Boolean.TRUE, C1321q.i0(arrayList), listB1, listB0, null, null, null, null, null, 993, null), A.UPDATE);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(mC2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Ia.b.a(mC, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(M m, M m2) {
        m.x1(LastModifiedRealmObject.class).K("language", C1274c0.a.b()).w().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w(C1785l1 c1785l1) {
        for (EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse : c1785l1.entryRequestLogic.h()) {
            c1785l1.entryRequestLogic.k().delete(entryRequestOfferPreparationResponse.Zm());
            c1785l1.entryRequestLogic.d(entryRequestOfferPreparationResponse);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x(g gVar, C1785l1 c1785l1) {
        if (gVar.f()) {
            ReservationHistoriesResponseV2 reservationHistoriesResponseV2W = c1785l1.reservationLogic.w();
            c1785l1.reservationLogic.x(reservationHistoriesResponseV2W);
            c1785l1.onlineCheckInLogic.y();
            c1785l1.onlineCheckInLogic.i0(reservationHistoriesResponseV2W);
            m mVarE0 = c1785l1.onlineCheckInLogic.e0();
            if (mVarE0 != null) {
                c1785l1.onlineCheckInLogic.A(c1785l1.context);
                c1785l1.onlineCheckInLogic.k0(c1785l1.context, mVarE0);
            }
            if (!c1785l1.ticketLogic.V(c1785l1.reservationLogic.v()).isEmpty()) {
                U.H1(c1785l1.gaTracker, I0.b, (p058ta.f) null, 2, (Object) null);
            }
            c1785l1.experienceShareLogic.b(c1785l1.experienceShareLogic.n());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y(C1785l1 c1785l1, g gVar) {
        c1785l1.ticketLogic.v0(gVar.f());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z(C1785l1 c1785l1) {
        c1785l1.ticketLogic.u0();
        return G.a;
    }

    public final Ka.a<h<LoadingScreen>> K() {
        return new Ka.a() { // from class: x8.a1
            @Override // Ka.a
            public final Object invoke() {
                return C1785l1.L();
            }
        };
    }

    public final Ka.a<h<LoadingScreen>> M() {
        return new Ka.a() { // from class: x8.b1
            @Override // Ka.a
            public final Object invoke() {
                return C1785l1.N(this.a);
            }
        };
    }

    public final boolean O() {
        return this.facilityLogic.T();
    }

    public final boolean P() {
        return this.applicationLogic.h();
    }

    public final Ka.a<h<LoadingScreen>> Q(final List<IgnoredLoadingError> ignoredLoadingError) {
        C1346t.f(ignoredLoadingError, "ignoredLoadingError");
        return new Ka.a() { // from class: x8.Y0
            @Override // Ka.a
            public final Object invoke() {
                return C1785l1.R(ignoredLoadingError);
            }
        };
    }

    public final Ka.a<h<LoadingScreen>> t(final g loginSession, final boolean needsUserRelatedRequest) {
        C1346t.f(loginSession, "loginSession");
        return new Ka.a() { // from class: x8.Z0
            @Override // Ka.a
            public final Object invoke() {
                return C1785l1.u(this.a, needsUserRelatedRequest, loginSession);
            }
        };
    }
}
