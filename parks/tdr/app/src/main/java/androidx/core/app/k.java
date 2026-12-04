package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.R$color;
import androidx.core.R$drawable;
import androidx.core.R$string;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k {

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f8406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f8407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final s[] f8408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final s[] f8409d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8410e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f8411f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f8412g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f8413h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public int f8414i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f8415j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f8416k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f8417l;

        /* JADX INFO: renamed from: androidx.core.app.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class C0089a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final IconCompat f8418a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f8419b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final PendingIntent f8420c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f8421d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Bundle f8422e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private ArrayList<s> f8423f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f8424g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f8425h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f8426i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f8427j;

            public C0089a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private void c() {
                if (this.f8426i && this.f8420c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C0089a a(Bundle bundle) {
                if (bundle != null) {
                    this.f8422e.putAll(bundle);
                }
                return this;
            }

            public a b() {
                c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<s> arrayList3 = this.f8423f;
                if (arrayList3 != null) {
                    for (s sVar : arrayList3) {
                        if (sVar.j()) {
                            arrayList.add(sVar);
                        } else {
                            arrayList2.add(sVar);
                        }
                    }
                }
                return new a(this.f8418a, this.f8419b, this.f8420c, this.f8422e, arrayList2.isEmpty() ? null : (s[]) arrayList2.toArray(new s[arrayList2.size()]), arrayList.isEmpty() ? null : (s[]) arrayList.toArray(new s[arrayList.size()]), this.f8421d, this.f8424g, this.f8425h, this.f8426i, this.f8427j);
            }

            public C0089a(int i5, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i5 != 0 ? IconCompat.d(null, "", i5) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private C0089a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, s[] sVarArr, boolean z4, int i5, boolean z5, boolean z6, boolean z7) {
                this.f8421d = true;
                this.f8425h = true;
                this.f8418a = iconCompat;
                this.f8419b = e.e(charSequence);
                this.f8420c = pendingIntent;
                this.f8422e = bundle;
                this.f8423f = sVarArr == null ? null : new ArrayList<>(Arrays.asList(sVarArr));
                this.f8421d = z4;
                this.f8424g = i5;
                this.f8425h = z5;
                this.f8426i = z6;
                this.f8427j = z7;
            }
        }

        public a(int i5, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i5 != 0 ? IconCompat.d(null, "", i5) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f8416k;
        }

        public boolean b() {
            return this.f8410e;
        }

        public Bundle c() {
            return this.f8406a;
        }

        public IconCompat d() {
            int i5;
            if (this.f8407b == null && (i5 = this.f8414i) != 0) {
                this.f8407b = IconCompat.d(null, "", i5);
            }
            return this.f8407b;
        }

        public s[] e() {
            return this.f8408c;
        }

        public int f() {
            return this.f8412g;
        }

        public boolean g() {
            return this.f8411f;
        }

        public CharSequence h() {
            return this.f8415j;
        }

        public boolean i() {
            return this.f8417l;
        }

        public boolean j() {
            return this.f8413h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, s[] sVarArr, s[] sVarArr2, boolean z4, int i5, boolean z5, boolean z6, boolean z7) {
            this.f8411f = true;
            this.f8407b = iconCompat;
            if (iconCompat != null && iconCompat.h() == 2) {
                this.f8414i = iconCompat.f();
            }
            this.f8415j = e.e(charSequence);
            this.f8416k = pendingIntent;
            this.f8406a = bundle == null ? new Bundle() : bundle;
            this.f8408c = sVarArr;
            this.f8409d = sVarArr2;
            this.f8410e = z4;
            this.f8412g = i5;
            this.f8411f = z5;
            this.f8413h = z6;
            this.f8417l = z7;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IconCompat f8428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f8429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f8431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8432e;

        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class C0090b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z4) {
                bigPictureStyle.showBigPictureWhenCollapsed(z4);
            }
        }

        public b a(Bitmap bitmap) {
            this.f8429b = bitmap == null ? null : IconCompat.b(bitmap);
            this.f8430c = true;
            return this;
        }

        @Override // androidx.core.app.k.i
        public void apply(androidx.core.app.h hVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(hVar.a()).setBigContentTitle(this.mBigContentTitle);
            IconCompat iconCompat = this.f8428a;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0090b.a(bigContentTitle, this.f8428a.n(hVar instanceof m ? ((m) hVar).e() : null));
                } else if (iconCompat.h() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f8428a.e());
                }
            }
            if (this.f8430c) {
                if (this.f8429b == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f8429b.n(hVar instanceof m ? ((m) hVar).e() : null));
                }
            }
            if (this.mSummaryTextSet) {
                bigContentTitle.setSummaryText(this.mSummaryText);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0090b.c(bigContentTitle, this.f8432e);
                C0090b.b(bigContentTitle, this.f8431d);
            }
        }

        public b b(Bitmap bitmap) {
            this.f8428a = bitmap == null ? null : IconCompat.b(bitmap);
            return this;
        }

        public b c(CharSequence charSequence) {
            this.mBigContentTitle = e.e(charSequence);
            return this;
        }

        public b d(CharSequence charSequence) {
            this.mSummaryText = e.e(charSequence);
            this.mSummaryTextSet = true;
            return this;
        }

        @Override // androidx.core.app.k.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class c extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f8433a;

        public c a(CharSequence charSequence) {
            this.f8433a = e.e(charSequence);
            return this;
        }

        @Override // androidx.core.app.k.i
        public void addCompatExtras(Bundle bundle) {
            super.addCompatExtras(bundle);
        }

        @Override // androidx.core.app.k.i
        public void apply(androidx.core.app.h hVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(hVar.a()).setBigContentTitle(this.mBigContentTitle).bigText(this.f8433a);
            if (this.mSummaryTextSet) {
                bigTextStyleBigText.setSummaryText(this.mSummaryText);
            }
        }

        public c b(CharSequence charSequence) {
            this.mBigContentTitle = e.e(charSequence);
            return this;
        }

        public c c(CharSequence charSequence) {
            this.mSummaryText = e.e(charSequence);
            this.mSummaryTextSet = true;
            return this;
        }

        @Override // androidx.core.app.k.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class g extends i {

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static Notification.Style a() {
                return new Notification.DecoratedCustomViewStyle();
            }
        }

        @Override // androidx.core.app.k.i
        public void apply(androidx.core.app.h hVar) {
            hVar.a().setStyle(a.a());
        }

        @Override // androidx.core.app.k.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        @Override // androidx.core.app.k.i
        public RemoteViews makeBigContentView(androidx.core.app.h hVar) {
            return null;
        }

        @Override // androidx.core.app.k.i
        public RemoteViews makeContentView(androidx.core.app.h hVar) {
            return null;
        }

        @Override // androidx.core.app.k.i
        public RemoteViews makeHeadsUpContentView(androidx.core.app.h hVar) {
            return null;
        }
    }

    @Deprecated
    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class e {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        boolean f8434A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        boolean f8435B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        String f8436C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        Bundle f8437D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        int f8438E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        int f8439F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        Notification f8440G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        RemoteViews f8441H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        RemoteViews f8442I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        RemoteViews f8443J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        String f8444K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        int f8445L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        String f8446M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        long f8447N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        int f8448O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        int f8449P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        boolean f8450Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        Notification f8451R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        boolean f8452S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        Object f8453T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        @Deprecated
        public ArrayList<String> f8454U;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f8455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f8456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<q> f8457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<a> f8458d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f8459e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f8460f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f8461g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f8462h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        RemoteViews f8463i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        IconCompat f8464j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f8465k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f8466l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f8467m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f8468n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f8469o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        i f8470p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        CharSequence f8471q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f8472r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence[] f8473s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f8474t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f8475u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f8476v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f8477w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f8478x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f8479y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f8480z;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i5) {
                return builder.setContentType(i5);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i5) {
                return builder.setUsage(i5);
            }
        }

        public e(Context context, String str) {
            this.f8456b = new ArrayList<>();
            this.f8457c = new ArrayList<>();
            this.f8458d = new ArrayList<>();
            this.f8468n = true;
            this.f8480z = false;
            this.f8438E = 0;
            this.f8439F = 0;
            this.f8445L = 0;
            this.f8448O = 0;
            this.f8449P = 0;
            Notification notification = new Notification();
            this.f8451R = notification;
            this.f8455a = context;
            this.f8444K = str;
            notification.when = System.currentTimeMillis();
            this.f8451R.audioStreamType = -1;
            this.f8467m = 0;
            this.f8454U = new ArrayList<>();
            this.f8450Q = true;
        }

        protected static CharSequence e(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void q(int i5, boolean z4) {
            if (z4) {
                Notification notification = this.f8451R;
                notification.flags = i5 | notification.flags;
            } else {
                Notification notification2 = this.f8451R;
                notification2.flags = (~i5) & notification2.flags;
            }
        }

        public e A(int i5) {
            this.f8451R.icon = i5;
            return this;
        }

        public e B(Uri uri) {
            Notification notification = this.f8451R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderD = a.d(a.c(a.b(), 4), 5);
            this.f8451R.audioAttributes = a.a(builderD);
            return this;
        }

        public e C(i iVar) {
            if (this.f8470p != iVar) {
                this.f8470p = iVar;
                if (iVar != null) {
                    iVar.setBuilder(this);
                }
            }
            return this;
        }

        public e D(CharSequence charSequence) {
            this.f8471q = e(charSequence);
            return this;
        }

        public e E(CharSequence charSequence) {
            this.f8451R.tickerText = e(charSequence);
            return this;
        }

        public e F(long[] jArr) {
            this.f8451R.vibrate = jArr;
            return this;
        }

        public e G(int i5) {
            this.f8439F = i5;
            return this;
        }

        public e H(long j5) {
            this.f8451R.when = j5;
            return this;
        }

        public e a(int i5, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f8456b.add(new a(i5, charSequence, pendingIntent));
            return this;
        }

        public e b(a aVar) {
            if (aVar != null) {
                this.f8456b.add(aVar);
            }
            return this;
        }

        public Notification c() {
            return new m(this).c();
        }

        public Bundle d() {
            if (this.f8437D == null) {
                this.f8437D = new Bundle();
            }
            return this.f8437D;
        }

        public e f(boolean z4) {
            q(16, z4);
            return this;
        }

        public e g(String str) {
            this.f8436C = str;
            return this;
        }

        public e h(String str) {
            this.f8444K = str;
            return this;
        }

        public e i(int i5) {
            this.f8438E = i5;
            return this;
        }

        public e j(PendingIntent pendingIntent) {
            this.f8461g = pendingIntent;
            return this;
        }

        public e k(CharSequence charSequence) {
            this.f8460f = e(charSequence);
            return this;
        }

        public e l(CharSequence charSequence) {
            this.f8459e = e(charSequence);
            return this;
        }

        public e m(RemoteViews remoteViews) {
            this.f8442I = remoteViews;
            return this;
        }

        public e n(RemoteViews remoteViews) {
            this.f8441H = remoteViews;
            return this;
        }

        public e o(int i5) {
            Notification notification = this.f8451R;
            notification.defaults = i5;
            if ((i5 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e p(PendingIntent pendingIntent) {
            this.f8451R.deleteIntent = pendingIntent;
            return this;
        }

        public e r(Bitmap bitmap) {
            this.f8464j = bitmap == null ? null : IconCompat.b(k.b(this.f8455a, bitmap));
            return this;
        }

        public e s(int i5, int i6, int i7) {
            Notification notification = this.f8451R;
            notification.ledARGB = i5;
            notification.ledOnMS = i6;
            notification.ledOffMS = i7;
            notification.flags = ((i6 == 0 || i7 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e t(boolean z4) {
            this.f8480z = z4;
            return this;
        }

        public e u(int i5) {
            this.f8466l = i5;
            return this;
        }

        public e v(boolean z4) {
            q(8, z4);
            return this;
        }

        public e w(int i5) {
            this.f8467m = i5;
            return this;
        }

        public e x(Notification notification) {
            this.f8440G = notification;
            return this;
        }

        public e y(String str) {
            this.f8446M = str;
            return this;
        }

        public e z(boolean z4) {
            this.f8468n = z4;
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class h extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f8491a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<d> f8492b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private q f8493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f8494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f8495e;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class b {
            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class c {
            static Notification.MessagingStyle a(Person person) {
                return new Notification.MessagingStyle(person);
            }

            static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z4) {
                return messagingStyle.setGroupConversation(z4);
            }
        }

        public h(q qVar) {
            if (TextUtils.isEmpty(qVar.c())) {
                throw new IllegalArgumentException("User's name must not be empty.");
            }
            this.f8493c = qVar;
        }

        public h a(d dVar) {
            if (dVar != null) {
                this.f8491a.add(dVar);
                if (this.f8491a.size() > 25) {
                    this.f8491a.remove(0);
                }
            }
            return this;
        }

        @Override // androidx.core.app.k.i
        public void addCompatExtras(Bundle bundle) {
            super.addCompatExtras(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f8493c.c());
            bundle.putBundle("android.messagingStyleUser", this.f8493c.h());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f8494d);
            if (this.f8494d != null && this.f8495e.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f8494d);
            }
            if (!this.f8491a.isEmpty()) {
                bundle.putParcelableArray("android.messages", d.a(this.f8491a));
            }
            if (!this.f8492b.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", d.a(this.f8492b));
            }
            Boolean bool = this.f8495e;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        @Override // androidx.core.app.k.i
        public void apply(androidx.core.app.h hVar) {
            d(c());
            Notification.MessagingStyle messagingStyleA = c.a(this.f8493c.g());
            Iterator<d> it = this.f8491a.iterator();
            while (it.hasNext()) {
                a.a(messagingStyleA, it.next().g());
            }
            Iterator<d> it2 = this.f8492b.iterator();
            while (it2.hasNext()) {
                b.a(messagingStyleA, it2.next().g());
            }
            this.f8495e.booleanValue();
            a.b(messagingStyleA, this.f8494d);
            c.b(messagingStyleA, this.f8495e.booleanValue());
            messagingStyleA.setBuilder(hVar.a());
        }

        public h b(CharSequence charSequence, long j5, q qVar) {
            a(new d(charSequence, j5, qVar));
            return this;
        }

        public boolean c() {
            e eVar = this.mBuilder;
            if (eVar != null && eVar.f8455a.getApplicationInfo().targetSdkVersion < 28 && this.f8495e == null) {
                return this.f8494d != null;
            }
            Boolean bool = this.f8495e;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public h d(boolean z4) {
            this.f8495e = Boolean.valueOf(z4);
            return this;
        }

        @Override // androidx.core.app.k.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CharSequence f8496a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f8497b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final q f8498c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Bundle f8499d = new Bundle();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f8500e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Uri f8501f;

            /* JADX INFO: compiled from: NotificationCompat.java */
            static class a {
                static Notification.MessagingStyle.Message a(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            public d(CharSequence charSequence, long j5, q qVar) {
                this.f8496a = charSequence;
                this.f8497b = j5;
                this.f8498c = qVar;
            }

            static Bundle[] a(List<d> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    bundleArr[i5] = list.get(i5).h();
                }
                return bundleArr;
            }

            private Bundle h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f8496a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f8497b);
                q qVar = this.f8498c;
                if (qVar != null) {
                    bundle.putCharSequence("sender", qVar.c());
                    bundle.putParcelable("sender_person", b.a(this.f8498c.g()));
                }
                String str = this.f8500e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f8501f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f8499d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            public String b() {
                return this.f8500e;
            }

            public Uri c() {
                return this.f8501f;
            }

            public q d() {
                return this.f8498c;
            }

            public CharSequence e() {
                return this.f8496a;
            }

            public long f() {
                return this.f8497b;
            }

            Notification.MessagingStyle.Message g() {
                q qVarD = d();
                Notification.MessagingStyle.Message messageB = b.b(e(), f(), qVarD == null ? null : qVarD.g());
                if (b() != null) {
                    a.a(messageB, b(), c());
                }
                return messageB;
            }

            /* JADX INFO: compiled from: NotificationCompat.java */
            static class b {
                static Notification.MessagingStyle.Message b(CharSequence charSequence, long j5, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j5, person);
                }

                static Parcelable a(Person person) {
                    return person;
                }
            }
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class f extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private q f8482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private PendingIntent f8483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private PendingIntent f8484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private PendingIntent f8485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f8486f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f8487g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f8488h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private IconCompat f8489i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private CharSequence f8490j;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static Notification.Builder a(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class d {
            static Notification.CallStyle a(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle b(Person person, PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            static Notification.CallStyle c(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle d(Notification.CallStyle callStyle, int i5) {
                return callStyle.setAnswerButtonColorHint(i5);
            }

            static Notification.CallStyle e(Notification.CallStyle callStyle, int i5) {
                return callStyle.setDeclineButtonColorHint(i5);
            }

            static Notification.CallStyle f(Notification.CallStyle callStyle, boolean z4) {
                return callStyle.setIsVideo(z4);
            }

            static Notification.CallStyle g(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            static Notification.CallStyle h(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        private String b() {
            int i5 = this.f8481a;
            if (i5 == 1) {
                return this.mBuilder.f8455a.getResources().getString(R$string.call_notification_incoming_text);
            }
            if (i5 == 2) {
                return this.mBuilder.f8455a.getResources().getString(R$string.call_notification_ongoing_text);
            }
            if (i5 != 3) {
                return null;
            }
            return this.mBuilder.f8455a.getResources().getString(R$string.call_notification_screening_text);
        }

        private boolean c(a aVar) {
            return aVar != null && aVar.c().getBoolean("key_action_priority");
        }

        private a d(int i5, int i6, Integer num, int i7, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(androidx.core.content.a.c(this.mBuilder.f8455a, i7));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.mBuilder.f8455a.getResources().getString(i6));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            a aVarB = new a.C0089a(IconCompat.c(this.mBuilder.f8455a, i5), spannableStringBuilder, pendingIntent).b();
            aVarB.c().putBoolean("key_action_priority", true);
            return aVarB;
        }

        private a e() {
            int i5 = R$drawable.ic_call_answer_video;
            int i6 = R$drawable.ic_call_answer;
            PendingIntent pendingIntent = this.f8483c;
            if (pendingIntent == null) {
                return null;
            }
            boolean z4 = this.f8486f;
            return d(z4 ? i5 : i6, z4 ? R$string.call_notification_answer_video_action : R$string.call_notification_answer_action, this.f8487g, R$color.call_notification_answer_color, pendingIntent);
        }

        private a f() {
            int i5 = R$drawable.ic_call_decline;
            PendingIntent pendingIntent = this.f8484d;
            return pendingIntent == null ? d(i5, R$string.call_notification_hang_up_action, this.f8488h, R$color.call_notification_decline_color, this.f8485e) : d(i5, R$string.call_notification_decline_action, this.f8488h, R$color.call_notification_decline_color, pendingIntent);
        }

        public ArrayList<a> a() {
            a aVarF = f();
            a aVarE = e();
            ArrayList<a> arrayList = new ArrayList<>(3);
            arrayList.add(aVarF);
            ArrayList<a> arrayList2 = this.mBuilder.f8456b;
            int i5 = 2;
            if (arrayList2 != null) {
                for (a aVar : arrayList2) {
                    if (aVar.j()) {
                        arrayList.add(aVar);
                    } else if (!c(aVar) && i5 > 1) {
                        arrayList.add(aVar);
                        i5--;
                    }
                    if (aVarE != null && i5 == 1) {
                        arrayList.add(aVarE);
                        i5--;
                    }
                }
            }
            if (aVarE != null && i5 >= 1) {
                arrayList.add(aVarE);
            }
            return arrayList;
        }

        @Override // androidx.core.app.k.i
        public void addCompatExtras(Bundle bundle) {
            super.addCompatExtras(bundle);
            bundle.putInt("android.callType", this.f8481a);
            bundle.putBoolean("android.callIsVideo", this.f8486f);
            q qVar = this.f8482b;
            if (qVar != null) {
                bundle.putParcelable("android.callPerson", c.b(qVar.g()));
            }
            IconCompat iconCompat = this.f8489i;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", b.a(iconCompat.n(this.mBuilder.f8455a)));
            }
            bundle.putCharSequence("android.verificationText", this.f8490j);
            bundle.putParcelable("android.answerIntent", this.f8483c);
            bundle.putParcelable("android.declineIntent", this.f8484d);
            bundle.putParcelable("android.hangUpIntent", this.f8485e);
            Integer num = this.f8487g;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f8488h;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // androidx.core.app.k.i
        public void apply(androidx.core.app.h hVar) {
            CharSequence charSequenceB = null;
            callStyleA = null;
            Notification.CallStyle callStyleA = null;
            charSequenceB = null;
            if (Build.VERSION.SDK_INT < 31) {
                Notification.Builder builderA = hVar.a();
                q qVar = this.f8482b;
                builderA.setContentTitle(qVar != null ? qVar.c() : null);
                Bundle bundle = this.mBuilder.f8437D;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceB = this.mBuilder.f8437D.getCharSequence("android.text");
                }
                if (charSequenceB == null) {
                    charSequenceB = b();
                }
                builderA.setContentText(charSequenceB);
                q qVar2 = this.f8482b;
                if (qVar2 != null) {
                    if (qVar2.a() != null) {
                        b.b(builderA, this.f8482b.a().n(this.mBuilder.f8455a));
                    }
                    c.a(builderA, this.f8482b.g());
                }
                a.a(builderA, "call");
                return;
            }
            int i5 = this.f8481a;
            if (i5 == 1) {
                callStyleA = d.a(this.f8482b.g(), this.f8484d, this.f8483c);
            } else if (i5 == 2) {
                callStyleA = d.b(this.f8482b.g(), this.f8485e);
            } else if (i5 == 3) {
                callStyleA = d.c(this.f8482b.g(), this.f8485e, this.f8483c);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f8481a));
            }
            if (callStyleA != null) {
                callStyleA.setBuilder(hVar.a());
                Integer num = this.f8487g;
                if (num != null) {
                    d.d(callStyleA, num.intValue());
                }
                Integer num2 = this.f8488h;
                if (num2 != null) {
                    d.e(callStyleA, num2.intValue());
                }
                d.h(callStyleA, this.f8490j);
                IconCompat iconCompat = this.f8489i;
                if (iconCompat != null) {
                    d.g(callStyleA, iconCompat.n(this.mBuilder.f8455a));
                }
                d.f(callStyleA, this.f8486f);
            }
        }

        @Override // androidx.core.app.k.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class b {
            static void b(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }

            static Parcelable a(Icon icon) {
                return icon;
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class c {
            static Notification.Builder a(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            static Parcelable b(Person person) {
                return person;
            }
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static abstract class i {
        CharSequence mBigContentTitle;
        protected e mBuilder;
        CharSequence mSummaryText;
        boolean mSummaryTextSet = false;

        public void addCompatExtras(Bundle bundle) {
            if (this.mSummaryTextSet) {
                bundle.putCharSequence("android.summaryText", this.mSummaryText);
            }
            CharSequence charSequence = this.mBigContentTitle;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String className = getClassName();
            if (className != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", className);
            }
        }

        protected String getClassName() {
            return null;
        }

        public RemoteViews makeBigContentView(androidx.core.app.h hVar) {
            return null;
        }

        public RemoteViews makeContentView(androidx.core.app.h hVar) {
            return null;
        }

        public RemoteViews makeHeadsUpContentView(androidx.core.app.h hVar) {
            return null;
        }

        public void setBuilder(e eVar) {
            if (this.mBuilder != eVar) {
                this.mBuilder = eVar;
                if (eVar != null) {
                    eVar.C(this);
                }
            }
        }

        public void apply(androidx.core.app.h hVar) {
        }
    }

    public static Bitmap b(Context context, Bitmap bitmap) {
        return bitmap;
    }
}
