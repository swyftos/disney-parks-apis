package p070x8;

import A8.b0;
import D8.ReservationScreen;
import O7.v;
import e8.n;
import java.util.Date;
import n8.e;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;

/* JADX INFO: renamed from: x8.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReservationScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lx8/z3;", "", "Ln8/e;", "logic", "Le8/n;", "onlineCheckInLogic", "<init>", "(Ln8/e;Le8/n;)V", "", "id", "Lta/e;", "type", "Lkotlin/Function0;", "Lw8/h;", "LD8/K;", "h", "(Ljava/lang/String;Lta/e;)LKa/a;", "receiptNo", "LO7/v;", "hotelCode", "Ljava/util/Date;", "useDate", "e", "(Ljava/lang/String;LO7/v;Ljava/util/Date;)LKa/a;", "d", "(Ljava/lang/String;)LKa/a;", "a", "Ln8/e;", "b", "Le8/n;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1867z3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e logic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final n onlineCheckInLogic;

    /* JADX INFO: renamed from: x8.z3$a */
    /* JADX INFO: compiled from: ReservationScreenActionCreator.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p058ta.e.values().length];
            try {
                iArr[p058ta.e.BBQ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p058ta.e.GREETING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p058ta.e.HOTEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p058ta.e.NEHOPS_HOTEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p058ta.e.PROGRAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p058ta.e.RESTAURANT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p058ta.e.SHOW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p058ta.e.SHOW_RESTAURANT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    public C1867z3(e logic, n onlineCheckInLogic) {
        C1346t.f(logic, "logic");
        C1346t.f(onlineCheckInLogic, "onlineCheckInLogic");
        this.logic = logic;
        this.onlineCheckInLogic = onlineCheckInLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h f(C1867z3 c1867z3, String str, v vVar, Date date) {
        return new h(new ReservationScreen(null, c1867z3.onlineCheckInLogic.L(str, vVar, date), 1, null), b0.GET_SMART_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h g(C1867z3 c1867z3, String str) {
        return new h(new ReservationScreen(null, c1867z3.onlineCheckInLogic.K(str), 1, null), b0.GET_SMART_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h i(p058ta.e eVar, C1867z3 c1867z3, String str) {
        switch (a.a[eVar.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return new h(new ReservationScreen(c1867z3.logic.h(str), null, 2, null), b0.UPDATE);
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return new h(new ReservationScreen(c1867z3.logic.i(str), null, 2, null), b0.UPDATE);
            case 3:
                return new h(new ReservationScreen(c1867z3.logic.j(str), null, 2, null), b0.UPDATE);
            case 4:
                return new h(new ReservationScreen(c1867z3.logic.k(str), null, 2, null), b0.UPDATE);
            case 5:
                return new h(new ReservationScreen(c1867z3.logic.l(str), null, 2, null), b0.UPDATE);
            case 6:
                return new h(new ReservationScreen(c1867z3.logic.p(str), null, 2, null), b0.UPDATE);
            case 7:
                return new h(new ReservationScreen(c1867z3.logic.q(str), null, 2, null), b0.UPDATE);
            case 8:
                return new h(new ReservationScreen(c1867z3.logic.r(str), null, 2, null), b0.UPDATE);
            default:
                return new h(new ReservationScreen(null, null, 3, null), b0.UPDATE);
        }
    }

    public final Ka.a<h<ReservationScreen>> d(final String id) {
        C1346t.f(id, "id");
        return new Ka.a() { // from class: x8.x3
            @Override // Ka.a
            public final Object invoke() {
                return C1867z3.g(this.a, id);
            }
        };
    }

    public final Ka.a<h<ReservationScreen>> e(final String receiptNo, final v hotelCode, final Date useDate) {
        C1346t.f(receiptNo, "receiptNo");
        C1346t.f(hotelCode, "hotelCode");
        C1346t.f(useDate, "useDate");
        return new Ka.a() { // from class: x8.w3
            @Override // Ka.a
            public final Object invoke() {
                return C1867z3.f(this.a, receiptNo, hotelCode, useDate);
            }
        };
    }

    public final Ka.a<h<ReservationScreen>> h(final String id, final p058ta.e type) {
        C1346t.f(id, "id");
        C1346t.f(type, "type");
        return new Ka.a() { // from class: x8.y3
            @Override // Ka.a
            public final Object invoke() {
                return C1867z3.i(type, this, id);
            }
        };
    }
}
