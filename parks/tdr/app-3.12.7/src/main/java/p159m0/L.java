package p159m0;

import android.view.View;

/* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f47678a;

    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    private static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f47679a;

        a(View view) {
            this.f47679a = view;
        }
    }

    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    private static class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f47680b;

        b(View view) {
            super(view);
            this.f47680b = view;
        }
    }

    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    private static class c {
        c() {
        }
    }

    public L(View view) {
        this.f47678a = new b(view);
    }
}
