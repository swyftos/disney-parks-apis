package androidx.core.view;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f7419a;

    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ScrollFeedbackProvider f7420a;

        b(View view) {
            this.f7420a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // androidx.core.view.j0.d
        public void onScrollLimit(int i6, int i7, int i8, boolean z5) {
            this.f7420a.onScrollLimit(i6, i7, i8, z5);
        }

        @Override // androidx.core.view.j0.d
        public void onScrollProgress(int i6, int i7, int i8, int i9) {
            this.f7420a.onScrollProgress(i6, i7, i8, i9);
        }
    }

    private static class c implements d {
        private c() {
        }

        @Override // androidx.core.view.j0.d
        public void onScrollLimit(int i6, int i7, int i8, boolean z5) {
        }

        @Override // androidx.core.view.j0.d
        public void onScrollProgress(int i6, int i7, int i8, int i9) {
        }
    }

    private interface d {
        void onScrollLimit(int i6, int i7, int i8, boolean z5);

        void onScrollProgress(int i6, int i7, int i8, int i9);
    }

    private j0(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f7419a = new b(view);
        } else {
            this.f7419a = new c();
        }
    }

    public static j0 a(View view) {
        return new j0(view);
    }

    public void b(int i6, int i7, int i8, boolean z5) {
        this.f7419a.onScrollLimit(i6, i7, i8, z5);
    }

    public void c(int i6, int i7, int i8, int i9) {
        this.f7419a.onScrollProgress(i6, i7, i8, i9);
    }
}
