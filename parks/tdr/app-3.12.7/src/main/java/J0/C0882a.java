package J0;

import android.view.View;

/* JADX INFO: renamed from: J0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdOverlayInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0882a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3297c;

    /* JADX INFO: renamed from: J0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdOverlayInfo.java */
    public static final class C0051a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f3298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3300c;

        public C0051a(View view, int i10) {
            this.f3298a = view;
            this.f3299b = i10;
        }

        public C0882a a() {
            return new C0882a(this.f3298a, this.f3299b, this.f3300c);
        }

        public C0051a b(String str) {
            this.f3300c = str;
            return this;
        }
    }

    @Deprecated
    public C0882a(View view, int i10, String str) {
        this.f3295a = view;
        this.f3296b = i10;
        this.f3297c = str;
    }
}
