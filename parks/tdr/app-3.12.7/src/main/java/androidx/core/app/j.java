package androidx.core.app;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: NotificationChannelGroupCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f17753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CharSequence f17754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f17755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<i> f17757e;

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
        this.f17757e = Collections.EMPTY_LIST;
        this.f17753a = (String) p146l0.h.g(str);
    }

    private List<i> a(List<NotificationChannel> list) {
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel notificationChannel : list) {
            if (this.f17753a.equals(a.c(notificationChannel))) {
                arrayList.add(new i(notificationChannel));
            }
        }
        return arrayList;
    }

    NotificationChannelGroup b() {
        NotificationChannelGroup notificationChannelGroupA = a.a(this.f17753a, this.f17754b);
        b.c(notificationChannelGroupA, this.f17755c);
        return notificationChannelGroupA;
    }

    j(NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.EMPTY_LIST);
    }

    j(NotificationChannelGroup notificationChannelGroup, List<NotificationChannel> list) {
        this(a.d(notificationChannelGroup));
        this.f17754b = a.e(notificationChannelGroup);
        this.f17755c = b.a(notificationChannelGroup);
        this.f17756d = b.b(notificationChannelGroup);
        this.f17757e = a(a.b(notificationChannelGroup));
    }
}
