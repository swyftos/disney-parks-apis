package jp.tokyodisneyresort.portalapp.ui;

import U7.C1936n;
import Ua.s;
import Y8.NotificationSnackbarEvent;
import Y8.n;
import Y8.o;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.k;
import java.util.UUID;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.main.PortalActivity;
import jp.tokyodisneyresort.portalapp.utils.C1278e0;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: AlarmReceiver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/AlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "", "title", "message", "", "notificationId", "Landroid/content/Intent;", "intent", "Lza/G;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILandroid/content/Intent;)V", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class AlarmReceiver extends BroadcastReceiver {

    /* JADX INFO: compiled from: AlarmReceiver.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/AlarmReceiver$b;", "", "", "errorMessageRes", "<init>", "(Ljava/lang/String;II)V", "a", "I", "b", "()I", "c", "d", "e", "f", "g", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum b {
        STANDARD(R.string.label_fastpass_show_fastpass_unavailable),
        DAS(R.string.label_fastpass_show_fastpass_unavailable_das),
        RDS(R.string.label_fastpass_show_fastpass_unavailable_rds),
        LRT(R.string.label_fastpass_show_fastpass_unavailable_lrt),
        GIV(R.string.label_fastpass_show_fastpass_unavailable),
        PRIORITY_PASS(R.string.label_priority_pass_detail_unavailable);

        private static final /* synthetic */ Ea.a i = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int errorMessageRes;

        b(int i2) {
            this.errorMessageRes = i2;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getErrorMessageRes() {
            return this.errorMessageRes;
        }
    }

    private final void a(Context context, String title, String message, int notificationId, Intent intent) {
        Object systemService = context.getSystemService("notification");
        C1346t.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        intent.putExtra("key_from_notification", "key_from_notification");
        PendingIntent activity = PendingIntent.getActivity(context, UUID.randomUUID().hashCode(), intent, 67108864);
        C1278e0.a.a(notificationManager);
        k.e eVarF = new k.e(context, "default").A(R.drawable.notification_icon).k(message).C(new k.c().a(message)).j(activity).f(true);
        C1346t.e(eVarF, "setAutoCancel(...)");
        if (title != null && !s.i0(title)) {
            eVarF.l(title);
        }
        notificationManager.notify(notificationId, eVarF.c());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        String stringExtra;
        C1346t.f(context, "context");
        C1346t.f(intent, "intent");
        if (C1936n.w(context) && (action = intent.getAction()) != null) {
            switch (action.hashCode()) {
                case -1747277692:
                    if (action.equals("jp.tokyodisneyresort.portalapp.ACTION_FUTURE_MULTI_PROMOTION_NOTIFICATION")) {
                        String stringExtra2 = intent.getStringExtra("key_title");
                        String stringExtra3 = intent.getStringExtra("key_message");
                        if (stringExtra3 != null) {
                            int intExtra = intent.getIntExtra("key_notification_id", 0);
                            String stringExtra4 = intent.getStringExtra("key_analytics_label");
                            String[] stringArrayExtra = intent.getStringArrayExtra("key_future_multi_entitlement_ids");
                            if (stringArrayExtra != null) {
                                if (!O.a()) {
                                    Intent intent2 = new Intent(context, (Class<?>) PortalActivity.class);
                                    intent2.setFlags(536870912);
                                    intent2.putExtra("key_future_multi_entitlement_ids", stringArrayExtra);
                                    intent2.putExtra("key_analytics_label", stringExtra4);
                                    a(context, stringExtra2, stringExtra3, intExtra, intent2);
                                } else if (stringExtra2 != null) {
                                    X8.a.a.b(new o.ShowSnackBar(stringExtra2, stringExtra3, C1314j.l0(stringArrayExtra)));
                                }
                                break;
                            }
                        }
                    }
                    break;
                case 715171978:
                    if (action.equals("jp.tokyodisneyresort.portalapp.ACTION_FASTPASS_NEXT_NOTIFICATION")) {
                        String string = context.getString(R.string.label_next_fastpass_notification);
                        C1346t.e(string, "getString(...)");
                        String stringExtra5 = intent.getStringExtra("key_message");
                        if (stringExtra5 != null) {
                            int intExtra2 = intent.getIntExtra("key_notification_id", 0);
                            String stringExtra6 = intent.getStringExtra("key_analytics_label");
                            String[] stringArrayExtra2 = intent.getStringArrayExtra("key_entitlement_ids");
                            if (stringArrayExtra2 != null && (stringExtra = intent.getStringExtra("key_error_message")) != null) {
                                if (!O.a()) {
                                    Intent intent3 = new Intent(context, (Class<?>) PortalActivity.class);
                                    intent3.setFlags(536870912);
                                    intent3.putExtra("key_entitlement_ids", stringArrayExtra2);
                                    intent3.putExtra("key_error_message", stringExtra);
                                    intent3.putExtra("key_analytics_label", stringExtra6);
                                    a(context, string, stringExtra5, intExtra2, intent3);
                                } else {
                                    X8.a.a.b(new n.ShowSnackBar(string, stringExtra5, C1314j.l0(stringArrayExtra2), stringExtra));
                                }
                            }
                            break;
                        }
                    }
                    break;
                case 817279676:
                    if (action.equals("jp.tokyodisneyresort.portalapp.ACTION_TPS_END_NOTIFICATION")) {
                        String stringExtra7 = intent.getStringExtra("key_title");
                        String stringExtra8 = intent.getStringExtra("key_message");
                        if (stringExtra8 != null) {
                            int intExtra3 = intent.getIntExtra("key_notification_id", 0);
                            String stringExtra9 = intent.getStringExtra("key_analytics_label");
                            if (!O.a()) {
                                Intent intent4 = new Intent(context, (Class<?>) PortalActivity.class);
                                intent4.setFlags(536870912);
                                intent4.setData(Uri.parse(context.getString(R.string.deep_link_tps_top)));
                                intent4.putExtra("key_analytics_label", stringExtra9);
                                a(context, stringExtra7, stringExtra8, intExtra3, intent4);
                            } else if (stringExtra7 != null) {
                                X8.a.a.b(new NotificationSnackbarEvent(stringExtra7, stringExtra8, NotificationSnackbarEvent.a.TPS_END));
                            }
                            break;
                        }
                    }
                    break;
                case 1304402330:
                    if (action.equals("jp.tokyodisneyresort.portalapp.ACTION_NEXT_PLAN_NOTIFICATION")) {
                        String string2 = context.getString(R.string.title_next_plan_notification);
                        C1346t.e(string2, "getString(...)");
                        String stringExtra10 = intent.getStringExtra("key_message");
                        if (stringExtra10 != null) {
                            int intExtra4 = intent.getIntExtra("key_notification_id", 0);
                            String stringExtra11 = intent.getStringExtra("key_analytics_label");
                            if (!O.a()) {
                                Intent intent5 = new Intent(context, (Class<?>) PortalActivity.class);
                                intent5.setFlags(536870912);
                                intent5.putExtra("key_analytics_label", stringExtra11);
                                a(context, string2, stringExtra10, intExtra4, intent5);
                            } else {
                                X8.a.a.b(new NotificationSnackbarEvent(string2, stringExtra10, NotificationSnackbarEvent.a.NEXT_PLAN));
                            }
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
