package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.provider.Settings;

/* JADX INFO: compiled from: NotificationChannelCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f8383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CharSequence f8384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f8386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f8387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f8388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Uri f8389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    AudioAttributes f8390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f8391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f8392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f8393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    long[] f8394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f8395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    String f8396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f8397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f8399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f8400r;

    /* JADX INFO: compiled from: NotificationChannelCompat.java */
    static class a {
        static boolean a(NotificationChannel notificationChannel) {
            return notificationChannel.canBypassDnd();
        }

        static boolean b(NotificationChannel notificationChannel) {
            return notificationChannel.canShowBadge();
        }

        static NotificationChannel c(String str, CharSequence charSequence, int i5) {
            return new NotificationChannel(str, charSequence, i5);
        }

        static void d(NotificationChannel notificationChannel, boolean z4) {
            notificationChannel.enableLights(z4);
        }

        static void e(NotificationChannel notificationChannel, boolean z4) {
            notificationChannel.enableVibration(z4);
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

        static void r(NotificationChannel notificationChannel, int i5) {
            notificationChannel.setLightColor(i5);
        }

        static void s(NotificationChannel notificationChannel, boolean z4) {
            notificationChannel.setShowBadge(z4);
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

    /* JADX INFO: compiled from: NotificationChannelCompat.java */
    static class b {
        static boolean a(NotificationChannel notificationChannel) {
            return notificationChannel.canBubble();
        }
    }

    /* JADX INFO: compiled from: NotificationChannelCompat.java */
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

    i(String str, int i5) {
        this.f8388f = true;
        this.f8389g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.f8392j = 0;
        this.f8383a = (String) p062m0.h.g(str);
        this.f8385c = i5;
        this.f8390h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    NotificationChannel a() {
        String str;
        NotificationChannel notificationChannelC = a.c(this.f8383a, this.f8384b, this.f8385c);
        a.p(notificationChannelC, this.f8386d);
        a.q(notificationChannelC, this.f8387e);
        a.s(notificationChannelC, this.f8388f);
        a.t(notificationChannelC, this.f8389g, this.f8390h);
        a.d(notificationChannelC, this.f8391i);
        a.r(notificationChannelC, this.f8392j);
        a.u(notificationChannelC, this.f8394l);
        a.e(notificationChannelC, this.f8393k);
        String str2 = this.f8395m;
        if (str2 != null && (str = this.f8396n) != null) {
            c.d(notificationChannelC, str2, str);
        }
        return notificationChannelC;
    }

    i(NotificationChannel notificationChannel) {
        this(a.i(notificationChannel), a.j(notificationChannel));
        this.f8384b = a.m(notificationChannel);
        this.f8386d = a.g(notificationChannel);
        this.f8387e = a.h(notificationChannel);
        this.f8388f = a.b(notificationChannel);
        this.f8389g = a.n(notificationChannel);
        this.f8390h = a.f(notificationChannel);
        this.f8391i = a.v(notificationChannel);
        this.f8392j = a.k(notificationChannel);
        this.f8393k = a.w(notificationChannel);
        this.f8394l = a.o(notificationChannel);
        this.f8395m = c.b(notificationChannel);
        this.f8396n = c.a(notificationChannel);
        this.f8397o = a.a(notificationChannel);
        this.f8398p = a.l(notificationChannel);
        this.f8399q = b.a(notificationChannel);
        this.f8400r = c.c(notificationChannel);
    }
}
