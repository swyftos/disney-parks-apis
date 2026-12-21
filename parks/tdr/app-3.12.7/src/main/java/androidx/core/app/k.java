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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k {

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f17758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f17759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final s[] f17760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final s[] f17761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f17762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f17763f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f17764g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f17765h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public int f17766i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f17767j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f17768k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f17769l;

        /* JADX INFO: renamed from: androidx.core.app.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class C0205a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final IconCompat f17770a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f17771b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final PendingIntent f17772c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f17773d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Bundle f17774e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private ArrayList<s> f17775f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f17776g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f17777h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f17778i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f17779j;

            public C0205a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private void c() {
                if (this.f17778i && this.f17772c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C0205a a(Bundle bundle) {
                if (bundle != null) {
                    this.f17774e.putAll(bundle);
                }
                return this;
            }

            public a b() {
                c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<s> arrayList3 = this.f17775f;
                if (arrayList3 != null) {
                    for (s sVar : arrayList3) {
                        if (sVar.j()) {
                            arrayList.add(sVar);
                        } else {
                            arrayList2.add(sVar);
                        }
                    }
                }
                return new a(this.f17770a, this.f17771b, this.f17772c, this.f17774e, arrayList2.isEmpty() ? null : (s[]) arrayList2.toArray(new s[arrayList2.size()]), arrayList.isEmpty() ? null : (s[]) arrayList.toArray(new s[arrayList.size()]), this.f17773d, this.f17776g, this.f17777h, this.f17778i, this.f17779j);
            }

            public C0205a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i10 != 0 ? IconCompat.d(null, "", i10) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private C0205a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, s[] sVarArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                this.f17773d = true;
                this.f17777h = true;
                this.f17770a = iconCompat;
                this.f17771b = e.e(charSequence);
                this.f17772c = pendingIntent;
                this.f17774e = bundle;
                this.f17775f = sVarArr == null ? null : new ArrayList<>(Arrays.asList(sVarArr));
                this.f17773d = z10;
                this.f17776g = i10;
                this.f17777h = z11;
                this.f17778i = z12;
                this.f17779j = z13;
            }
        }

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.d(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f17768k;
        }

        public boolean b() {
            return this.f17762e;
        }

        public Bundle c() {
            return this.f17758a;
        }

        public IconCompat d() {
            int i10;
            if (this.f17759b == null && (i10 = this.f17766i) != 0) {
                this.f17759b = IconCompat.d(null, "", i10);
            }
            return this.f17759b;
        }

        public s[] e() {
            return this.f17760c;
        }

        public int f() {
            return this.f17764g;
        }

        public boolean g() {
            return this.f17763f;
        }

        public CharSequence h() {
            return this.f17767j;
        }

        public boolean i() {
            return this.f17769l;
        }

        public boolean j() {
            return this.f17765h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, s[] sVarArr, s[] sVarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f17763f = true;
            this.f17759b = iconCompat;
            if (iconCompat != null && iconCompat.h() == 2) {
                this.f17766i = iconCompat.f();
            }
            this.f17767j = e.e(charSequence);
            this.f17768k = pendingIntent;
            this.f17758a = bundle == null ? new Bundle() : bundle;
            this.f17760c = sVarArr;
            this.f17761d = sVarArr2;
            this.f17762e = z10;
            this.f17764g = i10;
            this.f17763f = z11;
            this.f17765h = z12;
            this.f17769l = z13;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IconCompat f17780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f17781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f17783d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f17784e;

        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class C0206b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        public b a(Bitmap bitmap) {
            this.f17781b = bitmap == null ? null : IconCompat.b(bitmap);
            this.f17782c = true;
            return this;
        }

        @Override // androidx.core.app.k.i
        public void apply(androidx.core.app.h hVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(hVar.a()).setBigContentTitle(this.mBigContentTitle);
            IconCompat iconCompat = this.f17780a;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0206b.a(bigContentTitle, this.f17780a.n(hVar instanceof m ? ((m) hVar).e() : null));
                } else if (iconCompat.h() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f17780a.e());
                }
            }
            if (this.f17782c) {
                if (this.f17781b == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f17781b.n(hVar instanceof m ? ((m) hVar).e() : null));
                }
            }
            if (this.mSummaryTextSet) {
                bigContentTitle.setSummaryText(this.mSummaryText);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0206b.c(bigContentTitle, this.f17784e);
                C0206b.b(bigContentTitle, this.f17783d);
            }
        }

        public b b(Bitmap bitmap) {
            this.f17780a = bitmap == null ? null : IconCompat.b(bitmap);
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
        private CharSequence f17785a;

        public c a(CharSequence charSequence) {
            this.f17785a = e.e(charSequence);
            return this;
        }

        @Override // androidx.core.app.k.i
        public void addCompatExtras(Bundle bundle) {
            super.addCompatExtras(bundle);
        }

        @Override // androidx.core.app.k.i
        public void apply(androidx.core.app.h hVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(hVar.a()).setBigContentTitle(this.mBigContentTitle).bigText(this.f17785a);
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
        boolean f17786A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        boolean f17787B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        String f17788C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        Bundle f17789D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        int f17790E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        int f17791F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        Notification f17792G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        RemoteViews f17793H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        RemoteViews f17794I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        RemoteViews f17795J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        String f17796K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        int f17797L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        String f17798M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        long f17799N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        int f17800O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        int f17801P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        boolean f17802Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        Notification f17803R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        boolean f17804S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        Object f17805T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        @Deprecated
        public ArrayList<String> f17806U;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f17807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f17808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<q> f17809c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<a> f17810d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f17811e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f17812f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f17813g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f17814h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        RemoteViews f17815i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        IconCompat f17816j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f17817k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f17818l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f17819m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f17820n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f17821o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        i f17822p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        CharSequence f17823q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f17824r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence[] f17825s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17826t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17827u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f17828v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f17829w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f17830x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f17831y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f17832z;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        public e(Context context, String str) {
            this.f17808b = new ArrayList<>();
            this.f17809c = new ArrayList<>();
            this.f17810d = new ArrayList<>();
            this.f17820n = true;
            this.f17832z = false;
            this.f17790E = 0;
            this.f17791F = 0;
            this.f17797L = 0;
            this.f17800O = 0;
            this.f17801P = 0;
            Notification notification = new Notification();
            this.f17803R = notification;
            this.f17807a = context;
            this.f17796K = str;
            notification.when = System.currentTimeMillis();
            this.f17803R.audioStreamType = -1;
            this.f17819m = 0;
            this.f17806U = new ArrayList<>();
            this.f17802Q = true;
        }

        protected static CharSequence e(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void q(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.f17803R;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.f17803R;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        public e A(int i10) {
            this.f17803R.icon = i10;
            return this;
        }

        public e B(Uri uri) {
            Notification notification = this.f17803R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderD = a.d(a.c(a.b(), 4), 5);
            this.f17803R.audioAttributes = a.a(builderD);
            return this;
        }

        public e C(i iVar) {
            if (this.f17822p != iVar) {
                this.f17822p = iVar;
                if (iVar != null) {
                    iVar.setBuilder(this);
                }
            }
            return this;
        }

        public e D(CharSequence charSequence) {
            this.f17823q = e(charSequence);
            return this;
        }

        public e E(CharSequence charSequence) {
            this.f17803R.tickerText = e(charSequence);
            return this;
        }

        public e F(long[] jArr) {
            this.f17803R.vibrate = jArr;
            return this;
        }

        public e G(int i10) {
            this.f17791F = i10;
            return this;
        }

        public e H(long j10) {
            this.f17803R.when = j10;
            return this;
        }

        public e a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f17808b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        public e b(a aVar) {
            if (aVar != null) {
                this.f17808b.add(aVar);
            }
            return this;
        }

        public Notification c() {
            return new m(this).c();
        }

        public Bundle d() {
            if (this.f17789D == null) {
                this.f17789D = new Bundle();
            }
            return this.f17789D;
        }

        public e f(boolean z10) {
            q(16, z10);
            return this;
        }

        public e g(String str) {
            this.f17788C = str;
            return this;
        }

        public e h(String str) {
            this.f17796K = str;
            return this;
        }

        public e i(int i10) {
            this.f17790E = i10;
            return this;
        }

        public e j(PendingIntent pendingIntent) {
            this.f17813g = pendingIntent;
            return this;
        }

        public e k(CharSequence charSequence) {
            this.f17812f = e(charSequence);
            return this;
        }

        public e l(CharSequence charSequence) {
            this.f17811e = e(charSequence);
            return this;
        }

        public e m(RemoteViews remoteViews) {
            this.f17794I = remoteViews;
            return this;
        }

        public e n(RemoteViews remoteViews) {
            this.f17793H = remoteViews;
            return this;
        }

        public e o(int i10) {
            Notification notification = this.f17803R;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e p(PendingIntent pendingIntent) {
            this.f17803R.deleteIntent = pendingIntent;
            return this;
        }

        public e r(Bitmap bitmap) {
            this.f17816j = bitmap == null ? null : IconCompat.b(k.b(this.f17807a, bitmap));
            return this;
        }

        public e s(int i10, int i11, int i12) {
            Notification notification = this.f17803R;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e t(boolean z10) {
            this.f17832z = z10;
            return this;
        }

        public e u(int i10) {
            this.f17818l = i10;
            return this;
        }

        public e v(boolean z10) {
            q(8, z10);
            return this;
        }

        public e w(int i10) {
            this.f17819m = i10;
            return this;
        }

        public e x(Notification notification) {
            this.f17792G = notification;
            return this;
        }

        public e y(String str) {
            this.f17798M = str;
            return this;
        }

        public e z(boolean z10) {
            this.f17820n = z10;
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
        private final List<d> f17843a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<d> f17844b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private q f17845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f17846d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f17847e;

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

            static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z10) {
                return messagingStyle.setGroupConversation(z10);
            }
        }

        public h(q qVar) {
            if (TextUtils.isEmpty(qVar.c())) {
                throw new IllegalArgumentException("User's name must not be empty.");
            }
            this.f17845c = qVar;
        }

        public h a(d dVar) {
            if (dVar != null) {
                this.f17843a.add(dVar);
                if (this.f17843a.size() > 25) {
                    this.f17843a.remove(0);
                }
            }
            return this;
        }

        @Override // androidx.core.app.k.i
        public void addCompatExtras(Bundle bundle) {
            super.addCompatExtras(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f17845c.c());
            bundle.putBundle("android.messagingStyleUser", this.f17845c.h());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f17846d);
            if (this.f17846d != null && this.f17847e.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f17846d);
            }
            if (!this.f17843a.isEmpty()) {
                bundle.putParcelableArray("android.messages", d.a(this.f17843a));
            }
            if (!this.f17844b.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", d.a(this.f17844b));
            }
            Boolean bool = this.f17847e;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        @Override // androidx.core.app.k.i
        public void apply(androidx.core.app.h hVar) {
            d(c());
            Notification.MessagingStyle messagingStyleA = c.a(this.f17845c.g());
            Iterator<d> it = this.f17843a.iterator();
            while (it.hasNext()) {
                a.a(messagingStyleA, it.next().g());
            }
            Iterator<d> it2 = this.f17844b.iterator();
            while (it2.hasNext()) {
                b.a(messagingStyleA, it2.next().g());
            }
            this.f17847e.booleanValue();
            a.b(messagingStyleA, this.f17846d);
            c.b(messagingStyleA, this.f17847e.booleanValue());
            messagingStyleA.setBuilder(hVar.a());
        }

        public h b(CharSequence charSequence, long j10, q qVar) {
            a(new d(charSequence, j10, qVar));
            return this;
        }

        public boolean c() {
            e eVar = this.mBuilder;
            if (eVar != null && eVar.f17807a.getApplicationInfo().targetSdkVersion < 28 && this.f17847e == null) {
                return this.f17846d != null;
            }
            Boolean bool = this.f17847e;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public h d(boolean z10) {
            this.f17847e = Boolean.valueOf(z10);
            return this;
        }

        @Override // androidx.core.app.k.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CharSequence f17848a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f17849b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final q f17850c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Bundle f17851d = new Bundle();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f17852e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Uri f17853f;

            /* JADX INFO: compiled from: NotificationCompat.java */
            static class a {
                static Notification.MessagingStyle.Message a(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            public d(CharSequence charSequence, long j10, q qVar) {
                this.f17848a = charSequence;
                this.f17849b = j10;
                this.f17850c = qVar;
            }

            static Bundle[] a(List<d> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    bundleArr[i10] = list.get(i10).h();
                }
                return bundleArr;
            }

            private Bundle h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f17848a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f17849b);
                q qVar = this.f17850c;
                if (qVar != null) {
                    bundle.putCharSequence("sender", qVar.c());
                    bundle.putParcelable("sender_person", b.a(this.f17850c.g()));
                }
                String str = this.f17852e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f17853f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f17851d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            public String b() {
                return this.f17852e;
            }

            public Uri c() {
                return this.f17853f;
            }

            public q d() {
                return this.f17850c;
            }

            public CharSequence e() {
                return this.f17848a;
            }

            public long f() {
                return this.f17849b;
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
                static Notification.MessagingStyle.Message b(CharSequence charSequence, long j10, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, person);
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
        private int f17833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private q f17834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private PendingIntent f17835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private PendingIntent f17836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private PendingIntent f17837e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f17838f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f17839g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f17840h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private IconCompat f17841i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private CharSequence f17842j;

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

            static Notification.CallStyle d(Notification.CallStyle callStyle, int i10) {
                return callStyle.setAnswerButtonColorHint(i10);
            }

            static Notification.CallStyle e(Notification.CallStyle callStyle, int i10) {
                return callStyle.setDeclineButtonColorHint(i10);
            }

            static Notification.CallStyle f(Notification.CallStyle callStyle, boolean z10) {
                return callStyle.setIsVideo(z10);
            }

            static Notification.CallStyle g(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            static Notification.CallStyle h(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        private String b() {
            int i10 = this.f17833a;
            if (i10 == 1) {
                return this.mBuilder.f17807a.getResources().getString(R$string.call_notification_incoming_text);
            }
            if (i10 == 2) {
                return this.mBuilder.f17807a.getResources().getString(R$string.call_notification_ongoing_text);
            }
            if (i10 != 3) {
                return null;
            }
            return this.mBuilder.f17807a.getResources().getString(R$string.call_notification_screening_text);
        }

        private boolean c(a aVar) {
            return aVar != null && aVar.c().getBoolean("key_action_priority");
        }

        private a d(int i10, int i11, Integer num, int i12, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(androidx.core.content.a.c(this.mBuilder.f17807a, i12));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.mBuilder.f17807a.getResources().getString(i11));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            a aVarB = new a.C0205a(IconCompat.c(this.mBuilder.f17807a, i10), spannableStringBuilder, pendingIntent).b();
            aVarB.c().putBoolean("key_action_priority", true);
            return aVarB;
        }

        private a e() {
            int i10 = R$drawable.ic_call_answer_video;
            int i11 = R$drawable.ic_call_answer;
            PendingIntent pendingIntent = this.f17835c;
            if (pendingIntent == null) {
                return null;
            }
            boolean z10 = this.f17838f;
            return d(z10 ? i10 : i11, z10 ? R$string.call_notification_answer_video_action : R$string.call_notification_answer_action, this.f17839g, R$color.call_notification_answer_color, pendingIntent);
        }

        private a f() {
            int i10 = R$drawable.ic_call_decline;
            PendingIntent pendingIntent = this.f17836d;
            return pendingIntent == null ? d(i10, R$string.call_notification_hang_up_action, this.f17840h, R$color.call_notification_decline_color, this.f17837e) : d(i10, R$string.call_notification_decline_action, this.f17840h, R$color.call_notification_decline_color, pendingIntent);
        }

        public ArrayList<a> a() {
            a aVarF = f();
            a aVarE = e();
            ArrayList<a> arrayList = new ArrayList<>(3);
            arrayList.add(aVarF);
            ArrayList<a> arrayList2 = this.mBuilder.f17808b;
            int i10 = 2;
            if (arrayList2 != null) {
                for (a aVar : arrayList2) {
                    if (aVar.j()) {
                        arrayList.add(aVar);
                    } else if (!c(aVar) && i10 > 1) {
                        arrayList.add(aVar);
                        i10--;
                    }
                    if (aVarE != null && i10 == 1) {
                        arrayList.add(aVarE);
                        i10--;
                    }
                }
            }
            if (aVarE != null && i10 >= 1) {
                arrayList.add(aVarE);
            }
            return arrayList;
        }

        @Override // androidx.core.app.k.i
        public void addCompatExtras(Bundle bundle) {
            super.addCompatExtras(bundle);
            bundle.putInt("android.callType", this.f17833a);
            bundle.putBoolean("android.callIsVideo", this.f17838f);
            q qVar = this.f17834b;
            if (qVar != null) {
                bundle.putParcelable("android.callPerson", c.b(qVar.g()));
            }
            IconCompat iconCompat = this.f17841i;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", b.a(iconCompat.n(this.mBuilder.f17807a)));
            }
            bundle.putCharSequence("android.verificationText", this.f17842j);
            bundle.putParcelable("android.answerIntent", this.f17835c);
            bundle.putParcelable("android.declineIntent", this.f17836d);
            bundle.putParcelable("android.hangUpIntent", this.f17837e);
            Integer num = this.f17839g;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f17840h;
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
                q qVar = this.f17834b;
                builderA.setContentTitle(qVar != null ? qVar.c() : null);
                Bundle bundle = this.mBuilder.f17789D;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceB = this.mBuilder.f17789D.getCharSequence("android.text");
                }
                if (charSequenceB == null) {
                    charSequenceB = b();
                }
                builderA.setContentText(charSequenceB);
                q qVar2 = this.f17834b;
                if (qVar2 != null) {
                    if (qVar2.a() != null) {
                        b.b(builderA, this.f17834b.a().n(this.mBuilder.f17807a));
                    }
                    c.a(builderA, this.f17834b.g());
                }
                a.a(builderA, "call");
                return;
            }
            int i10 = this.f17833a;
            if (i10 == 1) {
                callStyleA = d.a(this.f17834b.g(), this.f17836d, this.f17835c);
            } else if (i10 == 2) {
                callStyleA = d.b(this.f17834b.g(), this.f17837e);
            } else if (i10 == 3) {
                callStyleA = d.c(this.f17834b.g(), this.f17837e, this.f17835c);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f17833a));
            }
            if (callStyleA != null) {
                callStyleA.setBuilder(hVar.a());
                Integer num = this.f17839g;
                if (num != null) {
                    d.d(callStyleA, num.intValue());
                }
                Integer num2 = this.f17840h;
                if (num2 != null) {
                    d.e(callStyleA, num2.intValue());
                }
                d.h(callStyleA, this.f17842j);
                IconCompat iconCompat = this.f17841i;
                if (iconCompat != null) {
                    d.g(callStyleA, iconCompat.n(this.mBuilder.f17807a));
                }
                d.f(callStyleA, this.f17838f);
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
