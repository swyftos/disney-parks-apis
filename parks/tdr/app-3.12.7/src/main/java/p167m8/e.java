package p167m8;

import Ka.l;
import L7.EnumC1456p;
import M7.f;
import U7.a;
import io.realm.C3483f0;
import io.realm.EnumC3501i0;
import io.realm.M;
import io.realm.RealmQuery;
import io.realm.W;
import io.realm.Z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jp.tokyodisneyresort.portalapp.domain.apis.ReservationService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowRestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;
import p311xa.A;
import p311xa.C5715e;
import p311xa.C5737p;
import p311xa.Q0;
import p311xa.a1;
import p337za.G;

/* JADX INFO: compiled from: ReservationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010/\u001a\u00020\u0011¢\u0006\u0004\b0\u00101J\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b3\u0010\u000eJ\u0017\u00105\u001a\u0004\u0018\u0001042\u0006\u0010/\u001a\u00020\u0011¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"Lm8/e;", "LU7/a;", "Ljp/tokyodisneyresort/portalapp/domain/apis/ReservationService;", "reservationService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/ReservationService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "v", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "Ljava/util/Date;", "date", "", "LM7/e;", "n", "(Ljava/util/Date;)Ljava/util/List;", "m", "()Ljava/util/List;", "", "id", "Ljp/tokyodisneyresort/portalapp/domain/data/BbqReservationV2;", "h", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/BbqReservationV2;", "Ljp/tokyodisneyresort/portalapp/domain/data/ProgramReservationV2;", "l", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/ProgramReservationV2;", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantReservationV2;", "p", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantReservationV2;", "Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;", "q", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;", "Ljp/tokyodisneyresort/portalapp/domain/data/ShowRestaurantReservationV2;", "r", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/ShowRestaurantReservationV2;", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingReservationV2;", "i", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/GreetingReservationV2;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelReservationV2;", "j", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/HotelReservationV2;", "Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelReservation;", "k", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelReservation;", "response", "Lza/G;", "w", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;)V", "receiptNo", "o", "(Ljava/lang/String;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "s", "LM7/f;", "f", "(Ljava/lang/String;)LM7/f;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/ReservationService;", "c", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ReservationService reservationService;

    /* JADX INFO: compiled from: ReservationLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47905a;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.FUTURE_FASTPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1456p.TODAY_FASTPASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS_AND_REFUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1456p.DAS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC1456p.RDS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC1456p.LRT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_FASTPASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_STANDBY_PASS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_PRIORITY_PASS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC1456p.ENTRY_REQUEST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC1456p.MULTIEXP_USE_DECIDED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f47905a = iArr;
        }
    }

    @p139k7.a
    public e(ReservationService reservationService) {
        C4448t.f(reservationService, "reservationService");
        this.reservationService = reservationService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, io.realm.Z] */
    /* JADX WARN: Type inference failed for: r4v38, types: [T, io.realm.Z] */
    /* JADX WARN: Type inference failed for: r4v39, types: [T, io.realm.Z] */
    /* JADX WARN: Type inference failed for: r4v40, types: [T, io.realm.Z] */
    /* JADX WARN: Type inference failed for: r4v41, types: [T, io.realm.Z] */
    /* JADX WARN: Type inference failed for: r4v42, types: [T, io.realm.Z] */
    /* JADX WARN: Type inference failed for: r4v43, types: [T, io.realm.Z] */
    /* JADX WARN: Type inference failed for: r4v44, types: [T, io.realm.Z] */
    public static final void g(M m10, String str, N n10, M m11) {
        TicketReservationV2 ticketReservationV2 = (TicketReservationV2) m10.x1(TicketReservationV2.class).t("receiptNo", str).x();
        if (ticketReservationV2 != null) {
            n10.f47257a = m10.N0(ticketReservationV2);
        }
        RestaurantReservationV2 restaurantReservationV2 = (RestaurantReservationV2) m10.x1(RestaurantReservationV2.class).t("receiptNo", str).x();
        if (restaurantReservationV2 != null) {
            n10.f47257a = m10.N0(restaurantReservationV2);
        }
        ShowRestaurantReservationV2 showRestaurantReservationV2 = (ShowRestaurantReservationV2) m10.x1(ShowRestaurantReservationV2.class).t("receiptNo", str).x();
        if (showRestaurantReservationV2 != null) {
            n10.f47257a = m10.N0(showRestaurantReservationV2);
        }
        HotelReservationV2 hotelReservationV2 = (HotelReservationV2) m10.x1(HotelReservationV2.class).t("receiptNo", str).x();
        if (hotelReservationV2 != null) {
            n10.f47257a = m10.N0(hotelReservationV2);
        }
        BbqReservationV2 bbqReservationV2 = (BbqReservationV2) m10.x1(BbqReservationV2.class).t("receiptNo", str).x();
        if (bbqReservationV2 != null) {
            n10.f47257a = m10.N0(bbqReservationV2);
        }
        ShowReservationV2 showReservationV2 = (ShowReservationV2) m10.x1(ShowReservationV2.class).t("receiptNo", str).x();
        if (showReservationV2 != null) {
            n10.f47257a = m10.N0(showReservationV2);
        }
        GreetingReservationV2 greetingReservationV2 = (GreetingReservationV2) m10.x1(GreetingReservationV2.class).t("receiptNo", str).x();
        if (greetingReservationV2 != null) {
            n10.f47257a = m10.N0(greetingReservationV2);
        }
        ProgramReservationV2 programReservationV2 = (ProgramReservationV2) m10.x1(ProgramReservationV2.class).t("receiptNo", str).x();
        if (programReservationV2 != null) {
            n10.f47257a = m10.N0(programReservationV2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable t(SmartKeyRealmObject it) {
        C4448t.f(it, "it");
        return it.In();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable u(SmartKeyRealmObject it) {
        C4448t.f(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, e eVar, M m10, M m11) {
        Greeting greeting;
        Shop shop;
        Entertainment entertainment;
        Restaurant restaurant;
        Entertainment entertainment2;
        Restaurant restaurant2;
        for (RestaurantReservationV2 restaurantReservationV2 : reservationHistoriesResponseV2.Ln()) {
            restaurantReservationV2.Wn(UUID.randomUUID().toString());
            Restaurant restaurantQn = restaurantReservationV2.Qn();
            if (restaurantQn != null && (restaurant2 = (Restaurant) m10.x1(Restaurant.class).s("id", Long.valueOf(restaurantQn.getId())).x()) != null) {
                restaurantQn.ao(((Restaurant) m10.N0(restaurant2)).Hn());
            }
        }
        for (ShowRestaurantReservationV2 showRestaurantReservationV2 : reservationHistoriesResponseV2.Mn()) {
            showRestaurantReservationV2.Xn(UUID.randomUUID().toString());
            Entertainment entertainmentLn = showRestaurantReservationV2.Ln();
            if (entertainmentLn != null && (entertainment2 = (Entertainment) m10.x1(Entertainment.class).s("id", Long.valueOf(entertainmentLn.getId())).x()) != null) {
                Entertainment entertainment3 = (Entertainment) m10.N0(entertainment2);
                entertainmentLn.Yn(entertainment3.Gn());
                entertainmentLn.Zn(entertainment3.Tn());
            }
            Restaurant restaurantQn2 = showRestaurantReservationV2.Qn();
            if (restaurantQn2 != null && (restaurant = (Restaurant) m10.x1(Restaurant.class).s("id", Long.valueOf(restaurantQn2.getId())).x()) != null) {
                restaurantQn2.ao(((Restaurant) m10.N0(restaurant)).Hn());
            }
        }
        for (ShowReservationV2 showReservationV2 : reservationHistoriesResponseV2.Nn()) {
            showReservationV2.Xn(UUID.randomUUID().toString());
            Entertainment entertainmentLn2 = showReservationV2.Ln();
            if (entertainmentLn2 != null && (entertainment = (Entertainment) m10.x1(Entertainment.class).s("id", Long.valueOf(entertainmentLn2.getId())).x()) != null) {
                Entertainment entertainment4 = (Entertainment) m10.N0(entertainment);
                entertainmentLn2.Yn(entertainment4.Gn());
                entertainmentLn2.Zn(entertainment4.Tn());
            }
        }
        for (BbqReservationV2 bbqReservationV2 : reservationHistoriesResponseV2.Fn()) {
            bbqReservationV2.Un(UUID.randomUUID().toString());
            Shop shopNn = bbqReservationV2.Nn();
            if (shopNn != null && (shop = (Shop) m10.x1(Shop.class).s("id", Long.valueOf(shopNn.getId())).x()) != null) {
                shopNn.Wn(((Shop) m10.N0(shop)).Hn());
            }
        }
        for (GreetingReservationV2 greetingReservationV2 : reservationHistoriesResponseV2.Gn()) {
            greetingReservationV2.Un(UUID.randomUUID().toString());
            Greeting greetingLn = greetingReservationV2.Ln();
            if (greetingLn != null && (greeting = (Greeting) m10.x1(Greeting.class).s("id", Long.valueOf(greetingLn.getId())).x()) != null) {
                Greeting greeting2 = (Greeting) m10.N0(greeting);
                greetingLn.Rn(greeting2.Hn());
                greetingLn.Sn(greeting2.On());
            }
        }
        Iterator<HotelReservationV2> it = reservationHistoriesResponseV2.In().iterator();
        while (it.hasNext()) {
            it.next().Wn(UUID.randomUUID().toString());
        }
        Iterator<NehopsHotelReservation> it2 = reservationHistoriesResponseV2.Jn().iterator();
        while (it2.hasNext()) {
            it2.next().Tn(UUID.randomUUID().toString());
        }
        Iterator<TicketReservationV2> it3 = reservationHistoriesResponseV2.On().iterator();
        while (it3.hasNext()) {
            it3.next().Sn(UUID.randomUUID().toString());
        }
        Iterator<ProgramReservationV2> it4 = reservationHistoriesResponseV2.Kn().iterator();
        while (it4.hasNext()) {
            it4.next().Rn(UUID.randomUUID().toString());
        }
        eVar.e(m10);
        m10.t1(reservationHistoriesResponseV2);
    }

    public void e(M m10) {
        a.b.a(this, m10);
    }

    public final f f(final String receiptNo) throws IOException {
        C4448t.f(receiptNo, "receiptNo");
        final N n10 = new N();
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: m8.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    e.g(mC, receiptNo, n10, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
            return (f) n10.f47257a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final BbqReservationV2 h(String id) throws IOException {
        Z zN0;
        C4448t.f(id, "id");
        M mC = B0.f46809a.c();
        try {
            BbqReservationV2 bbqReservationV2 = (BbqReservationV2) mC.x1(BbqReservationV2.class).t("id", id).x();
            if (bbqReservationV2 != null) {
                zN0 = mC.N0(bbqReservationV2);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (BbqReservationV2) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final GreetingReservationV2 i(String id) throws IOException {
        Z zN0;
        C4448t.f(id, "id");
        M mC = B0.f46809a.c();
        try {
            GreetingReservationV2 greetingReservationV2 = (GreetingReservationV2) mC.x1(GreetingReservationV2.class).t("id", id).x();
            if (greetingReservationV2 != null) {
                zN0 = mC.N0(greetingReservationV2);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (GreetingReservationV2) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final HotelReservationV2 j(String id) throws IOException {
        Z zN0;
        C4448t.f(id, "id");
        M mC = B0.f46809a.c();
        try {
            HotelReservationV2 hotelReservationV2 = (HotelReservationV2) mC.x1(HotelReservationV2.class).t("id", id).x();
            if (hotelReservationV2 != null) {
                zN0 = mC.N0(hotelReservationV2);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (HotelReservationV2) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final NehopsHotelReservation k(String id) throws IOException {
        C4448t.f(id, "id");
        M mC = B0.f46809a.c();
        try {
            NehopsHotelReservation nehopsHotelReservation = (NehopsHotelReservation) mC.x1(NehopsHotelReservation.class).t("id", id).x();
            NehopsHotelReservation nehopsHotelReservation2 = nehopsHotelReservation != null ? (NehopsHotelReservation) mC.N0(nehopsHotelReservation) : null;
            Ia.b.a(mC, null);
            return nehopsHotelReservation2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final ProgramReservationV2 l(String id) throws IOException {
        Z zN0;
        C4448t.f(id, "id");
        M mC = B0.f46809a.c();
        try {
            ProgramReservationV2 programReservationV2 = (ProgramReservationV2) mC.x1(ProgramReservationV2.class).t("id", id).x();
            if (programReservationV2 != null) {
                zN0 = mC.N0(programReservationV2);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (ProgramReservationV2) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0510 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x000b, B:5:0x0019, B:6:0x002c, B:8:0x0032, B:11:0x0043, B:12:0x004c, B:14:0x0052, B:15:0x0065, B:17:0x006b, B:18:0x007d, B:19:0x0081, B:20:0x0092, B:22:0x0098, B:23:0x00a6, B:24:0x00be, B:26:0x00c4, B:27:0x00d2, B:28:0x00db, B:30:0x00e1, B:31:0x00f4, B:33:0x00fa, B:34:0x010c, B:35:0x0110, B:36:0x0121, B:38:0x0127, B:39:0x0135, B:40:0x014d, B:42:0x0153, B:43:0x0161, B:44:0x016a, B:46:0x0170, B:47:0x0183, B:49:0x0189, B:50:0x019b, B:51:0x019f, B:52:0x01b0, B:54:0x01b6, B:55:0x01c4, B:56:0x01dc, B:58:0x01e2, B:59:0x01f0, B:60:0x01f9, B:62:0x01ff, B:63:0x0212, B:65:0x0218, B:66:0x022a, B:67:0x022e, B:68:0x023f, B:70:0x0245, B:71:0x0253, B:72:0x026b, B:74:0x0271, B:75:0x027f, B:76:0x0288, B:78:0x028e, B:79:0x02a1, B:81:0x02a7, B:82:0x02b9, B:83:0x02bd, B:84:0x02ce, B:86:0x02d4, B:87:0x02e2, B:88:0x02fa, B:90:0x0300, B:91:0x030e, B:92:0x0317, B:94:0x031d, B:95:0x0330, B:97:0x0336, B:98:0x0348, B:99:0x034c, B:100:0x035d, B:102:0x0363, B:103:0x0371, B:104:0x0389, B:106:0x038f, B:107:0x039d, B:108:0x03a6, B:110:0x03ac, B:111:0x03bf, B:113:0x03c5, B:114:0x03d7, B:115:0x03db, B:116:0x03ec, B:118:0x03f2, B:119:0x0400, B:120:0x0418, B:122:0x041e, B:123:0x042c, B:124:0x0435, B:126:0x043b, B:127:0x044e, B:129:0x0454, B:130:0x0466, B:131:0x046a, B:132:0x047b, B:134:0x0481, B:135:0x048f, B:136:0x0496, B:138:0x04b0, B:139:0x04b3, B:140:0x04c8, B:142:0x04cf, B:147:0x04e7, B:158:0x050c, B:160:0x0510, B:149:0x04eb, B:150:0x04f3, B:152:0x04fd, B:145:0x04de), top: B:173:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:164:0x052d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0545 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0527 A[SYNTHETIC] */
    public final List<Date> m() throws IOException {
        Object next;
        Calendar calendar;
        Calendar calendar2;
        ArrayList arrayList;
        boolean zV;
        ArrayList arrayList2 = new ArrayList();
        M mC = B0.f46809a.c();
        try {
            ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = (ReservationHistoriesResponseV2) mC.x1(ReservationHistoriesResponseV2.class).x();
            if (reservationHistoriesResponseV2 != null) {
                W<RestaurantReservationV2> wLn = reservationHistoriesResponseV2.Ln();
                ArrayList<W> arrayList3 = new ArrayList(C4423q.v(wLn, 10));
                Iterator<RestaurantReservationV2> it = wLn.iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next().Kn());
                }
                ArrayList arrayList4 = new ArrayList();
                for (W w10 : arrayList3) {
                    ArrayList arrayList5 = new ArrayList(C4423q.v(w10, 10));
                    Iterator<E> it2 = w10.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(O.c(((RealmString) it2.next()).Fn()));
                    }
                    C4423q.B(arrayList4, arrayList5);
                }
                W<RestaurantReservationV2> wLn2 = reservationHistoriesResponseV2.Ln();
                ArrayList arrayList6 = new ArrayList(C4423q.v(wLn2, 10));
                Iterator<RestaurantReservationV2> it3 = wLn2.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(it3.next().Tn());
                }
                arrayList2.addAll(C4423q.J0(arrayList4, arrayList6));
                W<ShowRestaurantReservationV2> wMn = reservationHistoriesResponseV2.Mn();
                ArrayList<W> arrayList7 = new ArrayList(C4423q.v(wMn, 10));
                Iterator<ShowRestaurantReservationV2> it4 = wMn.iterator();
                while (it4.hasNext()) {
                    arrayList7.add(it4.next().Kn());
                }
                ArrayList arrayList8 = new ArrayList();
                for (W w11 : arrayList7) {
                    ArrayList arrayList9 = new ArrayList(C4423q.v(w11, 10));
                    Iterator<E> it5 = w11.iterator();
                    while (it5.hasNext()) {
                        arrayList9.add(O.c(((RealmString) it5.next()).Fn()));
                    }
                    C4423q.B(arrayList8, arrayList9);
                }
                W<ShowRestaurantReservationV2> wMn2 = reservationHistoriesResponseV2.Mn();
                ArrayList arrayList10 = new ArrayList(C4423q.v(wMn2, 10));
                Iterator<ShowRestaurantReservationV2> it6 = wMn2.iterator();
                while (it6.hasNext()) {
                    arrayList10.add(it6.next().Tn());
                }
                arrayList2.addAll(C4423q.J0(arrayList8, arrayList10));
                W<HotelReservationV2> wIn = reservationHistoriesResponseV2.In();
                ArrayList<W> arrayList11 = new ArrayList(C4423q.v(wIn, 10));
                Iterator<HotelReservationV2> it7 = wIn.iterator();
                while (it7.hasNext()) {
                    arrayList11.add(it7.next().Kn());
                }
                ArrayList arrayList12 = new ArrayList();
                for (W w12 : arrayList11) {
                    ArrayList arrayList13 = new ArrayList(C4423q.v(w12, 10));
                    Iterator<E> it8 = w12.iterator();
                    while (it8.hasNext()) {
                        arrayList13.add(O.c(((RealmString) it8.next()).Fn()));
                    }
                    C4423q.B(arrayList12, arrayList13);
                }
                W<HotelReservationV2> wIn2 = reservationHistoriesResponseV2.In();
                ArrayList arrayList14 = new ArrayList(C4423q.v(wIn2, 10));
                Iterator<HotelReservationV2> it9 = wIn2.iterator();
                while (it9.hasNext()) {
                    arrayList14.add(it9.next().Vn());
                }
                arrayList2.addAll(C4423q.J0(arrayList12, arrayList14));
                W<NehopsHotelReservation> wJn = reservationHistoriesResponseV2.Jn();
                ArrayList<W> arrayList15 = new ArrayList(C4423q.v(wJn, 10));
                Iterator<NehopsHotelReservation> it10 = wJn.iterator();
                while (it10.hasNext()) {
                    arrayList15.add(it10.next().Hn());
                }
                ArrayList arrayList16 = new ArrayList();
                for (W w13 : arrayList15) {
                    ArrayList arrayList17 = new ArrayList(C4423q.v(w13, 10));
                    Iterator<E> it11 = w13.iterator();
                    while (it11.hasNext()) {
                        arrayList17.add(O.c(((RealmString) it11.next()).Fn()));
                    }
                    C4423q.B(arrayList16, arrayList17);
                }
                W<NehopsHotelReservation> wJn2 = reservationHistoriesResponseV2.Jn();
                ArrayList arrayList18 = new ArrayList(C4423q.v(wJn2, 10));
                Iterator<NehopsHotelReservation> it12 = wJn2.iterator();
                while (it12.hasNext()) {
                    arrayList18.add(it12.next().Rn());
                }
                arrayList2.addAll(C4423q.J0(arrayList16, arrayList18));
                W<BbqReservationV2> wFn = reservationHistoriesResponseV2.Fn();
                ArrayList<W> arrayList19 = new ArrayList(C4423q.v(wFn, 10));
                Iterator<BbqReservationV2> it13 = wFn.iterator();
                while (it13.hasNext()) {
                    arrayList19.add(it13.next().Hn());
                }
                ArrayList arrayList20 = new ArrayList();
                for (W w14 : arrayList19) {
                    ArrayList arrayList21 = new ArrayList(C4423q.v(w14, 10));
                    Iterator<E> it14 = w14.iterator();
                    while (it14.hasNext()) {
                        arrayList21.add(O.c(((RealmString) it14.next()).Fn()));
                    }
                    C4423q.B(arrayList20, arrayList21);
                }
                W<BbqReservationV2> wFn2 = reservationHistoriesResponseV2.Fn();
                ArrayList arrayList22 = new ArrayList(C4423q.v(wFn2, 10));
                Iterator<BbqReservationV2> it15 = wFn2.iterator();
                while (it15.hasNext()) {
                    arrayList22.add(it15.next().Pn());
                }
                arrayList2.addAll(C4423q.J0(arrayList20, arrayList22));
                W<ShowReservationV2> wNn = reservationHistoriesResponseV2.Nn();
                ArrayList<W> arrayList23 = new ArrayList(C4423q.v(wNn, 10));
                Iterator<ShowReservationV2> it16 = wNn.iterator();
                while (it16.hasNext()) {
                    arrayList23.add(it16.next().Kn());
                }
                ArrayList arrayList24 = new ArrayList();
                for (W w15 : arrayList23) {
                    ArrayList arrayList25 = new ArrayList(C4423q.v(w15, 10));
                    Iterator<E> it17 = w15.iterator();
                    while (it17.hasNext()) {
                        arrayList25.add(O.c(((RealmString) it17.next()).Fn()));
                    }
                    C4423q.B(arrayList24, arrayList25);
                }
                W<ShowReservationV2> wNn2 = reservationHistoriesResponseV2.Nn();
                ArrayList arrayList26 = new ArrayList(C4423q.v(wNn2, 10));
                Iterator<ShowReservationV2> it18 = wNn2.iterator();
                while (it18.hasNext()) {
                    arrayList26.add(it18.next().Un());
                }
                arrayList2.addAll(C4423q.J0(arrayList24, arrayList26));
                W<GreetingReservationV2> wGn = reservationHistoriesResponseV2.Gn();
                ArrayList<W> arrayList27 = new ArrayList(C4423q.v(wGn, 10));
                Iterator<GreetingReservationV2> it19 = wGn.iterator();
                while (it19.hasNext()) {
                    arrayList27.add(it19.next().Kn());
                }
                ArrayList arrayList28 = new ArrayList();
                for (W w16 : arrayList27) {
                    ArrayList arrayList29 = new ArrayList(C4423q.v(w16, 10));
                    Iterator<E> it20 = w16.iterator();
                    while (it20.hasNext()) {
                        arrayList29.add(O.c(((RealmString) it20.next()).Fn()));
                    }
                    C4423q.B(arrayList28, arrayList29);
                }
                W<GreetingReservationV2> wGn2 = reservationHistoriesResponseV2.Gn();
                ArrayList arrayList30 = new ArrayList(C4423q.v(wGn2, 10));
                Iterator<GreetingReservationV2> it21 = wGn2.iterator();
                while (it21.hasNext()) {
                    arrayList30.add(it21.next().Rn());
                }
                arrayList2.addAll(C4423q.J0(arrayList28, arrayList30));
                W<ProgramReservationV2> wKn = reservationHistoriesResponseV2.Kn();
                ArrayList<W> arrayList31 = new ArrayList(C4423q.v(wKn, 10));
                Iterator<ProgramReservationV2> it22 = wKn.iterator();
                while (it22.hasNext()) {
                    arrayList31.add(it22.next().In());
                }
                ArrayList arrayList32 = new ArrayList();
                for (W w17 : arrayList31) {
                    ArrayList arrayList33 = new ArrayList(C4423q.v(w17, 10));
                    Iterator<E> it23 = w17.iterator();
                    while (it23.hasNext()) {
                        arrayList33.add(O.c(((RealmString) it23.next()).Fn()));
                    }
                    C4423q.B(arrayList32, arrayList33);
                }
                W<ProgramReservationV2> wKn2 = reservationHistoriesResponseV2.Kn();
                ArrayList arrayList34 = new ArrayList(C4423q.v(wKn2, 10));
                Iterator<ProgramReservationV2> it24 = wKn2.iterator();
                while (it24.hasNext()) {
                    arrayList34.add(it24.next().Pn());
                }
                arrayList2.addAll(C4423q.J0(arrayList32, arrayList34));
            }
            Date date = new Date();
            C3483f0 c3483f0W = mC.x1(FastPassStandardV2.class).w();
            C4448t.e(c3483f0W, "findAll(...)");
            if (!c3483f0W.isEmpty()) {
                arrayList2.add(date);
            }
            List listW0 = mC.W0(mC.x1(FastPassNonStandardV3.class).w());
            C4448t.c(listW0);
            Iterator it25 = listW0.iterator();
            do {
                if (it25.hasNext()) {
                    next = it25.next();
                    FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) next;
                    EnumC1456p enumC1456pOn = fastPassNonStandardV3.On();
                    zV = false;
                    switch (enumC1456pOn == null ? -1 : b.f47905a[enumC1456pOn.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            if (fastPassNonStandardV3.ue().after(date) || C5737p.l(fastPassNonStandardV3.ue(), date)) {
                                zV = true;
                            }
                            break;
                        case 4:
                        case 5:
                        case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                            C4448t.c(fastPassNonStandardV3);
                            zV = A.v(fastPassNonStandardV3, date);
                            break;
                    }
                } else {
                    next = null;
                }
                if (((FastPassNonStandardV3) next) != null) {
                    arrayList2.add(date);
                }
                Ia.b.a(mC, null);
                calendar = Calendar.getInstance();
                calendar2 = Calendar.getInstance();
                arrayList = new ArrayList();
                for (Object obj : arrayList2) {
                    calendar2.setTime((Date) obj);
                    C4448t.e(calendar2, "apply(...)");
                    C4448t.c(calendar);
                    if (C5715e.b(calendar2, calendar)) {
                        arrayList.add(obj);
                    }
                }
                arrayList2.removeAll(arrayList);
                return arrayList2;
            } while (!zV);
            if (((FastPassNonStandardV3) next) != null) {
                arrayList2.add(date);
            }
            Ia.b.a(mC, null);
            calendar = Calendar.getInstance();
            calendar2 = Calendar.getInstance();
            arrayList = new ArrayList();
            while (r3.hasNext()) {
                calendar2.setTime((Date) obj);
                C4448t.e(calendar2, "apply(...)");
                C4448t.c(calendar);
                if (C5715e.b(calendar2, calendar)) {
                    arrayList.add(obj);
                }
            }
            arrayList2.removeAll(arrayList);
            return arrayList2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<M7.e> n(Date date) throws IOException {
        C4448t.f(date, "date");
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        C4448t.e(calendar, "apply(...)");
        Date time = C5715e.e(calendar).getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        C4448t.e(calendar2, "apply(...)");
        Date time2 = C5715e.f(calendar2).getTime();
        M mC = B0.f46809a.c();
        try {
            RealmQuery realmQueryF = mC.x1(RestaurantReservationV2.class).c("useDate", time, time2).F("useDateTime");
            EnumC3501i0 enumC3501i0 = EnumC3501i0.ASCENDING;
            C3483f0 c3483f0W = realmQueryF.N("useDateTime", enumC3501i0).w();
            C3483f0 c3483f0W2 = mC.x1(RestaurantReservationV2.class).c("useDate", time, time2).G("useDateTime").w();
            if (c3483f0W != null) {
                arrayList.addAll(mC.W0(c3483f0W));
            }
            if (c3483f0W2 != null) {
                arrayList.addAll(mC.W0(c3483f0W2));
            }
            C3483f0 c3483f0W3 = mC.x1(ShowReservationV2.class).c("useDate", time, time2).F("useDateTime").N("useDateTime", enumC3501i0).w();
            C3483f0 c3483f0W4 = mC.x1(ShowReservationV2.class).c("useDate", time, time2).G("useDateTime").w();
            if (c3483f0W3 != null) {
                arrayList.addAll(mC.W0(c3483f0W3));
            }
            if (c3483f0W4 != null) {
                arrayList.addAll(mC.W0(c3483f0W4));
            }
            C3483f0 c3483f0W5 = mC.x1(ShowRestaurantReservationV2.class).c("useDate", time, time2).F("useDateTime").N("useDateTime", enumC3501i0).w();
            C3483f0 c3483f0W6 = mC.x1(ShowRestaurantReservationV2.class).c("useDate", time, time2).G("useDateTime").w();
            if (c3483f0W5 != null) {
                arrayList.addAll(mC.W0(c3483f0W5));
            }
            if (c3483f0W6 != null) {
                arrayList.addAll(mC.W0(c3483f0W6));
            }
            C3483f0 c3483f0W7 = mC.x1(BbqReservationV2.class).c("useDate", time, time2).F("useDateTime").N("useDateTime", enumC3501i0).w();
            C3483f0 c3483f0W8 = mC.x1(BbqReservationV2.class).c("useDate", time, time2).G("useDateTime").w();
            if (c3483f0W7 != null) {
                arrayList.addAll(mC.W0(c3483f0W7));
            }
            if (c3483f0W8 != null) {
                arrayList.addAll(mC.W0(c3483f0W8));
            }
            C3483f0 c3483f0W9 = mC.x1(GreetingReservationV2.class).c("useDate", time, time2).F("useDateTime").N("useDateTime", enumC3501i0).w();
            C3483f0 c3483f0W10 = mC.x1(GreetingReservationV2.class).c("useDate", time, time2).G("useDateTime").w();
            if (c3483f0W9 != null) {
                arrayList.addAll(mC.W0(c3483f0W9));
            }
            if (c3483f0W10 != null) {
                arrayList.addAll(mC.W0(c3483f0W10));
            }
            C3483f0 c3483f0W11 = mC.x1(ProgramReservationV2.class).c("useDate", time, time2).F("useDateTime").N("useDateTime", enumC3501i0).w();
            C3483f0 c3483f0W12 = mC.x1(ProgramReservationV2.class).c("useDate", time, time2).G("useDateTime").w();
            if (c3483f0W11 != null) {
                arrayList.addAll(mC.W0(c3483f0W11));
            }
            if (c3483f0W12 != null) {
                arrayList.addAll(mC.W0(c3483f0W12));
            }
            Calendar calendar3 = Calendar.getInstance();
            calendar3.add(5, -1);
            C4448t.c(calendar3);
            C5715e.e(calendar3);
            Date time3 = calendar3.getTime();
            C3483f0 c3483f0W13 = mC.x1(HotelReservationV2.class).c("useDate", time3, time2).N("useDate", enumC3501i0).w();
            if (c3483f0W13 != null) {
                List listW0 = mC.W0(c3483f0W13);
                C4448t.e(listW0, "copyFromRealm(...)");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listW0) {
                    if (C5737p.l(((HotelReservationV2) obj).Vn(), date)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            C3483f0 c3483f0W14 = mC.x1(NehopsHotelReservation.class).c("useDate", time3, time2).N("useDate", EnumC3501i0.ASCENDING).w();
            if (c3483f0W14 != null) {
                List listW1 = mC.W0(c3483f0W14);
                C4448t.e(listW1, "copyFromRealm(...)");
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listW1) {
                    if (C5737p.l(((NehopsHotelReservation) obj2).Rn(), date)) {
                        arrayList3.add(obj2);
                    }
                }
                arrayList.addAll(arrayList3);
            }
            Ia.b.a(mC, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<M7.e> o(String receiptNo) throws IOException {
        C4448t.f(receiptNo, "receiptNo");
        ArrayList arrayList = new ArrayList();
        M mC = B0.f46809a.c();
        try {
            ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = (ReservationHistoriesResponseV2) mC.x1(ReservationHistoriesResponseV2.class).x();
            if (reservationHistoriesResponseV2 != null) {
                arrayList.addAll(mC.W0(reservationHistoriesResponseV2.Ln()));
                arrayList.addAll(mC.W0(reservationHistoriesResponseV2.Nn()));
                arrayList.addAll(mC.W0(reservationHistoriesResponseV2.Mn()));
                arrayList.addAll(mC.W0(reservationHistoriesResponseV2.Fn()));
                arrayList.addAll(mC.W0(reservationHistoriesResponseV2.Gn()));
                arrayList.addAll(mC.W0(reservationHistoriesResponseV2.Kn()));
                arrayList.addAll(mC.W0(reservationHistoriesResponseV2.In()));
                arrayList.addAll(mC.W0(reservationHistoriesResponseV2.Jn()));
                arrayList.addAll(mC.W0(reservationHistoriesResponseV2.On()));
            }
            Ia.b.a(mC, null);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (C4448t.a(Q0.H((M7.e) obj), receiptNo)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final RestaurantReservationV2 p(String id) throws IOException {
        Z zN0;
        C4448t.f(id, "id");
        M mC = B0.f46809a.c();
        try {
            RestaurantReservationV2 restaurantReservationV2 = (RestaurantReservationV2) mC.x1(RestaurantReservationV2.class).t("id", id).x();
            if (restaurantReservationV2 != null) {
                zN0 = mC.N0(restaurantReservationV2);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (RestaurantReservationV2) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final ShowReservationV2 q(String id) throws IOException {
        Z zN0;
        C4448t.f(id, "id");
        M mC = B0.f46809a.c();
        try {
            ShowReservationV2 showReservationV2 = (ShowReservationV2) mC.x1(ShowReservationV2.class).t("id", id).x();
            if (showReservationV2 != null) {
                zN0 = mC.N0(showReservationV2);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (ShowReservationV2) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final ShowRestaurantReservationV2 r(String id) throws IOException {
        Z zN0;
        C4448t.f(id, "id");
        M mC = B0.f46809a.c();
        try {
            ShowRestaurantReservationV2 showRestaurantReservationV2 = (ShowRestaurantReservationV2) mC.x1(ShowRestaurantReservationV2.class).t("id", id).x();
            if (showRestaurantReservationV2 != null) {
                zN0 = mC.N0(showRestaurantReservationV2);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (ShowRestaurantReservationV2) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<SmartKeyRealmObject> s(Date date) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (date != null) {
            List<SmartKeyRealmObject> listK = C4423q.k();
            M mC = B0.f46809a.c();
            try {
                C3483f0 c3483f0W = mC.x1(SmartKeyRealmObject.class).w();
                if (c3483f0W != null) {
                    listK = mC.W0(c3483f0W);
                    G g10 = G.f62060a;
                }
                Ia.b.a(mC, null);
                for (SmartKeyRealmObject smartKeyRealmObject : listK) {
                    if (a1.E(smartKeyRealmObject, date) && a1.F(smartKeyRealmObject)) {
                        arrayList.add(smartKeyRealmObject);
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
        return C4423q.T0(arrayList, Ba.a.b(new l() { // from class: m8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return e.t((SmartKeyRealmObject) obj);
            }
        }, new l() { // from class: m8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return e.u((SmartKeyRealmObject) obj);
            }
        }));
    }

    public final ReservationHistoriesResponseV2 v() throws ServerErrorException {
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2Body = this.reservationService.requestReservationHistories().execute().body();
        if (reservationHistoriesResponseV2Body != null) {
            return reservationHistoriesResponseV2Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void w(final ReservationHistoriesResponseV2 response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: m8.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    e.x(response, this, mC, m10);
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
