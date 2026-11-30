package androidx.core.view;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f7478a;

    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ScrollFeedbackProvider f7479a;

        b(View view) {
            this.f7479a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // androidx.core.view.i0.d
        public void onScrollLimit(int i6, int i7, int i8, boolean z6) {
            this.f7479a.onScrollLimit(i6, i7, i8, z6);
        }

        @Override // androidx.core.view.i0.d
        public void onScrollProgress(int i6, int i7, int i8, int i9) {
            this.f7479a.onScrollProgress(i6, i7, i8, i9);
        }
    }

    private static class c implements d {
        private c() {
        }

        @Override // androidx.core.view.i0.d
        public void onScrollLimit(int i6, int i7, int i8, boolean z6) {
        }

        @Override // androidx.core.view.i0.d
        public void onScrollProgress(int i6, int i7, int i8, int i9) {
        }
    }

    private interface d {
        void onScrollLimit(int i6, int i7, int i8, boolean z6);

        void onScrollProgress(int i6, int i7, int i8, int i9);
    }

    private i0(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f7478a = new b(view);
        } else {
            this.f7478a = new c();
        }
    }

    public static i0 a(View view) {
        return new i0(view);
    }

    public void b(int i6, int i7, int i8, boolean z6) {
        this.f7478a.onScrollLimit(i6, i7, i8, z6);
    }

    public void c(int i6, int i7, int i8, int i9) {
        this.f7478a.onScrollProgress(i6, i7, i8, i9);
    }
}
