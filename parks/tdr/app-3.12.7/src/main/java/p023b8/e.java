package p023b8;

import L7.EnumC1456p;
import M7.e;
import O7.WinningEntryRequest;
import Q7.f;
import R7.FastPassNonStandardInfoV2;
import R7.c;
import R7.l;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.r;
import p009a8.i;
import p088g8.k;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.C;
import p311xa.A;
import p311xa.C5737p;
import p311xa.C5756z;
import p311xa.Q0;

/* JADX INFO: compiled from: MyPlanLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#¨\u0006$"}, d2 = {"Lb8/e;", "", "Lm8/e;", "reservationLogic", "Lp8/C;", "ticketLogic", "LR7/l;", "fastPassLogic", "LQ7/f;", "facilityLogic", "Lg8/k;", "premierAccessLogic", "La8/f;", "mobileOrderLogic", "<init>", "(Lm8/e;Lp8/C;LR7/l;LQ7/f;Lg8/k;La8/f;)V", "Ljava/util/Date;", "date", "", "LM7/e;", "f", "(Ljava/util/Date;)Ljava/util/List;", "LPa/a;", "dateRange", "e", "(LPa/a;)Ljava/util/List;", "a", "Lm8/e;", "b", "Lp8/C;", "c", "LR7/l;", "d", "LQ7/f;", "Lg8/k;", "La8/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p167m8.e reservationLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C ticketLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p009a8.f mobileOrderLogic;

    /* JADX INFO: compiled from: MyPlanLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22770a;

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
                iArr[EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC1456p.MULTIEXP_USE_DECIDED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC1456p.DAS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC1456p.RDS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC1456p.LRT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_FASTPASS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC1456p.ENTRY_REQUEST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_STANDBY_PASS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_PRIORITY_PASS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC1456p.REFUND.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC1456p.REFUND_ENTERTAINMENT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC1456p.REFUND_DECIDED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            f22770a = iArr;
        }
    }

    @p139k7.a
    public e(p167m8.e reservationLogic, C ticketLogic, l fastPassLogic, f facilityLogic, k premierAccessLogic, p009a8.f mobileOrderLogic) {
        C4448t.f(reservationLogic, "reservationLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(mobileOrderLogic, "mobileOrderLogic");
        this.reservationLogic = reservationLogic;
        this.ticketLogic = ticketLogic;
        this.fastPassLogic = fastPassLogic;
        this.facilityLogic = facilityLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.mobileOrderLogic = mobileOrderLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable g(M7.e it) {
        C4448t.f(it, "it");
        return Boolean.valueOf(Q0.Q(it) == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable h(M7.e it) {
        C4448t.f(it, "it");
        return Q0.Q(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable i(M7.e it) {
        C4448t.f(it, "it");
        return Boolean.valueOf((it instanceof HotelReservationV2) || (it instanceof NehopsHotelReservation));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable j(M7.e it) {
        C4448t.f(it, "it");
        return Boolean.valueOf((it instanceof FastPassNonStandardInfoV2) && !A.z((FastPassNonStandardInfoV2) it));
    }

    /* JADX WARN: Code duplicated, block: B:69:0x016a  */
    public final List<M7.e> e(Pa.a<Date> dateRange) throws IOException {
        boolean z10;
        C4448t.f(dateRange, "dateRange");
        ArrayList arrayList = new ArrayList();
        List<M7.e> listN = this.reservationLogic.n(new Date());
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listN.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Date dateQ = Q0.Q((M7.e) next);
            if (dateQ != null ? dateRange.d(dateQ) : false) {
                arrayList2.add(next);
            }
        }
        C4423q.B(arrayList, arrayList2);
        List<WinningEntryRequest> listY = this.ticketLogic.Y();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listY) {
            Date dateQ2 = Q0.Q((WinningEntryRequest) obj);
            if (dateQ2 != null ? dateRange.d(dateQ2) : false) {
                arrayList3.add(obj);
            }
        }
        C4423q.B(arrayList, arrayList3);
        List<FastPassStandardV2> listZ = this.fastPassLogic.z();
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it2 = listZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) it2.next();
            f fVar = this.facilityLogic;
            FastPassAvailableFacility fastPassAvailableFacilityFn = fastPassStandardV2.Fn();
            c cVarA = p311xa.C.a(fastPassStandardV2, fVar.x(fastPassAvailableFacilityFn != null ? fastPassAvailableFacilityFn.a4() : null));
            if (cVarA != null) {
                arrayList4.add(cVarA);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList4.iterator();
        while (true) {
            boolean z11 = true;
            if (!it3.hasNext()) {
                break;
            }
            Object next2 = it3.next();
            c cVar = (c) next2;
            if (!A.j(cVar) || (!dateRange.d(cVar.getStartDateTime()) && !dateRange.d(cVar.getEndDateTime()))) {
                z11 = false;
            }
            if (z11) {
                arrayList5.add(next2);
            }
        }
        C4423q.B(arrayList, arrayList5);
        List<FastPassNonStandardV3> listX = this.fastPassLogic.x();
        ArrayList arrayList6 = new ArrayList();
        for (FastPassNonStandardV3 fastPassNonStandardV3 : listX) {
            f fVar2 = this.facilityLogic;
            RealmString realmString = (RealmString) C4423q.n0(fastPassNonStandardV3.Fn());
            M7.a aVarX = fVar2.x(realmString != null ? realmString.Fn() : null);
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2B = aVarX != null ? FastPassNonStandardInfoV2.INSTANCE.b(fastPassNonStandardV3, aVarX) : null;
            if (fastPassNonStandardInfoV2B != null) {
                arrayList6.add(fastPassNonStandardInfoV2B);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : arrayList6) {
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) obj2;
            EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
            switch (fastPassNonStandardType == null ? -1 : a.f22770a[fastPassNonStandardType.ordinal()]) {
                case 9:
                case 10:
                case 11:
                    if (A.j(fastPassNonStandardInfoV2) && dateRange.d(fastPassNonStandardInfoV2.getStartDateTime())) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    break;
                case 12:
                case 13:
                    if (!A.j(fastPassNonStandardInfoV2)) {
                        z10 = false;
                    } else if (dateRange.d(fastPassNonStandardInfoV2.getStartDateTime()) || dateRange.d(fastPassNonStandardInfoV2.getEndDateTime())) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    break;
                default:
                    z10 = false;
                    break;
            }
            if (z10) {
                arrayList7.add(obj2);
            }
        }
        C4423q.B(arrayList, arrayList7);
        List<PremierAccessContentV3> listJ = this.premierAccessLogic.j();
        ArrayList arrayList8 = new ArrayList();
        for (PremierAccessContentV3 premierAccessContentV3 : listJ) {
            p088g8.f.Companion companion = p088g8.f.INSTANCE;
            f fVar3 = this.facilityLogic;
            PremierAccessAvailableFacility premierAccessAvailableFacilityGn = premierAccessContentV3.Gn();
            p088g8.f fVarB = p088g8.f.Companion.b(companion, premierAccessContentV3, fVar3.x(premierAccessAvailableFacilityGn != null ? premierAccessAvailableFacilityGn.a4() : null), null, 4, null);
            if (fVarB != null) {
                arrayList8.add(fVarB);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj3 : arrayList8) {
            p088g8.f fVar4 = (p088g8.f) obj3;
            if (A.j(fVar4) && (dateRange.d(fVar4.getStartDateTime()) || dateRange.d(fVar4.getEndDateTime()))) {
                arrayList9.add(obj3);
            }
        }
        C4423q.B(arrayList, arrayList9);
        List<MobileOrderOrderInfo> listL = this.mobileOrderLogic.l();
        ArrayList arrayList10 = new ArrayList();
        for (MobileOrderOrderInfo mobileOrderOrderInfo : listL) {
            Restaurant restaurantE = this.facilityLogic.E(mobileOrderOrderInfo.a4());
            i iVar = restaurantE != null ? new i(mobileOrderOrderInfo, restaurantE) : null;
            if (iVar != null) {
                arrayList10.add(iVar);
            }
        }
        ArrayList arrayList11 = new ArrayList();
        for (Object obj4 : arrayList10) {
            i iVar2 = (i) obj4;
            Pa.a aVarB = Pa.f.b(iVar2.getStartAt(), iVar2.getEndAt());
            if (dateRange.d(iVar2.getStartAt()) || dateRange.d(iVar2.getEndAt()) || aVarB.d(dateRange.a()) || aVarB.d(dateRange.g())) {
                arrayList11.add(obj4);
            }
        }
        C4423q.B(arrayList, arrayList11);
        ArrayList arrayList12 = new ArrayList();
        for (Object obj5 : arrayList) {
            if (!Q0.w((M7.e) obj5)) {
                arrayList12.add(obj5);
            }
        }
        return arrayList12;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[LOOP:4: B:61:0x012f->B:126:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x011d  */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135  */
    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    public final List<M7.e> f(Date date) throws IOException {
        boolean z10;
        W<FastPassNonStandardEntitlementV3> wIn;
        Iterator<FastPassNonStandardEntitlementV3> it;
        FastPassNonStandardEntitlementV3 next;
        boolean z11;
        C4448t.f(date, "date");
        ArrayList arrayList = new ArrayList();
        C4423q.B(arrayList, this.reservationLogic.n(date));
        List<WinningEntryRequest> listY = this.ticketLogic.Y();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listY) {
            Date dateQ = Q0.Q((WinningEntryRequest) obj);
            if (dateQ != null ? C5737p.l(dateQ, date) : false) {
                arrayList2.add(obj);
            }
        }
        C4423q.B(arrayList, arrayList2);
        Date dateB = r.b();
        List<FastPassStandardV2> listR = this.fastPassLogic.r(date);
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = listR.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) it2.next();
            f fVar = this.facilityLogic;
            FastPassAvailableFacility fastPassAvailableFacilityFn = fastPassStandardV2.Fn();
            c cVarA = p311xa.C.a(fastPassStandardV2, fVar.x(fastPassAvailableFacilityFn != null ? fastPassAvailableFacilityFn.a4() : null));
            if (cVarA != null) {
                arrayList3.add(cVarA);
            }
        }
        C4423q.B(arrayList, arrayList3);
        List<PremierAccessContentV3> listF = this.premierAccessLogic.f(date);
        ArrayList arrayList4 = new ArrayList();
        for (PremierAccessContentV3 premierAccessContentV3 : listF) {
            p088g8.f.Companion companion = p088g8.f.INSTANCE;
            f fVar2 = this.facilityLogic;
            PremierAccessAvailableFacility premierAccessAvailableFacilityGn = premierAccessContentV3.Gn();
            p088g8.f fVarB = p088g8.f.Companion.b(companion, premierAccessContentV3, fVar2.k(premierAccessAvailableFacilityGn != null ? premierAccessAvailableFacilityGn.a4() : null), null, 4, null);
            if (fVarB != null) {
                arrayList4.add(fVarB);
            }
        }
        C4423q.B(arrayList, arrayList4);
        List<FastPassNonStandardV3> listO = this.fastPassLogic.o();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : listO) {
            FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) obj2;
            EnumC1456p enumC1456pOn = fastPassNonStandardV3.On();
            switch (enumC1456pOn == null ? -1 : a.f22770a[enumC1456pOn.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    if ((fastPassNonStandardV3.ue().after(date) || C5737p.l(fastPassNonStandardV3.ue(), date)) && C5737p.l(dateB, date)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    break;
                case 4:
                case 5:
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    Date dateNn = fastPassNonStandardV3.Nn();
                    if (dateNn == null || !C5737p.l(dateNn, date)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    Date dateJ = C5737p.j(fastPassNonStandardV3.S8());
                    if (date.compareTo(C5737p.k(fastPassNonStandardV3.ue())) > 0 || date.compareTo(dateJ) < 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    break;
                case 16:
                case 17:
                case 18:
                    Date dateMn = fastPassNonStandardV3.Mn();
                    if (!(dateMn != null && C5737p.l(dateMn, dateB))) {
                        Date dateMn2 = fastPassNonStandardV3.Mn();
                        if (!(dateMn2 != null && dateMn2.after(dateB))) {
                            z10 = false;
                        } else if (C5737p.l(dateB, date)) {
                            wIn = fastPassNonStandardV3.In();
                            if (wIn == null) {
                                it = wIn.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        C4448t.c(next);
                                        if (C5756z.a(next)) {
                                            z11 = true;
                                        }
                                    } else {
                                        z11 = false;
                                    }
                                }
                            } else {
                                it = wIn.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        C4448t.c(next);
                                        if (C5756z.a(next)) {
                                            z11 = true;
                                        }
                                    } else {
                                        z11 = false;
                                    }
                                }
                            }
                            if (z11) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        } else {
                            z10 = false;
                        }
                    } else if (C5737p.l(dateB, date)) {
                        wIn = fastPassNonStandardV3.In();
                        if (wIn == null && wIn.isEmpty()) {
                            z11 = false;
                        } else {
                            it = wIn.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    C4448t.c(next);
                                    if (C5756z.a(next)) {
                                        z11 = true;
                                    }
                                } else {
                                    z11 = false;
                                }
                            }
                        }
                        if (z11) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    break;
                default:
                    z10 = false;
                    break;
            }
            if (z10) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2A = A.A((FastPassNonStandardV3) it3.next(), this.facilityLogic);
            if (fastPassNonStandardInfoV2A != null) {
                arrayList6.add(fastPassNonStandardInfoV2A);
            }
        }
        C4423q.B(arrayList, arrayList6);
        List<MobileOrderOrderInfo> listI = this.mobileOrderLogic.i(date);
        ArrayList arrayList7 = new ArrayList();
        for (MobileOrderOrderInfo mobileOrderOrderInfo : listI) {
            Restaurant restaurantE = this.facilityLogic.E(mobileOrderOrderInfo.a4());
            i iVar = restaurantE != null ? new i(mobileOrderOrderInfo, restaurantE) : null;
            if (iVar != null) {
                arrayList7.add(iVar);
            }
        }
        C4423q.B(arrayList, arrayList7);
        return C4423q.T0(arrayList, Ba.a.b(new Ka.l() { // from class: b8.a
            @Override // Ka.l
            public final Object invoke(Object obj3) {
                return e.i((e) obj3);
            }
        }, new Ka.l() { // from class: b8.b
            @Override // Ka.l
            public final Object invoke(Object obj3) {
                return e.j((e) obj3);
            }
        }, new Ka.l() { // from class: b8.c
            @Override // Ka.l
            public final Object invoke(Object obj3) {
                return e.g((e) obj3);
            }
        }, new Ka.l() { // from class: b8.d
            @Override // Ka.l
            public final Object invoke(Object obj3) {
                return e.h((e) obj3);
            }
        }));
    }
}
