package p296w8;

import C8.ReservationScreen;
import L7.EnumC1461v;
import java.util.Date;
import p049d8.n;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p167m8.e;
import p283v8.i;
import p335z8.b0;

/* JADX INFO: compiled from: ReservationScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lw8/Z3;", "", "Lm8/e;", "logic", "Ld8/n;", "onlineCheckInLogic", "<init>", "(Lm8/e;Ld8/n;)V", "", "id", "Lsa/e;", "type", "Lkotlin/Function0;", "Lv8/i;", "LC8/L;", "h", "(Ljava/lang/String;Lsa/e;)LKa/a;", "receiptNo", "LL7/v;", "hotelCode", "Ljava/util/Date;", "useDate", "e", "(Ljava/lang/String;LL7/v;Ljava/util/Date;)LKa/a;", "d", "(Ljava/lang/String;)LKa/a;", "a", "Lm8/e;", "b", "Ld8/n;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e logic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n onlineCheckInLogic;

    /* JADX INFO: compiled from: ReservationScreenActionCreator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59031a;

        static {
            int[] iArr = new int[p246sa.e.values().length];
            try {
                iArr[p246sa.e.BBQ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p246sa.e.GREETING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p246sa.e.HOTEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p246sa.e.NEHOPS_HOTEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p246sa.e.PROGRAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p246sa.e.RESTAURANT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p246sa.e.SHOW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p246sa.e.SHOW_RESTAURANT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f59031a = iArr;
        }
    }

    public Z3(e logic, n onlineCheckInLogic) {
        C4448t.f(logic, "logic");
        C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
        this.logic = logic;
        this.onlineCheckInLogic = onlineCheckInLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i f(Z3 z10, String str, EnumC1461v enumC1461v, Date date) {
        return new i(new ReservationScreen(null, z10.onlineCheckInLogic.L(str, enumC1461v, date), 1, null), b0.GET_SMART_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i g(Z3 z10, String str) {
        return new i(new ReservationScreen(null, z10.onlineCheckInLogic.K(str), 1, null), b0.GET_SMART_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i i(p246sa.e eVar, Z3 z10, String str) {
        switch (a.f59031a[eVar.ordinal()]) {
            case 1:
                return new i(new ReservationScreen(z10.logic.h(str), null, 2, null), b0.UPDATE);
            case 2:
                return new i(new ReservationScreen(z10.logic.i(str), null, 2, null), b0.UPDATE);
            case 3:
                return new i(new ReservationScreen(z10.logic.j(str), null, 2, null), b0.UPDATE);
            case 4:
                return new i(new ReservationScreen(z10.logic.k(str), null, 2, null), b0.UPDATE);
            case 5:
                return new i(new ReservationScreen(z10.logic.l(str), null, 2, null), b0.UPDATE);
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return new i(new ReservationScreen(z10.logic.p(str), null, 2, null), b0.UPDATE);
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return new i(new ReservationScreen(z10.logic.q(str), null, 2, null), b0.UPDATE);
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return new i(new ReservationScreen(z10.logic.r(str), null, 2, null), b0.UPDATE);
            default:
                return new i(new ReservationScreen(null, null, 3, null), b0.UPDATE);
        }
    }

    public final Ka.a<i<ReservationScreen>> d(final String id) {
        C4448t.f(id, "id");
        return new Ka.a() { // from class: w8.X3
            @Override // Ka.a
            public final Object invoke() {
                return Z3.g(this.f59002a, id);
            }
        };
    }

    public final Ka.a<i<ReservationScreen>> e(final String receiptNo, final EnumC1461v hotelCode, final Date useDate) {
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(hotelCode, "hotelCode");
        C4448t.f(useDate, "useDate");
        return new Ka.a() { // from class: w8.W3
            @Override // Ka.a
            public final Object invoke() {
                return Z3.f(this.f58993a, receiptNo, hotelCode, useDate);
            }
        };
    }

    public final Ka.a<i<ReservationScreen>> h(final String id, final p246sa.e type) {
        C4448t.f(id, "id");
        C4448t.f(type, "type");
        return new Ka.a() { // from class: w8.Y3
            @Override // Ka.a
            public final Object invoke() {
                return Z3.i(type, this, id);
            }
        };
    }
}
