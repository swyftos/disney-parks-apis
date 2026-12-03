package U7;

import O7.p;
import P7.b;
import T7.f;
import android.content.Context;
import i8.c;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import w7.d;

/* JADX INFO: renamed from: ya.z, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: FastPassInfoExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\f\u001a\u0011\u0010\u000f\u001a\u00020\u0003*\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0014\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u001b\u0010\u0015\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0013\u001a+\u0010\u0019\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001d\u001a\u00020\u0003*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010\u001f\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0013\u001a%\u0010#\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010%\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b%\u0010\f\u001a\u0013\u0010&\u001a\u0004\u0018\u00010\n*\u00020\u000e¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010)\u001a\u00020(*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010-\u001a\u0004\u0018\u00010\u0011*\u00020\u001b2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.\"\u0015\u00101\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0015\u00103\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b2\u0010\u0010\"\u0015\u00106\u001a\u00020\u0003*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0015\u00108\u001a\u00020\u0003*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b7\u00105\"\u0015\u0010:\u001a\u00020\u0003*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b9\u00105\"\u001b\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u0015\u0010?\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b>\u00100\"\u0015\u0010C\u001a\u00020@*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"LU7/c;", "LP7/b;", "fastPassEntitlementBase", "", "isInPark", "Ljava/util/Date;", "k", "(LU7/c;LP7/b;Z)Ljava/util/Date;", "Landroid/content/Context;", "context", "", "h", "(LU7/c;Landroid/content/Context;)Ljava/lang/String;", "c", "LU7/q;", "s", "(LU7/q;)Z", "LU7/o;", "g", "(LU7/o;Landroid/content/Context;)Ljava/lang/String;", "f", "e", "", "LO7/p;", "todayFastPassNonStandardCheckList", "d", "(LU7/o;Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "date", "v", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;Ljava/util/Date;)Z", "r", "targetDate", "Lya/x;", "timeOutDuration", "t", "(LU7/c;Ljava/util/Date;Lya/x;)Z", "p", "q", "(LU7/q;)Ljava/lang/String;", "Lza/G;", "B", "(LU7/c;Landroid/content/Context;)V", "LT7/f;", "facilityLogic", "A", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;LT7/f;)LU7/o;", "x", "(LU7/c;)Z", "isOrdinalFastPass", "i", "hasCancelableTicket", "z", "(LU7/o;)Z", "isSpecialType", "y", "isRefund", "w", "isMultiExpDecided", "b", "(LU7/c;)Ljava/util/List;", "availableEntitlements", "j", "hasValidTicket", "", "a", "(LU7/c;)I", "actionIcon", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1959z {

    /* JADX INFO: renamed from: ya.z$a */
    /* JADX INFO: compiled from: FastPassInfoExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p.j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p.q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p.r.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p.o.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p.p.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[p.s.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[p.g.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[p.i.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[p.h.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[p.b.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[p.c.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[p.k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[p.m.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[p.l.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[p.n.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            a = iArr;
        }
    }

    public static final o A(FastPassNonStandardV3 fastPassNonStandardV3, f facilityLogic) {
        C1346t.f(fastPassNonStandardV3, "<this>");
        C1346t.f(facilityLogic, "facilityLogic");
        p pVarIn = fastPassNonStandardV3.in();
        switch (pVarIn == null ? -1 : a.a[pVarIn.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 3:
            case 4:
                W wZm = fastPassNonStandardV3.Zm();
                ArrayList arrayList = new ArrayList();
                Iterator it = wZm.iterator();
                while (it.hasNext()) {
                    P7.a aVarV = facilityLogic.v(((RealmString) it.next()).Zm());
                    if (aVarV != null) {
                        arrayList.add(aVarV);
                    }
                }
                return o.F.a(fastPassNonStandardV3, arrayList);
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                W wZm2 = fastPassNonStandardV3.Zm();
                ArrayList arrayList2 = new ArrayList(C1321q.v(wZm2, 10));
                Iterator it2 = wZm2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((RealmString) it2.next()).Zm());
                }
                o.a aVar = o.F;
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    P7.a aVarV2 = facilityLogic.v((String) it3.next());
                    if (aVarV2 != null) {
                        arrayList3.add(aVarV2);
                    }
                }
                return aVar.a(fastPassNonStandardV3, arrayList3);
            case 10:
            case 11:
            case 12:
                RealmString realmString = (RealmString) C1321q.n0(fastPassNonStandardV3.Zm());
                P7.a aVarV3 = facilityLogic.v(realmString != null ? realmString.Zm() : null);
                if (aVarV3 != null) {
                    return o.F.b(fastPassNonStandardV3, aVarV3);
                }
                return null;
            default:
                return null;
        }
    }

    public static final void B(c cVar, Context context) {
        C1346t.f(cVar, "<this>");
        C1346t.f(context, "context");
        if (cVar instanceof q) {
            d.a.g(context, ((q) cVar).a());
        } else if (cVar instanceof h8.f) {
            d.a.g(context, ((h8.f) cVar).b());
        }
    }

    public static final int a(c cVar) {
        C1346t.f(cVar, "<this>");
        return R.drawable.icon_elected_ticket_01;
    }

    public static final List<b> b(c cVar) {
        C1346t.f(cVar, "<this>");
        List listPe = cVar.Pe();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPe) {
            if (C1957y.a((b) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final String c(c cVar, Context context) {
        C1346t.f(cVar, "<this>");
        C1346t.f(context, "context");
        Date dateGe = cVar.ge();
        String string = context.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        return M.a(dateGe, string);
    }

    private static final String d(o oVar, Context context, List<? extends p> list) {
        String strA;
        String string = context.getString(R.string.label_fastpass_nonstandard_date_format_date);
        C1346t.e(string, "getString(...)");
        if (oVar.b() == p.o) {
            Date dateF = oVar.f();
            if (dateF != null) {
                return M.a(dateF, string);
            }
            return null;
        }
        if (C1321q.Z(list, oVar.b())) {
            if (!C1346t.a(oVar.h(), Boolean.TRUE)) {
                return M.a(oVar.O8(), string);
            }
            Date dateO8 = oVar.O8();
            String string2 = context.getString(R.string.label_fastpass_nonstandard_date_format_date_time_from);
            C1346t.e(string2, "getString(...)");
            return M.a(dateO8, string2);
        }
        if (!oVar.vl()) {
            return null;
        }
        int i = R.string.label_fastpass_nonstandard_detail_from_to;
        if (C1346t.a(oVar.h(), Boolean.TRUE)) {
            Date dateO9 = oVar.O8();
            String string3 = context.getString(R.string.label_fastpass_nonstandard_date_format_date_time);
            C1346t.e(string3, "getString(...)");
            strA = M.a(dateO9, string3);
        } else {
            strA = M.a(oVar.O8(), string);
        }
        return context.getString(i, strA, M.a(oVar.ge(), string));
    }

    public static final String e(o oVar, Context context) {
        C1346t.f(oVar, "<this>");
        C1346t.f(context, "context");
        return d(oVar, context, C1321q.n(p.b, p.k, p.m, p.q, p.r, p.o));
    }

    public static final String f(o oVar, Context context) {
        C1346t.f(oVar, "<this>");
        C1346t.f(context, "context");
        return d(oVar, context, C1321q.n(p.b, p.k, p.m, p.q, p.r));
    }

    public static final String g(o oVar, Context context) {
        C1346t.f(oVar, "<this>");
        C1346t.f(context, "context");
        return d(oVar, context, C1321q.n(p.b, p.k, p.m, p.q, p.r, p.o));
    }

    public static final String h(c cVar, Context context) {
        C1346t.f(cVar, "<this>");
        C1346t.f(context, "context");
        Date dateO8 = cVar.O8();
        String string = context.getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        return M.a(dateO8, string);
    }

    public static final boolean i(q qVar) {
        C1346t.f(qVar, "<this>");
        List listPe = qVar.Pe();
        if (listPe != null && listPe.isEmpty()) {
            return false;
        }
        Iterator it = listPe.iterator();
        while (it.hasNext()) {
            if (((FastPassStandardEntitlementV2) it.next()).Zm()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean j(c cVar) {
        C1346t.f(cVar, "<this>");
        List listPe = cVar.Pe();
        if (listPe != null && listPe.isEmpty()) {
            return false;
        }
        Iterator it = listPe.iterator();
        while (it.hasNext()) {
            if (C1957y.a((b) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final Date k(c cVar, b bVar, boolean z) {
        C1346t.f(cVar, "<this>");
        if ((cVar instanceof q) || (cVar instanceof h8.f) || (cVar instanceof c)) {
            return C1940p.b(cVar.O8(), -5);
        }
        return cVar instanceof o ? m((o) cVar, z, bVar) : new Date(0L);
    }

    private static final Boolean l(b bVar) {
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = bVar instanceof FastPassNonStandardEntitlementV3 ? (FastPassNonStandardEntitlementV3) bVar : null;
        if (fastPassNonStandardEntitlementV3 != null) {
            return fastPassNonStandardEntitlementV3.Zm();
        }
        return null;
    }

    private static final Date m(o oVar, boolean z, b bVar) {
        if (z(oVar)) {
            return C1940p.b(oVar.O8(), -5);
        }
        p pVarB = oVar.b();
        if (pVarB != null && p.b(pVarB)) {
            return o(oVar, z);
        }
        p pVarB2 = oVar.b();
        return (pVarB2 == null || !p.a(pVarB2)) ? new Date(0L) : n(oVar, z, bVar);
    }

    private static final Date n(o oVar, boolean z, b bVar) {
        Date date = new Date();
        Boolean boolL = l(bVar);
        Boolean bool = Boolean.TRUE;
        if (C1346t.a(boolL, bool) || !z) {
            return null;
        }
        if (C1346t.a(oVar.h(), bool)) {
            return C1940p.b(oVar.O8(), -5);
        }
        if (C1940p.e(oVar.O8(), date) || C1940p.l(oVar.O8(), date)) {
            return new Date(0L);
        }
        return null;
    }

    private static final Date o(o oVar, boolean z) {
        if (z) {
            return C1346t.a(oVar.h(), Boolean.TRUE) ? C1940p.b(oVar.O8(), -5) : new Date(0L);
        }
        return null;
    }

    public static final String p(c cVar, Context context) {
        C1346t.f(cVar, "<this>");
        C1346t.f(context, "context");
        if (!(cVar instanceof o)) {
            return "";
        }
        p pVarB = ((o) cVar).b();
        switch (pVarB == null ? -1 : a.a[pVarB.ordinal()]) {
            case 10:
                String string = context.getString(R.string.label_fastpass_nonstandard_rds);
                C1346t.e(string, "getString(...)");
                return string;
            case 11:
                String string2 = context.getString(R.string.label_fastpass_nonstandard_das);
                C1346t.e(string2, "getString(...)");
                return string2;
            case 12:
                String string3 = context.getString(R.string.label_fastpass_nonstandard_lrt);
                C1346t.e(string3, "getString(...)");
                return string3;
            default:
                return "";
        }
    }

    public static final String q(q qVar) {
        C1346t.f(qVar, "<this>");
        P7.a aVarA = qVar.a();
        if (aVarA instanceof AttractionV2) {
            return qVar.a().Zm();
        }
        if (aVarA instanceof Greeting) {
            return qVar.a().Zm();
        }
        if (aVarA instanceof Restaurant) {
            return qVar.a().Zm();
        }
        if (aVarA instanceof Shop) {
            return qVar.a().Zm();
        }
        return null;
    }

    public static final String r(o oVar, Context context) {
        C1346t.f(oVar, "<this>");
        C1346t.f(context, "context");
        p pVarB = oVar.b();
        switch (pVarB == null ? -1 : a.a[pVarB.ordinal()]) {
            case -1:
                return "";
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                return context.getString(R.string.label_fast_pass_non_standard);
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 3:
            case 4:
            case 10:
            case 11:
            case 12:
                P7.a aVar = (P7.a) C1321q.n0(oVar.a());
                if (aVar != null) {
                    return aVar.getName();
                }
                return null;
            case 5:
            case 6:
                return context.getString(R.string.label_fast_pass_non_standard_refund);
            case 7:
                return context.getString(R.string.label_fast_pass_non_standard_refund_form);
            case 8:
                return context.getString(R.string.label_fast_pass_non_standard_refund_entertainment);
            case 9:
                return context.getString(R.string.label_fast_pass_non_standard_refund_decided);
        }
    }

    public static final boolean s(q qVar) {
        C1346t.f(qVar, "<this>");
        return i(qVar) && u(qVar, new Date(), null, 2, null);
    }

    public static final boolean t(c cVar, Date targetDate, EnumC1956x timeOutDuration) {
        C1346t.f(cVar, "<this>");
        C1346t.f(targetDate, "targetDate");
        C1346t.f(timeOutDuration, "timeOutDuration");
        return targetDate.before(C1940p.b(cVar.ge(), timeOutDuration.getDuration())) && j(cVar);
    }

    public static /* synthetic */ boolean u(c cVar, Date date, EnumC1956x enumC1956x, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        if ((i & 2) != 0) {
            enumC1956x = EnumC1956x.TIME_SHORT;
        }
        return t(cVar, date, enumC1956x);
    }

    public static final boolean v(FastPassNonStandardV3 fastPassNonStandardV3, Date date) {
        C1346t.f(fastPassNonStandardV3, "<this>");
        C1346t.f(date, "date");
        Date dateHn = fastPassNonStandardV3.hn();
        Date dateGn = fastPassNonStandardV3.gn();
        if (dateHn != null && dateGn == null) {
            return dateHn.before(date);
        }
        if (dateHn == null && dateGn != null) {
            return dateGn.after(date);
        }
        if (dateHn == null || dateGn == null) {
            return false;
        }
        return C1940p.l(dateHn, dateGn) ? C1940p.l(dateHn, date) : Pa.f.b(dateHn, dateGn).d(date);
    }

    public static final boolean w(o oVar) {
        C1346t.f(oVar, "<this>");
        p pVarB = oVar.b();
        int i = pVarB == null ? -1 : a.a[pVarB.ordinal()];
        return i == 5 || i == 6;
    }

    public static final boolean x(c cVar) {
        C1346t.f(cVar, "<this>");
        if ((cVar instanceof q) || (cVar instanceof h8.f)) {
            return true;
        }
        if (!(cVar instanceof o)) {
            return cVar instanceof c;
        }
        p pVarB = ((o) cVar).b();
        int i = pVarB == null ? -1 : a.a[pVarB.ordinal()];
        return i == 1 || i == 2 || i == 3 || i == 4;
    }

    public static final boolean y(o oVar) {
        C1346t.f(oVar, "<this>");
        p pVarB = oVar.b();
        int i = pVarB == null ? -1 : a.a[pVarB.ordinal()];
        return i == 7 || i == 8 || i == 9;
    }

    public static final boolean z(o oVar) {
        C1346t.f(oVar, "<this>");
        p pVarB = oVar.b();
        int i = pVarB == null ? -1 : a.a[pVarB.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            switch (i) {
                case 10:
                case 11:
                case 12:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }
}
