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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class m implements androidx.core.app.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f17854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Notification.Builder f17855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k.e f17856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f17857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RemoteViews f17858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<Bundle> f17859f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f17860g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RemoteViews f17862i;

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

        static Notification.Builder f(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        static Notification.Builder g(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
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

        static Notification.Builder c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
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
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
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

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        static Notification.Builder d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class f {
        static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    m(k.e eVar) {
        int i10;
        this.f17856c = eVar;
        Context context = eVar.f17807a;
        this.f17854a = context;
        Notification.Builder builderA = e.a(context, eVar.f17796K);
        this.f17855b = builderA;
        Notification notification = eVar.f17803R;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f17815i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f17811e).setContentText(eVar.f17812f).setContentInfo(eVar.f17817k).setContentIntent(eVar.f17813g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f17814h, (notification.flags & 128) != 0).setNumber(eVar.f17818l).setProgress(eVar.f17826t, eVar.f17827u, eVar.f17828v);
        IconCompat iconCompat = eVar.f17816j;
        c.b(builderA, iconCompat == null ? null : iconCompat.n(context));
        builderA.setSubText(eVar.f17823q).setUsesChronometer(eVar.f17821o).setPriority(eVar.f17819m);
        k.i iVar = eVar.f17822p;
        if (iVar instanceof k.f) {
            Iterator<k.a> it = ((k.f) iVar).a().iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        } else {
            Iterator<k.a> it2 = eVar.f17808b.iterator();
            while (it2.hasNext()) {
                b(it2.next());
            }
        }
        Bundle bundle = eVar.f17789D;
        if (bundle != null) {
            this.f17860g.putAll(bundle);
        }
        this.f17857d = eVar.f17793H;
        this.f17858e = eVar.f17794I;
        this.f17855b.setShowWhen(eVar.f17820n);
        a.g(this.f17855b, eVar.f17832z);
        a.e(this.f17855b, eVar.f17829w);
        a.h(this.f17855b, eVar.f17831y);
        a.f(this.f17855b, eVar.f17830x);
        this.f17861h = eVar.f17800O;
        b.b(this.f17855b, eVar.f17788C);
        b.c(this.f17855b, eVar.f17790E);
        b.f(this.f17855b, eVar.f17791F);
        b.d(this.f17855b, eVar.f17792G);
        b.e(this.f17855b, notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList = eVar.f17806U;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<String> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                b.a(this.f17855b, it3.next());
            }
        }
        this.f17862i = eVar.f17795J;
        if (eVar.f17810d.size() > 0) {
            Bundle bundle2 = eVar.d().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i11 = 0; i11 < eVar.f17810d.size(); i11++) {
                bundle4.putBundle(Integer.toString(i11), n.a(eVar.f17810d.get(i11)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.d().putBundle("android.car.EXTENSIONS", bundle2);
            this.f17860g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        Object obj = eVar.f17805T;
        if (obj != null) {
            c.c(this.f17855b, obj);
        }
        this.f17855b.setExtras(eVar.f17789D);
        d.e(this.f17855b, eVar.f17825s);
        RemoteViews remoteViews = eVar.f17793H;
        if (remoteViews != null) {
            d.c(this.f17855b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.f17794I;
        if (remoteViews2 != null) {
            d.b(this.f17855b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.f17795J;
        if (remoteViews3 != null) {
            d.d(this.f17855b, remoteViews3);
        }
        e.b(this.f17855b, eVar.f17797L);
        e.e(this.f17855b, eVar.f17824r);
        e.f(this.f17855b, eVar.f17798M);
        e.g(this.f17855b, eVar.f17799N);
        e.d(this.f17855b, eVar.f17800O);
        if (eVar.f17787B) {
            e.c(this.f17855b, eVar.f17786A);
        }
        if (!TextUtils.isEmpty(eVar.f17796K)) {
            this.f17855b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator<q> it4 = eVar.f17809c.iterator();
        while (it4.hasNext()) {
            f.a(this.f17855b, it4.next().g());
        }
        int i12 = Build.VERSION.SDK_INT;
        g.a(this.f17855b, eVar.f17802Q);
        g.b(this.f17855b, k.d.a(null));
        if (i12 >= 31 && (i10 = eVar.f17801P) != 0) {
            h.b(this.f17855b, i10);
        }
        if (eVar.f17804S) {
            if (this.f17856c.f17830x) {
                this.f17861h = 2;
            } else {
                this.f17861h = 1;
            }
            this.f17855b.setVibrate(null);
            this.f17855b.setSound(null);
            int i13 = notification.defaults & (-4);
            notification.defaults = i13;
            this.f17855b.setDefaults(i13);
            if (TextUtils.isEmpty(this.f17856c.f17829w)) {
                a.e(this.f17855b, "silent");
            }
            e.d(this.f17855b, this.f17861h);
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
        int i10 = Build.VERSION.SDK_INT;
        d.a(builderA, aVar.b());
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        f.b(builderA, aVar.f());
        g.c(builderA, aVar.j());
        if (i10 >= 31) {
            h.a(builderA, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(builderA, bundle);
        a.a(this.f17855b, a.d(builderA));
    }

    @Override // androidx.core.app.h
    public Notification.Builder a() {
        return this.f17855b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsMakeHeadsUpContentView;
        RemoteViews remoteViewsMakeBigContentView;
        k.i iVar = this.f17856c.f17822p;
        if (iVar != null) {
            iVar.apply(this);
        }
        RemoteViews remoteViewsMakeContentView = iVar != null ? iVar.makeContentView(this) : null;
        Notification notificationD = d();
        if (remoteViewsMakeContentView != null) {
            notificationD.contentView = remoteViewsMakeContentView;
        } else {
            RemoteViews remoteViews = this.f17856c.f17793H;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (iVar != null && (remoteViewsMakeBigContentView = iVar.makeBigContentView(this)) != null) {
            notificationD.bigContentView = remoteViewsMakeBigContentView;
        }
        if (iVar != null && (remoteViewsMakeHeadsUpContentView = this.f17856c.f17822p.makeHeadsUpContentView(this)) != null) {
            notificationD.headsUpContentView = remoteViewsMakeHeadsUpContentView;
        }
        if (iVar != null && (bundleA = k.a(notificationD)) != null) {
            iVar.addCompatExtras(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        return this.f17855b.build();
    }

    Context e() {
        return this.f17854a;
    }
}
