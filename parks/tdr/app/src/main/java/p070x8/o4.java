package p070x8;

import A8.j0;
import D8.User;
import G7.H;
import G7.O;
import G7.j;
import G7.m;
import O7.I0;
import O7.L0;
import O7.N;
import S7.b;
import U7.B;
import U7.C1911O0;
import U7.C1940p;
import U7.C1946s;
import U7.C1959z;
import U7.l;
import U7.o;
import V7.a;
import Y8.C0577c;
import Y8.RadioNodeAdvertiseEvent;
import Z7.e;
import Z7.g;
import android.content.Context;
import b8.i;
import e8.n;
import h8.k;
import io.realm.W;
import j8.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.utils.C1277e;
import jp.tokyodisneyresort.portalapp.utils.C1292n;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;
import p079za.G;
import p8.q;
import retrofit2.Response;
import t8.f;
import w7.U;

/* JADX INFO: compiled from: UserActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b'\u0018\u0000 u2\u00020\u0001:\u0001SB\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J!\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b+\u0010,J#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u0002032\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u000203H\u0002¢\u0006\u0004\b8\u00105J\u0019\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/¢\u0006\u0004\b;\u0010:J!\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J)\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/2\u0006\u0010@\u001a\u00020<2\u0006\u0010A\u001a\u00020<¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/¢\u0006\u0004\bD\u0010:J\u0019\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/¢\u0006\u0004\bE\u0010:J\u0019\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/¢\u0006\u0004\bF\u0010:J\u0019\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/¢\u0006\u0004\bG\u0010:J\u0019\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/¢\u0006\u0004\bH\u0010:J%\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/¢\u0006\u0004\bM\u0010:J'\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*000/2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N¢\u0006\u0004\bQ\u0010RR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010t¨\u0006v"}, d2 = {"Lx8/o4;", "", "LZ7/e;", "loginLogic", "Lt8/f;", "userInformationLogic", "Ln8/e;", "reservationLogic", "LR7/e;", "entryRequestLogic", "Lp8/q;", "ticketLogic", "LV7/a;", "deviceTokenLogic", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "LT7/f;", "facilityLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "Le8/n;", "onlineCheckInLogic", "Lq8/a;", "ticketAndHistoryLogic", "LS7/b;", "experienceShareLogic", "Lb8/f;", "mobileOrderLogic", "Lj8/c;", "radioNodeLogic", "Lw7/U;", "gaTracker", "Landroid/content/Context;", "context", "<init>", "(LZ7/e;Lt8/f;Ln8/e;LR7/e;Lp8/q;LV7/a;LU7/l;Lh8/k;LT7/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Le8/n;Lq8/a;LS7/b;Lb8/f;Lj8/c;Lw7/U;Landroid/content/Context;)V", "LZ7/g;", "loginSession", "LO7/L0;", "userProfile", "LD8/O;", "g0", "(LZ7/g;LO7/L0;)LD8/O;", "", "isLoggedIn", "Lkotlin/Function0;", "Lw8/h;", "J", "(Z)LKa/a;", "Lza/G;", "G", "()V", "F", "(Landroid/content/Context;)V", "l0", "W", "()LKa/a;", "U", "", "id", "e0", "(Ljava/lang/String;)LKa/a;", "swId", "accessToken", "c0", "(Ljava/lang/String;Ljava/lang/String;)LKa/a;", "j0", "B", "H", "a0", "Y", "LO7/N;", "parkType", "y", "(LO7/N;)LKa/a;", "D", "", "LO7/i;", "dataUtilizations", "m0", "(Ljava/util/List;)LKa/a;", "a", "LZ7/e;", "b", "Lt8/f;", "c", "Ln8/e;", "d", "LR7/e;", "e", "Lp8/q;", "f", "LV7/a;", "g", "LU7/l;", "h", "Lh8/k;", "i", "LT7/f;", "j", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "k", "Le8/n;", "l", "Lq8/a;", "m", "LS7/b;", "n", "Lb8/f;", "o", "Lj8/c;", "p", "Lw7/U;", "q", "Landroid/content/Context;", "r", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class o4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e loginLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final f userInformationLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final n8.e reservationLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final R7.e entryRequestLogic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final a deviceTokenLogic;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final T7.f facilityLogic;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final OnlinePhotoLogic photoLogic;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final n onlineCheckInLogic;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final q8.a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final b experienceShareLogic;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final b8.f mobileOrderLogic;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final c radioNodeLogic;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final U gaTracker;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Context context;

    public o4(e loginLogic, f userInformationLogic, n8.e reservationLogic, R7.e entryRequestLogic, q ticketLogic, a deviceTokenLogic, l fastPassLogic, k premierAccessLogic, T7.f facilityLogic, OnlinePhotoLogic photoLogic, n onlineCheckInLogic, q8.a ticketAndHistoryLogic, b experienceShareLogic, b8.f mobileOrderLogic, c radioNodeLogic, U gaTracker, Context context) {
        C1346t.f(loginLogic, "loginLogic");
        C1346t.f(userInformationLogic, "userInformationLogic");
        C1346t.f(reservationLogic, "reservationLogic");
        C1346t.f(entryRequestLogic, "entryRequestLogic");
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(deviceTokenLogic, "deviceTokenLogic");
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(photoLogic, "photoLogic");
        C1346t.f(onlineCheckInLogic, "onlineCheckInLogic");
        C1346t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C1346t.f(experienceShareLogic, "experienceShareLogic");
        C1346t.f(mobileOrderLogic, "mobileOrderLogic");
        C1346t.f(radioNodeLogic, "radioNodeLogic");
        C1346t.f(gaTracker, "gaTracker");
        C1346t.f(context, "context");
        this.loginLogic = loginLogic;
        this.userInformationLogic = userInformationLogic;
        this.reservationLogic = reservationLogic;
        this.entryRequestLogic = entryRequestLogic;
        this.ticketLogic = ticketLogic;
        this.deviceTokenLogic = deviceTokenLogic;
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.facilityLogic = facilityLogic;
        this.photoLogic = photoLogic;
        this.onlineCheckInLogic = onlineCheckInLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
        this.experienceShareLogic = experienceShareLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.radioNodeLogic = radioNodeLogic;
        this.gaTracker = gaTracker;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h A(o4 o4Var, N n) {
        if (!o4Var.ticketLogic.S(n)) {
            o4Var.ticketLogic.v0(true);
        }
        return new h(new User(null, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(o4Var.ticketLogic.S(n)), null, null, 14335, null), j0.CHECK_HAS_VISITED_TICKET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h C() {
        return new h(new User(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null), j0.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h E() {
        return new h(new User(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null), j0.CLEAR_HAS_VISITED_TICKET);
    }

    private final void F(Context context) {
        m mVarE0 = this.onlineCheckInLogic.e0();
        if (mVarE0 != null) {
            this.onlineCheckInLogic.A(context);
            this.onlineCheckInLogic.k0(context, mVarE0);
        }
    }

    private final void G() {
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2W = this.reservationLogic.w();
        this.reservationLogic.x(reservationHistoriesResponseV2W);
        this.ticketLogic.y();
        if (!this.ticketLogic.V(this.reservationLogic.v()).isEmpty()) {
            U.H1(this.gaTracker, I0.b, (p058ta.f) null, 2, (Object) null);
        }
        this.onlineCheckInLogic.y();
        this.onlineCheckInLogic.i0(reservationHistoriesResponseV2W);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
    public static final h I(o4 o4Var) throws ServerErrorException {
        O o = (O) o4Var.userInformationLogic.l().requestUserProfile().execute().body();
        if (o == null) {
            throw new ServerErrorException();
        }
        o4Var.userInformationLogic.p(o);
        return new h(new User(null, null, o4Var.userInformationLogic.m(), null, null, null, null, null, null, null, null, null, null, null, 16379, null), j0.UPDATE_USER_INFO);
    }

    private final Ka.a<h<User>> J(final boolean isLoggedIn) {
        return new Ka.a() { // from class: x8.V3
            @Override // Ka.a
            public final Object invoke() {
                return o4.K(isLoggedIn, this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h K(final boolean z, final o4 o4Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.c("UserActionCreator", new Ka.a() { // from class: x8.W3
            @Override // Ka.a
            public final Object invoke() {
                return o4.L(this.a);
            }
        }));
        arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.c("UserActionCreator", new Ka.a() { // from class: x8.X3
            @Override // Ka.a
            public final Object invoke() {
                return o4.M(z, o4Var);
            }
        }));
        arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.c("UserActionCreator", new Ka.a() { // from class: x8.Y3
            @Override // Ka.a
            public final Object invoke() {
                return o4.N(this.a, z);
            }
        }));
        arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.c("UserActionCreator", new Ka.a() { // from class: x8.Z3
            @Override // Ka.a
            public final Object invoke() {
                return o4.O(this.a);
            }
        }));
        arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.c("UserActionCreator", new Ka.a() { // from class: x8.a4
            @Override // Ka.a
            public final Object invoke() {
                return o4.P(z, o4Var);
            }
        }));
        if (z) {
            arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.c("UserActionCreator", new Ka.a() { // from class: x8.c4
                @Override // Ka.a
                public final Object invoke() {
                    return o4.Q(this.a);
                }
            }));
        }
        arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.c("UserActionCreator", new Ka.a() { // from class: x8.d4
            @Override // Ka.a
            public final Object invoke() {
                return o4.R(z, o4Var);
            }
        }));
        arrayList.add(jp.tokyodisneyresort.portalapp.utils.O.c("UserActionCreator", new Ka.a() { // from class: x8.e4
            @Override // Ka.a
            public final Object invoke() {
                return o4.S(z, o4Var);
            }
        }));
        if (z) {
            jp.tokyodisneyresort.portalapp.utils.O.c("UserActionCreator", new Ka.a() { // from class: x8.f4
                @Override // Ka.a
                public final Object invoke() {
                    return o4.T(this.a);
                }
            });
        }
        Exception excK = C1946s.k(arrayList);
        return new h(new User(null, null, null, null, excK != null ? new B8.a(excK, new Ka.a[]{o4Var.J(z)}, null, 4, null) : null, null, null, null, null, null, null, null, null, null, 16367, null), j0.UPDATE_IGNORED_EXCEPTION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(o4 o4Var) {
        for (EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse : o4Var.entryRequestLogic.h()) {
            o4Var.entryRequestLogic.k().delete(entryRequestOfferPreparationResponse.Zm());
            o4Var.entryRequestLogic.d(entryRequestOfferPreparationResponse);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(boolean z, o4 o4Var) {
        if (z) {
            o4Var.G();
            o4Var.F(o4Var.context);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(o4 o4Var, boolean z) {
        o4Var.ticketLogic.v0(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(o4 o4Var) {
        o4Var.ticketLogic.u0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(boolean z, o4 o4Var) {
        if (z) {
            o4Var.fastPassLogic.O(o4Var.fastPassLogic.z());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(o4 o4Var) {
        o4Var.photoLogic.M(o4Var.photoLogic.D());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(boolean z, o4 o4Var) {
        if (z) {
            o4Var.experienceShareLogic.b(o4Var.experienceShareLogic.n());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(boolean z, o4 o4Var) {
        if (z) {
            o4Var.mobileOrderLogic.q(o4Var.mobileOrderLogic.n());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(o4 o4Var) throws IOException {
        H h;
        Response responseExecute = o4Var.radioNodeLogic.c().requestBleIdList().execute();
        if (responseExecute.code() != 200 || responseExecute.body() == null) {
            responseExecute = null;
        }
        if (responseExecute != null && (h = (H) responseExecute.body()) != null) {
            o4Var.radioNodeLogic.f(h);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h V(o4 o4Var) {
        o4Var.loginLogic.l(o4Var.loginLogic.g());
        g gVarH = o4Var.loginLogic.h();
        o4Var.loginLogic.n(gVarH);
        X8.a.a.b(C0577c.a);
        return new h(new User(null, gVarH, null, null, null, null, null, null, null, null, null, null, null, null, 16381, null), j0.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h X(o4 o4Var) {
        return new h(new User(null, o4Var.loginLogic.e(), o4Var.userInformationLogic.m(), null, null, null, null, null, null, null, null, null, null, null, 16377, null), j0.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h Z(o4 o4Var) {
        Date date = new Date();
        List listN = o4Var.reservationLogic.n(date);
        List listR = o4Var.ticketLogic.R();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR) {
            Date dateQ = C1911O0.Q((R7.h) obj);
            if (dateQ != null ? C1940p.l(dateQ, date) : false) {
                arrayList.add(obj);
            }
        }
        List listJ0 = C1321q.J0(listN, arrayList);
        List listY = o4Var.fastPassLogic.y();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listY.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) it.next();
            T7.f fVar = o4Var.facilityLogic;
            FastPassAvailableFacility fastPassAvailableFacilityZm = fastPassStandardV2.Zm();
            U7.c cVarA = B.a(fastPassStandardV2, fVar.v(fastPassAvailableFacilityZm != null ? fastPassAvailableFacilityZm.a4() : null));
            if (cVarA != null) {
                arrayList2.add(cVarA);
            }
        }
        List listJ1 = C1321q.J0(listJ0, arrayList2);
        List listW = o4Var.fastPassLogic.w();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listW) {
            if (C1940p.l(((FastPassNonStandardV3) obj2).O8(), new Date())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            o oVarA = C1959z.A((FastPassNonStandardV3) it2.next(), o4Var.facilityLogic);
            if (oVarA != null) {
                arrayList4.add(oVarA);
            }
        }
        List listJ2 = C1321q.J0(listJ1, arrayList4);
        List<PremierAccessContentV3> listJ = o4Var.premierAccessLogic.j();
        ArrayList arrayList5 = new ArrayList();
        for (PremierAccessContentV3 premierAccessContentV3 : listJ) {
            h8.f.a aVar = h8.f.Q;
            T7.f fVar2 = o4Var.facilityLogic;
            PremierAccessAvailableFacility premierAccessAvailableFacilityAn = premierAccessContentV3.an();
            h8.f fVarB = h8.f.a.b(aVar, premierAccessContentV3, fVar2.v(premierAccessAvailableFacilityAn != null ? premierAccessAvailableFacilityAn.a4() : null), (Entertainment) null, 4, (Object) null);
            if (fVarB != null) {
                arrayList5.add(fVarB);
            }
        }
        List listJ3 = C1321q.J0(listJ2, arrayList5);
        List<MobileOrderOrderInfo> listL = o4Var.mobileOrderLogic.l();
        ArrayList arrayList6 = new ArrayList();
        for (MobileOrderOrderInfo mobileOrderOrderInfo : listL) {
            Restaurant restaurantC = o4Var.facilityLogic.C(mobileOrderOrderInfo.a4());
            i iVar = restaurantC != null ? new i(mobileOrderOrderInfo, restaurantC) : null;
            if (iVar != null) {
                arrayList6.add(iVar);
            }
        }
        return new h(new User(null, null, null, C1321q.J0(listJ3, arrayList6), null, null, null, null, null, null, null, null, null, null, 16375, null), j0.UPDATE_RESERVATIONS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h b0(o4 o4Var) {
        return new h(new User(null, null, o4Var.userInformationLogic.m(), null, null, null, null, null, null, null, null, null, null, null, 16379, null), j0.UPDATE_USER_INFO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h d0(o4 o4Var, String str, String str2) {
        o4Var.loginLogic.p(str);
        p079za.q qVarI = o4Var.loginLogic.i(str2, str);
        return new h(o4Var.g0((g) qVarI.a(), (L0) qVarI.b()), j0.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h f0(o4 o4Var, String str) {
        p079za.q qVarJ = o4Var.loginLogic.j(str);
        return new h(o4Var.g0((g) qVarJ.a(), (L0) qVarJ.b()), j0.UPDATE);
    }

    private final User g0(g loginSession, L0 userProfile) {
        String strEn;
        this.loginLogic.n(loginSession);
        this.userInformationLogic.f();
        jp.tokyodisneyresort.portalapp.utils.O.d("UserActionCreator", new Ka.a() { // from class: x8.T3
            @Override // Ka.a
            public final Object invoke() {
                return o4.h0(this.a);
            }
        });
        jp.tokyodisneyresort.portalapp.utils.O.d("UserActionCreator", new Ka.a() { // from class: x8.U3
            @Override // Ka.a
            public final Object invoke() {
                return o4.i0(this.a);
            }
        });
        B8.a<User> aVarF = ((User) ((p7.a) J(true).invoke()).b).f();
        if (userProfile != null) {
            this.userInformationLogic.q(userProfile);
        }
        UserInfoRealmObject userInfoRealmObjectM = this.userInformationLogic.m();
        if (userInfoRealmObjectM != null && (strEn = userInfoRealmObjectM.en()) != null) {
            this.gaTracker.x1(strEn);
            C1277e c1277e = C1277e.a;
            c1277e.m(strEn);
            c1277e.l();
        }
        return new User(null, loginSession, userInfoRealmObjectM, null, aVarF, null, null, null, null, null, null, null, null, this.radioNodeLogic.d(), 8169, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(o4 o4Var) {
        o4Var.l0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(o4 o4Var) {
        OnlinePhotoLogic onlinePhotoLogic = o4Var.photoLogic;
        onlinePhotoLogic.G(onlinePhotoLogic.x());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h k0(o4 o4Var) {
        j jVarK = o4Var.loginLogic.k();
        RadioNodeTokenRealmObject radioNodeTokenRealmObjectD = o4Var.radioNodeLogic.d();
        if (radioNodeTokenRealmObjectD != null && radioNodeTokenRealmObjectD.cn()) {
            X8.a.a.b(new RadioNodeAdvertiseEvent(false, null, 2, null));
        }
        o4Var.userInformationLogic.f();
        C1292n.a();
        b7.c cVar = new b7.c(o4Var.context);
        try {
            try {
                b7.b.c(cVar.getWritableDatabase());
                cVar.close();
                g gVarC = g.f.c(jVarK);
                o4Var.loginLogic.n(gVarC);
                com.bumptech.glide.c.d(o4Var.context).b();
                v7.f.a.D0(C1321q.k());
                X8.a.a.b(new Y8.l(new FastPassEntitlementResponseV6((Date) null, (W) null, (W) null, (W) null, (W) null, (W) null, (W) null, 127, (C1338k) null)));
                return new h(new User(null, gVarC, null, null, null, null, null, null, null, null, null, null, null, null, 16381, null), j0.UPDATE);
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            cVar.close();
            throw th;
        }
    }

    private final void l0() {
        String strJ = v7.f.a.j();
        if (strJ != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h n0(List list) {
        return new h(new User(null, null, null, null, null, null, null, null, null, null, null, null, list, null, 12287, null), j0.STORE_DATAUTILIZATION_DATA);
    }

    public static /* synthetic */ Ka.a z(o4 o4Var, N n, int i, Object obj) {
        if ((i & 1) != 0) {
            n = null;
        }
        return o4Var.y(n);
    }

    public final Ka.a<h<User>> B() {
        return new Ka.a() { // from class: x8.j4
            @Override // Ka.a
            public final Object invoke() {
                return o4.C();
            }
        };
    }

    public final Ka.a<h<User>> D() {
        return new Ka.a() { // from class: x8.h4
            @Override // Ka.a
            public final Object invoke() {
                return o4.E();
            }
        };
    }

    public final Ka.a<h<User>> H() {
        return new Ka.a() { // from class: x8.k4
            @Override // Ka.a
            public final Object invoke() {
                return o4.I(this.a);
            }
        };
    }

    public final Ka.a<h<User>> U() {
        return new Ka.a() { // from class: x8.g4
            @Override // Ka.a
            public final Object invoke() {
                return o4.V(this.a);
            }
        };
    }

    public final Ka.a<h<User>> W() {
        return new Ka.a() { // from class: x8.l4
            @Override // Ka.a
            public final Object invoke() {
                return o4.X(this.a);
            }
        };
    }

    public final Ka.a<h<User>> Y() {
        return new Ka.a() { // from class: x8.R3
            @Override // Ka.a
            public final Object invoke() {
                return o4.Z(this.a);
            }
        };
    }

    public final Ka.a<h<User>> a0() {
        return new Ka.a() { // from class: x8.b4
            @Override // Ka.a
            public final Object invoke() {
                return o4.b0(this.a);
            }
        };
    }

    public final Ka.a<h<User>> c0(final String swId, final String accessToken) {
        C1346t.f(swId, "swId");
        C1346t.f(accessToken, "accessToken");
        return new Ka.a() { // from class: x8.Q3
            @Override // Ka.a
            public final Object invoke() {
                return o4.d0(this.a, accessToken, swId);
            }
        };
    }

    public final Ka.a<h<User>> e0(final String id) {
        C1346t.f(id, "id");
        return new Ka.a() { // from class: x8.m4
            @Override // Ka.a
            public final Object invoke() {
                return o4.f0(this.a, id);
            }
        };
    }

    public final Ka.a<h<User>> j0() {
        return new Ka.a() { // from class: x8.S3
            @Override // Ka.a
            public final Object invoke() {
                return o4.k0(this.a);
            }
        };
    }

    public final Ka.a<h<User>> m0(final List<O7.i> dataUtilizations) {
        C1346t.f(dataUtilizations, "dataUtilizations");
        return new Ka.a() { // from class: x8.i4
            @Override // Ka.a
            public final Object invoke() {
                return o4.n0(dataUtilizations);
            }
        };
    }

    public final Ka.a<h<User>> y(final N parkType) {
        return new Ka.a() { // from class: x8.n4
            @Override // Ka.a
            public final Object invoke() {
                return o4.A(this.a, parkType);
            }
        };
    }
}
