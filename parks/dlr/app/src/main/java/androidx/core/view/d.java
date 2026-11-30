package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f7300a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f7301a;

        public a(ClipData clipData, int i6) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f7301a = new b(clipData, i6);
            } else {
                this.f7301a = new C0091d(clipData, i6);
            }
        }

        public d a() {
            return this.f7301a.build();
        }

        public a b(Bundle bundle) {
            this.f7301a.setExtras(bundle);
            return this;
        }

        public a c(int i6) {
            this.f7301a.b(i6);
            return this;
        }

        public a d(Uri uri) {
            this.f7301a.a(uri);
            return this;
        }
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f7302a;

        b(ClipData clipData, int i6) {
            this.f7302a = androidx.core.view.e.a(clipData, i6);
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f7302a.setLinkUri(uri);
        }

        @Override // androidx.core.view.d.c
        public void b(int i6) {
            this.f7302a.setFlags(i6);
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new e(this.f7302a.build()));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f7302a.setExtras(bundle);
        }
    }

    private interface c {
        void a(Uri uri);

        void b(int i6);

        d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: androidx.core.view.d$d, reason: collision with other inner class name */
    private static final class C0091d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f7303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f7306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f7307e;

        C0091d(ClipData clipData, int i6) {
            this.f7303a = clipData;
            this.f7304b = i6;
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f7306d = uri;
        }

        @Override // androidx.core.view.d.c
        public void b(int i6) {
            this.f7305c = i6;
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f7307e = bundle;
        }
    }

    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f7308a;

        e(ContentInfo contentInfo) {
            this.f7308a = androidx.core.view.c.a(x4.j.j(contentInfo));
        }

        @Override // androidx.core.view.d.f
        public ClipData a() {
            return this.f7308a.getClip();
        }

        @Override // androidx.core.view.d.f
        public ContentInfo b() {
            return this.f7308a;
        }

        @Override // androidx.core.view.d.f
        public int c() {
            return this.f7308a.getFlags();
        }

        @Override // androidx.core.view.d.f
        public int getSource() {
            return this.f7308a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f7308a + "}";
        }
    }

    private interface f {
        ClipData a();

        ContentInfo b();

        int c();

        int getSource();
    }

    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f7309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f7311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f7312d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f7313e;

        g(C0091d c0091d) {
            this.f7309a = (ClipData) x4.j.j(c0091d.f7303a);
            this.f7310b = x4.j.e(c0091d.f7304b, 0, 5, "source");
            this.f7311c = x4.j.i(c0091d.f7305c, 1);
            this.f7312d = c0091d.f7306d;
            this.f7313e = c0091d.f7307e;
        }

        @Override // androidx.core.view.d.f
        public ClipData a() {
            return this.f7309a;
        }

        @Override // androidx.core.view.d.f
        public ContentInfo b() {
            return null;
        }

        @Override // androidx.core.view.d.f
        public int c() {
            return this.f7311c;
        }

        @Override // androidx.core.view.d.f
        public int getSource() {
            return this.f7310b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f7309a.getDescription());
            sb.append(", source=");
            sb.append(d.e(this.f7310b));
            sb.append(", flags=");
            sb.append(d.a(this.f7311c));
            if (this.f7312d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f7312d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f7313e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    d(f fVar) {
        this.f7300a = fVar;
    }

    static String a(int i6) {
        return (i6 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i6);
    }

    static String e(int i6) {
        if (i6 == 0) {
            return "SOURCE_APP";
        }
        if (i6 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i6 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i6 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i6 != 4) {
            return i6 != 5 ? String.valueOf(i6) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static d g(ContentInfo contentInfo) {
        return new d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f7300a.a();
    }

    public int c() {
        return this.f7300a.c();
    }

    public int d() {
        return this.f7300a.getSource();
    }

    public ContentInfo f() {
        ContentInfo contentInfoB = this.f7300a.b();
        Objects.requireNonNull(contentInfoB);
        androidx.core.view.c.a(contentInfoB);
        return contentInfoB;
    }

    public String toString() {
        return this.f7300a.toString();
    }
}
