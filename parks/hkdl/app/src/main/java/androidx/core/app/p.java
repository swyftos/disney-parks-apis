package androidx.core.app;

import android.app.Notification;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class p implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Notification.Builder f7349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o.e f7350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f7351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RemoteViews f7352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f7353f = new Bundle();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RemoteViews f7355h;

    static class a {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z6) {
            return builder.setAllowGeneratedReplies(z6);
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

    static class b {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i6) {
            return builder.setBadgeIconType(i6);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z6) {
            return builder.setColorized(z6);
        }

        static Notification.Builder d(Notification.Builder builder, int i6) {
            return builder.setGroupAlertBehavior(i6);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j6) {
            return builder.setTimeoutAfter(j6);
        }
    }

    static class c {
        static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i6) {
            return builder.setSemanticAction(i6);
        }
    }

    static class d {
        static Notification.Builder a(Notification.Builder builder, boolean z6) {
            return builder.setAllowSystemGeneratedContextualActions(z6);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z6) {
            return builder.setContextual(z6);
        }
    }

    static class e {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z6) {
            return builder.setAuthenticationRequired(z6);
        }

        static Notification.Builder b(Notification.Builder builder, int i6) {
            return builder.setForegroundServiceBehavior(i6);
        }
    }

    static final class f {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.setShortCriticalText(str);
        }
    }

    p(o.e eVar) {
        int i6;
        this.f7350c = eVar;
        Context context = eVar.f7301a;
        this.f7348a = context;
        Notification.Builder builderA = b.a(context, eVar.L);
        this.f7349b = builderA;
        Notification notification = eVar.S;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f7310j).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f7305e).setContentText(eVar.f7306f).setContentInfo(eVar.f7312l).setContentIntent(eVar.f7308h).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f7309i, (notification.flags & 128) != 0).setNumber(eVar.f7313m).setProgress(eVar.f7321u, eVar.f7322v, eVar.f7323w);
        IconCompat iconCompat = eVar.f7311k;
        builderA.setLargeIcon(iconCompat == null ? null : iconCompat.o(context));
        builderA.setSubText(eVar.f7318r).setUsesChronometer(eVar.f7316p).setPriority(eVar.f7314n);
        o.i iVar = eVar.f7317q;
        if (iVar instanceof o.f) {
            Iterator<o.a> it = ((o.f) iVar).a().iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        } else {
            Iterator<o.a> it2 = eVar.f7302b.iterator();
            while (it2.hasNext()) {
                b(it2.next());
            }
        }
        Bundle bundle = eVar.E;
        if (bundle != null) {
            this.f7353f.putAll(bundle);
        }
        this.f7351d = eVar.I;
        this.f7352e = eVar.J;
        this.f7349b.setShowWhen(eVar.f7315o);
        this.f7349b.setLocalOnly(eVar.A);
        this.f7349b.setGroup(eVar.f7324x);
        this.f7349b.setSortKey(eVar.f7326z);
        this.f7349b.setGroupSummary(eVar.f7325y);
        this.f7354g = eVar.P;
        this.f7349b.setCategory(eVar.D);
        this.f7349b.setColor(eVar.F);
        this.f7349b.setVisibility(eVar.G);
        this.f7349b.setPublicVersion(eVar.H);
        this.f7349b.setSound(notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList = eVar.V;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<String> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                this.f7349b.addPerson(it3.next());
            }
        }
        this.f7355h = eVar.K;
        if (eVar.f7304d.size() > 0) {
            Bundle bundle2 = eVar.d().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i7 = 0; i7 < eVar.f7304d.size(); i7++) {
                bundle4.putBundle(Integer.toString(i7), q.a(eVar.f7304d.get(i7)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.d().putBundle("android.car.EXTENSIONS", bundle2);
            this.f7353f.putBundle("android.car.EXTENSIONS", bundle3);
        }
        Object obj = eVar.U;
        if (obj != null) {
            this.f7349b.setSmallIcon((Icon) obj);
        }
        this.f7349b.setExtras(eVar.E);
        a.e(this.f7349b, eVar.f7320t);
        RemoteViews remoteViews = eVar.I;
        if (remoteViews != null) {
            a.c(this.f7349b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.J;
        if (remoteViews2 != null) {
            a.b(this.f7349b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.K;
        if (remoteViews3 != null) {
            a.d(this.f7349b, remoteViews3);
        }
        b.b(this.f7349b, eVar.M);
        b.e(this.f7349b, eVar.f7319s);
        b.f(this.f7349b, eVar.N);
        b.g(this.f7349b, eVar.O);
        b.d(this.f7349b, eVar.P);
        if (eVar.C) {
            b.c(this.f7349b, eVar.B);
        }
        if (!TextUtils.isEmpty(eVar.L)) {
            this.f7349b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator<u> it4 = eVar.f7303c.iterator();
        while (it4.hasNext()) {
            c.a(this.f7349b, it4.next().g());
        }
        int i8 = Build.VERSION.SDK_INT;
        d.a(this.f7349b, eVar.R);
        d.b(this.f7349b, o.d.a(null));
        if (i8 >= 31 && (i6 = eVar.Q) != 0) {
            e.b(this.f7349b, i6);
        }
        if (i8 >= 36) {
            f.a(this.f7349b, eVar.f7307g);
        }
        if (eVar.T) {
            if (this.f7350c.f7325y) {
                this.f7354g = 2;
            } else {
                this.f7354g = 1;
            }
            this.f7349b.setVibrate(null);
            this.f7349b.setSound(null);
            int i9 = notification.defaults & (-4);
            notification.defaults = i9;
            this.f7349b.setDefaults(i9);
            if (TextUtils.isEmpty(this.f7350c.f7324x)) {
                this.f7349b.setGroup("silent");
            }
            b.d(this.f7349b, this.f7354g);
        }
    }

    private void b(o.a aVar) {
        IconCompat iconCompatD = aVar.d();
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompatD != null ? iconCompatD.n() : null, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : y.b(aVar.e())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i6 = Build.VERSION.SDK_INT;
        a.a(builder, aVar.b());
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        c.b(builder, aVar.f());
        d.c(builder, aVar.j());
        if (i6 >= 31) {
            e.a(builder, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        builder.addExtras(bundle);
        this.f7349b.addAction(builder.build());
    }

    @Override // androidx.core.app.l
    public Notification.Builder a() {
        return this.f7349b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsMakeHeadsUpContentView;
        RemoteViews remoteViewsMakeBigContentView;
        o.i iVar = this.f7350c.f7317q;
        if (iVar != null) {
            iVar.apply(this);
        }
        RemoteViews remoteViewsMakeContentView = iVar != null ? iVar.makeContentView(this) : null;
        Notification notificationD = d();
        if (remoteViewsMakeContentView != null) {
            notificationD.contentView = remoteViewsMakeContentView;
        } else {
            RemoteViews remoteViews = this.f7350c.I;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (iVar != null && (remoteViewsMakeBigContentView = iVar.makeBigContentView(this)) != null) {
            notificationD.bigContentView = remoteViewsMakeBigContentView;
        }
        if (iVar != null && (remoteViewsMakeHeadsUpContentView = this.f7350c.f7317q.makeHeadsUpContentView(this)) != null) {
            notificationD.headsUpContentView = remoteViewsMakeHeadsUpContentView;
        }
        if (iVar != null && (bundleA = o.a(notificationD)) != null) {
            iVar.addCompatExtras(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        return this.f7349b.build();
    }

    Context e() {
        return this.f7348a;
    }
}
