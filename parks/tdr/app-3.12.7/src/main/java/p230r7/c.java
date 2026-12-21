package p230r7;

import Ua.p;
import Ua.s;
import Z7.e;
import android.content.Context;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import jp.tokyodisneyresort.portalapp.R$array;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV9;
import jp.tokyodisneyresort.portalapp.domain.data.ApplicationAssetsMaster;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignMaster;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignPromotionNotification;
import jp.tokyodisneyresort.portalapp.domain.data.MapMaster;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.TakeoverMaster;
import jp.tokyodisneyresort.portalapp.domain.data.VeritransMaster;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.q;
import p337za.v;
import p337za.w;

/* JADX INFO: compiled from: OlcAppConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ)\u0010\f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0016\u0010#\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010&\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0011\u0010*\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b)\u0010%R\u0011\u0010.\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u00100\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b/\u0010%R\u0011\u00102\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b1\u0010-R\u0011\u00103\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010-R\u0011\u00105\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b4\u0010-R\u0011\u00107\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b6\u0010-¨\u00068"}, d2 = {"Lr7/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)Ljava/lang/String;", "e", "Lza/v;", "Ljava/util/Calendar;", "h", "(Landroid/content/Context;)Lza/v;", "LZ7/e;", "c", "(Landroid/content/Context;)LZ7/e;", "Ljava/util/Date;", "targetDate", "Lza/q;", "d", "(Landroid/content/Context;Ljava/util/Date;)Lza/q;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV9;", "master", "Lza/G;", "p", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV9;)V", "LUa/p;", "b", "LUa/p;", "FUTURE_MULTI_PUSH_TIME_REGEX", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV9;", "generalMaster", "f", "()Ljava/util/Calendar;", "futureMultiPushTime", "i", "()Ljava/lang/String;", "mapImageDateTime", "l", "splashAnimationDateTime", "k", "smartKeyAnimationVersion", "", "o", "()Z", "isShowTpsViews", "n", "veriTransTokenApiKey", "m", "takeOverEnabled", "canStandbyPassAttraction", "a", "canPriorityPass", "j", "needsShowTDS25TakeOver", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f51053a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final p FUTURE_MULTI_PUSH_TIME_REGEX = new p("^(?:[01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d$");

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static volatile ApplicationGeneralMasterResponseV9 generalMaster;

    private c() {
    }

    private final String e(Context context) {
        String string;
        FutureMultiAssignMaster futureMultiAssignMasterHn;
        FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotificationFn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        if (applicationGeneralMasterResponseV9 == null || (futureMultiAssignMasterHn = applicationGeneralMasterResponseV9.Hn()) == null || (futureMultiAssignPromotionNotificationFn = futureMultiAssignMasterHn.Fn()) == null || (string = futureMultiAssignPromotionNotificationFn.Fn()) == null) {
            string = context.getString(R$string.app_config_default_future_multi_assign_notification_message);
            C4448t.e(string, "getString(...)");
        }
        return s.H(string, "\\n", "\n", false, 4, null);
    }

    private final Calendar f() {
        String strGn;
        FutureMultiAssignMaster futureMultiAssignMasterHn;
        FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotificationFn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        if (applicationGeneralMasterResponseV9 == null || (futureMultiAssignMasterHn = applicationGeneralMasterResponseV9.Hn()) == null || (futureMultiAssignPromotionNotificationFn = futureMultiAssignMasterHn.Fn()) == null || (strGn = futureMultiAssignPromotionNotificationFn.Gn()) == null) {
            strGn = "23:00:00";
        }
        if (!FUTURE_MULTI_PUSH_TIME_REGEX.i(strGn)) {
            return null;
        }
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(O.b(strGn, "H:mm:ss"));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeZone(TimeZone.getTimeZone("Asia/Tokyo"));
            calendar2.set(11, calendar.get(11));
            calendar2.set(12, calendar.get(12));
            calendar2.set(13, calendar.get(13));
            calendar2.set(14, 0);
            return calendar2;
        } catch (Exception unused) {
            return null;
        }
    }

    private final String g(Context context) {
        String string;
        FutureMultiAssignMaster futureMultiAssignMasterHn;
        FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotificationFn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        if (applicationGeneralMasterResponseV9 == null || (futureMultiAssignMasterHn = applicationGeneralMasterResponseV9.Hn()) == null || (futureMultiAssignPromotionNotificationFn = futureMultiAssignMasterHn.Fn()) == null || (string = futureMultiAssignPromotionNotificationFn.getTitle()) == null) {
            string = context.getString(R$string.app_config_default_future_multi_assign_notification_title);
            C4448t.e(string, "getString(...)");
        }
        return s.H(string, "\\n", "\n", false, 4, null);
    }

    public final boolean a() {
        PriorityPassMasterV2 priorityPassMasterV2Ln;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        if (applicationGeneralMasterResponseV9 == null || (priorityPassMasterV2Ln = applicationGeneralMasterResponseV9.Ln()) == null) {
            return true;
        }
        return priorityPassMasterV2Ln.Gn();
    }

    public final boolean b() {
        StandbyPassMasterV2 standbyPassMasterV2Mn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        if (applicationGeneralMasterResponseV9 == null || (standbyPassMasterV2Mn = applicationGeneralMasterResponseV9.Mn()) == null) {
            return false;
        }
        return standbyPassMasterV2Mn.Gn();
    }

    public final e c(Context context) {
        String strFn;
        q<String, String> qVarA;
        MapMaster mapMasterIn;
        C4448t.f(context, "context");
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        if (applicationGeneralMasterResponseV9 == null || (mapMasterIn = applicationGeneralMasterResponseV9.In()) == null || (strFn = mapMasterIn.Fn()) == null) {
            strFn = "";
        }
        String str = strFn;
        if (s.i0(str)) {
            qVarA = d(context, new Date());
        } else {
            List listI0 = s.I0(str, new String[]{","}, false, 0, 6, null);
            if (listI0.size() != 2) {
                listI0 = null;
            }
            if (listI0 == null || (qVarA = w.a(listI0.get(0), listI0.get(1))) == null) {
                return e.DAY;
            }
        }
        String strA = qVarA.a();
        String strB = qVarA.b();
        if (s.i0(strA) || s.i0(strB)) {
            return e.DAY;
        }
        Date date = new Date();
        String string = context.getString(R$string.label_day_night_time);
        C4448t.e(string, "getString(...)");
        String strA2 = O.a(date, string);
        return (strA2.compareTo(strA) < 0 || strA2.compareTo(strB) > 0) ? e.NIGHT : e.DAY;
    }

    public final q<String, String> d(Context context, Date targetDate) {
        Object next;
        C4448t.f(context, "context");
        C4448t.f(targetDate, "targetDate");
        String[] stringArray = context.getResources().getStringArray(R$array.map_day_time_zones);
        C4448t.e(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            C4448t.c(str);
            arrayList.add(s.I0(str, new String[]{","}, false, 0, 6, null));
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
                String strA = O.a(targetDate, "MM/dd");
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
                return new q<>(list3.get(2), list3.get(3));
            }
        }
        return new q<>("", "");
    }

    public final v<Calendar, String, String> h(Context context) {
        C4448t.f(context, "context");
        return new v<>(f(), g(context), e(context));
    }

    public final String i() {
        MapMaster mapMasterIn;
        String strGn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        return (applicationGeneralMasterResponseV9 == null || (mapMasterIn = applicationGeneralMasterResponseV9.In()) == null || (strGn = mapMasterIn.Gn()) == null) ? "20260122183830" : strGn;
    }

    public final boolean j() {
        TakeoverMaster takeoverMasterNn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        if (applicationGeneralMasterResponseV9 == null || (takeoverMasterNn = applicationGeneralMasterResponseV9.Nn()) == null) {
            return true;
        }
        return takeoverMasterNn.Fn();
    }

    public final String k() {
        ApplicationAssetsMaster applicationAssetsMasterFn;
        String strFn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        return (applicationGeneralMasterResponseV9 == null || (applicationAssetsMasterFn = applicationGeneralMasterResponseV9.Fn()) == null || (strFn = applicationAssetsMasterFn.Fn()) == null) ? "v1" : strFn;
    }

    public final String l() {
        ApplicationAssetsMaster applicationAssetsMasterFn;
        String strGn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        return (applicationGeneralMasterResponseV9 == null || (applicationAssetsMasterFn = applicationGeneralMasterResponseV9.Fn()) == null || (strGn = applicationAssetsMasterFn.Gn()) == null) ? "20260106143000" : strGn;
    }

    public final boolean m() {
        TakeoverMaster takeoverMasterNn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        if (applicationGeneralMasterResponseV9 == null || (takeoverMasterNn = applicationGeneralMasterResponseV9.Nn()) == null) {
            return true;
        }
        return takeoverMasterNn.Gn();
    }

    public final String n() {
        VeritransMaster veritransMasterOn;
        String strFn;
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = generalMaster;
        return (applicationGeneralMasterResponseV9 == null || (veritransMasterOn = applicationGeneralMasterResponseV9.On()) == null || (strFn = veritransMasterOn.Fn()) == null) ? "08ec11b6-57d7-444c-844d-961724b2013b" : strFn;
    }

    public final boolean o() {
        return true;
    }

    public final void p(ApplicationGeneralMasterResponseV9 master) {
        generalMaster = master;
    }
}
