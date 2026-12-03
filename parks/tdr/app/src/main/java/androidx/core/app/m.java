package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotificationCompatBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class m implements androidx.core.app.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Notification.Builder f8503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k.e f8504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f8505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RemoteViews f8506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<Bundle> f8507f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f8508g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RemoteViews f8510i;

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class a {
        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static Notification.Builder e(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder f(Notification.Builder builder, boolean z4) {
            return builder.setGroupSummary(z4);
        }

        static Notification.Builder g(Notification.Builder builder, boolean z4) {
            return builder.setLocalOnly(z4);
        }

        static Notification.Builder h(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class b {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i5) {
            return builder.setColor(i5);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i5) {
            return builder.setVisibility(i5);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class c {
        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class d {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z4) {
            return builder.setAllowGeneratedReplies(z4);
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class e {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i5) {
            return builder.setBadgeIconType(i5);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z4) {
            return builder.setColorized(z4);
        }

        static Notification.Builder d(Notification.Builder builder, int i5) {
            return builder.setGroupAlertBehavior(i5);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j5) {
            return builder.setTimeoutAfter(j5);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class f {
        static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i5) {
            return builder.setSemanticAction(i5);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z4) {
            return builder.setAllowSystemGeneratedContextualActions(z4);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z4) {
            return builder.setContextual(z4);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z4) {
            return builder.setAuthenticationRequired(z4);
        }

        static Notification.Builder b(Notification.Builder builder, int i5) {
            return builder.setForegroundServiceBehavior(i5);
        }
    }

    m(k.e eVar) {
        int i5;
        this.f8504c = eVar;
        Context context = eVar.f8455a;
        this.f8502a = context;
        Notification.Builder builderA = e.a(context, eVar.f8444K);
        this.f8503b = builderA;
        Notification notification = eVar.f8451R;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f8463i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f8459e).setContentText(eVar.f8460f).setContentInfo(eVar.f8465k).setContentIntent(eVar.f8461g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f8462h, (notification.flags & 128) != 0).setNumber(eVar.f8466l).setProgress(eVar.f8474t, eVar.f8475u, eVar.f8476v);
        IconCompat iconCompat = eVar.f8464j;
        c.b(builderA, iconCompat == null ? null : iconCompat.n(context));
        builderA.setSubText(eVar.f8471q).setUsesChronometer(eVar.f8469o).setPriority(eVar.f8467m);
        k.i iVar = eVar.f8470p;
        if (iVar instanceof k.f) {
            Iterator<k.a> it = ((k.f) iVar).a().iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        } else {
            Iterator<k.a> it2 = eVar.f8456b.iterator();
            while (it2.hasNext()) {
                b(it2.next());
            }
        }
        Bundle bundle = eVar.f8437D;
        if (bundle != null) {
            this.f8508g.putAll(bundle);
        }
        this.f8505d = eVar.f8441H;
        this.f8506e = eVar.f8442I;
        this.f8503b.setShowWhen(eVar.f8468n);
        a.g(this.f8503b, eVar.f8480z);
        a.e(this.f8503b, eVar.f8477w);
        a.h(this.f8503b, eVar.f8479y);
        a.f(this.f8503b, eVar.f8478x);
        this.f8509h = eVar.f8448O;
        b.b(this.f8503b, eVar.f8436C);
        b.c(this.f8503b, eVar.f8438E);
        b.f(this.f8503b, eVar.f8439F);
        b.d(this.f8503b, eVar.f8440G);
        b.e(this.f8503b, notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList = eVar.f8454U;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<String> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                b.a(this.f8503b, it3.next());
            }
        }
        this.f8510i = eVar.f8443J;
        if (eVar.f8458d.size() > 0) {
            Bundle bundle2 = eVar.d().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i6 = 0; i6 < eVar.f8458d.size(); i6++) {
                bundle4.putBundle(Integer.toString(i6), n.a(eVar.f8458d.get(i6)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.d().putBundle("android.car.EXTENSIONS", bundle2);
            this.f8508g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        Object obj = eVar.f8453T;
        if (obj != null) {
            c.c(this.f8503b, obj);
        }
        this.f8503b.setExtras(eVar.f8437D);
        d.e(this.f8503b, eVar.f8473s);
        RemoteViews remoteViews = eVar.f8441H;
        if (remoteViews != null) {
            d.c(this.f8503b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.f8442I;
        if (remoteViews2 != null) {
            d.b(this.f8503b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.f8443J;
        if (remoteViews3 != null) {
            d.d(this.f8503b, remoteViews3);
        }
        e.b(this.f8503b, eVar.f8445L);
        e.e(this.f8503b, eVar.f8472r);
        e.f(this.f8503b, eVar.f8446M);
        e.g(this.f8503b, eVar.f8447N);
        e.d(this.f8503b, eVar.f8448O);
        if (eVar.f8435B) {
            e.c(this.f8503b, eVar.f8434A);
        }
        if (!TextUtils.isEmpty(eVar.f8444K)) {
            this.f8503b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator<q> it4 = eVar.f8457c.iterator();
        while (it4.hasNext()) {
            f.a(this.f8503b, it4.next().g());
        }
        int i7 = Build.VERSION.SDK_INT;
        g.a(this.f8503b, eVar.f8450Q);
        g.b(this.f8503b, k.d.a(null));
        if (i7 >= 31 && (i5 = eVar.f8449P) != 0) {
            h.b(this.f8503b, i5);
        }
        if (eVar.f8452S) {
            if (this.f8504c.f8478x) {
                this.f8509h = 2;
            } else {
                this.f8509h = 1;
            }
            this.f8503b.setVibrate(null);
            this.f8503b.setSound(null);
            int i8 = notification.defaults & (-4);
            notification.defaults = i8;
            this.f8503b.setDefaults(i8);
            if (TextUtils.isEmpty(this.f8504c.f8477w)) {
                a.e(this.f8503b, "silent");
            }
            e.d(this.f8503b, this.f8509h);
        }
    }

    private void b(k.a aVar) {
        IconCompat iconCompatD = aVar.d();
        Notification.Action.Builder builderA = c.a(iconCompatD != null ? iconCompatD.m() : null, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : s.b(aVar.e())) {
                a.c(builderA, remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i5 = Build.VERSION.SDK_INT;
        d.a(builderA, aVar.b());
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        f.b(builderA, aVar.f());
        g.c(builderA, aVar.j());
        if (i5 >= 31) {
            h.a(builderA, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(builderA, bundle);
        a.a(this.f8503b, a.d(builderA));
    }

    @Override // androidx.core.app.h
    public Notification.Builder a() {
        return this.f8503b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsMakeHeadsUpContentView;
        RemoteViews remoteViewsMakeBigContentView;
        k.i iVar = this.f8504c.f8470p;
        if (iVar != null) {
            iVar.apply(this);
        }
        RemoteViews remoteViewsMakeContentView = iVar != null ? iVar.makeContentView(this) : null;
        Notification notificationD = d();
        if (remoteViewsMakeContentView != null) {
            notificationD.contentView = remoteViewsMakeContentView;
        } else {
            RemoteViews remoteViews = this.f8504c.f8441H;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (iVar != null && (remoteViewsMakeBigContentView = iVar.makeBigContentView(this)) != null) {
            notificationD.bigContentView = remoteViewsMakeBigContentView;
        }
        if (iVar != null && (remoteViewsMakeHeadsUpContentView = this.f8504c.f8470p.makeHeadsUpContentView(this)) != null) {
            notificationD.headsUpContentView = remoteViewsMakeHeadsUpContentView;
        }
        if (iVar != null && (bundleA = k.a(notificationD)) != null) {
            iVar.addCompatExtras(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        return this.f8503b.build();
    }

    Context e() {
        return this.f8502a;
    }
}
