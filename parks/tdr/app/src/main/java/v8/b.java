package v8;

import Ua.l;
import Ua.p;
import Ua.s;
import a8.e;
import android.content.Context;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import jp.tokyodisneyresort.portalapp.R$array;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$xml;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.c0;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import p041o6.g;
import za.v;

/* JADX INFO: compiled from: RemoteConfigWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010!\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010#\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0011\u0010%\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b$\u0010 R\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R)\u0010,\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0*0\u00108F¢\u0006\u0006\u001a\u0004\b+\u0010\u0013R\u0011\u0010.\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b-\u0010 R\u0011\u00100\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b/\u0010(R)\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0*0\u00108F¢\u0006\u0006\u001a\u0004\b1\u0010\u0013R\u0011\u00104\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b3\u0010(R\u0011\u00106\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b5\u0010(R\u0011\u00108\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b7\u0010(R\u0011\u0010:\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b9\u0010(R\u0011\u0010<\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b;\u0010 R\u0011\u0010>\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b=\u0010(¨\u0006?"}, d2 = {"Lv8/b;", "", "<init>", "()V", "Lza/G;", "y", "Landroid/content/Context;", "context", "La8/e;", "g", "(Landroid/content/Context;)La8/e;", "Ljava/util/Date;", "targetDate", "", "h", "(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String;", "", "Ljava/util/Calendar;", "t", "()Ljava/util/List;", "tpsPushTimes", "u", "tpsPushTitles", "s", "tpsPushMessages", "j", "futureFastPassPushTimes", "k", "futureFastPassPushTitles", "i", "futureFastPassPushMessages", "n", "()Ljava/lang/String;", "mapImageDateTime", "p", "splashAnimationDateTime", "c", "animationVersion", "", "m", "()Z", "hideTpsViews", "Lza/v;", "v", "tpsPushValues", "x", "veriTransTokenApiKey", "r", "takeOverEnabled", "l", "futureFastPassPushValues", "d", "canMobileOrder", "f", "canStandbyPassAttraction", "e", "canPriorityPass", "o", "needsShowTDS25TakeOver", "q", "swIdJson", "w", "useMaihamaViewHotelName", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final b a = new b();

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence b(l lVar) {
        t.f(lVar, "result");
        String value = lVar.getValue();
        if (t.a(value, "\\n")) {
            return "\n";
        }
        return t.a(value, "%comma%") ? "," : lVar.getValue();
    }

    private final List<String> i() {
        String strM = com.google.firebase.remoteconfig.a.k().m(c0.a.c() ? "futureMultiAssignPromotionPushMessage_jp" : "futureMultiAssignPromotionPushMessage_en");
        t.e(strM, "getString(...)");
        List listI0 = s.I0(strM, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(q.v(listI0, 10));
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            arrayList.add(new p("%comma%|\\n").j((String) it.next(), new Ka.l() { // from class: v8.a
                public final Object invoke(Object obj) {
                    return b.b((l) obj);
                }
            }));
        }
        return arrayList;
    }

    private final List<Calendar> j() {
        Calendar calendar;
        String strM = com.google.firebase.remoteconfig.a.k().m("futureMultiAssignPromotionPushTime");
        t.e(strM, "getString(...)");
        List<String> listI0 = s.I0(strM, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(q.v(listI0, 10));
        for (String str : listI0) {
            try {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(M.b(str, "H:mm:ss"));
                calendar = Calendar.getInstance();
                calendar.setTimeZone(TimeZone.getTimeZone("Asia/Tokyo"));
                calendar.set(11, calendar2.get(11));
                calendar.set(12, calendar2.get(12));
                calendar.set(13, calendar2.get(13));
                calendar.set(14, 0);
            } catch (Exception unused) {
                calendar = Calendar.getInstance();
                calendar.setTimeInMillis(0L);
            }
            arrayList.add(calendar);
        }
        return arrayList;
    }

    private final List<String> k() {
        String strM = com.google.firebase.remoteconfig.a.k().m(c0.a.c() ? "futureMultiAssignPromotionPushTitle_jp" : "futureMultiAssignPromotionPushTitle_en");
        t.e(strM, "getString(...)");
        List listI0 = s.I0(strM, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(q.v(listI0, 10));
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            arrayList.add(s.H((String) it.next(), "\\n", "\n", false, 4, (Object) null));
        }
        return arrayList;
    }

    private final List<String> s() {
        String strM = com.google.firebase.remoteconfig.a.k().m("tpsPushMessage");
        t.e(strM, "getString(...)");
        List listI0 = s.I0(strM, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(q.v(listI0, 10));
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            arrayList.add(s.H((String) it.next(), "\\n", "\n", false, 4, (Object) null));
        }
        return arrayList;
    }

    private final List<Calendar> t() {
        Calendar calendar;
        String strM = com.google.firebase.remoteconfig.a.k().m("tpsPushTime");
        t.e(strM, "getString(...)");
        List<String> listI0 = s.I0(strM, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(q.v(listI0, 10));
        for (String str : listI0) {
            try {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(M.b(str, "H:mm:ss"));
                calendar = Calendar.getInstance();
                calendar.setTimeZone(TimeZone.getTimeZone("Asia/Tokyo"));
                calendar.set(11, calendar2.get(11));
                calendar.set(12, calendar2.get(12));
                calendar.set(13, calendar2.get(13));
                calendar.set(14, 0);
            } catch (Exception unused) {
                calendar = Calendar.getInstance();
                calendar.setTimeInMillis(0L);
            }
            arrayList.add(calendar);
        }
        return arrayList;
    }

    private final List<String> u() {
        String strM = com.google.firebase.remoteconfig.a.k().m("tpsPushTitle");
        t.e(strM, "getString(...)");
        List listI0 = s.I0(strM, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(q.v(listI0, 10));
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            arrayList.add(s.H((String) it.next(), "\\n", "\n", false, 4, (Object) null));
        }
        return arrayList;
    }

    public final String c() {
        String strM = com.google.firebase.remoteconfig.a.k().m("animationVersion");
        t.c(strM);
        if (s.i0(strM)) {
            strM = null;
        }
        return strM == null ? "v1" : strM;
    }

    public final boolean d() {
        return com.google.firebase.remoteconfig.a.k().j("canMobileOrder");
    }

    public final boolean e() {
        return com.google.firebase.remoteconfig.a.k().j("canPriorityPass");
    }

    public final boolean f() {
        return com.google.firebase.remoteconfig.a.k().j("canStandbypassAttraction");
    }

    public final e g(Context context) {
        t.f(context, "context");
        String strM = com.google.firebase.remoteconfig.a.k().m("daytimeZone");
        t.e(strM, "getString(...)");
        if (s.i0(strM)) {
            strM = h(context, new Date());
        }
        List listI0 = s.I0(strM, new String[]{","}, false, 0, 6, (Object) null);
        Date date = new Date();
        String string = context.getString(R$string.label_day_night_time);
        t.e(string, "getString(...)");
        String strA = M.a(date, string);
        if (listI0.size() == 2) {
            if (!listI0.isEmpty()) {
                Iterator it = listI0.iterator();
                while (it.hasNext()) {
                    if (s.i0((String) it.next())) {
                    }
                }
            }
            return (strA.compareTo(listI0.get(1)) > 0 || strA.compareTo((String) listI0.get(0)) < 0) ? e.NIGHT : e.DAY;
        }
        return e.DAY;
    }

    public final String h(Context context, Date targetDate) {
        Object next;
        t.f(context, "context");
        t.f(targetDate, "targetDate");
        String[] stringArray = context.getResources().getStringArray(R$array.map_day_time_zones);
        t.e(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            t.c(str);
            arrayList.add(s.I0(str, new String[]{","}, false, 0, 6, (Object) null));
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List list = (List) next;
            try {
                String strA = M.a(targetDate, "MM/dd");
                String str2 = (String) list.get(0);
                if (strA.compareTo(list.get(1)) <= 0 && strA.compareTo(str2) >= 0) {
                    break;
                }
            } catch (Exception unused) {
            }
        }
        List list2 = (List) next;
        if (list2 != null) {
            List list3 = list2.size() == 4 ? list2 : null;
            if (list3 != null) {
                String str3 = list3.get(2) + "," + list3.get(3);
                if (str3 != null) {
                    return str3;
                }
            }
        }
        return "";
    }

    public final List<v<Calendar, String, String>> l() {
        List listK1 = q.k1(j(), k());
        List<String> listI = i();
        Iterator it = listK1.iterator();
        Iterator<T> it2 = listI.iterator();
        ArrayList arrayList = new ArrayList(Math.min(q.v(listK1, 10), q.v(listI, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            za.q qVar = (za.q) next;
            arrayList.add(new v((Calendar) qVar.a(), (String) qVar.b(), (String) it2.next()));
        }
        return arrayList;
    }

    public final boolean m() {
        return false;
    }

    public final String n() {
        String strM = com.google.firebase.remoteconfig.a.k().m("mapImageDatetime");
        t.e(strM, "getString(...)");
        return strM;
    }

    public final boolean o() {
        return com.google.firebase.remoteconfig.a.k().j("needsShowTDS25TakeOver");
    }

    public final String p() {
        String strM = com.google.firebase.remoteconfig.a.k().m("splashAnimationDatetime");
        t.e(strM, "getString(...)");
        return strM;
    }

    public final String q() {
        String strM = com.google.firebase.remoteconfig.a.k().m("swidJson");
        t.e(strM, "getString(...)");
        return strM;
    }

    public final boolean r() {
        return com.google.firebase.remoteconfig.a.k().j("takeoverEnabled");
    }

    public final List<v<Calendar, String, String>> v() {
        List listK1 = q.k1(t(), u());
        List<String> listS = s();
        Iterator it = listK1.iterator();
        Iterator<T> it2 = listS.iterator();
        ArrayList arrayList = new ArrayList(Math.min(q.v(listK1, 10), q.v(listS, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            za.q qVar = (za.q) next;
            arrayList.add(new v((Calendar) qVar.a(), (String) qVar.b(), (String) it2.next()));
        }
        return arrayList;
    }

    public final boolean w() {
        return com.google.firebase.remoteconfig.a.k().j("useMaihamaViewHotelName");
    }

    public final String x() {
        String strM = com.google.firebase.remoteconfig.a.k().m("veritransTokenApiKey");
        t.e(strM, "getString(...)");
        return strM;
    }

    public final void y() {
        com.google.firebase.remoteconfig.a aVarK = com.google.firebase.remoteconfig.a.k();
        t.e(aVarK, "getInstance(...)");
        g gVarC = new g.b().d(900L).c();
        t.e(gVarC, "build(...)");
        aVarK.p(gVarC);
        aVarK.q(R$xml.remote_config_defaults);
    }
}
