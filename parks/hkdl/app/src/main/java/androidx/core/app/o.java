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
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class o {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f7273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f7274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y[] f7275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final y[] f7276d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f7277e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f7278f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f7279g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f7280h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public int f7281i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f7282j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f7283k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f7284l;

        /* JADX INFO: renamed from: androidx.core.app.o$a$a, reason: collision with other inner class name */
        public static final class C0092a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final IconCompat f7285a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f7286b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final PendingIntent f7287c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f7288d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Bundle f7289e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private ArrayList<y> f7290f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f7291g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f7292h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f7293i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f7294j;

            public C0092a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private void d() {
                if (this.f7293i && this.f7287c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C0092a a(Bundle bundle) {
                if (bundle != null) {
                    this.f7289e.putAll(bundle);
                }
                return this;
            }

            public C0092a b(y yVar) {
                if (this.f7290f == null) {
                    this.f7290f = new ArrayList<>();
                }
                if (yVar != null) {
                    this.f7290f.add(yVar);
                }
                return this;
            }

            public a c() {
                d();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<y> arrayList3 = this.f7290f;
                if (arrayList3 != null) {
                    for (y yVar : arrayList3) {
                        if (yVar.j()) {
                            arrayList.add(yVar);
                        } else {
                            arrayList2.add(yVar);
                        }
                    }
                }
                return new a(this.f7285a, this.f7286b, this.f7287c, this.f7289e, arrayList2.isEmpty() ? null : (y[]) arrayList2.toArray(new y[arrayList2.size()]), arrayList.isEmpty() ? null : (y[]) arrayList.toArray(new y[arrayList.size()]), this.f7288d, this.f7291g, this.f7292h, this.f7293i, this.f7294j);
            }

            public C0092a(int i6, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i6 != 0 ? IconCompat.d(null, "", i6) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private C0092a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, y[] yVarArr, boolean z6, int i6, boolean z7, boolean z8, boolean z9) {
                this.f7288d = true;
                this.f7292h = true;
                this.f7285a = iconCompat;
                this.f7286b = e.e(charSequence);
                this.f7287c = pendingIntent;
                this.f7289e = bundle;
                this.f7290f = yVarArr == null ? null : new ArrayList<>(Arrays.asList(yVarArr));
                this.f7288d = z6;
                this.f7291g = i6;
                this.f7292h = z7;
                this.f7293i = z8;
                this.f7294j = z9;
            }
        }

        public a(int i6, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i6 != 0 ? IconCompat.d(null, "", i6) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f7283k;
        }

        public boolean b() {
            return this.f7277e;
        }

        public Bundle c() {
            return this.f7273a;
        }

        public IconCompat d() {
            int i6;
            if (this.f7274b == null && (i6 = this.f7281i) != 0) {
                this.f7274b = IconCompat.d(null, "", i6);
            }
            return this.f7274b;
        }

        public y[] e() {
            return this.f7275c;
        }

        public int f() {
            return this.f7279g;
        }

        public boolean g() {
            return this.f7278f;
        }

        public CharSequence h() {
            return this.f7282j;
        }

        public boolean i() {
            return this.f7284l;
        }

        public boolean j() {
            return this.f7280h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, y[] yVarArr, y[] yVarArr2, boolean z6, int i6, boolean z7, boolean z8, boolean z9) {
            this.f7278f = true;
            this.f7274b = iconCompat;
            if (iconCompat != null && iconCompat.h() == 2) {
                this.f7281i = iconCompat.f();
            }
            this.f7282j = e.e(charSequence);
            this.f7283k = pendingIntent;
            this.f7273a = bundle == null ? new Bundle() : bundle;
            this.f7275c = yVarArr;
            this.f7276d = yVarArr2;
            this.f7277e = z6;
            this.f7279g = i6;
            this.f7278f = z7;
            this.f7280h = z8;
            this.f7284l = z9;
        }
    }

    public static class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IconCompat f7295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f7296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f7297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f7298d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f7299e;

        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z6) {
                bigPictureStyle.showBigPictureWhenCollapsed(z6);
            }
        }

        public b a(Bitmap bitmap) {
            this.f7296b = bitmap == null ? null : IconCompat.b(bitmap);
            this.f7297c = true;
            return this;
        }

        @Override // androidx.core.app.o.i
        public void apply(l lVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(lVar.a()).setBigContentTitle(this.mBigContentTitle);
            IconCompat iconCompat = this.f7295a;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    a.a(bigContentTitle, this.f7295a.o(lVar instanceof p ? ((p) lVar).e() : null));
                } else if (iconCompat.h() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f7295a.e());
                }
            }
            if (this.f7297c) {
                if (this.f7296b == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    bigContentTitle.bigLargeIcon(this.f7296b.o(lVar instanceof p ? ((p) lVar).e() : null));
                }
            }
            if (this.mSummaryTextSet) {
                bigContentTitle.setSummaryText(this.mSummaryText);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                a.c(bigContentTitle, this.f7299e);
                a.b(bigContentTitle, this.f7298d);
            }
        }

        public b b(Bitmap bitmap) {
            this.f7295a = bitmap == null ? null : IconCompat.b(bitmap);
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

        @Override // androidx.core.app.o.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }
    }

    public static class c extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f7300a;

        public c a(CharSequence charSequence) {
            this.f7300a = e.e(charSequence);
            return this;
        }

        @Override // androidx.core.app.o.i
        public void addCompatExtras(Bundle bundle) {
            super.addCompatExtras(bundle);
        }

        @Override // androidx.core.app.o.i
        public void apply(l lVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(lVar.a()).setBigContentTitle(this.mBigContentTitle).bigText(this.f7300a);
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

        @Override // androidx.core.app.o.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }
    }

    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    public static class f extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u f7328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private PendingIntent f7329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private PendingIntent f7330d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private PendingIntent f7331e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7332f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f7333g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f7334h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private IconCompat f7335i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private CharSequence f7336j;

        static class a {
            static Notification.Builder a(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            static Parcelable b(Person person) {
                return person;
            }
        }

        static class b {
            static Notification.CallStyle a(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle b(Person person, PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            static Notification.CallStyle c(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle d(Notification.CallStyle callStyle, int i6) {
                return callStyle.setAnswerButtonColorHint(i6);
            }

            static Notification.CallStyle e(Notification.CallStyle callStyle, int i6) {
                return callStyle.setDeclineButtonColorHint(i6);
            }

            static Notification.CallStyle f(Notification.CallStyle callStyle, boolean z6) {
                return callStyle.setIsVideo(z6);
            }

            static Notification.CallStyle g(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            static Notification.CallStyle h(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        private String b() {
            int i6 = this.f7327a;
            if (i6 == 1) {
                return this.mBuilder.f7301a.getResources().getString(e4.e.f12144e);
            }
            if (i6 == 2) {
                return this.mBuilder.f7301a.getResources().getString(e4.e.f12145f);
            }
            if (i6 != 3) {
                return null;
            }
            return this.mBuilder.f7301a.getResources().getString(e4.e.f12146g);
        }

        private boolean c(a aVar) {
            return aVar != null && aVar.c().getBoolean("key_action_priority");
        }

        private a d(int i6, int i7, Integer num, int i8, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(androidx.core.content.a.getColor(this.mBuilder.f7301a, i8));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.mBuilder.f7301a.getResources().getString(i7));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            a aVarC = new a.C0092a(IconCompat.c(this.mBuilder.f7301a, i6), spannableStringBuilder, pendingIntent).c();
            aVarC.c().putBoolean("key_action_priority", true);
            return aVarC;
        }

        private a e() {
            int i6 = e4.c.f12112b;
            int i7 = e4.c.f12111a;
            PendingIntent pendingIntent = this.f7329c;
            if (pendingIntent == null) {
                return null;
            }
            boolean z6 = this.f7332f;
            return d(z6 ? i6 : i7, z6 ? e4.e.f12141b : e4.e.f12140a, this.f7333g, e4.b.f12109a, pendingIntent);
        }

        private a f() {
            int i6 = e4.c.f12113c;
            PendingIntent pendingIntent = this.f7330d;
            return pendingIntent == null ? d(i6, e4.e.f12143d, this.f7334h, e4.b.f12110b, this.f7331e) : d(i6, e4.e.f12142c, this.f7334h, e4.b.f12110b, pendingIntent);
        }

        public ArrayList<a> a() {
            a aVarF = f();
            a aVarE = e();
            ArrayList<a> arrayList = new ArrayList<>(3);
            arrayList.add(aVarF);
            ArrayList<a> arrayList2 = this.mBuilder.f7302b;
            int i6 = 2;
            if (arrayList2 != null) {
                for (a aVar : arrayList2) {
                    if (aVar.j()) {
                        arrayList.add(aVar);
                    } else if (!c(aVar)) {
                        arrayList.add(aVar);
                        i6--;
                    }
                    if (aVarE != null && i6 == 1) {
                        arrayList.add(aVarE);
                        i6--;
                    }
                }
            }
            if (aVarE != null && i6 >= 1) {
                arrayList.add(aVarE);
            }
            return arrayList;
        }

        @Override // androidx.core.app.o.i
        public void addCompatExtras(Bundle bundle) {
            super.addCompatExtras(bundle);
            bundle.putInt("android.callType", this.f7327a);
            bundle.putBoolean("android.callIsVideo", this.f7332f);
            u uVar = this.f7328b;
            if (uVar != null) {
                bundle.putParcelable("android.callPerson", a.b(uVar.g()));
            }
            IconCompat iconCompat = this.f7335i;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", iconCompat.o(this.mBuilder.f7301a));
            }
            bundle.putCharSequence("android.verificationText", this.f7336j);
            bundle.putParcelable("android.answerIntent", this.f7329c);
            bundle.putParcelable("android.declineIntent", this.f7330d);
            bundle.putParcelable("android.hangUpIntent", this.f7331e);
            Integer num = this.f7333g;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f7334h;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // androidx.core.app.o.i
        public void apply(l lVar) {
            CharSequence charSequenceB = null;
            callStyleA = null;
            Notification.CallStyle callStyleA = null;
            charSequenceB = null;
            if (Build.VERSION.SDK_INT < 31) {
                Notification.Builder builderA = lVar.a();
                u uVar = this.f7328b;
                builderA.setContentTitle(uVar != null ? uVar.c() : null);
                Bundle bundle = this.mBuilder.E;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceB = this.mBuilder.E.getCharSequence("android.text");
                }
                if (charSequenceB == null) {
                    charSequenceB = b();
                }
                builderA.setContentText(charSequenceB);
                u uVar2 = this.f7328b;
                if (uVar2 != null) {
                    if (uVar2.a() != null) {
                        builderA.setLargeIcon(this.f7328b.a().o(this.mBuilder.f7301a));
                    }
                    a.a(builderA, this.f7328b.g());
                }
                builderA.setCategory("call");
                return;
            }
            int i6 = this.f7327a;
            if (i6 == 1) {
                callStyleA = b.a(this.f7328b.g(), this.f7330d, this.f7329c);
            } else if (i6 == 2) {
                callStyleA = b.b(this.f7328b.g(), this.f7331e);
            } else if (i6 == 3) {
                callStyleA = b.c(this.f7328b.g(), this.f7331e, this.f7329c);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                String.valueOf(this.f7327a);
            }
            if (callStyleA != null) {
                callStyleA.setBuilder(lVar.a());
                Integer num = this.f7333g;
                if (num != null) {
                    b.d(callStyleA, num.intValue());
                }
                Integer num2 = this.f7334h;
                if (num2 != null) {
                    b.e(callStyleA, num2.intValue());
                }
                b.h(callStyleA, this.f7336j);
                IconCompat iconCompat = this.f7335i;
                if (iconCompat != null) {
                    b.g(callStyleA, iconCompat.o(this.mBuilder.f7301a));
                }
                b.f(callStyleA, this.f7332f);
            }
        }

        @Override // androidx.core.app.o.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }
    }

    public static class g extends i {

        static class a {
            static Notification.Style a() {
                return new Notification.DecoratedCustomViewStyle();
            }
        }

        @Override // androidx.core.app.o.i
        public void apply(l lVar) {
            lVar.a().setStyle(a.a());
        }

        @Override // androidx.core.app.o.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        @Override // androidx.core.app.o.i
        public RemoteViews makeBigContentView(l lVar) {
            return null;
        }

        @Override // androidx.core.app.o.i
        public RemoteViews makeContentView(l lVar) {
            return null;
        }

        @Override // androidx.core.app.o.i
        public RemoteViews makeHeadsUpContentView(l lVar) {
            return null;
        }
    }

    public static class h extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f7337a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<d> f7338b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private u f7339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f7340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f7341e;

        static class a {
            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        static class b {
            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        static class c {
            static Notification.MessagingStyle a(Person person) {
                return new Notification.MessagingStyle(person);
            }

            static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z6) {
                return messagingStyle.setGroupConversation(z6);
            }
        }

        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CharSequence f7342a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f7343b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final u f7344c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Bundle f7345d = new Bundle();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f7346e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Uri f7347f;

            static class a {
                static Notification.MessagingStyle.Message a(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            static class b {
                static Parcelable a(Person person) {
                    return person;
                }

                static Notification.MessagingStyle.Message b(CharSequence charSequence, long j6, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j6, person);
                }
            }

            public d(CharSequence charSequence, long j6, u uVar) {
                this.f7342a = charSequence;
                this.f7343b = j6;
                this.f7344c = uVar;
            }

            static Bundle[] a(List<d> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    bundleArr[i6] = list.get(i6).h();
                }
                return bundleArr;
            }

            private Bundle h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f7342a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f7343b);
                u uVar = this.f7344c;
                if (uVar != null) {
                    bundle.putCharSequence("sender", uVar.c());
                    bundle.putParcelable("sender_person", b.a(this.f7344c.g()));
                }
                String str = this.f7346e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f7347f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f7345d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            public String b() {
                return this.f7346e;
            }

            public Uri c() {
                return this.f7347f;
            }

            public u d() {
                return this.f7344c;
            }

            public CharSequence e() {
                return this.f7342a;
            }

            public long f() {
                return this.f7343b;
            }

            Notification.MessagingStyle.Message g() {
                u uVarD = d();
                Notification.MessagingStyle.Message messageB = b.b(e(), f(), uVarD == null ? null : uVarD.g());
                if (b() != null) {
                    a.a(messageB, b(), c());
                }
                return messageB;
            }
        }

        public h(u uVar) {
            if (TextUtils.isEmpty(uVar.c())) {
                throw new IllegalArgumentException("User's name must not be empty.");
            }
            this.f7339c = uVar;
        }

        public h a(d dVar) {
            if (dVar != null) {
                this.f7337a.add(dVar);
                if (this.f7337a.size() > 25) {
                    this.f7337a.remove(0);
                }
            }
            return this;
        }

        @Override // androidx.core.app.o.i
        public void addCompatExtras(Bundle bundle) {
            super.addCompatExtras(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f7339c.c());
            bundle.putBundle("android.messagingStyleUser", this.f7339c.h());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f7340d);
            if (this.f7340d != null && this.f7341e.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f7340d);
            }
            if (!this.f7337a.isEmpty()) {
                bundle.putParcelableArray("android.messages", d.a(this.f7337a));
            }
            if (!this.f7338b.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", d.a(this.f7338b));
            }
            Boolean bool = this.f7341e;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        @Override // androidx.core.app.o.i
        public void apply(l lVar) {
            d(c());
            Notification.MessagingStyle messagingStyleA = c.a(this.f7339c.g());
            Iterator<d> it = this.f7337a.iterator();
            while (it.hasNext()) {
                a.a(messagingStyleA, it.next().g());
            }
            Iterator<d> it2 = this.f7338b.iterator();
            while (it2.hasNext()) {
                b.a(messagingStyleA, it2.next().g());
            }
            this.f7341e.booleanValue();
            a.b(messagingStyleA, this.f7340d);
            c.b(messagingStyleA, this.f7341e.booleanValue());
            messagingStyleA.setBuilder(lVar.a());
        }

        public h b(CharSequence charSequence, long j6, u uVar) {
            a(new d(charSequence, j6, uVar));
            return this;
        }

        public boolean c() {
            e eVar = this.mBuilder;
            if (eVar != null && eVar.f7301a.getApplicationInfo().targetSdkVersion < 28 && this.f7341e == null) {
                return this.f7340d != null;
            }
            Boolean bool = this.f7341e;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public h d(boolean z6) {
            this.f7341e = Boolean.valueOf(z6);
            return this;
        }

        @Override // androidx.core.app.o.i
        protected String getClassName() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }
    }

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

        public void apply(l lVar) {
        }

        protected String getClassName() {
            return null;
        }

        public RemoteViews makeBigContentView(l lVar) {
            return null;
        }

        public RemoteViews makeContentView(l lVar) {
            return null;
        }

        public RemoteViews makeHeadsUpContentView(l lVar) {
            return null;
        }

        public void setBuilder(e eVar) {
            if (this.mBuilder != eVar) {
                this.mBuilder = eVar;
                if (eVar != null) {
                    eVar.E(this);
                }
            }
        }
    }

    @Deprecated
    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static Bitmap b(Context context, Bitmap bitmap) {
        return bitmap;
    }

    public static class e {
        boolean A;
        boolean B;
        boolean C;
        String D;
        Bundle E;
        int F;
        int G;
        Notification H;
        RemoteViews I;
        RemoteViews J;
        RemoteViews K;
        String L;
        int M;
        String N;
        long O;
        int P;
        int Q;
        boolean R;
        Notification S;
        boolean T;
        Object U;

        @Deprecated
        public ArrayList<String> V;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f7301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f7302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<u> f7303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<a> f7304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f7305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f7306f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f7307g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f7308h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        PendingIntent f7309i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        RemoteViews f7310j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        IconCompat f7311k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        CharSequence f7312l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f7313m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f7314n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f7315o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f7316p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i f7317q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f7318r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence f7319s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        CharSequence[] f7320t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f7321u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f7322v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f7323w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f7324x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f7325y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        String f7326z;

        public e(Context context, String str) {
            this.f7302b = new ArrayList<>();
            this.f7303c = new ArrayList<>();
            this.f7304d = new ArrayList<>();
            this.f7315o = true;
            this.A = false;
            this.F = 0;
            this.G = 0;
            this.M = 0;
            this.P = 0;
            this.Q = 0;
            Notification notification = new Notification();
            this.S = notification;
            this.f7301a = context;
            this.L = str;
            notification.when = System.currentTimeMillis();
            this.S.audioStreamType = -1;
            this.f7314n = 0;
            this.V = new ArrayList<>();
            this.R = true;
        }

        protected static CharSequence e(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void r(int i6, boolean z6) {
            if (z6) {
                Notification notification = this.S;
                notification.flags = i6 | notification.flags;
            } else {
                Notification notification2 = this.S;
                notification2.flags = (~i6) & notification2.flags;
            }
        }

        public e A(String str) {
            this.N = str;
            return this;
        }

        public e B(boolean z6) {
            this.f7315o = z6;
            return this;
        }

        public e C(int i6) {
            this.S.icon = i6;
            return this;
        }

        public e D(Uri uri) {
            Notification notification = this.S;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(4).setUsage(5);
            this.S.audioAttributes = usage.build();
            return this;
        }

        public e E(i iVar) {
            if (this.f7317q != iVar) {
                this.f7317q = iVar;
                if (iVar != null) {
                    iVar.setBuilder(this);
                }
            }
            return this;
        }

        public e F(CharSequence charSequence) {
            this.f7318r = e(charSequence);
            return this;
        }

        public e G(CharSequence charSequence) {
            this.S.tickerText = e(charSequence);
            return this;
        }

        public e H(long[] jArr) {
            this.S.vibrate = jArr;
            return this;
        }

        public e I(int i6) {
            this.G = i6;
            return this;
        }

        public e J(long j6) {
            this.S.when = j6;
            return this;
        }

        public e a(int i6, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f7302b.add(new a(i6, charSequence, pendingIntent));
            return this;
        }

        public e b(a aVar) {
            if (aVar != null) {
                this.f7302b.add(aVar);
            }
            return this;
        }

        public Notification c() {
            return new p(this).c();
        }

        public Bundle d() {
            if (this.E == null) {
                this.E = new Bundle();
            }
            return this.E;
        }

        public e f(boolean z6) {
            r(16, z6);
            return this;
        }

        public e g(String str) {
            this.D = str;
            return this;
        }

        public e h(String str) {
            this.L = str;
            return this;
        }

        public e i(int i6) {
            this.F = i6;
            return this;
        }

        public e j(boolean z6) {
            this.B = z6;
            this.C = true;
            return this;
        }

        public e k(PendingIntent pendingIntent) {
            this.f7308h = pendingIntent;
            return this;
        }

        public e l(CharSequence charSequence) {
            this.f7306f = e(charSequence);
            return this;
        }

        public e m(CharSequence charSequence) {
            this.f7305e = e(charSequence);
            return this;
        }

        public e n(RemoteViews remoteViews) {
            this.J = remoteViews;
            return this;
        }

        public e o(RemoteViews remoteViews) {
            this.I = remoteViews;
            return this;
        }

        public e p(int i6) {
            Notification notification = this.S;
            notification.defaults = i6;
            if ((i6 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e q(PendingIntent pendingIntent) {
            this.S.deleteIntent = pendingIntent;
            return this;
        }

        public e s(Bitmap bitmap) {
            this.f7311k = bitmap == null ? null : IconCompat.b(o.b(this.f7301a, bitmap));
            return this;
        }

        public e t(int i6, int i7, int i8) {
            Notification notification = this.S;
            notification.ledARGB = i6;
            notification.ledOnMS = i7;
            notification.ledOffMS = i8;
            notification.flags = ((i7 == 0 || i8 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e u(boolean z6) {
            this.A = z6;
            return this;
        }

        public e v(int i6) {
            this.f7313m = i6;
            return this;
        }

        public e w(boolean z6) {
            r(2, z6);
            return this;
        }

        public e x(boolean z6) {
            r(8, z6);
            return this;
        }

        public e y(int i6) {
            this.f7314n = i6;
            return this;
        }

        public e z(Notification notification) {
            this.H = notification;
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }
    }
}
