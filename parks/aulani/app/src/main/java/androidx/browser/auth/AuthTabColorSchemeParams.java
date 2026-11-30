package androidx.browser.auth;

import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class AuthTabColorSchemeParams {
    private final Integer mNavigationBarColor;
    private final Integer mNavigationBarDividerColor;
    private final Integer mToolbarColor;

    /* JADX INFO: renamed from: androidx.browser.auth.AuthTabColorSchemeParams$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private Integer mNavigationBarColor;
        private Integer mNavigationBarDividerColor;
        private Integer mToolbarColor;

        public Builder() {
        }

        public Builder setToolbarColor(int r2) {
            this.mToolbarColor = Integer.valueOf(r2 | ViewCompat.MEASURED_STATE_MASK);
            return this;
        }

        public Builder setNavigationBarColor(int r2) {
            this.mNavigationBarColor = Integer.valueOf(r2 | ViewCompat.MEASURED_STATE_MASK);
            return this;
        }

        public Builder setNavigationBarDividerColor(int r1) {
            this.mNavigationBarDividerColor = Integer.valueOf(r1);
            return this;
        }

        public AuthTabColorSchemeParams build() {
            return new AuthTabColorSchemeParams(this.mToolbarColor, this.mNavigationBarColor, this.mNavigationBarDividerColor, null);
        }
    }

    /* synthetic */ AuthTabColorSchemeParams(Integer r1, Integer r2, Integer r3, AnonymousClass1 r4) {
        this(r1, r2, r3);
    }

    private AuthTabColorSchemeParams(Integer r1, Integer r2, Integer r3) {
        this.mToolbarColor = r1;
        this.mNavigationBarColor = r2;
        this.mNavigationBarDividerColor = r3;
    }

    public Integer getToolbarColor() {
        return this.mToolbarColor;
    }

    public Integer getNavigationBarColor() {
        return this.mNavigationBarColor;
    }

    public Integer getNavigationBarDividerColor() {
        return this.mNavigationBarDividerColor;
    }

    Bundle toBundle() {
        Bundle r0 = new Bundle();
        Integer r1 = this.mToolbarColor;
        if (r1 == null) goto L5;
        r0.putInt(CustomTabsIntent.EXTRA_TOOLBAR_COLOR, r1.intValue());
    L5:
        Integer r2 = this.mNavigationBarColor;
        if (r2 == null) goto L8;
        r0.putInt(CustomTabsIntent.EXTRA_NAVIGATION_BAR_COLOR, r2.intValue());
    L8:
        Integer r3 = this.mNavigationBarDividerColor;
        if (r3 == null) goto L11;
        r0.putInt(CustomTabsIntent.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR, r3.intValue());
    L11:
        return r0;
    }

    static AuthTabColorSchemeParams fromBundle(Bundle r4) {
        if (r4 != null) goto L5;
        r4 = new Bundle(0);
    L5:
        return new AuthTabColorSchemeParams((Integer) r4.get(CustomTabsIntent.EXTRA_TOOLBAR_COLOR), (Integer) r4.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_COLOR), (Integer) r4.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR));
    }

    AuthTabColorSchemeParams withDefaults(AuthTabColorSchemeParams r4) {
        Integer r1 = this.mToolbarColor;
        if (r1 != null) goto L5;
        r1 = r4.mToolbarColor;
    L5:
        Integer r2 = this.mNavigationBarColor;
        if (r2 != null) goto L8;
        r2 = r4.mNavigationBarColor;
    L8:
        Integer r3 = this.mNavigationBarDividerColor;
        if (r3 != null) goto L12;
        r3 = r4.mNavigationBarDividerColor;
    L12:
        return new AuthTabColorSchemeParams(r1, r2, r3);
    }
}
