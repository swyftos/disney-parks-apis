package androidx.core.app;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f7268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CharSequence f7269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f7270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<m> f7272e;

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

    n(String str) {
        this.f7272e = Collections.EMPTY_LIST;
        this.f7268a = (String) t4.j.j(str);
    }

    private List<m> a(List<NotificationChannel> list) {
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel notificationChannel : list) {
            if (this.f7268a.equals(a.c(notificationChannel))) {
                arrayList.add(new m(notificationChannel));
            }
        }
        return arrayList;
    }

    NotificationChannelGroup b() {
        NotificationChannelGroup notificationChannelGroupA = a.a(this.f7268a, this.f7269b);
        b.c(notificationChannelGroupA, this.f7270c);
        return notificationChannelGroupA;
    }

    n(NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.EMPTY_LIST);
    }

    n(NotificationChannelGroup notificationChannelGroup, List<NotificationChannel> list) {
        this(a.d(notificationChannelGroup));
        this.f7269b = a.e(notificationChannelGroup);
        this.f7270c = b.a(notificationChannelGroup);
        this.f7271d = b.b(notificationChannelGroup);
        this.f7272e = a(a.b(notificationChannelGroup));
    }
}
