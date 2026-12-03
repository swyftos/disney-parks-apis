package U7;

import Ka.l;
import L8.Y;
import O7.p;
import O7.y0;
import P7.e;
import Ua.s;
import Y8.ShowDialogEvent;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.IBinder;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.h;
import i8.c;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoom;
import jp.tokyodisneyresort.portalapp.ui.AlarmReceiver;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.S;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.U;
import p058ta.n;
import p079za.G;
import p079za.v;
import v7.f;
import v8.b;
import w7.V;

/* JADX INFO: renamed from: ya.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContextExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0017\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u0019\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0012\u001a\u0019\u0010\u001c\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a'\u0010%\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0011\u0010'\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b'\u0010\u0012\u001a\u0013\u0010)\u001a\u00020(*\u00020\u0000H\u0002¢\u0006\u0004\b)\u0010*\u001a\u0011\u0010+\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b+\u0010\u0012\u001a\u0011\u0010,\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b,\u0010\u0012\u001a\u001f\u00100\u001a\u00020\u0005*\u00020\u00002\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b0\u00101\u001a\u0011\u00102\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b2\u0010\u0012\u001a\u0019\u00104\u001a\u00020(*\u00020\u00002\u0006\u00103\u001a\u00020\u0001¢\u0006\u0004\b4\u00105\u001a\u0011\u00107\u001a\u000206*\u00020\u0000¢\u0006\u0004\b7\u00108\u001a9\u0010=\u001a\u00020\u0001*\u00020\u00002\b\u00109\u001a\u0004\u0018\u00010\u00012\b\u0010:\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010;\u001a\u00020(2\b\b\u0002\u0010<\u001a\u00020(¢\u0006\u0004\b=\u0010>\u001a;\u0010E\u001a\u0004\u0018\u00010\u001f*\u00020\u00002\u0006\u0010@\u001a\u00020?2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u00012\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010F\u001a#\u0010G\u001a\u0004\u0018\u00010\u001f*\u00020\u00002\u0006\u0010@\u001a\u00020?2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bG\u0010H\u001a!\u0010M\u001a\u00020\u0005*\u00020\u00002\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010N\"\u0017\u0010R\u001a\u0004\u0018\u00010O*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bP\u0010Q\"\u0015\u0010T\u001a\u00020(*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bS\u0010*¨\u0006U"}, d2 = {"Landroid/content/Context;", "", "message", "", "duration", "Lza/G;", "I", "(Landroid/content/Context;Ljava/lang/String;I)V", "Landroid/os/IBinder;", "windowToken", "v", "(Landroid/content/Context;Landroid/os/IBinder;)V", "Landroidx/lifecycle/l;", "lifecycleObserver", "f", "(Landroid/content/Context;Landroidx/lifecycle/l;)V", "y", "D", "(Landroid/content/Context;)V", "Ljava/util/Calendar;", "targetTime", "title", "requestCode", "C", "(Landroid/content/Context;Ljava/util/Calendar;Ljava/lang/String;Ljava/lang/String;I)V", "j", "LP7/e;", "reservation", "B", "(Landroid/content/Context;LP7/e;)V", "context", "Landroid/content/Intent;", "intent", "Landroid/app/PendingIntent;", "m", "(Landroid/content/Context;ILandroid/content/Intent;)Landroid/app/PendingIntent;", "pendingIntent", "z", "(Landroid/content/Context;Ljava/util/Calendar;Landroid/app/PendingIntent;)V", "E", "", "g", "(Landroid/content/Context;)Z", "i", "h", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "fastPasses", "A", "(Landroid/content/Context;Ljava/util/List;)V", "k", "permission", "l", "(Landroid/content/Context;Ljava/lang/String;)Z", "Lta/b;", "s", "(Landroid/content/Context;)Lta/b;", "lastName", "firstName", "hasHonorificTitle", "isTranslatable", "n", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;", "LO7/y0;", "siteIdType", "orderId", "facilityCode", "Lta/n;", "transitionType", "q", "(Landroid/content/Context;LO7/y0;Ljava/lang/String;Ljava/lang/String;Lta/n;)Landroid/content/Intent;", "t", "(Landroid/content/Context;LO7/y0;Lta/n;)Landroid/content/Intent;", "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/IntentFilter;", "filter", "x", "(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V", "Landroidx/lifecycle/h$b;", "p", "(Landroid/content/Context;)Landroidx/lifecycle/h$b;", "lifecycleState", "w", "isNotificationEnabled", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1936n {

    /* JADX INFO: renamed from: ya.n$a */
    /* JADX INFO: compiled from: ContextExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p.j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p.d.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p.f.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public static final void A(Context context, List<? extends FastPassNonStandardV3> fastPasses) {
        C1346t.f(context, "<this>");
        C1346t.f(fastPasses, "fastPasses");
        Date date = new Date();
        ArrayList<FastPassNonStandardV3> arrayList = new ArrayList();
        for (Object obj : fastPasses) {
            FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) obj;
            if (fastPassNonStandardV3.in() == p.c || fastPassNonStandardV3.in() == p.l || fastPassNonStandardV3.in() == p.n) {
                W<FastPassNonStandardEntitlementV3> wCn = fastPassNonStandardV3.cn();
                if (wCn == null || !wCn.isEmpty()) {
                    for (FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 : wCn) {
                        if (C1940p.l(fastPassNonStandardEntitlementV3.cn(), date) && fastPassNonStandardEntitlementV3.getOwner()) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
        }
        for (FastPassNonStandardV3 fastPassNonStandardV4 : arrayList) {
            for (v vVar : b.a.l()) {
                Calendar calendar = (Calendar) vVar.a();
                String str = (String) vVar.b();
                String str2 = (String) vVar.c();
                Date date2 = new Date();
                W wCn2 = fastPassNonStandardV4.cn();
                ArrayList arrayList2 = new ArrayList(C1321q.v(wCn2, 10));
                Iterator it = wCn2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((FastPassNonStandardEntitlementV3) it.next()).rl());
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                if (calendar.getTime().after(date2)) {
                    f fVar = f.a;
                    int iP = fVar.p();
                    fVar.I0(iP + 1);
                    Intent intent = new Intent(context, (Class<?>) AlarmReceiver.class);
                    intent.setAction("jp.tokyodisneyresort.portalapp.ACTION_FUTURE_MULTI_PROMOTION_NOTIFICATION");
                    intent.putExtra("key_title", str);
                    intent.putExtra("key_message", str2);
                    intent.putExtra("key_notification_id", iP);
                    intent.putExtra("key_future_multi_entitlement_ids", strArr);
                    Date time = calendar.getTime();
                    C1346t.e(time, "getTime(...)");
                    String string = context.getString(R.string.label_time_future_multi_promotion);
                    C1346t.e(string, "getString(...)");
                    String strA = M.a(time, string);
                    U u = U.a;
                    String str3 = String.format("multiExperience_%1$s", Arrays.copyOf(new Object[]{strA}, 1));
                    C1346t.e(str3, "format(...)");
                    intent.putExtra("key_analytics_label", str3);
                    z(context, calendar, m(context, iP, intent));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    public static final void B(Context context, e reservation) {
        AlarmReceiver.b bVar;
        String[] strArr;
        int iY;
        C1346t.f(context, "<this>");
        C1346t.f(reservation, "reservation");
        if (reservation instanceof HotelReservationV2) {
            HotelRoom hotelRoomIn = ((HotelReservationV2) reservation).in();
            if ((hotelRoomIn != null ? hotelRoomIn.Zm() : null) == null) {
                return;
            }
        }
        boolean z = reservation instanceof q;
        if (!z || C1959z.j((c) reservation)) {
            boolean z2 = reservation instanceof h8.f;
            if (!z2 || C1959z.j((c) reservation)) {
                boolean z3 = reservation instanceof o;
                if (!z3 || C1959z.z((o) reservation)) {
                    boolean z4 = reservation instanceof c;
                    if ((z4 && !C1959z.j((c) reservation)) || C1911O0.Q(reservation) == null || C1911O0.x(reservation)) {
                        return;
                    }
                    if (z || z2) {
                        bVar = AlarmReceiver.b.STANDARD;
                    } else if (z3) {
                        p pVarB = ((o) reservation).b();
                        switch (pVarB == null ? -1 : a.a[pVarB.ordinal()]) {
                            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                                bVar = AlarmReceiver.b.DAS;
                                break;
                            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                                bVar = AlarmReceiver.b.RDS;
                                break;
                            case 3:
                                bVar = AlarmReceiver.b.LRT;
                                break;
                            case 4:
                            case 5:
                                bVar = AlarmReceiver.b.GIV;
                                break;
                            case 6:
                            case 7:
                                bVar = AlarmReceiver.b.PRIORITY_PASS;
                                break;
                            default:
                                bVar = null;
                                break;
                        }
                    } else if (z4) {
                        bVar = AlarmReceiver.b.PRIORITY_PASS;
                    } else {
                        bVar = null;
                    }
                    String string = bVar != null ? context.getString(bVar.getErrorMessageRes()) : null;
                    boolean z5 = reservation instanceof c;
                    if (z5) {
                        List listPe = ((c) reservation).Pe();
                        ArrayList arrayList = new ArrayList(C1321q.v(listPe, 10));
                        Iterator it = listPe.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((P7.b) it.next()).rl());
                        }
                        strArr = (String[]) arrayList.toArray(new String[0]);
                    } else {
                        strArr = new String[0];
                    }
                    if (z5) {
                        f fVar = f.a;
                        iY = fVar.x();
                        fVar.R0(iY + 1);
                    } else {
                        f fVar2 = f.a;
                        iY = fVar2.y();
                        fVar2.S0(iY + 1);
                    }
                    String str = z5 ? "jp.tokyodisneyresort.portalapp.ACTION_FASTPASS_NEXT_NOTIFICATION" : "jp.tokyodisneyresort.portalapp.ACTION_NEXT_PLAN_NOTIFICATION";
                    Intent intent = new Intent(context, (Class<?>) AlarmReceiver.class);
                    intent.setAction(str);
                    intent.putExtra("key_message", C1911O0.D(reservation, context));
                    intent.putExtra("key_notification_id", iY);
                    intent.putExtra("key_analytics_label", V.a.a(reservation));
                    if (z5) {
                        intent.putExtra("key_entitlement_ids", strArr);
                        intent.putExtra("key_error_message", string);
                    }
                    PendingIntent pendingIntentM = m(context, iY, intent);
                    Calendar calendarE = C1911O0.E(reservation);
                    if (calendarE != null) {
                        z(context, calendarE, pendingIntentM);
                    }
                }
            }
        }
    }

    public static final void C(Context context, Calendar targetTime, String title, String message, int i) {
        C1346t.f(context, "<this>");
        C1346t.f(targetTime, "targetTime");
        C1346t.f(title, "title");
        C1346t.f(message, "message");
        if (targetTime.getTime().before(new Date()) || !C1274c0.a.c()) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) AlarmReceiver.class);
        intent.setAction("jp.tokyodisneyresort.portalapp.ACTION_TPS_END_NOTIFICATION");
        intent.putExtra("key_title", title);
        intent.putExtra("key_message", message);
        intent.putExtra("key_notification_id", i);
        V v = V.a;
        Date time = targetTime.getTime();
        C1346t.e(time, "getTime(...)");
        intent.putExtra("key_analytics_label", v.b(time));
        z(context, targetTime, m(context, i, intent));
    }

    public static final void D(Context context) {
        C1346t.f(context, "<this>");
        b bVar = b.a;
        if (bVar.m() || !C1274c0.a.c()) {
            return;
        }
        int i = 0;
        for (Object obj : bVar.v()) {
            int i2 = i + 1;
            if (i < 0) {
                C1321q.u();
            }
            v vVar = (v) obj;
            C(context, (Calendar) vVar.a(), (String) vVar.b(), (String) vVar.c(), i + 1000);
            i = i2;
        }
    }

    public static final void E(final Context context) {
        C1346t.f(context, "<this>");
        final Date date = new Date();
        f fVar = f.a;
        if (C1940p.d(date, fVar.M())) {
            fVar.g1(true);
            Y yB = Y.INSTANCE.b(new l() { // from class: ya.k
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C1936n.H(context, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: ya.l
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C1936n.F(context, date, (String) obj);
                }
            });
            yB.g0(new Ka.a() { // from class: ya.m
                @Override // Ka.a
                public final Object invoke() {
                    return C1936n.G(date);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "ScheduleExactAlarmPermissionDialog"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(Context context, Date date, String it) {
        C1346t.f(it, "it");
        S.a(context);
        f fVar = f.a;
        fVar.h1(date);
        fVar.g1(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(Date date) {
        f fVar = f.a;
        fVar.h1(date);
        fVar.g1(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(Context context, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(context.getString(R.string.label_error_schedule_exact_alarm_permission_denied));
        build.c(true);
        String string = context.getString(R.string.label_to_setting);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    public static final void I(Context context, String message, int i) {
        C1346t.f(context, "<this>");
        C1346t.f(message, "message");
        Toast.makeText(context, message, i).show();
    }

    public static /* synthetic */ void J(Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        I(context, str, i);
    }

    public static final void f(Context context, androidx.lifecycle.l lifecycleObserver) {
        C1346t.f(context, "<this>");
        C1346t.f(lifecycleObserver, "lifecycleObserver");
        ((androidx.appcompat.app.c) context).getLifecycle().a(lifecycleObserver);
    }

    private static final boolean g(Context context) {
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return alarmManager.canScheduleExactAlarms();
        }
        return true;
    }

    public static final void h(Context context) {
        C1346t.f(context, "<this>");
        Object systemService = context.getSystemService("alarm");
        C1346t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        int iX = f.a.x();
        for (int i = 0; i < iX; i++) {
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) AlarmReceiver.class);
            intent.setAction("jp.tokyodisneyresort.portalapp.ACTION_FASTPASS_NEXT_NOTIFICATION");
            PendingIntent broadcast = PendingIntent.getBroadcast(context.getApplicationContext(), i, intent, 67108864);
            broadcast.cancel();
            alarmManager.cancel(broadcast);
        }
        f.a.R0(0);
    }

    public static final void i(Context context) {
        C1346t.f(context, "<this>");
        Object systemService = context.getSystemService("alarm");
        C1346t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        int iY = f.a.y();
        for (int i = 0; i < iY; i++) {
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) AlarmReceiver.class);
            intent.setAction("jp.tokyodisneyresort.portalapp.ACTION_NEXT_PLAN_NOTIFICATION");
            PendingIntent broadcast = PendingIntent.getBroadcast(context.getApplicationContext(), i, intent, 67108864);
            broadcast.cancel();
            alarmManager.cancel(broadcast);
        }
        f.a.S0(0);
    }

    public static final void j(Context context) {
        C1346t.f(context, "<this>");
        Object systemService = context.getSystemService("alarm");
        C1346t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        int i = 0;
        for (Object obj : b.a.v()) {
            int i2 = i + 1;
            if (i < 0) {
                C1321q.u();
            }
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) AlarmReceiver.class);
            PendingIntent broadcast = PendingIntent.getBroadcast(context.getApplicationContext(), i + 1000, intent, 67108864);
            broadcast.cancel();
            alarmManager.cancel(broadcast);
            i = i2;
        }
    }

    public static final void k(Context context) {
        C1346t.f(context, "<this>");
        Object systemService = context.getSystemService("alarm");
        C1346t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        int iP = f.a.p();
        for (int i = 2000; i < iP; i++) {
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) AlarmReceiver.class);
            intent.setAction("jp.tokyodisneyresort.portalapp.ACTION_FUTURE_MULTI_PROMOTION_NOTIFICATION");
            PendingIntent broadcast = PendingIntent.getBroadcast(context.getApplicationContext(), i, intent, 67108864);
            broadcast.cancel();
            alarmManager.cancel(broadcast);
        }
        f.a.I0(2000);
    }

    public static final boolean l(Context context, String permission) {
        C1346t.f(context, "<this>");
        C1346t.f(permission, "permission");
        return androidx.core.content.a.a(context, permission) == 0;
    }

    private static final PendingIntent m(Context context, int i, Intent intent) {
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, intent, 67108864);
        C1346t.e(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public static final String n(Context context, String str, String str2, boolean z, boolean z2) {
        C1346t.f(context, "<this>");
        if (str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
            if (z) {
                if (z2) {
                    String string = context.getString(R.string.label_persons_full_name_with_honorific_title_format, str, str2);
                    C1346t.c(string);
                    return string;
                }
                String string2 = context.getString(R.string.label_persons_full_name_with_honorific_title_format_non_translate, str, str2);
                C1346t.c(string2);
                return string2;
            }
            if (z2) {
                String string3 = context.getString(R.string.label_persons_full_name_format, str, str2);
                C1346t.c(string3);
                return string3;
            }
            String string4 = context.getString(R.string.label_persons_full_name_format_non_translate, str, str2);
            C1346t.c(string4);
            return string4;
        }
        if (str != null && str.length() > 0) {
            if (!z) {
                return str;
            }
            if (z2) {
                String string5 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format, str);
                C1346t.c(string5);
                return string5;
            }
            String string6 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format_non_translate, str);
            C1346t.c(string6);
            return string6;
        }
        if (str2 != null && str2.length() > 0) {
            if (!z) {
                return str2;
            }
            if (z2) {
                String string7 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format, str2);
                C1346t.c(string7);
                return string7;
            }
            String string8 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format_non_translate, str2);
            C1346t.c(string8);
            return string8;
        }
        String string9 = z2 ? context.getString(R.string.label_persons_name_placeholder) : context.getString(R.string.label_persons_name_placeholder_non_translate);
        C1346t.c(string9);
        if (!z) {
            return string9;
        }
        if (z2) {
            String string10 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format, string9);
            C1346t.c(string10);
            return string10;
        }
        String string11 = context.getString(R.string.label_persons_shortend_name_with_honorific_title_format_non_translate, string9);
        C1346t.c(string11);
        return string11;
    }

    public static /* synthetic */ String o(Context context, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        return n(context, str, str2, z, z2);
    }

    public static final h.b p(Context context) {
        h lifecycle;
        C1346t.f(context, "<this>");
        androidx.appcompat.app.c cVar = context instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) context : null;
        if (cVar == null || (lifecycle = cVar.getLifecycle()) == null) {
            return null;
        }
        return lifecycle.b();
    }

    public static final Intent q(final Context context, y0 siteIdType, String str, String str2, n transitionType) {
        C1346t.f(context, "<this>");
        C1346t.f(siteIdType, "siteIdType");
        C1346t.f(transitionType, "transitionType");
        if (!s.i0(y0.a(siteIdType))) {
            return MobileOrderWebViewActivity.INSTANCE.a(context, y0.a(siteIdType), transitionType, str, str2);
        }
        X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.b(new l() { // from class: ya.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1936n.r(context, (Y.a) obj);
            }
        }), "OlcBlurDialogFragment"));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r(Context context, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(context.getString(R.string.label_web_view_url_not_found_error));
        build.c(true);
        build.d(true);
        return G.a;
    }

    public static final p058ta.b s(Context context) {
        C1346t.f(context, "<this>");
        Object systemService = context.getSystemService("connectivity");
        C1346t.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return p058ta.b.OFFLINE;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return p058ta.b.OFFLINE;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        return (networkCapabilities == null || !networkCapabilities.hasTransport(1)) ? p058ta.b.OTHER : p058ta.b.WIFI;
    }

    public static final Intent t(final Context context, y0 siteIdType, n transitionType) {
        C1346t.f(context, "<this>");
        C1346t.f(siteIdType, "siteIdType");
        C1346t.f(transitionType, "transitionType");
        if (!s.i0(y0.a(siteIdType))) {
            return WebViewActivity.Companion.b(WebViewActivity.INSTANCE, context, y0.a(siteIdType), false, transitionType, 4, null);
        }
        X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.b(new l() { // from class: ya.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1936n.u(context, (Y.a) obj);
            }
        }), "OlcBlurDialogFragment"));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(Context context, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(context.getString(R.string.label_web_view_url_not_found_error));
        build.c(true);
        build.d(true);
        return G.a;
    }

    public static final void v(Context context, IBinder windowToken) {
        C1346t.f(context, "<this>");
        C1346t.f(windowToken, "windowToken");
        Object systemService = context.getSystemService("input_method");
        C1346t.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 2);
    }

    public static final boolean w(Context context) {
        C1346t.f(context, "<this>");
        return NotificationManagerCompat.from(context).areNotificationsEnabled();
    }

    public static final void x(Context context, BroadcastReceiver receiver, IntentFilter filter) {
        C1346t.f(context, "<this>");
        C1346t.f(receiver, "receiver");
        C1346t.f(filter, "filter");
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(receiver, filter, 2);
        } else {
            context.registerReceiver(receiver, filter);
        }
    }

    public static final void y(Context context, androidx.lifecycle.l lifecycleObserver) {
        C1346t.f(context, "<this>");
        C1346t.f(lifecycleObserver, "lifecycleObserver");
        ((androidx.appcompat.app.c) context).getLifecycle().c(lifecycleObserver);
    }

    private static final void z(Context context, Calendar calendar, PendingIntent pendingIntent) {
        f.a.g1(false);
        Object systemService = context.getSystemService("alarm");
        C1346t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        if (g(context)) {
            alarmManager.setExactAndAllowWhileIdle(0, calendar.getTimeInMillis(), pendingIntent);
        } else {
            E(context);
        }
    }
}
