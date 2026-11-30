package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class CustomTabColorSchemeParams {
    public final Integer navigationBarColor;
    public final Integer navigationBarDividerColor;
    public final Integer secondaryToolbarColor;
    public final Integer toolbarColor;

    public static final class Builder {
        private Integer mNavigationBarColor;
        private Integer mNavigationBarDividerColor;
        private Integer mSecondaryToolbarColor;
        private Integer mToolbarColor;

        public Builder() {
        }

        public Builder setToolbarColor(int r2) {
            this.mToolbarColor = Integer.valueOf(r2 | ViewCompat.MEASURED_STATE_MASK);
            return this;
        }

        public Builder setSecondaryToolbarColor(int r1) {
            this.mSecondaryToolbarColor = Integer.valueOf(r1);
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

        public CustomTabColorSchemeParams build() {
            return new CustomTabColorSchemeParams(this.mToolbarColor, this.mSecondaryToolbarColor, this.mNavigationBarColor, this.mNavigationBarDividerColor);
        }
    }

    CustomTabColorSchemeParams(Integer r1, Integer r2, Integer r3, Integer r4) {
        this.toolbarColor = r1;
        this.secondaryToolbarColor = r2;
        this.navigationBarColor = r3;
        this.navigationBarDividerColor = r4;
    }

    Bundle toBundle() {
        Bundle r0 = new Bundle();
        Integer r1 = this.toolbarColor;
        if (r1 == null) goto L5;
        r0.putInt(CustomTabsIntent.EXTRA_TOOLBAR_COLOR, r1.intValue());
    L5:
        Integer r2 = this.secondaryToolbarColor;
        if (r2 == null) goto L8;
        r0.putInt(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_COLOR, r2.intValue());
    L8:
        Integer r3 = this.navigationBarColor;
        if (r3 == null) goto L11;
        r0.putInt(CustomTabsIntent.EXTRA_NAVIGATION_BAR_COLOR, r3.intValue());
    L11:
        Integer r4 = this.navigationBarDividerColor;
        if (r4 == null) goto L14;
        r0.putInt(CustomTabsIntent.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR, r4.intValue());
    L14:
        return r0;
    }

    static CustomTabColorSchemeParams fromBundle(Bundle r5) {
        if (r5 != null) goto L5;
        r5 = new Bundle(0);
    L5:
        return new CustomTabColorSchemeParams((Integer) r5.get(CustomTabsIntent.EXTRA_TOOLBAR_COLOR), (Integer) r5.get(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_COLOR), (Integer) r5.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_COLOR), (Integer) r5.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR));
    }

    CustomTabColorSchemeParams withDefaults(CustomTabColorSchemeParams r5) {
        Integer r1 = this.toolbarColor;
        if (r1 != null) goto L5;
        r1 = r5.toolbarColor;
    L5:
        Integer r2 = this.secondaryToolbarColor;
        if (r2 != null) goto L8;
        r2 = r5.secondaryToolbarColor;
    L8:
        Integer r3 = this.navigationBarColor;
        if (r3 != null) goto L11;
        r3 = r5.navigationBarColor;
    L11:
        Integer r4 = this.navigationBarDividerColor;
        if (r4 != null) goto L15;
        r4 = r5.navigationBarDividerColor;
    L15:
        return new CustomTabColorSchemeParams(r1, r2, r3, r4);
    }
}
