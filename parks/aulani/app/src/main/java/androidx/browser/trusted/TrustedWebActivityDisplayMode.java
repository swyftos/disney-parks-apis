package androidx.browser.trusted;

import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public interface TrustedWebActivityDisplayMode {
    public static final String KEY_ID = "androidx.browser.trusted.displaymode.KEY_ID";

    public static class BrowserMode implements TrustedWebActivityDisplayMode {
        private static final int ID = 2;

        public BrowserMode() {
        }

        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public Bundle toBundle() {
            Bundle r2 = new Bundle();
            r2.putInt(TrustedWebActivityDisplayMode.KEY_ID, 2);
            return r2;
        }
    }

    public static class DefaultMode implements TrustedWebActivityDisplayMode {
        private static final int ID = 0;

        public DefaultMode() {
        }

        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public Bundle toBundle() {
            Bundle r2 = new Bundle();
            r2.putInt(TrustedWebActivityDisplayMode.KEY_ID, 0);
            return r2;
        }
    }

    public static class ImmersiveMode implements TrustedWebActivityDisplayMode {
        private static final int ID = 1;
        public static final String KEY_CUTOUT_MODE = "androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE";
        public static final String KEY_STICKY = "androidx.browser.trusted.displaymode.KEY_STICKY";
        private final boolean mIsSticky;
        private final int mLayoutInDisplayCutoutMode;

        public ImmersiveMode(boolean r1, int r2) {
            this.mIsSticky = r1;
            this.mLayoutInDisplayCutoutMode = r2;
        }

        static TrustedWebActivityDisplayMode fromBundle(Bundle r3) {
            return new ImmersiveMode(r3.getBoolean(KEY_STICKY), r3.getInt(KEY_CUTOUT_MODE));
        }

        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public Bundle toBundle() {
            Bundle r0 = new Bundle();
            r0.putInt(TrustedWebActivityDisplayMode.KEY_ID, 1);
            r0.putBoolean(KEY_STICKY, this.mIsSticky);
            r0.putInt(KEY_CUTOUT_MODE, this.mLayoutInDisplayCutoutMode);
            return r0;
        }

        public boolean isSticky() {
            return this.mIsSticky;
        }

        public int layoutInDisplayCutoutMode() {
            return this.mLayoutInDisplayCutoutMode;
        }
    }

    public static class MinimalUiMode implements TrustedWebActivityDisplayMode {
        private static final int ID = 3;

        public MinimalUiMode() {
        }

        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public Bundle toBundle() {
            Bundle r2 = new Bundle();
            r2.putInt(TrustedWebActivityDisplayMode.KEY_ID, 3);
            return r2;
        }
    }

    Bundle toBundle();

    static TrustedWebActivityDisplayMode fromBundle(Bundle r2) {
        int r0 = r2.getInt(KEY_ID);
        if (r0 == 1) goto L15;
        if (r0 == 2) goto L13;
        if (r0 == 3) goto L11;
        return new DefaultMode();
    L11:
        return new MinimalUiMode();
    L13:
        return new BrowserMode();
    L15:
        return ImmersiveMode.fromBundle(r2);
    }
}
