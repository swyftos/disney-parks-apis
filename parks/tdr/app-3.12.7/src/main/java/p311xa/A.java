package p311xa;

import L7.EnumC1456p;
import M7.b;
import Q7.f;
import R7.FastPassNonStandardInfoV2;
import R7.FastPassStandardInfoV2;
import R7.c;
import android.content.Context;
import com.densowave.qrdecodelib.BuildConfig;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p314y0.e;

/* JADX INFO: compiled from: FastPassInfoExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\f\u001a\u0011\u0010\u000f\u001a\u00020\u0003*\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0014\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u001b\u0010\u0015\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0013\u001a+\u0010\u0019\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001d\u001a\u00020\u0003*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010\u001f\u001a\u0004\u0018\u00010\n*\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0013\u001a%\u0010#\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010%\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b%\u0010\f\u001a\u0013\u0010&\u001a\u0004\u0018\u00010\n*\u00020\u000e¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010)\u001a\u00020(*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010-\u001a\u0004\u0018\u00010\u0011*\u00020\u001b2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.\"\u0015\u00101\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0015\u00103\u001a\u00020\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b2\u0010\u0010\"\u0015\u00106\u001a\u00020\u0003*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0015\u00108\u001a\u00020\u0003*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b7\u00105\"\u0015\u0010:\u001a\u00020\u0003*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b9\u00105\"\u001b\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u0015\u0010?\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b>\u00100\"\u0015\u0010C\u001a\u00020@*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"LR7/c;", "LM7/b;", "fastPassEntitlementBase", "", "isInPark", "Ljava/util/Date;", "k", "(LR7/c;LM7/b;Z)Ljava/util/Date;", "Landroid/content/Context;", "context", "", "h", "(LR7/c;Landroid/content/Context;)Ljava/lang/String;", "c", "LR7/q;", "s", "(LR7/q;)Z", "LR7/o;", "g", "(LR7/o;Landroid/content/Context;)Ljava/lang/String;", "f", "e", "", "LL7/p;", "todayFastPassNonStandardCheckList", "d", "(LR7/o;Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "date", "v", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;Ljava/util/Date;)Z", "r", "targetDate", "Lxa/y;", "timeOutDuration", "t", "(LR7/c;Ljava/util/Date;Lxa/y;)Z", "p", "q", "(LR7/q;)Ljava/lang/String;", "Lza/G;", "B", "(LR7/c;Landroid/content/Context;)V", "LQ7/f;", "facilityLogic", "A", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;LQ7/f;)LR7/o;", "x", "(LR7/c;)Z", "isOrdinalFastPass", "i", "hasCancelableTicket", "z", "(LR7/o;)Z", "isSpecialType", "y", "isRefund", "w", "isMultiExpDecided", "b", "(LR7/c;)Ljava/util/List;", "availableEntitlements", "j", "hasValidTicket", "", "a", "(LR7/c;)I", "actionIcon", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class A {

    /* JADX INFO: compiled from: FastPassInfoExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60518a;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.RECOVERY_FASTPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_STANDBY_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_PRIORITY_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1456p.ENTRY_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1456p.MULTIEXP_USE_DECIDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1456p.REFUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC1456p.REFUND_ENTERTAINMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC1456p.REFUND_DECIDED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC1456p.RDS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC1456p.DAS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC1456p.LRT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC1456p.TODAY_FASTPASS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC1456p.FUTURE_FASTPASS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS_AND_REFUND.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            f60518a = iArr;
        }
    }

    public static final FastPassNonStandardInfoV2 A(FastPassNonStandardV3 fastPassNonStandardV3, f facilityLogic) throws IOException {
        C4448t.f(fastPassNonStandardV3, "<this>");
        C4448t.f(facilityLogic, "facilityLogic");
        EnumC1456p enumC1456pOn = fastPassNonStandardV3.On();
        switch (enumC1456pOn == null ? -1 : a.f60518a[enumC1456pOn.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                W<RealmString> wFn = fastPassNonStandardV3.Fn();
                ArrayList arrayList = new ArrayList();
                Iterator<RealmString> it = wFn.iterator();
                while (it.hasNext()) {
                    M7.a aVarX = facilityLogic.x(it.next().Fn());
                    if (aVarX != null) {
                        arrayList.add(aVarX);
                    }
                }
                return FastPassNonStandardInfoV2.INSTANCE.a(fastPassNonStandardV3, arrayList);
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                W<RealmString> wFn2 = fastPassNonStandardV3.Fn();
                ArrayList arrayList2 = new ArrayList(C4423q.v(wFn2, 10));
                Iterator<RealmString> it2 = wFn2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next().Fn());
                }
                FastPassNonStandardInfoV2.Companion companion = FastPassNonStandardInfoV2.INSTANCE;
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    M7.a aVarX2 = facilityLogic.x((String) it3.next());
                    if (aVarX2 != null) {
                        arrayList3.add(aVarX2);
                    }
                }
                return companion.a(fastPassNonStandardV3, arrayList3);
            case 10:
            case 11:
            case 12:
                RealmString realmString = (RealmString) C4423q.n0(fastPassNonStandardV3.Fn());
                M7.a aVarX3 = facilityLogic.x(realmString != null ? realmString.Fn() : null);
                if (aVarX3 != null) {
                    return FastPassNonStandardInfoV2.INSTANCE.b(fastPassNonStandardV3, aVarX3);
                }
                return null;
            default:
                return null;
        }
    }

    public static final void B(c cVar, Context context) {
        C4448t.f(cVar, "<this>");
        C4448t.f(context, "context");
        if (cVar instanceof FastPassStandardInfoV2) {
            C4877d.f51552a.g(context, ((FastPassStandardInfoV2) cVar).getFacility());
        } else if (cVar instanceof p088g8.f) {
            C4877d.f51552a.g(context, ((p088g8.f) cVar).getFacility());
        }
    }

    public static final int a(c cVar) {
        C4448t.f(cVar, "<this>");
        return R$drawable.icon_elected_ticket_01;
    }

    public static final List<b> b(c cVar) {
        C4448t.f(cVar, "<this>");
        List<b> listFf = cVar.ff();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFf) {
            if (C5756z.a((b) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final String c(c cVar, Context context) {
        C4448t.f(cVar, "<this>");
        C4448t.f(context, "context");
        Date endDateTime = cVar.getEndDateTime();
        String string = context.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        return O.a(endDateTime, string);
    }

    private static final String d(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, Context context, List<? extends EnumC1456p> list) {
        String strA;
        String string = context.getString(R$string.label_fastpass_nonstandard_date_format_date);
        C4448t.e(string, "getString(...)");
        if (fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.REFUND) {
            Date returnEndDate = fastPassNonStandardInfoV2.getReturnEndDate();
            if (returnEndDate != null) {
                return O.a(returnEndDate, string);
            }
            return null;
        }
        if (C4423q.Z(list, fastPassNonStandardInfoV2.getFastPassNonStandardType())) {
            if (!C4448t.a(fastPassNonStandardInfoV2.getIsShowStartTime(), Boolean.TRUE)) {
                return O.a(fastPassNonStandardInfoV2.getStartDateTime(), string);
            }
            Date startDateTime = fastPassNonStandardInfoV2.getStartDateTime();
            String string2 = context.getString(R$string.label_fastpass_nonstandard_date_format_date_time_from);
            C4448t.e(string2, "getString(...)");
            return O.a(startDateTime, string2);
        }
        if (!fastPassNonStandardInfoV2.getCanMultiAssign()) {
            return null;
        }
        int i10 = R$string.label_fastpass_nonstandard_detail_from_to;
        if (C4448t.a(fastPassNonStandardInfoV2.getIsShowStartTime(), Boolean.TRUE)) {
            Date startDateTime2 = fastPassNonStandardInfoV2.getStartDateTime();
            String string3 = context.getString(R$string.label_fastpass_nonstandard_date_format_date_time);
            C4448t.e(string3, "getString(...)");
            strA = O.a(startDateTime2, string3);
        } else {
            strA = O.a(fastPassNonStandardInfoV2.getStartDateTime(), string);
        }
        return context.getString(i10, strA, O.a(fastPassNonStandardInfoV2.getEndDateTime(), string));
    }

    public static final String e(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, Context context) {
        C4448t.f(fastPassNonStandardInfoV2, "<this>");
        C4448t.f(context, "context");
        return d(fastPassNonStandardInfoV2, context, C4423q.n(EnumC1456p.TODAY_FASTPASS, EnumC1456p.TODAY_PREMIER_ACCESS, EnumC1456p.TODAY_PREMIER_ACCESS_AND_REFUND, EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED, EnumC1456p.MULTIEXP_USE_DECIDED, EnumC1456p.REFUND));
    }

    public static final String f(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, Context context) {
        C4448t.f(fastPassNonStandardInfoV2, "<this>");
        C4448t.f(context, "context");
        return d(fastPassNonStandardInfoV2, context, C4423q.n(EnumC1456p.TODAY_FASTPASS, EnumC1456p.TODAY_PREMIER_ACCESS, EnumC1456p.TODAY_PREMIER_ACCESS_AND_REFUND, EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED, EnumC1456p.MULTIEXP_USE_DECIDED));
    }

    public static final String g(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, Context context) {
        C4448t.f(fastPassNonStandardInfoV2, "<this>");
        C4448t.f(context, "context");
        return d(fastPassNonStandardInfoV2, context, C4423q.n(EnumC1456p.TODAY_FASTPASS, EnumC1456p.TODAY_PREMIER_ACCESS, EnumC1456p.TODAY_PREMIER_ACCESS_AND_REFUND, EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED, EnumC1456p.MULTIEXP_USE_DECIDED, EnumC1456p.REFUND));
    }

    public static final String h(c cVar, Context context) {
        C4448t.f(cVar, "<this>");
        C4448t.f(context, "context");
        Date startDateTime = cVar.getStartDateTime();
        String string = context.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        return O.a(startDateTime, string);
    }

    public static final boolean i(FastPassStandardInfoV2 qVar) {
        C4448t.f(qVar, "<this>");
        List<FastPassStandardEntitlementV2> listFf = qVar.ff();
        if (listFf != null && listFf.isEmpty()) {
            return false;
        }
        Iterator<T> it = listFf.iterator();
        while (it.hasNext()) {
            if (((FastPassStandardEntitlementV2) it.next()).Fn()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean j(c cVar) {
        C4448t.f(cVar, "<this>");
        List<b> listFf = cVar.ff();
        if (listFf != null && listFf.isEmpty()) {
            return false;
        }
        Iterator<T> it = listFf.iterator();
        while (it.hasNext()) {
            if (C5756z.a((b) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final Date k(c cVar, b bVar, boolean z10) {
        C4448t.f(cVar, "<this>");
        if ((cVar instanceof FastPassStandardInfoV2) || (cVar instanceof p088g8.f) || (cVar instanceof p101h8.c)) {
            return C5737p.b(cVar.getStartDateTime(), -5);
        }
        return cVar instanceof FastPassNonStandardInfoV2 ? m((FastPassNonStandardInfoV2) cVar, z10, bVar) : new Date(0L);
    }

    private static final Boolean l(b bVar) {
        FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = bVar instanceof FastPassNonStandardEntitlementV3 ? (FastPassNonStandardEntitlementV3) bVar : null;
        if (fastPassNonStandardEntitlementV3 != null) {
            return fastPassNonStandardEntitlementV3.Fn();
        }
        return null;
    }

    private static final Date m(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, boolean z10, b bVar) {
        if (z(fastPassNonStandardInfoV2)) {
            return C5737p.b(fastPassNonStandardInfoV2.getStartDateTime(), -5);
        }
        EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        if (fastPassNonStandardType != null && B.b(fastPassNonStandardType)) {
            return o(fastPassNonStandardInfoV2, z10);
        }
        EnumC1456p fastPassNonStandardType2 = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        return (fastPassNonStandardType2 == null || !B.a(fastPassNonStandardType2)) ? new Date(0L) : n(fastPassNonStandardInfoV2, z10, bVar);
    }

    private static final Date n(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, boolean z10, b bVar) {
        Date date = new Date();
        Boolean boolL = l(bVar);
        Boolean bool = Boolean.TRUE;
        if (C4448t.a(boolL, bool) || !z10) {
            return null;
        }
        if (C4448t.a(fastPassNonStandardInfoV2.getIsShowStartTime(), bool)) {
            return C5737p.b(fastPassNonStandardInfoV2.getStartDateTime(), -5);
        }
        if (C5737p.e(fastPassNonStandardInfoV2.getStartDateTime(), date) || C5737p.l(fastPassNonStandardInfoV2.getStartDateTime(), date)) {
            return new Date(0L);
        }
        return null;
    }

    private static final Date o(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, boolean z10) {
        if (z10) {
            return C4448t.a(fastPassNonStandardInfoV2.getIsShowStartTime(), Boolean.TRUE) ? C5737p.b(fastPassNonStandardInfoV2.getStartDateTime(), -5) : new Date(0L);
        }
        return null;
    }

    public static final String p(c cVar, Context context) {
        C4448t.f(cVar, "<this>");
        C4448t.f(context, "context");
        if (!(cVar instanceof FastPassNonStandardInfoV2)) {
            return "";
        }
        EnumC1456p fastPassNonStandardType = ((FastPassNonStandardInfoV2) cVar).getFastPassNonStandardType();
        switch (fastPassNonStandardType == null ? -1 : a.f60518a[fastPassNonStandardType.ordinal()]) {
            case 10:
                String string = context.getString(R$string.label_fastpass_nonstandard_rds);
                C4448t.e(string, "getString(...)");
                return string;
            case 11:
                String string2 = context.getString(R$string.label_fastpass_nonstandard_das);
                C4448t.e(string2, "getString(...)");
                return string2;
            case 12:
                String string3 = context.getString(R$string.label_fastpass_nonstandard_lrt);
                C4448t.e(string3, "getString(...)");
                return string3;
            default:
                return "";
        }
    }

    public static final String q(FastPassStandardInfoV2 qVar) {
        C4448t.f(qVar, "<this>");
        M7.a aVarA = qVar.getFacility();
        if (aVarA instanceof AttractionV2) {
            return ((AttractionV2) qVar.getFacility()).Fn();
        }
        if (aVarA instanceof Greeting) {
            return ((Greeting) qVar.getFacility()).Fn();
        }
        if (aVarA instanceof Restaurant) {
            return ((Restaurant) qVar.getFacility()).Fn();
        }
        if (aVarA instanceof Shop) {
            return ((Shop) qVar.getFacility()).Fn();
        }
        return null;
    }

    public static final String r(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, Context context) {
        C4448t.f(fastPassNonStandardInfoV2, "<this>");
        C4448t.f(context, "context");
        EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        switch (fastPassNonStandardType == null ? -1 : a.f60518a[fastPassNonStandardType.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
                return "";
            case 0:
            default:
                return context.getString(R$string.label_fast_pass_non_standard);
            case 1:
            case 2:
            case 3:
            case 4:
            case 10:
            case 11:
            case 12:
                M7.a aVar = (M7.a) C4423q.n0(fastPassNonStandardInfoV2.a());
                if (aVar != null) {
                    return aVar.getName();
                }
                return null;
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return context.getString(R$string.label_fast_pass_non_standard_refund);
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return context.getString(R$string.label_fast_pass_non_standard_refund_form);
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return context.getString(R$string.label_fast_pass_non_standard_refund_entertainment);
            case 9:
                return context.getString(R$string.label_fast_pass_non_standard_refund_decided);
        }
    }

    public static final boolean s(FastPassStandardInfoV2 qVar) {
        C4448t.f(qVar, "<this>");
        return i(qVar) && u(qVar, new Date(), null, 2, null);
    }

    public static final boolean t(c cVar, Date targetDate, EnumC5754y timeOutDuration) {
        C4448t.f(cVar, "<this>");
        C4448t.f(targetDate, "targetDate");
        C4448t.f(timeOutDuration, "timeOutDuration");
        return targetDate.before(C5737p.b(cVar.getEndDateTime(), timeOutDuration.getDuration())) && j(cVar);
    }

    public static /* synthetic */ boolean u(c cVar, Date date, EnumC5754y enumC5754y, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            date = new Date();
        }
        if ((i10 & 2) != 0) {
            enumC5754y = EnumC5754y.TIME_SHORT;
        }
        return t(cVar, date, enumC5754y);
    }

    public static final boolean v(FastPassNonStandardV3 fastPassNonStandardV3, Date date) {
        C4448t.f(fastPassNonStandardV3, "<this>");
        C4448t.f(date, "date");
        Date dateNn = fastPassNonStandardV3.Nn();
        Date dateMn = fastPassNonStandardV3.Mn();
        if (dateNn != null && dateMn == null) {
            return dateNn.before(date);
        }
        if (dateNn == null && dateMn != null) {
            return dateMn.after(date);
        }
        if (dateNn == null || dateMn == null) {
            return false;
        }
        return C5737p.l(dateNn, dateMn) ? C5737p.l(dateNn, date) : Pa.f.b(dateNn, dateMn).d(date);
    }

    public static final boolean w(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2) {
        C4448t.f(fastPassNonStandardInfoV2, "<this>");
        EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        int i10 = fastPassNonStandardType == null ? -1 : a.f60518a[fastPassNonStandardType.ordinal()];
        return i10 == 5 || i10 == 6;
    }

    public static final boolean x(c cVar) {
        C4448t.f(cVar, "<this>");
        if ((cVar instanceof FastPassStandardInfoV2) || (cVar instanceof p088g8.f)) {
            return true;
        }
        if (!(cVar instanceof FastPassNonStandardInfoV2)) {
            return cVar instanceof p101h8.c;
        }
        EnumC1456p fastPassNonStandardType = ((FastPassNonStandardInfoV2) cVar).getFastPassNonStandardType();
        int i10 = fastPassNonStandardType == null ? -1 : a.f60518a[fastPassNonStandardType.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
    }

    public static final boolean y(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2) {
        C4448t.f(fastPassNonStandardInfoV2, "<this>");
        EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        int i10 = fastPassNonStandardType == null ? -1 : a.f60518a[fastPassNonStandardType.ordinal()];
        return i10 == 7 || i10 == 8 || i10 == 9;
    }

    public static final boolean z(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2) {
        C4448t.f(fastPassNonStandardInfoV2, "<this>");
        EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        int i10 = fastPassNonStandardType == null ? -1 : a.f60518a[fastPassNonStandardType.ordinal()];
        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
            switch (i10) {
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
