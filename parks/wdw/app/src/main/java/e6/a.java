package e6;

import android.view.View;

/* JADX INFO: loaded from: classes13.dex */
public final class a {
    public final View a;
    public final int b;
    public final String c;

    /* JADX INFO: renamed from: e6.a$a, reason: collision with other inner class name */
    public static final class C0185a {
        private final View a;
        private final int b;
        private String c;

        public C0185a(View view, int i) {
            this.a = view;
            this.b = i;
        }

        public a a() {
            return new a(this.a, this.b, this.c);
        }

        public C0185a b(String str) {
            this.c = str;
            return this;
        }
    }

    @Deprecated
    public a(View view, int i, String str) {
        this.a = view;
        this.b = i;
        this.c = str;
    }
}
