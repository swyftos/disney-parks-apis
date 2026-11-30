package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f7412a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f7413a;

        public a(ClipData clipData, int i6) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f7413a = new b(clipData, i6);
            } else {
                this.f7413a = new C0097d(clipData, i6);
            }
        }

        public d a() {
            return this.f7413a.build();
        }

        public a b(Bundle bundle) {
            this.f7413a.setExtras(bundle);
            return this;
        }

        public a c(int i6) {
            this.f7413a.b(i6);
            return this;
        }

        public a d(Uri uri) {
            this.f7413a.a(uri);
            return this;
        }
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f7414a;

        b(ClipData clipData, int i6) {
            this.f7414a = androidx.core.view.e.a(clipData, i6);
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f7414a.setLinkUri(uri);
        }

        @Override // androidx.core.view.d.c
        public void b(int i6) {
            this.f7414a.setFlags(i6);
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new e(this.f7414a.build()));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f7414a.setExtras(bundle);
        }
    }

    private interface c {
        void a(Uri uri);

        void b(int i6);

        d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: androidx.core.view.d$d, reason: collision with other inner class name */
    private static final class C0097d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f7415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7417c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f7418d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f7419e;

        C0097d(ClipData clipData, int i6) {
            this.f7415a = clipData;
            this.f7416b = i6;
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f7418d = uri;
        }

        @Override // androidx.core.view.d.c
        public void b(int i6) {
            this.f7417c = i6;
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f7419e = bundle;
        }
    }

    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f7420a;

        e(ContentInfo contentInfo) {
            this.f7420a = androidx.core.view.c.a(t4.j.j(contentInfo));
        }

        @Override // androidx.core.view.d.f
        public ClipData a() {
            return this.f7420a.getClip();
        }

        @Override // androidx.core.view.d.f
        public ContentInfo b() {
            return this.f7420a;
        }

        @Override // androidx.core.view.d.f
        public int c() {
            return this.f7420a.getFlags();
        }

        @Override // androidx.core.view.d.f
        public int getSource() {
            return this.f7420a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f7420a + "}";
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
        private final ClipData f7421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f7423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f7424d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f7425e;

        g(C0097d c0097d) {
            this.f7421a = (ClipData) t4.j.j(c0097d.f7415a);
            this.f7422b = t4.j.e(c0097d.f7416b, 0, 5, "source");
            this.f7423c = t4.j.i(c0097d.f7417c, 1);
            this.f7424d = c0097d.f7418d;
            this.f7425e = c0097d.f7419e;
        }

        @Override // androidx.core.view.d.f
        public ClipData a() {
            return this.f7421a;
        }

        @Override // androidx.core.view.d.f
        public ContentInfo b() {
            return null;
        }

        @Override // androidx.core.view.d.f
        public int c() {
            return this.f7423c;
        }

        @Override // androidx.core.view.d.f
        public int getSource() {
            return this.f7422b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f7421a.getDescription());
            sb.append(", source=");
            sb.append(d.e(this.f7422b));
            sb.append(", flags=");
            sb.append(d.a(this.f7423c));
            if (this.f7424d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f7424d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f7425e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    d(f fVar) {
        this.f7412a = fVar;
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
        return this.f7412a.a();
    }

    public int c() {
        return this.f7412a.c();
    }

    public int d() {
        return this.f7412a.getSource();
    }

    public ContentInfo f() {
        ContentInfo contentInfoB = this.f7412a.b();
        Objects.requireNonNull(contentInfoB);
        androidx.core.view.c.a(contentInfoB);
        return contentInfoB;
    }

    public String toString() {
        return this.f7412a.toString();
    }
}
