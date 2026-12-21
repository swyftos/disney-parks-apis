package p311xa;

import K8.Z;
import Ka.l;
import L7.EnumC1456p;
import L7.y0;
import M7.b;
import M7.e;
import R7.FastPassNonStandardInfoV2;
import R7.FastPassStandardInfoV2;
import Ua.s;
import X8.ShowDialogEvent;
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
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.ui.AlarmReceiver;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.U;
import p088g8.f;
import p101h8.c;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p243s7.V;
import p246sa.n;
import p337za.G;
import p337za.v;

/* JADX INFO: renamed from: xa.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContextExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0019\u0010\u0013\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0011\u0010!\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010$\u001a\u00020#*\u00020\u0000¢\u0006\u0004\b$\u0010%\u001a\u0011\u0010&\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b&\u0010\"\u001a\u0011\u0010'\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b'\u0010\"\u001a\u001f\u0010+\u001a\u00020\u0005*\u00020\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(¢\u0006\u0004\b+\u0010,\u001a\u0011\u0010-\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b-\u0010\"\u001a\u0019\u0010/\u001a\u00020#*\u00020\u00002\u0006\u0010.\u001a\u00020\u0001¢\u0006\u0004\b/\u00100\u001a\u0011\u00102\u001a\u000201*\u00020\u0000¢\u0006\u0004\b2\u00103\u001a9\u00108\u001a\u00020\u0001*\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u00012\b\u00105\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u00106\u001a\u00020#2\b\b\u0002\u00107\u001a\u00020#¢\u0006\u0004\b8\u00109\u001a;\u0010@\u001a\u0004\u0018\u00010\u0017*\u00020\u00002\u0006\u0010;\u001a\u00020:2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00012\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010A\u001a#\u0010B\u001a\u0004\u0018\u00010\u0017*\u00020\u00002\u0006\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020>¢\u0006\u0004\bB\u0010C\u001a!\u0010H\u001a\u00020\u0005*\u00020\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010I\"\u0017\u0010M\u001a\u0004\u0018\u00010J*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bK\u0010L\"\u0015\u0010O\u001a\u00020#*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bN\u0010%¨\u0006P"}, d2 = {"Landroid/content/Context;", "", "message", "", "duration", "Lza/G;", "F", "(Landroid/content/Context;Ljava/lang/String;I)V", "Landroid/os/IBinder;", "windowToken", "u", "(Landroid/content/Context;Landroid/os/IBinder;)V", "Landroidx/lifecycle/l;", "lifecycleObserver", "f", "(Landroid/content/Context;Landroidx/lifecycle/l;)V", "x", "LM7/e;", "reservation", "A", "(Landroid/content/Context;LM7/e;)V", "context", "requestCode", "Landroid/content/Intent;", "intent", "Landroid/app/PendingIntent;", "l", "(Landroid/content/Context;ILandroid/content/Intent;)Landroid/app/PendingIntent;", "Ljava/util/Calendar;", "targetTime", "pendingIntent", "y", "(Landroid/content/Context;Ljava/util/Calendar;Landroid/app/PendingIntent;)V", "B", "(Landroid/content/Context;)V", "", "g", "(Landroid/content/Context;)Z", "i", "h", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "fastPasses", "z", "(Landroid/content/Context;Ljava/util/List;)V", "j", "permission", "k", "(Landroid/content/Context;Ljava/lang/String;)Z", "Lsa/b;", "r", "(Landroid/content/Context;)Lsa/b;", "lastName", "firstName", "hasHonorificTitle", "isTranslatable", "m", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;", "LL7/y0;", "siteIdType", "orderId", "facilityCode", "Lsa/n;", "transitionType", "p", "(Landroid/content/Context;LL7/y0;Ljava/lang/String;Ljava/lang/String;Lsa/n;)Landroid/content/Intent;", "s", "(Landroid/content/Context;LL7/y0;Lsa/n;)Landroid/content/Intent;", "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/IntentFilter;", "filter", "w", "(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V", "Landroidx/lifecycle/h$b;", "o", "(Landroid/content/Context;)Landroidx/lifecycle/h$b;", "lifecycleState", "v", "isNotificationEnabled", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5733n {

    /* JADX INFO: renamed from: xa.n$a */
    /* JADX INFO: compiled from: ContextExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60642a;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.DAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.RDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1456p.LRT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1456p.ENTRY_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_STANDBY_PASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_FASTPASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_PRIORITY_PASS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f60642a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    public static final void A(Context context, e reservation) {
        AlarmReceiver.b bVar;
        String[] strArr;
        int iY;
        C4448t.f(context, "<this>");
        C4448t.f(reservation, "reservation");
        if (Q0.V(reservation)) {
            if ((reservation instanceof FastPassStandardInfoV2) || (reservation instanceof f)) {
                bVar = AlarmReceiver.b.STANDARD;
            } else if (reservation instanceof FastPassNonStandardInfoV2) {
                EnumC1456p fastPassNonStandardType = ((FastPassNonStandardInfoV2) reservation).getFastPassNonStandardType();
                switch (fastPassNonStandardType == null ? -1 : a.f60642a[fastPassNonStandardType.ordinal()]) {
                    case 1:
                        bVar = AlarmReceiver.b.DAS;
                        break;
                    case 2:
                        bVar = AlarmReceiver.b.RDS;
                        break;
                    case 3:
                        bVar = AlarmReceiver.b.LRT;
                        break;
                    case 4:
                    case 5:
                        bVar = AlarmReceiver.b.GIV;
                        break;
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        bVar = AlarmReceiver.b.PRIORITY_PASS;
                        break;
                    default:
                        bVar = null;
                        break;
                }
            } else if (reservation instanceof c) {
                bVar = AlarmReceiver.b.PRIORITY_PASS;
            } else {
                bVar = null;
            }
            String string = bVar != null ? context.getString(bVar.getErrorMessageRes()) : null;
            boolean z10 = reservation instanceof R7.c;
            if (z10) {
                List<b> listFf = ((R7.c) reservation).ff();
                ArrayList arrayList = new ArrayList(C4423q.v(listFf, 10));
                Iterator<T> it = listFf.iterator();
                while (it.hasNext()) {
                    arrayList.add(((b) it.next()).getEntitlementId());
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
            } else {
                strArr = new String[0];
            }
            if (z10) {
                g gVar = g.f51057a;
                iY = gVar.x();
                gVar.R0(iY + 1);
            } else {
                g gVar2 = g.f51057a;
                iY = gVar2.y();
                gVar2.S0(iY + 1);
            }
            String str = z10 ? "jp.tokyodisneyresort.portalapp.ACTION_FASTPASS_NEXT_NOTIFICATION" : "jp.tokyodisneyresort.portalapp.ACTION_NEXT_PLAN_NOTIFICATION";
            Intent intent = new Intent(context, (Class<?>) AlarmReceiver.class);
            intent.setAction(str);
            intent.putExtra("key_message", Q0.D(reservation, context));
            intent.putExtra("key_notification_id", iY);
            intent.putExtra("key_analytics_label", V.f51380a.a(reservation));
            if (z10) {
                intent.putExtra("key_entitlement_ids", strArr);
                intent.putExtra("key_error_message", string);
            }
            PendingIntent pendingIntentL = l(context, iY, intent);
            Calendar calendarE = Q0.E(reservation);
            if (calendarE != null) {
                y(context, calendarE, pendingIntentL);
            }
        }
    }

    public static final void B(final Context context) {
        C4448t.f(context, "<this>");
        final Date date = new Date();
        g gVar = g.f51057a;
        if (C5737p.d(date, gVar.M())) {
            gVar.g1(true);
            Z zB = Z.INSTANCE.b(new l() { // from class: xa.k
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C5733n.C(context, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: xa.l
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C5733n.D(context, date, (String) obj);
                }
            });
            zB.g0(new Ka.a() { // from class: xa.m
                @Override // Ka.a
                public final Object invoke() {
                    return C5733n.E(date);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "ScheduleExactAlarmPermissionDialog"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C(Context context, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(context.getString(R$string.label_error_schedule_exact_alarm_permission_denied));
        build.c(true);
        String string = context.getString(R$string.label_to_setting);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(Context context, Date date, String it) {
        C4448t.f(it, "it");
        U.a(context);
        g gVar = g.f51057a;
        gVar.h1(date);
        gVar.g1(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(Date date) {
        g gVar = g.f51057a;
        gVar.h1(date);
        gVar.g1(false);
        return G.f62060a;
    }

    public static final void F(Context context, String message, int i10) {
        C4448t.f(context, "<this>");
        C4448t.f(message, "message");
        Toast.makeText(context, message, i10).show();
    }

    public static /* synthetic */ void G(Context context, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        F(context, str, i10);
    }

    public static final void f(Context context, InterfaceC2339l lifecycleObserver) {
        C4448t.f(context, "<this>");
        C4448t.f(lifecycleObserver, "lifecycleObserver");
        ((androidx.appcompat.app.c) context).getLifecycle().a(lifecycleObserver);
    }

    public static final boolean g(Context context) {
        C4448t.f(context, "<this>");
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
        C4448t.f(context, "<this>");
        Object systemService = context.getSystemService("alarm");
        C4448t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        int iX = g.f51057a.x();
        for (int i10 = 0; i10 < iX; i10++) {
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) AlarmReceiver.class);
            intent.setAction("jp.tokyodisneyresort.portalapp.ACTION_FASTPASS_NEXT_NOTIFICATION");
            PendingIntent broadcast = PendingIntent.getBroadcast(context.getApplicationContext(), i10, intent, 67108864);
            broadcast.cancel();
            alarmManager.cancel(broadcast);
        }
        g.f51057a.R0(0);
    }

    public static final void i(Context context) {
        C4448t.f(context, "<this>");
        Object systemService = context.getSystemService("alarm");
        C4448t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        int iY = g.f51057a.y();
        for (int i10 = 0; i10 < iY; i10++) {
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) AlarmReceiver.class);
            intent.setAction("jp.tokyodisneyresort.portalapp.ACTION_NEXT_PLAN_NOTIFICATION");
            PendingIntent broadcast = PendingIntent.getBroadcast(context.getApplicationContext(), i10, intent, 67108864);
            broadcast.cancel();
            alarmManager.cancel(broadcast);
        }
        g.f51057a.S0(0);
    }

    public static final void j(Context context) {
        C4448t.f(context, "<this>");
        Object systemService = context.getSystemService("alarm");
        C4448t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        int iP = g.f51057a.p();
        for (int i10 = 2000; i10 < iP; i10++) {
            Intent intent = new Intent(context.getApplicationContext(), (Class<?>) AlarmReceiver.class);
            intent.setAction("jp.tokyodisneyresort.portalapp.ACTION_FUTURE_MULTI_PROMOTION_NOTIFICATION");
            PendingIntent broadcast = PendingIntent.getBroadcast(context.getApplicationContext(), i10, intent, 67108864);
            broadcast.cancel();
            alarmManager.cancel(broadcast);
        }
        g.f51057a.I0(2000);
    }

    public static final boolean k(Context context, String permission) {
        C4448t.f(context, "<this>");
        C4448t.f(permission, "permission");
        return androidx.core.content.a.a(context, permission) == 0;
    }

    private static final PendingIntent l(Context context, int i10, Intent intent) {
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i10, intent, 67108864);
        C4448t.e(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public static final String m(Context context, String str, String str2, boolean z10, boolean z11) {
        C4448t.f(context, "<this>");
        if (str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
            if (z10) {
                if (z11) {
                    String string = context.getString(R$string.label_persons_full_name_with_honorific_title_format, str, str2);
                    C4448t.c(string);
                    return string;
                }
                String string2 = context.getString(R$string.label_persons_full_name_with_honorific_title_format_non_translate, str, str2);
                C4448t.c(string2);
                return string2;
            }
            if (z11) {
                String string3 = context.getString(R$string.label_persons_full_name_format, str, str2);
                C4448t.c(string3);
                return string3;
            }
            String string4 = context.getString(R$string.label_persons_full_name_format_non_translate, str, str2);
            C4448t.c(string4);
            return string4;
        }
        if (str != null && str.length() > 0) {
            if (!z10) {
                return str;
            }
            if (z11) {
                String string5 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format, str);
                C4448t.c(string5);
                return string5;
            }
            String string6 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format_non_translate, str);
            C4448t.c(string6);
            return string6;
        }
        if (str2 != null && str2.length() > 0) {
            if (!z10) {
                return str2;
            }
            if (z11) {
                String string7 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format, str2);
                C4448t.c(string7);
                return string7;
            }
            String string8 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format_non_translate, str2);
            C4448t.c(string8);
            return string8;
        }
        String string9 = z11 ? context.getString(R$string.label_persons_name_placeholder) : context.getString(R$string.label_persons_name_placeholder_non_translate);
        C4448t.c(string9);
        if (!z10) {
            return string9;
        }
        if (z11) {
            String string10 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format, string9);
            C4448t.c(string10);
            return string10;
        }
        String string11 = context.getString(R$string.label_persons_shortend_name_with_honorific_title_format_non_translate, string9);
        C4448t.c(string11);
        return string11;
    }

    public static /* synthetic */ String n(Context context, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        return m(context, str, str2, z10, z11);
    }

    public static final AbstractC2335h.b o(Context context) {
        AbstractC2335h lifecycle;
        C4448t.f(context, "<this>");
        androidx.appcompat.app.c cVar = context instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) context : null;
        if (cVar == null || (lifecycle = cVar.getLifecycle()) == null) {
            return null;
        }
        return lifecycle.getState();
    }

    public static final Intent p(final Context context, y0 siteIdType, String str, String str2, n transitionType) {
        C4448t.f(context, "<this>");
        C4448t.f(siteIdType, "siteIdType");
        C4448t.f(transitionType, "transitionType");
        if (!s.i0(Z0.a(siteIdType))) {
            return MobileOrderWebViewActivity.INSTANCE.a(context, Z0.a(siteIdType), transitionType, str, str2);
        }
        W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.b(new l() { // from class: xa.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5733n.q(context, (Z.a) obj);
            }
        }), "OlcBlurDialogFragment"));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(Context context, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(context.getString(R$string.label_web_view_url_not_found_error));
        build.c(true);
        build.d(true);
        return G.f62060a;
    }

    public static final p246sa.b r(Context context) {
        C4448t.f(context, "<this>");
        Object systemService = context.getSystemService("connectivity");
        C4448t.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return p246sa.b.OFFLINE;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return p246sa.b.OFFLINE;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        return (networkCapabilities == null || !networkCapabilities.hasTransport(1)) ? p246sa.b.OTHER : p246sa.b.WIFI;
    }

    public static final Intent s(final Context context, y0 siteIdType, n transitionType) {
        C4448t.f(context, "<this>");
        C4448t.f(siteIdType, "siteIdType");
        C4448t.f(transitionType, "transitionType");
        if (!s.i0(Z0.a(siteIdType))) {
            return WebViewActivity.Companion.b(WebViewActivity.INSTANCE, context, Z0.a(siteIdType), false, transitionType, 4, null);
        }
        W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.b(new l() { // from class: xa.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5733n.t(context, (Z.a) obj);
            }
        }), "OlcBlurDialogFragment"));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t(Context context, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(context.getString(R$string.label_web_view_url_not_found_error));
        build.c(true);
        build.d(true);
        return G.f62060a;
    }

    public static final void u(Context context, IBinder windowToken) {
        C4448t.f(context, "<this>");
        C4448t.f(windowToken, "windowToken");
        Object systemService = context.getSystemService("input_method");
        C4448t.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 2);
    }

    public static final boolean v(Context context) {
        C4448t.f(context, "<this>");
        return NotificationManagerCompat.from(context).areNotificationsEnabled();
    }

    public static final void w(Context context, BroadcastReceiver receiver, IntentFilter filter) {
        C4448t.f(context, "<this>");
        C4448t.f(receiver, "receiver");
        C4448t.f(filter, "filter");
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(receiver, filter, 2);
        } else {
            context.registerReceiver(receiver, filter);
        }
    }

    public static final void x(Context context, InterfaceC2339l lifecycleObserver) {
        C4448t.f(context, "<this>");
        C4448t.f(lifecycleObserver, "lifecycleObserver");
        ((androidx.appcompat.app.c) context).getLifecycle().c(lifecycleObserver);
    }

    private static final void y(Context context, Calendar calendar, PendingIntent pendingIntent) {
        Object systemService = context.getSystemService("alarm");
        C4448t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        if (g(context)) {
            g.f51057a.g1(false);
            alarmManager.setExactAndAllowWhileIdle(0, calendar.getTimeInMillis(), pendingIntent);
        } else {
            if (g.f51057a.e0()) {
                return;
            }
            B(context);
        }
    }

    public static final void z(Context context, List<? extends FastPassNonStandardV3> fastPasses) {
        Object next;
        Collection collectionE;
        C4448t.f(context, "<this>");
        C4448t.f(fastPasses, "fastPasses");
        v<Calendar, String, String> vVarH = p230r7.c.f51053a.h(context);
        Calendar calendarA = vVarH.a();
        String strB = vVarH.b();
        String strC = vVarH.c();
        if (calendarA == null) {
            return;
        }
        Date date = new Date();
        if (calendarA.getTime().after(date)) {
            if (g(context)) {
                collectionE = new ArrayList();
                for (Object obj : fastPasses) {
                    FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) obj;
                    if (fastPassNonStandardV3.On() == EnumC1456p.FUTURE_FASTPASS || fastPassNonStandardV3.On() == EnumC1456p.FUTURE_PREMIER_ACCESS || fastPassNonStandardV3.On() == EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND) {
                        W<FastPassNonStandardEntitlementV3> wIn = fastPassNonStandardV3.In();
                        if (wIn == null || !wIn.isEmpty()) {
                            for (FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 : wIn) {
                                if (C5737p.l(fastPassNonStandardEntitlementV3.In(), date) && fastPassNonStandardEntitlementV3.getOwner()) {
                                    collectionE.add(obj);
                                    break;
                                }
                            }
                        }
                    }
                }
            } else {
                Iterator<T> it = fastPasses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    FastPassNonStandardV3 fastPassNonStandardV4 = (FastPassNonStandardV3) next;
                    if (fastPassNonStandardV4.On() == EnumC1456p.FUTURE_FASTPASS || fastPassNonStandardV4.On() == EnumC1456p.FUTURE_PREMIER_ACCESS || fastPassNonStandardV4.On() == EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND) {
                        W<FastPassNonStandardEntitlementV3> wIn2 = fastPassNonStandardV4.In();
                        if (wIn2 == null || !wIn2.isEmpty()) {
                            for (FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV4 : wIn2) {
                                if (C5737p.l(fastPassNonStandardEntitlementV4.In(), date) && fastPassNonStandardEntitlementV4.getOwner()) {
                                    if (calendarA.getTime().after(date)) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                FastPassNonStandardV3 fastPassNonStandardV5 = (FastPassNonStandardV3) next;
                if (fastPassNonStandardV5 == null) {
                    return;
                } else {
                    collectionE = C4423q.e(fastPassNonStandardV5);
                }
            }
            Iterator it2 = collectionE.iterator();
            while (it2.hasNext()) {
                W<FastPassNonStandardEntitlementV3> wIn3 = ((FastPassNonStandardV3) it2.next()).In();
                ArrayList arrayList = new ArrayList(C4423q.v(wIn3, 10));
                Iterator<FastPassNonStandardEntitlementV3> it3 = wIn3.iterator();
                while (it3.hasNext()) {
                    arrayList.add(it3.next().getEntitlementId());
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                g gVar = g.f51057a;
                int iP = gVar.p();
                gVar.I0(iP + 1);
                Intent intent = new Intent(context, (Class<?>) AlarmReceiver.class);
                intent.setAction("jp.tokyodisneyresort.portalapp.ACTION_FUTURE_MULTI_PROMOTION_NOTIFICATION");
                intent.putExtra("key_title", strB);
                intent.putExtra("key_message", strC);
                intent.putExtra("key_notification_id", iP);
                intent.putExtra("key_future_multi_entitlement_ids", strArr);
                Date time = calendarA.getTime();
                C4448t.e(time, "getTime(...)");
                String string = context.getString(R$string.label_time_future_multi_promotion);
                C4448t.e(string, "getString(...)");
                String strA = O.a(time, string);
                p144kotlin.jvm.internal.U u10 = p144kotlin.jvm.internal.U.f47262a;
                String str = String.format("multiExperience_%1$s", Arrays.copyOf(new Object[]{strA}, 1));
                C4448t.e(str, "format(...)");
                intent.putExtra("key_analytics_label", str);
                y(context, calendarA, l(context, iP, intent));
            }
        }
    }
}
