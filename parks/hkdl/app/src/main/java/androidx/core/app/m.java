package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f7250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CharSequence f7251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f7253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f7254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f7255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Uri f7256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    AudioAttributes f7257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f7258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f7259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f7260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    long[] f7261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f7262m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    String f7263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f7264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f7265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f7267r;

    static class a {
        static boolean a(NotificationChannel notificationChannel) {
            return notificationChannel.canBypassDnd();
        }

        static boolean b(NotificationChannel notificationChannel) {
            return notificationChannel.canShowBadge();
        }

        static NotificationChannel c(String str, CharSequence charSequence, int i6) {
            return new NotificationChannel(str, charSequence, i6);
        }

        static void d(NotificationChannel notificationChannel, boolean z6) {
            notificationChannel.enableLights(z6);
        }

        static void e(NotificationChannel notificationChannel, boolean z6) {
            notificationChannel.enableVibration(z6);
        }

        static AudioAttributes f(NotificationChannel notificationChannel) {
            return notificationChannel.getAudioAttributes();
        }

        static String g(NotificationChannel notificationChannel) {
            return notificationChannel.getDescription();
        }

        static String h(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        static String i(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        static int j(NotificationChannel notificationChannel) {
            return notificationChannel.getImportance();
        }

        static int k(NotificationChannel notificationChannel) {
            return notificationChannel.getLightColor();
        }

        static int l(NotificationChannel notificationChannel) {
            return notificationChannel.getLockscreenVisibility();
        }

        static CharSequence m(NotificationChannel notificationChannel) {
            return notificationChannel.getName();
        }

        static Uri n(NotificationChannel notificationChannel) {
            return notificationChannel.getSound();
        }

        static long[] o(NotificationChannel notificationChannel) {
            return notificationChannel.getVibrationPattern();
        }

        static void p(NotificationChannel notificationChannel, String str) {
            notificationChannel.setDescription(str);
        }

        static void q(NotificationChannel notificationChannel, String str) {
            notificationChannel.setGroup(str);
        }

        static void r(NotificationChannel notificationChannel, int i6) {
            notificationChannel.setLightColor(i6);
        }

        static void s(NotificationChannel notificationChannel, boolean z6) {
            notificationChannel.setShowBadge(z6);
        }

        static void t(NotificationChannel notificationChannel, Uri uri, AudioAttributes audioAttributes) {
            notificationChannel.setSound(uri, audioAttributes);
        }

        static void u(NotificationChannel notificationChannel, long[] jArr) {
            notificationChannel.setVibrationPattern(jArr);
        }

        static boolean v(NotificationChannel notificationChannel) {
            return notificationChannel.shouldShowLights();
        }

        static boolean w(NotificationChannel notificationChannel) {
            return notificationChannel.shouldVibrate();
        }
    }

    static class b {
        static boolean a(NotificationChannel notificationChannel) {
            return notificationChannel.canBubble();
        }
    }

    static class c {
        static String a(NotificationChannel notificationChannel) {
            return notificationChannel.getConversationId();
        }

        static String b(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }

        static boolean c(NotificationChannel notificationChannel) {
            return notificationChannel.isImportantConversation();
        }

        static void d(NotificationChannel notificationChannel, String str, String str2) {
            notificationChannel.setConversationId(str, str2);
        }
    }

    m(String str, int i6) {
        this.f7255f = true;
        this.f7256g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.f7259j = 0;
        this.f7250a = (String) t4.j.j(str);
        this.f7252c = i6;
        this.f7257h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    NotificationChannel a() {
        String str;
        String str2;
        int i6 = Build.VERSION.SDK_INT;
        NotificationChannel notificationChannelC = a.c(this.f7250a, this.f7251b, this.f7252c);
        a.p(notificationChannelC, this.f7253d);
        a.q(notificationChannelC, this.f7254e);
        a.s(notificationChannelC, this.f7255f);
        a.t(notificationChannelC, this.f7256g, this.f7257h);
        a.d(notificationChannelC, this.f7258i);
        a.r(notificationChannelC, this.f7259j);
        a.u(notificationChannelC, this.f7261l);
        a.e(notificationChannelC, this.f7260k);
        if (i6 >= 30 && (str = this.f7262m) != null && (str2 = this.f7263n) != null) {
            c.d(notificationChannelC, str, str2);
        }
        return notificationChannelC;
    }

    m(NotificationChannel notificationChannel) {
        this(a.i(notificationChannel), a.j(notificationChannel));
        this.f7251b = a.m(notificationChannel);
        this.f7253d = a.g(notificationChannel);
        this.f7254e = a.h(notificationChannel);
        this.f7255f = a.b(notificationChannel);
        this.f7256g = a.n(notificationChannel);
        this.f7257h = a.f(notificationChannel);
        this.f7258i = a.v(notificationChannel);
        this.f7259j = a.k(notificationChannel);
        this.f7260k = a.w(notificationChannel);
        this.f7261l = a.o(notificationChannel);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            this.f7262m = c.b(notificationChannel);
            this.f7263n = c.a(notificationChannel);
        }
        this.f7264o = a.a(notificationChannel);
        this.f7265p = a.l(notificationChannel);
        this.f7266q = b.a(notificationChannel);
        if (i6 >= 30) {
            this.f7267r = c.c(notificationChannel);
        }
    }
}
