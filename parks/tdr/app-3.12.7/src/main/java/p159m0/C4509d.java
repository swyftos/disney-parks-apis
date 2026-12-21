package p159m0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;
import p146l0.h;

/* JADX INFO: renamed from: m0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentInfoCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C4509d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f47725a;

    /* JADX INFO: renamed from: m0.d$a */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f47726a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f47726a = new b(clipData, i10);
            } else {
                this.f47726a = new C0448d(clipData, i10);
            }
        }

        public C4509d a() {
            return this.f47726a.build();
        }

        public a b(Bundle bundle) {
            this.f47726a.a(bundle);
            return this;
        }

        public a c(int i10) {
            this.f47726a.c(i10);
            return this;
        }

        public a d(Uri uri) {
            this.f47726a.b(uri);
            return this;
        }
    }

    /* JADX INFO: renamed from: m0.d$b */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f47727a;

        b(ClipData clipData, int i10) {
            this.f47727a = C4512g.a(clipData, i10);
        }

        @Override // p159m0.C4509d.c
        public void a(Bundle bundle) {
            this.f47727a.setExtras(bundle);
        }

        @Override // p159m0.C4509d.c
        public void b(Uri uri) {
            this.f47727a.setLinkUri(uri);
        }

        @Override // p159m0.C4509d.c
        public C4509d build() {
            return new C4509d(new e(this.f47727a.build()));
        }

        @Override // p159m0.C4509d.c
        public void c(int i10) {
            this.f47727a.setFlags(i10);
        }
    }

    /* JADX INFO: renamed from: m0.d$c */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface c {
        void a(Bundle bundle);

        void b(Uri uri);

        C4509d build();

        void c(int i10);
    }

    /* JADX INFO: renamed from: m0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class C0448d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f47728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f47730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f47731d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f47732e;

        C0448d(ClipData clipData, int i10) {
            this.f47728a = clipData;
            this.f47729b = i10;
        }

        @Override // p159m0.C4509d.c
        public void a(Bundle bundle) {
            this.f47732e = bundle;
        }

        @Override // p159m0.C4509d.c
        public void b(Uri uri) {
            this.f47731d = uri;
        }

        @Override // p159m0.C4509d.c
        public C4509d build() {
            return new C4509d(new g(this));
        }

        @Override // p159m0.C4509d.c
        public void c(int i10) {
            this.f47730c = i10;
        }
    }

    /* JADX INFO: renamed from: m0.d$e */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f47733a;

        e(ContentInfo contentInfo) {
            this.f47733a = C4508c.a(h.g(contentInfo));
        }

        @Override // p159m0.C4509d.f
        public int U() {
            return this.f47733a.getFlags();
        }

        @Override // p159m0.C4509d.f
        public ContentInfo a() {
            return this.f47733a;
        }

        @Override // p159m0.C4509d.f
        public ClipData b() {
            return this.f47733a.getClip();
        }

        @Override // p159m0.C4509d.f
        public int getSource() {
            return this.f47733a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f47733a + "}";
        }
    }

    /* JADX INFO: renamed from: m0.d$f */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface f {
        int U();

        ContentInfo a();

        ClipData b();

        int getSource();
    }

    /* JADX INFO: renamed from: m0.d$g */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f47734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f47736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f47737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f47738e;

        g(C0448d c0448d) {
            this.f47734a = (ClipData) h.g(c0448d.f47728a);
            this.f47735b = h.c(c0448d.f47729b, 0, 5, "source");
            this.f47736c = h.f(c0448d.f47730c, 1);
            this.f47737d = c0448d.f47731d;
            this.f47738e = c0448d.f47732e;
        }

        @Override // p159m0.C4509d.f
        public int U() {
            return this.f47736c;
        }

        @Override // p159m0.C4509d.f
        public ContentInfo a() {
            return null;
        }

        @Override // p159m0.C4509d.f
        public ClipData b() {
            return this.f47734a;
        }

        @Override // p159m0.C4509d.f
        public int getSource() {
            return this.f47735b;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f47734a.getDescription());
            sb2.append(", source=");
            sb2.append(C4509d.e(this.f47735b));
            sb2.append(", flags=");
            sb2.append(C4509d.a(this.f47736c));
            if (this.f47737d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f47737d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f47738e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    C4509d(f fVar) {
        this.f47725a = fVar;
    }

    static String a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    static String e(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static C4509d g(ContentInfo contentInfo) {
        return new C4509d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f47725a.b();
    }

    public int c() {
        return this.f47725a.U();
    }

    public int d() {
        return this.f47725a.getSource();
    }

    public ContentInfo f() {
        ContentInfo contentInfoA = this.f47725a.a();
        Objects.requireNonNull(contentInfoA);
        return C4508c.a(contentInfoA);
    }

    public String toString() {
        return this.f47725a.toString();
    }
}
