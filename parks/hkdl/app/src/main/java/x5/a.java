package x5;

import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f22889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22891c;

    /* JADX INFO: renamed from: x5.a$a, reason: collision with other inner class name */
    public static final class C0299a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f22892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f22894c;

        public C0299a(View view, int i6) {
            this.f22892a = view;
            this.f22893b = i6;
        }

        public a a() {
            return new a(this.f22892a, this.f22893b, this.f22894c);
        }

        public C0299a b(String str) {
            this.f22894c = str;
            return this;
        }
    }

    @Deprecated
    public a(View view, int i6, String str) {
        this.f22889a = view;
        this.f22890b = i6;
        this.f22891c = str;
    }
}
