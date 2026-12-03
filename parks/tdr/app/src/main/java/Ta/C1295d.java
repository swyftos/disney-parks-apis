package Ta;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;
import p062m0.h;

/* JADX INFO: renamed from: n0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentInfoCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1295d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f18980a;

    /* JADX INFO: renamed from: n0.d$a */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f18981a;

        public a(ClipData clipData, int i5) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f18981a = new b(clipData, i5);
            } else {
                this.f18981a = new C0196d(clipData, i5);
            }
        }

        public C1295d a() {
            return this.f18981a.build();
        }

        public a b(Bundle bundle) {
            this.f18981a.a(bundle);
            return this;
        }

        public a c(int i5) {
            this.f18981a.c(i5);
            return this;
        }

        public a d(Uri uri) {
            this.f18981a.b(uri);
            return this;
        }
    }

    /* JADX INFO: renamed from: n0.d$b */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f18982a;

        b(ClipData clipData, int i5) {
            this.f18982a = C1298g.a(clipData, i5);
        }

        @Override // Ta.C1295d.c
        public void a(Bundle bundle) {
            this.f18982a.setExtras(bundle);
        }

        @Override // Ta.C1295d.c
        public void b(Uri uri) {
            this.f18982a.setLinkUri(uri);
        }

        @Override // Ta.C1295d.c
        public C1295d build() {
            return new C1295d(new e(this.f18982a.build()));
        }

        @Override // Ta.C1295d.c
        public void c(int i5) {
            this.f18982a.setFlags(i5);
        }
    }

    /* JADX INFO: renamed from: n0.d$c */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface c {
        void a(Bundle bundle);

        void b(Uri uri);

        C1295d build();

        void c(int i5);
    }

    /* JADX INFO: renamed from: n0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class C0196d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f18983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f18985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f18986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f18987e;

        C0196d(ClipData clipData, int i5) {
            this.f18983a = clipData;
            this.f18984b = i5;
        }

        @Override // Ta.C1295d.c
        public void a(Bundle bundle) {
            this.f18987e = bundle;
        }

        @Override // Ta.C1295d.c
        public void b(Uri uri) {
            this.f18986d = uri;
        }

        @Override // Ta.C1295d.c
        public C1295d build() {
            return new C1295d(new g(this));
        }

        @Override // Ta.C1295d.c
        public void c(int i5) {
            this.f18985c = i5;
        }
    }

    /* JADX INFO: renamed from: n0.d$e */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f18988a;

        e(ContentInfo contentInfo) {
            this.f18988a = C1294c.a(h.g(contentInfo));
        }

        @Override // Ta.C1295d.f
        public int U() {
            return this.f18988a.getFlags();
        }

        @Override // Ta.C1295d.f
        public ContentInfo a() {
            return this.f18988a;
        }

        @Override // Ta.C1295d.f
        public ClipData b() {
            return this.f18988a.getClip();
        }

        @Override // Ta.C1295d.f
        public int getSource() {
            return this.f18988a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f18988a + "}";
        }
    }

    /* JADX INFO: renamed from: n0.d$f */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface f {
        int U();

        ContentInfo a();

        ClipData b();

        int getSource();
    }

    /* JADX INFO: renamed from: n0.d$g */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f18989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f18992d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f18993e;

        g(C0196d c0196d) {
            this.f18989a = (ClipData) h.g(c0196d.f18983a);
            this.f18990b = h.c(c0196d.f18984b, 0, 5, "source");
            this.f18991c = h.f(c0196d.f18985c, 1);
            this.f18992d = c0196d.f18986d;
            this.f18993e = c0196d.f18987e;
        }

        @Override // Ta.C1295d.f
        public int U() {
            return this.f18991c;
        }

        @Override // Ta.C1295d.f
        public ContentInfo a() {
            return null;
        }

        @Override // Ta.C1295d.f
        public ClipData b() {
            return this.f18989a;
        }

        @Override // Ta.C1295d.f
        public int getSource() {
            return this.f18990b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f18989a.getDescription());
            sb.append(", source=");
            sb.append(C1295d.e(this.f18990b));
            sb.append(", flags=");
            sb.append(C1295d.a(this.f18991c));
            if (this.f18992d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f18992d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f18993e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    C1295d(f fVar) {
        this.f18980a = fVar;
    }

    static String a(int i5) {
        return (i5 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i5);
    }

    static String e(int i5) {
        if (i5 == 0) {
            return "SOURCE_APP";
        }
        if (i5 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i5 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i5 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i5 != 4) {
            return i5 != 5 ? String.valueOf(i5) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static C1295d g(ContentInfo contentInfo) {
        return new C1295d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f18980a.b();
    }

    public int c() {
        return this.f18980a.U();
    }

    public int d() {
        return this.f18980a.getSource();
    }

    public ContentInfo f() {
        ContentInfo contentInfoA = this.f18980a.a();
        Objects.requireNonNull(contentInfoA);
        return C1294c.a(contentInfoA);
    }

    public String toString() {
        return this.f18980a.toString();
    }
}
