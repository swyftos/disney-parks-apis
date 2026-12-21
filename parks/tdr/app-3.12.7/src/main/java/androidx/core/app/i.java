package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.provider.Settings;

/* JADX INFO: compiled from: NotificationChannelCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f17735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CharSequence f17736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f17737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f17738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f17739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f17740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Uri f17741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    AudioAttributes f17742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f17743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f17744j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f17745k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    long[] f17746l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f17747m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    String f17748n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f17749o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f17750p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f17751q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17752r;

    /* JADX INFO: compiled from: NotificationChannelCompat.java */
    static class a {
        static boolean a(NotificationChannel notificationChannel) {
            return notificationChannel.canBypassDnd();
        }

        static boolean b(NotificationChannel notificationChannel) {
            return notificationChannel.canShowBadge();
        }

        static NotificationChannel c(String str, CharSequence charSequence, int i10) {
            return new NotificationChannel(str, charSequence, i10);
        }

        static void d(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.enableLights(z10);
        }

        static void e(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.enableVibration(z10);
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

        static void r(NotificationChannel notificationChannel, int i10) {
            notificationChannel.setLightColor(i10);
        }

        static void s(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.setShowBadge(z10);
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

    i(String str, int i10) {
        this.f17740f = true;
        this.f17741g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.f17744j = 0;
        this.f17735a = (String) p146l0.h.g(str);
        this.f17737c = i10;
        this.f17742h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    NotificationChannel a() {
        String str;
        NotificationChannel notificationChannelC = a.c(this.f17735a, this.f17736b, this.f17737c);
        a.p(notificationChannelC, this.f17738d);
        a.q(notificationChannelC, this.f17739e);
        a.s(notificationChannelC, this.f17740f);
        a.t(notificationChannelC, this.f17741g, this.f17742h);
        a.d(notificationChannelC, this.f17743i);
        a.r(notificationChannelC, this.f17744j);
        a.u(notificationChannelC, this.f17746l);
        a.e(notificationChannelC, this.f17745k);
        String str2 = this.f17747m;
        if (str2 != null && (str = this.f17748n) != null) {
            c.d(notificationChannelC, str2, str);
        }
        return notificationChannelC;
    }

    i(NotificationChannel notificationChannel) {
        this(a.i(notificationChannel), a.j(notificationChannel));
        this.f17736b = a.m(notificationChannel);
        this.f17738d = a.g(notificationChannel);
        this.f17739e = a.h(notificationChannel);
        this.f17740f = a.b(notificationChannel);
        this.f17741g = a.n(notificationChannel);
        this.f17742h = a.f(notificationChannel);
        this.f17743i = a.v(notificationChannel);
        this.f17744j = a.k(notificationChannel);
        this.f17745k = a.w(notificationChannel);
        this.f17746l = a.o(notificationChannel);
        this.f17747m = c.b(notificationChannel);
        this.f17748n = c.a(notificationChannel);
        this.f17749o = a.a(notificationChannel);
        this.f17750p = a.l(notificationChannel);
        this.f17751q = b.a(notificationChannel);
        this.f17752r = c.c(notificationChannel);
    }
}
