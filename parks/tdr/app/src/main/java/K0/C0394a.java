package K0;

import android.view.View;

/* JADX INFO: renamed from: K0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdOverlayInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0394a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1742c;

    /* JADX INFO: renamed from: K0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdOverlayInfo.java */
    public static final class C0027a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f1743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f1745c;

        public C0027a(View view, int i5) {
            this.f1743a = view;
            this.f1744b = i5;
        }

        public C0394a a() {
            return new C0394a(this.f1743a, this.f1744b, this.f1745c);
        }

        public C0027a b(String str) {
            this.f1745c = str;
            return this;
        }
    }

    @Deprecated
    public C0394a(View view, int i5, String str) {
        this.f1740a = view;
        this.f1741b = i5;
        this.f1742c = str;
    }
}
