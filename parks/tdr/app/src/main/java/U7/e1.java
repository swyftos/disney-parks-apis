package U7;

import O7.G0;
import O7.I0;
import O7.J0;
import O7.K0;
import O7.N;
import O7.e;
import Pa.f;
import android.content.Context;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.K;
import p032kotlin.jvm.internal.C1346t;
import p058ta.l;
import p8.s;

/* JADX INFO: compiled from: TicketExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b,\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a\u0019\u0010\u0011\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0019\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001d\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010\u001f\u001a\u00020\u0003*\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010\u001e\u001a\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\b*\u00020\u000e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010%\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010$\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&\"\u0017\u0010)\u001a\u00020\u0003*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b+\u0010\u000b\"\u0015\u0010/\u001a\u00020\u0003*\u00020*8F¢\u0006\u0006\u001a\u0004\b-\u0010.\"\u0015\u00101\u001a\u00020\u0003*\u00020*8F¢\u0006\u0006\u001a\u0004\b0\u0010.\"\u0015\u00103\u001a\u00020\u0003*\u00020*8F¢\u0006\u0006\u001a\u0004\b2\u0010.\"\u0015\u00103\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0015\u00107\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b6\u00105\"\u0015\u00109\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b8\u00105\"\u0015\u0010;\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b:\u00105\"\u0015\u0010=\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b<\u00105\"\u0015\u0010?\u001a\u00020\u0003*\u00020*8F¢\u0006\u0006\u001a\u0004\b>\u0010.\"\u0015\u0010?\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b@\u00105\"\u0015\u0010B\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bA\u00105\"\u0015\u0010D\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bC\u00105\"\u0015\u0010F\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bE\u00105\"\u0015\u0010H\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bG\u00105\"\u0015\u0010J\u001a\u00020\u0003*\u00020*8F¢\u0006\u0006\u001a\u0004\bI\u0010.\"\u0015\u0010J\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bK\u00105\"\u001b\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00130\b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bL\u0010M\"\u0015\u0010Q\u001a\u00020\u0001*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bO\u0010P\"\u0017\u0010T\u001a\u0004\u0018\u00010\u0013*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bR\u0010S\"\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bU\u0010S¨\u0006V"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "", "encryptTicketNo", "", "q", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;Ljava/lang/String;)Z", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "", "LO7/K0;", "m", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)Ljava/util/List;", "Lta/l;", "l", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "Landroid/content/Context;", "context", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Landroid/content/Context;)Ljava/lang/String;", "Ljava/util/Date;", "useDate", "LO7/e;", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Ljava/util/Date;)LO7/e;", "availableParkType", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;LO7/e;)Z", "LO7/N;", "parkType", "k", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;LO7/N;)Z", "E", "Lp8/s;", "ticketValidateResult", "j", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Lp8/s;)Ljava/util/List;", "targetDate", "z", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;Ljava/util/Date;)Z", "i", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)Z", "hasTickets", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "b", "availableAllNightTickets", "v", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)Z", "isEticket", "g", "hasNotice", "t", "isDisabled", "u", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)Z", "D", "isVisited", "F", "isVisitedTdl", "G", "isVisitedTds", "r", "isAnnualPass", "B", "isOpenTicket", "C", "s", "isDesignatedDateTicket", "A", "isOpenOrAnnualPass", "w", "isFuture", "h", "hasParkEnterSecurity", "x", "isMultiDay", "y", "o", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)Ljava/util/List;", "validTermDateList", "f", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)Ljava/lang/String;", "displayedTicketNo", "p", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)Ljava/util/Date;", "visitedDate", "n", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e1 {

    /* JADX INFO: compiled from: TicketExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[J0.values().length];
            try {
                iArr[J0.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[J0.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[J0.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[N.values().length];
            try {
                iArr2[N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[N.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
            int[] iArr3 = new int[s.values().length];
            try {
                iArr3[s.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[s.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[s.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            c = iArr3;
            int[] iArr4 = new int[e.values().length];
            try {
                iArr4[e.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[e.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[e.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[e.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            d = iArr4;
        }
    }

    public static final boolean A(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        return C(ticketInfoV7) || r(ticketInfoV7);
    }

    public static final boolean B(TicketGroupTicketV3 ticketGroupTicketV3) {
        C1346t.f(ticketGroupTicketV3, "<this>");
        TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
        return ticketInfoV7Bn != null && C(ticketInfoV7Bn);
    }

    public static final boolean C(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        return C1346t.a(ticketInfoV7.en(), Boolean.FALSE);
    }

    public static final boolean D(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An = ticketInfoV7.An();
        G0 g0An = ticketUsedStatusResponseV3An != null ? ticketUsedStatusResponseV3An.an() : null;
        G0 g0 = G0.c;
        if (g0An == g0) {
            return true;
        }
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An2 = ticketInfoV7.An();
        G0 g0An2 = ticketUsedStatusResponseV3An2 != null ? ticketUsedStatusResponseV3An2.an() : null;
        G0 g1 = G0.d;
        if (g0An2 == g1) {
            return true;
        }
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An3 = ticketInfoV7.An();
        if ((ticketUsedStatusResponseV3An3 != null ? ticketUsedStatusResponseV3An3.cn() : null) == g0) {
            return true;
        }
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An4 = ticketInfoV7.An();
        return (ticketUsedStatusResponseV3An4 != null ? ticketUsedStatusResponseV3An4.cn() : null) == g1;
    }

    public static final boolean E(TicketInfoV7 ticketInfoV7, N n) {
        C1346t.f(ticketInfoV7, "<this>");
        int i = n == null ? -1 : a.b[n.ordinal()];
        if (i == 1) {
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An = ticketInfoV7.An();
            if ((ticketUsedStatusResponseV3An != null ? ticketUsedStatusResponseV3An.an() : null) != G0.c) {
                TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An2 = ticketInfoV7.An();
                if ((ticketUsedStatusResponseV3An2 != null ? ticketUsedStatusResponseV3An2.an() : null) != G0.d) {
                    return false;
                }
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An3 = ticketInfoV7.An();
        if ((ticketUsedStatusResponseV3An3 != null ? ticketUsedStatusResponseV3An3.cn() : null) != G0.c) {
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An4 = ticketInfoV7.An();
            if ((ticketUsedStatusResponseV3An4 != null ? ticketUsedStatusResponseV3An4.cn() : null) != G0.d) {
                return false;
            }
        }
        return true;
    }

    public static final boolean F(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An = ticketInfoV7.An();
        if ((ticketUsedStatusResponseV3An != null ? ticketUsedStatusResponseV3An.an() : null) == G0.c) {
            return true;
        }
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An2 = ticketInfoV7.An();
        return (ticketUsedStatusResponseV3An2 != null ? ticketUsedStatusResponseV3An2.an() : null) == G0.d;
    }

    public static final boolean G(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An = ticketInfoV7.An();
        if ((ticketUsedStatusResponseV3An != null ? ticketUsedStatusResponseV3An.cn() : null) == G0.c) {
            return true;
        }
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An2 = ticketInfoV7.An();
        return (ticketUsedStatusResponseV3An2 != null ? ticketUsedStatusResponseV3An2.cn() : null) == G0.d;
    }

    public static final TicketGroupV3 a(TicketGroupV3 ticketGroupV3) {
        C1346t.f(ticketGroupV3, "<this>");
        W wAn = ticketGroupV3.an();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wAn) {
            if (((TicketGroupTicketV3) obj).an() != I0.d) {
                arrayList.add(obj);
            }
        }
        Date dateZm = ticketGroupV3.Zm();
        TicketGroupTicketV3[] ticketGroupTicketV3Arr = (TicketGroupTicketV3[]) arrayList.toArray(new TicketGroupTicketV3[0]);
        return new TicketGroupV3(dateZm, new W(Arrays.copyOf(ticketGroupTicketV3Arr, ticketGroupTicketV3Arr.length)));
    }

    public static final List<TicketGroupTicketV3> b(TicketGroupV3 ticketGroupV3) {
        C1346t.f(ticketGroupV3, "<this>");
        W wAn = ticketGroupV3.an();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wAn) {
            TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) obj).bn();
            if (ticketInfoV7Bn != null && ticketInfoV7Bn.bn()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final e c(TicketInfoV7 ticketInfoV7, Date useDate) {
        int i;
        AvailablePark availablePark;
        C1346t.f(ticketInfoV7, "<this>");
        C1346t.f(useDate, "useDate");
        Date dateZn = ticketInfoV7.zn();
        if (dateZn == null || (i = C1940p.i(dateZn, useDate)) < 0 || i >= ticketInfoV7.cn().size() || (availablePark = (AvailablePark) ticketInfoV7.cn().get(i)) == null) {
            return null;
        }
        return availablePark.Zm();
    }

    public static final boolean d(TicketInfoV7 ticketInfoV7, e availableParkType) {
        C1346t.f(ticketInfoV7, "<this>");
        C1346t.f(availableParkType, "availableParkType");
        if (C1346t.a(ticketInfoV7.en(), Boolean.TRUE)) {
            return c(ticketInfoV7, new Date()) == availableParkType || c(ticketInfoV7, new Date()) == e.e;
        }
        return false;
    }

    public static final String e(TicketInfoV7 ticketInfoV7, Context context) {
        C1346t.f(ticketInfoV7, "<this>");
        C1346t.f(context, "context");
        List<String> listN = C1321q.n(ticketInfoV7.Xj(), ticketInfoV7.oe());
        ArrayList arrayList = new ArrayList();
        for (String str : listN) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!Ua.s.i0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        String string = context.getString(R.string.label_fast_pass_age_and_ticket_separator);
        C1346t.e(string, "getString(...)");
        return C1321q.v0(arrayList2, string, null, null, 0, null, null, 62, null);
    }

    public static final String f(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        return c1.f(ticketInfoV7.eh());
    }

    public static final boolean g(TicketGroupTicketV3 ticketGroupTicketV3) {
        C1346t.f(ticketGroupTicketV3, "<this>");
        TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
        String strJn = ticketInfoV7Bn != null ? ticketInfoV7Bn.jn() : null;
        return (strJn == null || Ua.s.i0(strJn) || !v(ticketGroupTicketV3)) ? false : true;
    }

    public static final boolean h(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        return C1346t.a(ticketInfoV7.kn(), Boolean.TRUE);
    }

    public static final boolean i(TicketGroupV3 ticketGroupV3) {
        W wAn;
        return (ticketGroupV3 == null || (wAn = ticketGroupV3.an()) == null || !(wAn.isEmpty() ^ true)) ? false : true;
    }

    public static final List<Date> j(TicketInfoV7 ticketInfoV7, s ticketValidateResult) {
        C1346t.f(ticketInfoV7, "<this>");
        C1346t.f(ticketValidateResult, "ticketValidateResult");
        int i = a.c[ticketValidateResult.ordinal()];
        if (i == 1) {
            return C1321q.e(C1294p.b());
        }
        if (i == 2) {
            return o(ticketInfoV7);
        }
        if (i != 3) {
            return C1321q.k();
        }
        W wQn = ticketInfoV7.qn();
        ArrayList<SpecifiedUseDate> arrayList = new ArrayList();
        for (Object obj : wQn) {
            if (((SpecifiedUseDate) obj).K6() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
        for (SpecifiedUseDate specifiedUseDate : arrayList) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(specifiedUseDate.an());
            C1346t.e(calendar, "apply(...)");
            arrayList2.add(C1921e.e(calendar).getTime());
        }
        return arrayList2;
    }

    public static final boolean k(TicketInfoV7 ticketInfoV7, N parkType) {
        C1346t.f(ticketInfoV7, "<this>");
        C1346t.f(parkType, "parkType");
        W<SpecifiedUseDate> wQn = ticketInfoV7.qn();
        if (wQn != null && wQn.isEmpty()) {
            return false;
        }
        for (SpecifiedUseDate specifiedUseDate : wQn) {
            if (C1940p.l(specifiedUseDate.an(), new Date()) && specifiedUseDate.K6() == parkType) {
                return true;
            }
        }
        return false;
    }

    public static final List<l> l(TicketGroupV3 ticketGroupV3) {
        C1346t.f(ticketGroupV3, "<this>");
        ArrayList arrayList = new ArrayList();
        W wAn = ticketGroupV3.an();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = wAn.iterator();
        while (it.hasNext()) {
            TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) it.next()).bn();
            J0 j0Ln = ticketInfoV7Bn != null ? ticketInfoV7Bn.ln() : null;
            if (j0Ln != null) {
                arrayList2.add(j0Ln);
            }
        }
        Iterator it2 = C1321q.b0(arrayList2).iterator();
        while (it2.hasNext()) {
            int i = a.a[((J0) it2.next()).ordinal()];
            if (i == 1) {
                arrayList.add(l.VOIDED);
            } else if (i == 2) {
                arrayList.add(l.RETURNED);
            } else if (i == 3) {
                arrayList.add(l.CHANGED);
            }
        }
        return arrayList;
    }

    public static final List<K0> m(TicketGroupV3 ticketGroupV3) {
        C1346t.f(ticketGroupV3, "<this>");
        W wAn = ticketGroupV3.an();
        ArrayList arrayList = new ArrayList();
        Iterator it = wAn.iterator();
        while (it.hasNext()) {
            TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) it.next()).bn();
            K0 k0Vn = ticketInfoV7Bn != null ? ticketInfoV7Bn.vn() : null;
            if (k0Vn != null) {
                arrayList.add(k0Vn);
            }
        }
        return C1321q.b0(arrayList);
    }

    public static final Date n(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        if (D(ticketInfoV7)) {
            return p(ticketInfoV7);
        }
        SpecifiedUseDate specifiedUseDate = (SpecifiedUseDate) C1321q.n0(ticketInfoV7.qn());
        if (specifiedUseDate != null) {
            return specifiedUseDate.an();
        }
        return null;
    }

    public static final List<Date> o(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        if (ticketInfoV7.zn() == null) {
            return C1321q.k();
        }
        Integer numBn = ticketInfoV7.Bn();
        Pa.e eVarK = f.k(0, numBn != null ? numBn.intValue() : 1);
        ArrayList arrayList = new ArrayList(C1321q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            int iA = ((K) it).a();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(ticketInfoV7.zn());
            calendar.add(5, iA);
            C1346t.e(calendar, "apply(...)");
            arrayList.add(C1921e.e(calendar).getTime());
        }
        return arrayList;
    }

    public static final Date p(TicketInfoV7 ticketInfoV7) {
        Date dateDn;
        Date dateBn;
        Date dateJ;
        C1346t.f(ticketInfoV7, "<this>");
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An = ticketInfoV7.An();
        if (ticketUsedStatusResponseV3An != null && (dateBn = ticketUsedStatusResponseV3An.bn()) != null && (dateJ = C1940p.j(dateBn)) != null) {
            return dateJ;
        }
        TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An2 = ticketInfoV7.An();
        if (ticketUsedStatusResponseV3An2 == null || (dateDn = ticketUsedStatusResponseV3An2.dn()) == null) {
            return null;
        }
        return C1940p.j(dateDn);
    }

    public static final boolean q(TicketGroupV3 ticketGroupV3, String encryptTicketNo) {
        C1346t.f(ticketGroupV3, "<this>");
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        W wAn = ticketGroupV3.an();
        if (wAn != null && wAn.isEmpty()) {
            return false;
        }
        Iterator it = wAn.iterator();
        while (it.hasNext()) {
            if (C1346t.a(((TicketGroupTicketV3) it.next()).Zm(), encryptTicketNo)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean r(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        return C1346t.a(ticketInfoV7.an(), Boolean.TRUE);
    }

    public static final boolean s(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        return C1346t.a(ticketInfoV7.en(), Boolean.TRUE);
    }

    public static final boolean t(TicketGroupTicketV3 ticketGroupTicketV3) {
        C1346t.f(ticketGroupTicketV3, "<this>");
        TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
        return ticketInfoV7Bn != null && u(ticketInfoV7Bn);
    }

    public static final boolean u(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        return ticketInfoV7.ln() == J0.c || ticketInfoV7.ln() == J0.e || ticketInfoV7.ln() == J0.d || ticketInfoV7.vn() == K0.c;
    }

    public static final boolean v(TicketGroupTicketV3 ticketGroupTicketV3) {
        C1346t.f(ticketGroupTicketV3, "<this>");
        return ticketGroupTicketV3.an() != I0.d;
    }

    public static final boolean w(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        Date dateZn = ticketInfoV7.zn();
        if (dateZn != null) {
            return dateZn.after(C1294p.c());
        }
        return false;
    }

    public static final boolean x(TicketGroupTicketV3 ticketGroupTicketV3) {
        C1346t.f(ticketGroupTicketV3, "<this>");
        TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
        return ticketInfoV7Bn != null && y(ticketInfoV7Bn);
    }

    public static final boolean y(TicketInfoV7 ticketInfoV7) {
        C1346t.f(ticketInfoV7, "<this>");
        Integer numBn = ticketInfoV7.Bn();
        return (numBn != null ? numBn.intValue() : 1) > 1;
    }

    public static final boolean z(TicketInfoV7 ticketInfoV7, Date targetDate) {
        C1346t.f(ticketInfoV7, "<this>");
        C1346t.f(targetDate, "targetDate");
        if (r(ticketInfoV7) || y(ticketInfoV7) || !C(ticketInfoV7) || D(ticketInfoV7) || ticketInfoV7.qn().size() <= 0) {
            return false;
        }
        W wQn = ticketInfoV7.qn();
        if (wQn != null && wQn.isEmpty()) {
            return true;
        }
        Iterator it = wQn.iterator();
        while (it.hasNext()) {
            if (C1940p.l(((SpecifiedUseDate) it.next()).an(), targetDate)) {
                return false;
            }
        }
        return true;
    }
}
