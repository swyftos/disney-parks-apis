package androidx.core.app;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: NotificationChannelGroupCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f8401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CharSequence f8402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f8403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<i> f8405e;

    /* JADX INFO: compiled from: NotificationChannelGroupCompat.java */
    static class a {
        static NotificationChannelGroup a(String str, CharSequence charSequence) {
            return new NotificationChannelGroup(str, charSequence);
        }

        static List<NotificationChannel> b(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getChannels();
        }

        static String c(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        static String d(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        static CharSequence e(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getName();
        }
    }

    /* JADX INFO: compiled from: NotificationChannelGroupCompat.java */
    static class b {
        static String a(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getDescription();
        }

        static boolean b(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.isBlocked();
        }

        static void c(NotificationChannelGroup notificationChannelGroup, String str) {
            notificationChannelGroup.setDescription(str);
        }
    }

    j(String str) {
        this.f8405e = Collections.EMPTY_LIST;
        this.f8401a = (String) p062m0.h.g(str);
    }

    private List<i> a(List<NotificationChannel> list) {
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel notificationChannel : list) {
            if (this.f8401a.equals(a.c(notificationChannel))) {
                arrayList.add(new i(notificationChannel));
            }
        }
        return arrayList;
    }

    NotificationChannelGroup b() {
        NotificationChannelGroup notificationChannelGroupA = a.a(this.f8401a, this.f8402b);
        b.c(notificationChannelGroupA, this.f8403c);
        return notificationChannelGroupA;
    }

    j(NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.EMPTY_LIST);
    }

    j(NotificationChannelGroup notificationChannelGroup, List<NotificationChannel> list) {
        this(a.d(notificationChannelGroup));
        this.f8402b = a.e(notificationChannelGroup);
        this.f8403c = b.a(notificationChannelGroup);
        this.f8404d = b.b(notificationChannelGroup);
        this.f8405e = a(a.b(notificationChannelGroup));
    }
}
