package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f7117a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f7118a;

        public a(ClipData clipData, int i6) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f7118a = new b(clipData, i6);
            } else {
                this.f7118a = new C0091d(clipData, i6);
            }
        }

        public d a() {
            return this.f7118a.build();
        }

        public a b(Bundle bundle) {
            this.f7118a.setExtras(bundle);
            return this;
        }

        public a c(int i6) {
            this.f7118a.b(i6);
            return this;
        }

        public a d(Uri uri) {
            this.f7118a.a(uri);
            return this;
        }
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f7119a;

        b(ClipData clipData, int i6) {
            this.f7119a = androidx.core.view.e.a(clipData, i6);
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f7119a.setLinkUri(uri);
        }

        @Override // androidx.core.view.d.c
        public void b(int i6) {
            this.f7119a.setFlags(i6);
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new e(this.f7119a.build()));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f7119a.setExtras(bundle);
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
        ClipData f7120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f7123d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f7124e;

        C0091d(ClipData clipData, int i6) {
            this.f7120a = clipData;
            this.f7121b = i6;
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f7123d = uri;
        }

        @Override // androidx.core.view.d.c
        public void b(int i6) {
            this.f7122c = i6;
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f7124e = bundle;
        }
    }

    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f7125a;

        e(ContentInfo contentInfo) {
            this.f7125a = androidx.core.view.c.a(x4.j.j(contentInfo));
        }

        @Override // androidx.core.view.d.f
        public ClipData a() {
            return this.f7125a.getClip();
        }

        @Override // androidx.core.view.d.f
        public ContentInfo b() {
            return this.f7125a;
        }

        @Override // androidx.core.view.d.f
        public int c() {
            return this.f7125a.getFlags();
        }

        @Override // androidx.core.view.d.f
        public int getSource() {
            return this.f7125a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f7125a + "}";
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
        private final ClipData f7126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f7128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f7129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f7130e;

        g(C0091d c0091d) {
            this.f7126a = (ClipData) x4.j.j(c0091d.f7120a);
            this.f7127b = x4.j.e(c0091d.f7121b, 0, 5, "source");
            this.f7128c = x4.j.i(c0091d.f7122c, 1);
            this.f7129d = c0091d.f7123d;
            this.f7130e = c0091d.f7124e;
        }

        @Override // androidx.core.view.d.f
        public ClipData a() {
            return this.f7126a;
        }

        @Override // androidx.core.view.d.f
        public ContentInfo b() {
            return null;
        }

        @Override // androidx.core.view.d.f
        public int c() {
            return this.f7128c;
        }

        @Override // androidx.core.view.d.f
        public int getSource() {
            return this.f7127b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f7126a.getDescription());
            sb.append(", source=");
            sb.append(d.e(this.f7127b));
            sb.append(", flags=");
            sb.append(d.a(this.f7128c));
            if (this.f7129d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f7129d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f7130e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    d(f fVar) {
        this.f7117a = fVar;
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
        return this.f7117a.a();
    }

    public int c() {
        return this.f7117a.c();
    }

    public int d() {
        return this.f7117a.getSource();
    }

    public ContentInfo f() {
        ContentInfo contentInfoB = this.f7117a.b();
        Objects.requireNonNull(contentInfoB);
        androidx.core.view.c.a(contentInfoB);
        return contentInfoB;
    }

    public String toString() {
        return this.f7117a.toString();
    }
}
